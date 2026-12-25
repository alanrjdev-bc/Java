package gui;

import java.awt.FlowLayout;
import java.awt.Frame;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class Sum extends Frame {
	
	public Sum() {
		JTextField jt=new JTextField(10);
		add(jt);
		JTextField jt1=new JTextField(10);
		add(jt1);
		JButton add=new JButton("Add");
		add(add);
		JLabel  jl=new JLabel();
		add(jl);
		JButton go=new JButton("go");
		add(go);  
		
		add.addActionListener((a)->{
			int n1=Integer.parseInt(jt.getText());
			int n2=Integer.parseInt(jt1.getText());
		    int sum=n1+n2;
		    jl.setText("result"+ sum);
		   
			
			
		});
		
		go.addActionListener((e)->{
			new Jframe1();
		});
		
		
		setSize(400,400);
		setLayout(new FlowLayout());
		setVisible(true);
		
	  
		
		
	}
	
	

	public static void main(String[] args) {
		
     new Sum();
	}

}
