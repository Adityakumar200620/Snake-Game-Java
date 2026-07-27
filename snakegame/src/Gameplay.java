import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class Gameplay extends JPanel implements KeyListener, ActionListener {

    private final int[] snakeXLength = new int[750];
    private final int[] snakeYLength = new int[750];

    private int lengthOfSnake = 3;

    private int moves = 0;
    private int score = 0;

    private boolean left = false;
    private boolean right = true;
    private boolean up = false;
    private boolean down = false;
    private boolean paused = false;

    private final Timer timer;
    private final int delay = 100;

    private final Random random = new Random();

    private int enemyX;
    private int enemyY;

    private ImageIcon rightMouth;
    private ImageIcon leftMouth;
    private ImageIcon upMouth;
    private ImageIcon downMouth;

    private ImageIcon snakeImage;
    private ImageIcon enemy;
    private ImageIcon snakeTitle;

    public Gameplay() {

        addKeyListener(this);

        setFocusable(true);
        setFocusTraversalKeysEnabled(false);

        setBackground(Color.BLACK);

        loadImages();

        createFood();

        timer = new Timer(delay, this);
        timer.start();
    }

    private void loadImages() {

        rightMouth = new ImageIcon(getClass().getResource("/rightmouth.png"));
        leftMouth = new ImageIcon(getClass().getResource("/leftmouth.png"));
        upMouth = new ImageIcon(getClass().getResource("/upmouth.png"));
        downMouth = new ImageIcon(getClass().getResource("/downmouth.png"));

        snakeImage = new ImageIcon(getClass().getResource("/snakeimage.png"));
        enemy = new ImageIcon(getClass().getResource("/enemy.png"));
        snakeTitle = new ImageIcon(getClass().getResource("/snaketitle.jpg"));
    }

    @Override
    public void paint(Graphics g) {

        super.paint(g);

        // Border
        g.setColor(Color.WHITE);
        g.drawRect(24, 10, 851, 55);
        g.drawRect(24, 74, 851, 577);

        // Title
        if (snakeTitle != null) {
            snakeTitle.paintIcon(this, g, 25, 11);
        }

        // Initial snake position
        if (moves == 0) {

            snakeXLength[0] = 100;
            snakeXLength[1] = 75;
            snakeXLength[2] = 50;

            snakeYLength[0] = 100;
            snakeYLength[1] = 100;
            snakeYLength[2] = 100;
        }

        // Draw snake
        for (int a = 0; a < lengthOfSnake; a++) {

            if (a == 0) {

                if (right) {
                    rightMouth.paintIcon(this, g,
                            snakeXLength[a],
                            snakeYLength[a]);
                }

                if (left) {
                    leftMouth.paintIcon(this, g,
                            snakeXLength[a],
                            snakeYLength[a]);
                }

                if (up) {
                    upMouth.paintIcon(this, g,
                            snakeXLength[a],
                            snakeYLength[a]);
                }

                if (down) {
                    downMouth.paintIcon(this, g,
                            snakeXLength[a],
                            snakeYLength[a]);
                }

            } else {

                snakeImage.paintIcon(this, g,
                        snakeXLength[a],
                        snakeYLength[a]);
            }
        }

        // Draw food
        enemy.paintIcon(this, g, enemyX, enemyY);

        // Score
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 18));

        g.drawString("Score: " + score, 700, 35);
        g.drawString("Length: " + lengthOfSnake, 700, 58);

        // PAUSE MESSAGE
        if (paused) {
            g.setColor(Color.YELLOW);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("PAUSED", 350, 350);

            g.setFont(new Font("Arial", Font.PLAIN, 18));
            g.drawString("Press SPACE to Resume", 335, 390);
        }

        // Check collision with body
        for (int b = 1; b < lengthOfSnake; b++) {

            if (snakeXLength[b] == snakeXLength[0]
                    && snakeYLength[b] == snakeYLength[0]) {

                gameOver(g);
            }
        }
    }

    private void gameOver(Graphics g) {

        right = false;
        left = false;
        up = false;
        down = false;

        timer.stop();

        g.setColor(Color.WHITE);

        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString("GAME OVER", 280, 300);

        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Score: " + score, 385, 350);

        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Press ENTER to Restart", 320, 400);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        timer.start();

        // Move body
        for (int r = lengthOfSnake - 1; r >= 1; r--) {

            snakeXLength[r] = snakeXLength[r - 1];
            snakeYLength[r] = snakeYLength[r - 1];
        }

        // Move right
        if (right) {

            snakeXLength[0] += 25;

            if (snakeXLength[0] > 850) {
                snakeXLength[0] = 25;
            }
        }

        // Move left
        if (left) {

            snakeXLength[0] -= 25;

            if (snakeXLength[0] < 25) {
                snakeXLength[0] = 850;
            }
        }

        // Move up
        if (up) {

            snakeYLength[0] -= 25;

            if (snakeYLength[0] < 75) {
                snakeYLength[0] = 625;
            }
        }

        // Move down
        if (down) {

            snakeYLength[0] += 25;

            if (snakeYLength[0] > 625) {
                snakeYLength[0] = 75;
            }
        }

        // Food collision
        if (snakeXLength[0] == enemyX
                && snakeYLength[0] == enemyY) {

            lengthOfSnake++;

            score += 1;

            createFood();
        }

        repaint();
    }

    private void createFood() {

        enemyX = 25 + random.nextInt(34) * 25;
        enemyY = 75 + random.nextInt(23) * 25;
    }

    @Override
    public void keyPressed(KeyEvent e) {

        // Pause / Resume with SPACE
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {

            if (paused) {
                timer.start();
                paused = false;
            } else {
                timer.stop();
                paused = true;
            }

            repaint();
            return;
        }

        // Restart
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {

            moves = 0;
            score = 0;
            lengthOfSnake = 3;

            right = true;
            left = false;
            up = false;
            down = false;

            createFood();

            timer.start();

            repaint();
        }

        // RIGHT
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {

            moves++;

            if (!left) {

                right = true;
                up = false;
                down = false;
            }
        }

        // LEFT
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {

            moves++;

            if (!right) {

                left = true;
                up = false;
                down = false;
            }
        }

        // UP
        if (e.getKeyCode() == KeyEvent.VK_UP) {

            moves++;

            if (!down) {

                up = true;
                right = false;
                left = false;
            }
        }

        // DOWN
        if (e.getKeyCode() == KeyEvent.VK_DOWN) {

            moves++;

            if (!up) {

                down = true;
                right = false;
                left = false;
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }

    @Override
    public void keyTyped(KeyEvent e) {

    }
}