package gui;

import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Registeration {
	
	public Registeration() {
		JFrame f1=new JFrame();
		
		JLabel name=new JLabel("Name");
		f1.add(name);
		JTextField namefield=new JTextField(10);
		f1.add(namefield);
		
		JLabel age=new JLabel("Age");
		f1.add(age);
		JTextField agefield=new JTextField(10);
		f1.add(agefield);
		
		JLabel place=new JLabel("Place");
		f1.add(place);
		JTextField placefield=new JTextField(10);
		f1.add(placefield);
		
		JLabel dob=new JLabel("DOB");
		f1.add(dob);
		JTextField dobfield=new JTextField(10);
		f1.add(dobfield);
		
		JLabel job=new JLabel("Job");
		f1.add(job);
		JTextField jobfield=new JTextField(10);
		f1.add(jobfield);
		
		JLabel username=new JLabel("Username");
		f1.add(username);
		JTextField usernamefield=new JTextField(10);
		f1.add(usernamefield);
		
		JLabel password=new JLabel("Password");
		f1.add(password);
		JPasswordField passfield=new JPasswordField(10);
		f1.add(passfield);
		
		JButton regester=new JButton("Register");
		f1.add(regester);
		
		
		
		
		f1.setSize(400,400);
		f1.setVisible(true);
		f1.setLayout(new FlowLayout());
		f1.setTitle("Registration form");
		
		regester.addActionListener((r)->{
			new Loginpage(namefield,agefield,placefield,dobfield,jobfield,usernamefield,passfield);
		});
		
		
	}

	public static void main(String[] args) {
		new Registeration();

	}

}
