import java.awt.*;
import java.awt.event.*;
public class AWTE extends Frame implements ActionListener{
	Button b=new Button("Click Me");
	AWTE(){
	 b.setBounds(50,100,80,50);
	 b.addActionListener(this);
	 add(b);
	 setSize(300,300);
	 setLayout(null);
	 setVisible(true);
	}
	public void actionPerformed(ActionEvent e){
		System.out.println("Button Clicked!");
	}
	public static void main(String args[]){
	new AWTE();
	}
}