import javax.swing.*;
import java.awt.*;
class Aditya005
{
	public static void main(String a[])
	{
		JFrame jf=new JFrame("Fifth Swing Program");
		jf.setSize(300,300);
		jf.setLayout(new FlowLayout());
		jf.setVisible(true);
		JTextField t1= new JTextField(20);
		JTextField t2= new JTextField(20);
		jf.add(t1);
		jf.add(t2);
		
	}
}