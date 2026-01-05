import javax.swing.*;
public class JCheckBoxExample {
  public static void main(String[] args) {
    JFrame frame = new JFrame("JCheckBox Example");
    JCheckBox checkBox = new JCheckBox("Choose me!");
    frame.add(checkBox);
    frame.setSize(200, 200);
    frame.setVisible(true);
  }
}
