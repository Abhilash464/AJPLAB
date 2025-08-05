import javax.swing.*;
import java.awt.*;
class Text{
public static void main(String args[]){
JFrame f1=new JFrame("Text using Label");
//JFrame f2=new JFrame("Hello!!");
f1.setSize(500,500);
//f2.setSize(350,350);
f1.getContentPane().setBackground(Color.red);
f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
f1.setLayout(null);
JLabel label=new JLabel();
label.setBounds(100,0,500,50);
f1.add(label);
String str="This text is written using a label";
String str1="Good Morning!!";
label.setText(str+" "+str1);
//label.setText(str1);
label.setForeground(Color.white);
f1.setVisible(true);
//f2.setVisible(true);
}
}