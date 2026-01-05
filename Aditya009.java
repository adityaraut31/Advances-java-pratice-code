import javax.swing.*;
public class JComboBoxExample {
  public static void main(String[] args) {
    JFrame frame = new JFrame("JComboBox Example");
    String[] items = {"Item 1", "Item 2", "Item 3"};
    JComboBox comboBox = new JComboBox(items);
    frame.add(comboBox);
    frame.setSize(200, 200);
    frame.setVisible(true);
  }
}
