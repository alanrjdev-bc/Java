package gui;

import java.awt.FlowLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class DashBoard {
	JTextField namefield;
	JTextField agefield;
	JTextField placefield;
	JTextField dobfield;
	JTextField jobfield;
	JTextField userfield;
	JTextField passwordfield;
	
	public DashBoard(JTextField namefield,JTextField placefield,JTextField agefield,JTextField dobfield,JTextField jobfield,JTextField userfield,JTextField passwordfield) {
		this.namefield=namefield;
		this.agefield=agefield;
		this.placefield=placefield;
		this.dobfield=dobfield;
		this.jobfield=jobfield;
		this.userfield=userfield;
		this.passwordfield=passwordfield;
		
		String name=namefield.getText();
		String age=agefield.getText();
		String place=placefield.getText();
		String dob=dobfield.getText();
		String job=jobfield.getText();
		JFrame f1=new JFrame();		
		JLabel sl=new JLabel();
		sl.setText("name is "+name+ "Age " + age +"Place "+place+" dob "+ dob+"job"+ job);
	
		f1.add(sl);

		f1.setSize(400,400);
		f1.setVisible(true);
		f1.setLayout(new FlowLayout()); 
		f1.setTitle("DashBoard");
	}

	

}
