import javax.swing.*;
public class JListExample {
  public static void main(String[] args) {
    JFrame frame = new JFrame("JList Example");
    String[] items = {"Item 1", "Item 2", "Item 3"};
    JList list = new JList(items);
    frame.add(new JScrollPane(list));
    frame.setSize(200, 200);
    frame.setVisible(true);
  }
}