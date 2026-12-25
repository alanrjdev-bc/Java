package gui;

import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Taskpanel {
	
	public Taskpanel() {
	JFrame jf=new JFrame();
    JPanel jp=new JPanel();
    
    JButton jb=new JButton("Click");
    jp.add(jb);
    JTextField jt=new JTextField(20);
    jp.add(jt);
    jp.setBackground(Color.GRAY);
    JTextField jt1=new JTextField(20);
    jf.add(jt1);
    
    jf.add(jp);
    
     jf.setSize(400,400);
     jf.setLayout(new FlowLayout());
     jf.setVisible(true);
     
     
	}
     

	public static void main(String[] args) {
      new Taskpanel();

	}

}
