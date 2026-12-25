package gui;

import java.awt.BorderLayout;
import java.awt.Frame;
import javax.swing.JButton;

public class BorderlAyoutawt  extends Frame{
	public BorderlAyoutawt() {
		JButton add=new JButton("North");
		add(add,BorderLayout.NORTH);
		JButton add1=new JButton("South");
		add(add1,BorderLayout.SOUTH);
		JButton add2=new JButton("East");
		add(add2,BorderLayout.WEST);
		JButton add3=new JButton("West");
		add(add3,BorderLayout.EAST);
		JButton add4=new JButton("Center");
		add(add4,BorderLayout.CENTER);
		setSize(400,400);
	   setVisible(true);
		
	}
	

	public static void main(String[] args) {
		new BorderlAyoutawt();

	}

}
