import javax.swing.*;
public class JPasswordFieldExample {
  public static void main(String[] args) {
    JFrame frame = new JFrame("JPasswordField Example");
    JPasswordField passwordField = new JPasswordField(20);
    frame.add(passwordField);
    frame.setSize(200, 200);
    frame.setVisible(true);
  }
}
