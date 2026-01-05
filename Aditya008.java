import javax.swing.*;
public class JRadioButtonExample {
  public static void main(String[] args) {
    JFrame frame = new JFrame("JRadioButton Example");
    JRadioButton radioButton = new JRadioButton("Select me!");
    frame.add(radioButton);
    frame.setSize(200, 200);
    frame.setVisible(true);
  }
}
