import javax.swing.*;
import java.awt.*;
class Aditya006
{
	public static void main(String a[])
	{
		JFrame jf=new JFrame("Sixth Swing Program");
		jf.setSize(300,300);
		jf.setLayout(new FlowLayout());
		jf.setVisible(true);
		JTextField t1= new JTextField(20);
		JLabel j1 = new JLabel("MY Name");
		JButton jb= new JButton("Click Me");
		jf.add(j1);
		jf.add(t1);
		jf.add(jb);
		
	}
}