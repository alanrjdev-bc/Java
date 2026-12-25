package gui;

import java.awt.Button;
import java.awt.Checkbox;
import java.awt.Choice;
import java.awt.Frame;
import java.awt.Label;
import java.awt.Menu;
import java.awt.MenuBar;
import java.awt.TextArea;
import java.awt.TextField;

public class Firsttask extends Frame{
	  
	public Firsttask() {
		Button b1=new Button("click");
		add(b1);
		b1.setBounds(50, 50, 50, 30);
		setLayout(null);
		setVisible(true);
		setSize(400,400);
		setTitle("My frame");
		Label l1=new Label("Enter the name");
		l1.setBounds(60,120,100,30);
		add(l1);
		TextField t1=new TextField();
		t1.setBounds(50, 130, 200, 30);
		add(t1);
//		TextArea t=new TextArea("Wlecome to java");
//		t.setBounds(10, 30, 300, 30000);
//		add(t);
		Checkbox c1=new Checkbox("python");
		c1.setBounds(60, 180, 50, 50);
		add(c1);
		Choice c=new Choice();
		c.setBounds(60,250,105,105);
		c.add("Iteam 1");
		c.add("Iteam 2");
		add(c);
		MenuBar mb=new MenuBar();
		Menu menu1=new Menu("File");
		Menu m1=new Menu("Iteam 01");
		Menu m2=new Menu("iteam 02");
		Menu m3=new Menu("Iteam 03");
		menu1.add(m1);
		menu1.add(m2);
		menu1.add(m3);
		Menu menu2=new Menu("Window");
		Menu m21=new Menu("Iteam 21");
		Menu m22=new Menu("iteam 22");
		Menu m23=new Menu("Iteam 23");
		menu2.add(m21);
		menu2.add(m22);
		menu2.add(m23);
		mb.add(menu1);
		mb.add(menu2);
		setMenuBar(mb);
		setSize(400,400);
		setVisible(true);
		
	}

	public static void main(String[] args) {
		Firsttask b=new Firsttask();
	}

}
