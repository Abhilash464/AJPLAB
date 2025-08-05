 import java.awt.*;
 import java.awt.event.*;
 import java.time.LocalTime;
 public class GA extends JFrame implements ActionListener{
	 private JButton greetB;
	 private JLabel messL;
	 public GA(){
		 setTitle("Greeting Based on time");
		 setSize(400,200);
		 setDefaultcloseOperations(JFrame.EXIT_ON_CLOSE);
		 setLayout(new FlowLayout());
		 greetB.addActionsListener(this);
		 messL=new JLabel(" ");
		 messL.setFont(new Font("Arial",Font.BOLD,16));
		 add(greetB);
		 add(messL);
		 setVisible(true);
	 }
	 public void actionPerformed(ActionEvent e){
		 LocalTime time=LocalTime.now();
		 int hour=time.getHour();
		 if(hour<12){
			 messL.setText("Good Morning");
		 }
		 else if(hour<17){
			 messL.setText("Good Afternoon");
		 }
	 else{
		 messL.setText("Good Evening");
	 }
	 
	 }
	 public static void main(String args[]){
		 new GA();
	 }
 }
	 