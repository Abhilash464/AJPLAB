 import javax.swing.JFrame;
 import javax.swing.JMenu;
 import javax.swing.JMenuBar;
 public class Menu extends JFrame{
 private JMenuBar menuBar=new JMenuBar();
 public Menu(String title){
 setTitle(title);
 setDefaultCloseOperation(EXIT_ON_CLOSE);
 setJMenuBar(menuBar);
 JMenu fileMenu=new JMenu("File");
 JMenu elementMenu=new JMenu("Elements");
 menuBar.add(fileMenu);
 menuBar.add(elementMenu);
 }
 public static void main(String args[]){
 Menu window=new Menu("Sketch");
 window.setBounds(30,30,300,300);
 window.setVisible(true);
 }
 }