package gui;

import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

public class Jframe1 {
	
	public Jframe1() {
	JFrame f1=new JFrame();
	JButton jb=new JButton("Click");
	f1.add(jb);
	
	
	JTextField ft=new JTextField(30);  

	f1.add(ft);

	JPasswordField ps=new JPasswordField("Weeee5363gfrsffsv");

	f1.add(ps);
	JRadioButton  re=new JRadioButton("Button");
	
	f1.add(re);
	String country[]={"India","Aus","U.S.A","England","Newzealand"};        
    JComboBox cb=new JComboBox(country);    
   
    f1.add(cb);



	String data[][]={ {"1001","Alan","670000"},{"1002","Kiran","780000"},{"1003","Sachin","700000"}};    
	String column[]={"ID","NAME","SALARY"}; 
	JTable jt=new JTable(data,column);
    JScrollPane sp=new JScrollPane(jt);    

	f1.add(sp);
	f1.setLayout(new FlowLayout());
	f1.setSize(400,400);
	f1.setVisible(true);
	f1.setDefaultCloseOperation(f1.EXIT_ON_CLOSE);
	
	
	}

	public static void main(String[] args) {
	new Jframe1();

	}

}
