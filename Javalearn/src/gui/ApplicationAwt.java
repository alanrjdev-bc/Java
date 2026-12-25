package gui;

import java.awt.Button;
import java.awt.Checkbox;
import java.awt.Frame;
import java.awt.Label;
import java.awt.Menu;
import java.awt.MenuBar;
import java.awt.TextField;

import javax.swing.JMenuBar;

public class ApplicationAwt extends Frame {
	
	/**
	 * 
	 */
	public ApplicationAwt() {
		Button bt=new Button("Click");
		bt.setBounds(50, 60, 40, 30);
		setLayout(null);
		setVisible(true);
		setSize(400,400);
		setTitle("Application");
		add(bt);
		Label l=new Label("Enter the Name");
		l.setBounds(60,120,100,30);
		add(l);
		TextField te=new TextField();
		te.setBounds(50,130,200,30);
	    add(te);
	    Checkbox cb=new Checkbox("Java");
	    cb.setBounds(50,160,50,50);
	    add(cb);
	    Checkbox  cf=new Checkbox("Python");
	    cf.setBounds(50,190,50,50);
	    add(cf);
	    MenuBar m1=new MenuBar();
	    Menu menu1=new Menu("File");
	    Menu m01=new Menu("Create file");
	    Menu m02=new Menu("Open file");
	    Menu m03=new Menu("Edit file");
	    menu1.add(m01);
	    menu1.add(m02);
	    menu1.add(m03);
	    Menu menu2=new Menu("Navigate");
	    Menu  m11=new Menu("Show in");
	    Menu  m12=new Menu("File");
	    Menu  m13=new Menu("Path");
	    menu2.add(m11);
	    menu2.add(m12);
        menu2.add(m13);	    
	    m1.add(menu1);
	    m1.add(menu2);
	    setMenuBar(m1);
	    setVisible(true);
	    setSize(400,400);
	    
	    
		
	}

	public static void main(String[] args) {
		ApplicationAwt n=new ApplicationAwt();

	}

}
