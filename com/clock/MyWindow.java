package com.clock;

import java.awt.Font;
import java.awt.GridLayout;
//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;
import java.util.Date;

//import javax.swing.Timer;
import javax.swing.JFrame;
import javax.swing.JLabel;

@SuppressWarnings("serial")
public class MyWindow extends JFrame {

	 private JLabel heading;
	 private JLabel clockJLabel;
	 private Font font =new Font("",Font.BOLD,35);
	  MyWindow() {
		super.setTitle("Aamir's Clock");
		super.setSize(400,400);
		super.setLocation(300,300);
		super.setVisible(true);
		this.createGUi();
		this.startClock();
	}
	  
	  public void createGUi(){
		  heading=new JLabel("Aamir's Clock");
		  clockJLabel =new JLabel("CLock");
		  heading.setFont(font);
		  clockJLabel.setFont(font);
		  this.setLayout(new GridLayout(2,1));
		  this.add(heading);
		  this.add(clockJLabel);
	  }
	 public void startClock() {
//		 Timer timer=new Timer(1000, new ActionListener()
//		 {
//			@SuppressWarnings("deprecation")
//			@Override
//			public void actionPerformed(ActionEvent e) {
//				//String dateTime=new Date().toString();
//				String dateTime=new Date().toLocaleString();
//				clockJLabel.setText(dateTime);
//			}
//		}  );
		 
//		timer.start();
		 Thread t =new Thread() {
			 public void run() {
			try {
				while(true) {
					@SuppressWarnings("deprecation")
					String dateTime=new Date().toLocaleString();
					clockJLabel.setText(dateTime);
					Thread.sleep(1000);
				}
			}
			catch(InterruptedException e) {
				e.printStackTrace();
			}
			 }
		 };
		 t.start(); 
	 }
	  
}	
