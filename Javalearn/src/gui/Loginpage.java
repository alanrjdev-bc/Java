package gui;

import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;



public class Loginpage {
	
	JTextField namefield;
	JTextField agefield;
	JTextField placefield;
	JTextField dobfield;
	JTextField jobfield;
	JTextField usernamefield;
	JTextField passfield;
	
	
	public Loginpage(JTextField namefield,JTextField placefield,JTextField agefield,JTextField dobfield,JTextField jobfield,JTextField usernamefield,JTextField passfield) {
		this.namefield=namefield;
		this.agefield=agefield;
		this.placefield=placefield;
		this.dobfield=dobfield;
		this.usernamefield=usernamefield;
		this.passfield=passfield;
		
		JFrame jf=new JFrame();
		JLabel username=new JLabel("Username");
		jf.add(username);
		JTextField userfield=new JTextField(10);
		jf.add(userfield);
		
		JLabel password=new JLabel("Password");
		jf.add(password);
		JPasswordField passwordfield=new JPasswordField(10);
		jf.add(passwordfield);
		 
		JButton jb=new JButton("Login");
		jf.add(jb);
		
		jb.addActionListener((r)->{
			
			if(((this.usernamefield.getText()).equals((userfield.getText())))&&((this.passfield.getText())
					.equals((passwordfield.getText())))){
				new DashBoard(namefield,placefield,agefield,dobfield,jobfield,userfield,passwordfield);
			}
			else {
				new Registeration();
			}
			
		});
		
		

		jf.setSize(400,400);
		jf.setVisible(true);
		jf.setLayout(new FlowLayout()); 
		jf.setTitle("Registration form");
	}
	public static void main(String[] args) {

	}
	

}
