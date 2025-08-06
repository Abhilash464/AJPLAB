import java.awt.*;
import javax.swing.*;
public class FLD{
JFrame f;
FLD(){
f=new JFrame();
JLabel l1=new JLabel ("Enter Name:");
JTextField tf=new JTextField(10);
JButton b1=new JButton("SUBMIT");
f.add(l1);
f.add(tf);
f.add(b1);
f.setLayout(new FlowLayout(FlowLayout.LEFT));
f.setSize(300,300);
f.setVisible(true);
}
public static void main(String args[]){
new FLD();
}
}