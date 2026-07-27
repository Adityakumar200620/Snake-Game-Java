import javax.swing.JFrame;
import java.awt.Color;

public class Main {

    public static void main(String[] args) {

        JFrame frame = new JFrame();

        frame.setTitle("Snake Game");
        frame.setBounds(10, 10, 905, 700);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Gameplay gameplay = new Gameplay();

        frame.add(gameplay);

        frame.setBackground(Color.DARK_GRAY);
        frame.setVisible(true);
    }
}