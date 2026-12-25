package gui;

import java.awt.Frame;
import java.awt.Menu;
import java.awt.MenuBar;
import java.awt.MenuItem;

public class Menu1 extends Frame{
	
	public Menu1() { 
		MenuBar mb=new MenuBar();
		Menu m1=new Menu("file");
		Menu m2=new Menu("edit");
		MenuItem mt1=new MenuItem("new");
		MenuItem mt2=new MenuItem("open file");
		MenuItem mt3=new MenuItem("copy");
		MenuItem mt4=new MenuItem("paste");
		m1.add(mt1);
		m1.add(mt2);
		m2.add(mt3);
		m2.add(mt4);  
		mb.add(m1);
		mb.add(m2);
		setMenuBar(mb);
		setSize(400, 400);
		setVisible(true);
	}
	public static void main(String[] args) {
		new Menu1();
	}

}
