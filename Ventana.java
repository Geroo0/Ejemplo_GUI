import javax.swing.*;

public class Ventana {
    public static void main(String[] args) {
        JFrame v = new JFrame("Ventana ejemplo");
        JButton b = new JButton("Click");

        v.setSize(200,150);
        v.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        v.add(b);
        v.setVisible(true);
    }
}
