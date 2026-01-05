import javax.swing.*;
public class JTextAreaExample {
  public static void main(String[] args) {
    JFrame frame = new JFrame("JTextArea Example");
    JTextArea textArea = new JTextArea(10, 20);
    frame.add(new JScrollPane(textArea));
    frame.setSize(200, 200);
    frame.setVisible(true);
  }
}