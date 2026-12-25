package gui;

import javax.swing.JDialog;
import javax.swing.JOptionPane;

public class InputMessage extends JDialog {
	public InputMessage() {
	 JOptionPane.showInputDialog("Enter the name");
	}
	public static void main(String[] args) {
		new InputMessage();
	}

}
