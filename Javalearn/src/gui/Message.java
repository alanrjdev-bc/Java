package gui;

import javax.swing.JDialog;
import javax.swing.JOptionPane;

public class Message extends JDialog{
	
	public Message() {
		
		JOptionPane.showMessageDialog(null, "this is a message","",JOptionPane.INFORMATION_MESSAGE);
		
	}

	public static void main(String[] args) {
		new Message();

	}

}
