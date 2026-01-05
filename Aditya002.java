import javax.swing.*;
import java.awt.*;
class Aditya001
{
    
   public static void main(String ar[])
   {
     JFrame jf = new JFrame("First Program");
     JTextField t1 = new JTextField(20);
     JTextField t2 = new JTextField(20);
     JButton b1 = new JButton("Click Me");
     jf.add(t1);
     jf.add(t2);
     jf.add(b1);      
     jf.setLayout(new FlowLayout());
     jf.setSize(300,200);
     jf.setVisible(true);
   }
}