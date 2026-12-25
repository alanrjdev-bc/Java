package gui;

import javax.swing.JDialog;
import javax.swing.JOptionPane;

public class Messageoption extends JDialog{
	 
	public Messageoption() {
	
	JOptionPane.showConfirmDialog(null,"Do you want to continue","Confirm",JOptionPane.YES_NO_CANCEL_OPTION);
	}
	public static void main(String[] args) {
		new Messageoption();

	}

}
