import javax.swing.*;
import java.awt.*;
class Aditya003
{
	public static void main(String a[])
	{
		JFrame jf=new JFrame("Third Swing Program");
		jf.setSize(300,300);
		jf.setLayout(new FlowLayout());
		jf.setVisible(true);
		JLabel j1 = new JLabel("MY Name");
		JTextField t1= new JTextField(20);
		jf.add(j1);
		jf.add(t1);
		
		
	}
}