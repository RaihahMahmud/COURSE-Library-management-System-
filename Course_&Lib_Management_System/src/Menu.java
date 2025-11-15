import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class Menu implements ActionListener {

	JFrame m1;
	
	JPanel p1;
	JPanel p2;
	JPanel p3;
	JPanel p4;
	JPanel p5;
	JPanel p6;
	
	JLabel l1;
	JLabel l2;
	JLabel l3;
	JLabel l4;
	JLabel l5;
	JLabel l6;
	JLabel l7;
	
	JButton b1;
	JButton b2;
	JButton b3;
	JButton b4;
	JButton b5;
	
	ImageIcon bac1;
	ImageIcon i1;
	ImageIcon i2;
	ImageIcon i3;
	ImageIcon i4;
	
	Color c1 = new Color(109,158,207);
	Color c2 = new Color(3,110,163);
	Font f1 = new Font("Serif",Font.BOLD,35);
	
	
	Menu(){
		m1 = new JFrame("Menu");
		m1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		m1.setSize(650,550);
		m1.getContentPane().setLayout(null);
		
		p1 = new JPanel();
		p1.setLayout(null);
		p1.setBounds(0,0,650,170);
		p1.setBackground(c1);
		m1.getContentPane().add(p1);
		
		bac1 = new ImageIcon(getClass().getResource("BG_SCF.jpg"));
		l1 = new JLabel(bac1);
		l1.setBounds(0,0,650,170);
		p1.add(l1);
		
		l2 = new JLabel();
		l2.setText("W e l c o m e !");
		l2.setBounds(50,50,250,50);
		l2.setFont(f1);
		l2.setForeground(Color.WHITE);
		l1.add(l2);
		
		
		p2 = new JPanel();
		p2.setLayout(null);
		p2.setBounds(0,170,650,330);
		p2.setBackground(Color.WHITE);
		m1.getContentPane().add(p2);
		
		p3 = new JPanel();
		p3.setLayout(null);
		p3.setBounds(70,30,200,100);
		p3.setBackground(new Color(0, 128, 128));
		p2.add(p3);
		
		p4 = new JPanel();
		p4.setLayout(null);
		p4.setBounds(70,150,200,100);
		p4.setBackground(c1);
		p2.add(p4);
		
		p5 = new JPanel();
		p5.setLayout(null);
		p5.setBounds(320,150,200,100);
		p5.setBackground(new Color(0, 128, 128));
		p2.add(p5);
		
		p6 = new JPanel();
		p6.setLayout(null);
		p6.setBounds(320,30,200,100);
		p6.setBackground(c1);
		p2.add(p6);
		
		b1 = new JButton();
		b1.setBounds(90,10,95,75);
		b1.setText("Courses");
		b1.setBackground(c2);
		b1.setForeground(Color.WHITE);
		b1.setFocusable(false);
		b1.addActionListener(this);
		p3.add(b1);
		
		i1 = new ImageIcon(getClass().getResource("Asset3.png"));
		l1 = new JLabel(i1);
		l1.setBounds(20,10,60,75);
		p3.add(l1);
		
		b2 = new JButton();
		b2.setBounds(90,10,95,75);
		b2.setText("CGPA Calc");
		b2.setBackground(c2);
		b2.setForeground(Color.WHITE);
		b2.setFocusable(false);
		b2.addActionListener(this);
		p4.add(b2);
		
		i2 = new ImageIcon(getClass().getResource("Asset2.png"));
		l2 = new JLabel(i2);
		l2.setBounds(20,10,60,75);
		p4.add(l2);
		
		
		b3 = new JButton();
		b3.setBounds(90,10,95,75);
		b3.setText("Books");
		b3.setBackground(c2);
		b3.setForeground(Color.WHITE);
		b3.setFocusable(false);
		b3.addActionListener(this);
		p5.add(b3);
		
		i4 = new ImageIcon(getClass().getResource("Asset1.png"));
		l4 = new JLabel(i4);
		l4.setBounds(20,10,60,75);
		p5.add(l4);
		
		b4 = new JButton();
		b4.setBounds(90,10,95,75);
		b4.setText("To-dolist");
		b4.setBackground(c2);
		b4.setForeground(Color.WHITE);
		b4.setFocusable(false);
		b4.addActionListener(this);
		p6.add(b4);
		
		i3 = new ImageIcon(getClass().getResource("Asset4.png"));
		l3 = new JLabel(i3);
		l3.setBounds(20,10,60,75);
		p6.add(l3);
		
		b5 = new JButton();
		b5.setBounds(250,270,100,50);
		b5.setText("Back");
		b5.setBackground(c2);
		b5.setForeground(new Color(176, 196, 222));
		b5.setFocusable(false);
		b5.addActionListener(this);
		p2.add(b5);

		
		
		m1.setVisible(true);
		
	}


	@Override
	public void actionPerformed(ActionEvent e) {
		
		if(e.getSource()==b1) {
			m1.dispose();
			CourseRegistration window = new CourseRegistration("COURSES");
	        window.createUI();
		}
		if(e.getSource()==b2) {
			m1.dispose();
			CGPA cg = new CGPA();
		}
		
		if(e.getSource()==b3) {
			m1.dispose();
			BookSearchAdd bb = new BookSearchAdd();
		}
		
		if(e.getSource()==b5) {
			m1.dispose();
			Login_Window log = new Login_Window();
		}
		
		if(e.getSource()==b4) {
			m1.dispose();
			TodoListApp td = new TodoListApp();
		}//To-do
		
	}
}
