package gui;

import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class Task2 extends JFrame{

	public Task2() {
		JTextField jt=new JTextField(20);
		add(jt);
		JButton jb=new JButton("click");
		add(jb);
		JLabel jl=new JLabel();
		add(jl);
		
		jb.addActionListener((e)->{ 
			
			String text=jt.getText();
			jl.setText("hello "+text);
			
		});
		setSize(400, 400);
		setTitle("my frame");
		setVisible(true);
		setLayout(new FlowLayout());
		setDefaultCloseOperation(EXIT_ON_CLOSE);
	}
	public static void main(String[] args) {
		new Task2();
		
	}

}
