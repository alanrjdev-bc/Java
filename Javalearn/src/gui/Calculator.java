package gui;

import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class Calculator  {
	public Calculator() {
		JFrame f1=new JFrame();
		JLabel jl=new JLabel("Enter the First Number");
		f1.add(jl);
		JTextField jt=new JTextField(10);
		f1.add(jt);
		JLabel jl1=new JLabel("Enter the Second Number");
		f1.add(jl1);
		JTextField jt1=new JTextField(10);
		f1.add(jt1);
		JButton add=new JButton("Addittion");
		f1.add(add);
		JButton sub=new JButton("Substract");
		f1.add(sub);
		JButton mul=new JButton("Multiplication");
		f1.add(mul);
		JButton div=new JButton("Division");
		f1.add(div);
		JLabel  jl3=new JLabel();
		f1.add(jl3);
		
		add.addActionListener((a)->{
		
			int num1=Integer.parseInt(jt.getText());
			int num2=Integer.parseInt(jt1.getText());
		    int sum=num1+num2;
		    jl3.setText("Result "+ sum);
		});
		sub.addActionListener((s)->{
			
			int num1=Integer.parseInt(jt.getText());
			int num2=Integer.parseInt(jt1.getText());
			int sum=num1-num2;
			jl3.setText("Result " + sum );
			});
		
		mul.addActionListener((m)->{
			
		    int num1=Integer.parseInt(jt.getText());
		    int num2=Integer.parseInt(jt1.getText());
		    int sum=num1*num2;
		    jl3.setText("Result " + sum);
			
		});
		
		div.addActionListener((d)->{
			 int num1=Integer.parseInt(jt.getText());
			 int num2=Integer.parseInt(jt1.getText());
			 int sum=num1/num2;
			 jl3.setText("Result " + sum); 
				
			
		});

		f1.setSize(400,400);
		f1.setTitle("Calculator");
		f1.setLayout(new FlowLayout());
		f1.setVisible(true);
		
		
	}
	

	public static void main(String[] args) {
		new Calculator();

	}

}
