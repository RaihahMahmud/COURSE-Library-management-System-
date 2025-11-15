
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.*;
public class Registration implements ActionListener {
	
	JFrame f;
	
	JPanel p1;
	JPanel p2;
	JPanel p3;
	
	ImageIcon img;
	
	JLabel l1;
	JLabel l2;
	JLabel l3;
	JLabel l4;
	JLabel l5;
	JLabel l6;
	JLabel l7;
	JLabel l8;
	JLabel l9;
	JLabel l10;
	JLabel l11;
	JLabel l12;
	JLabel l13;
	
	JTextField t1;
	JTextField t2;
	JTextField t3;
	
	JCheckBox c1;
	JCheckBox c2;
	JCheckBox c3;
	
	JComboBox b1;
	JComboBox b2;
	JComboBox b3;
	JComboBox b4;
	
	ButtonGroup b5;
	
	String day[]= {"1","2","3","4","5","6","7","8","9","10","11","12","13","14","15","16","17","18","19","20","21","22","23","24","25","26","27","28","29","30","31"};
	String month[]= {"Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"};
	String dep[]= {"ECE","CEE","BBA","ESM","ARC","BMD","PHR","ELL","LLB"};
	String maj[]= {"CSE","EEE","ETE","BBT","MCR","ENV","ECO"};
	
	JPasswordField pass1;
	JPasswordField pass2;
	
	JButton a1;
	JButton a2;
	Font f1 = new Font("Serif",Font.BOLD,35);
	Font f2 = new Font("Serif",Font.BOLD,20);
	Font f3 = new Font("Serif",Font.BOLD,16);
	Font f4 = new Font("Serif",Font.BOLD,14);
	Color col1 = new Color(3,110,163);
	Color col2 = new Color(109,158,207);
	
	Registration(){
		
		f = new JFrame();
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setLayout(null);
		f.setSize(500,650);
		
		p1 = new JPanel();
		p1.setLayout(null);
		p1.setBounds(0,0,500,150);
		p1.setBackground(Color.LIGHT_GRAY);
		f.add(p1);
		
		img = new ImageIcon(getClass().getResource("BG_SCF.jpg"));
		l1 = new JLabel(img);
		l1.setBounds(0,0,500,150);
		l1.setLayout(null);
		p1.add(l1);
		
		p2 = new JPanel();
		p2.setLayout(null);
		p2.setBounds(0,150,500,500);
		p2.setBackground(Color.white);
		f.add(p2);
		
		l2 = new JLabel();
		l2.setText("Sign In:");
		l2.setFont(f1);
		l2.setForeground(Color.white);
		l2.setBounds(180,50,200,50);
		l1.add(l2);
		
		l3 = new JLabel();
		l3.setText("Enter Account Information:");
		l3.setFont(f2);
		l3.setForeground(Color.white);
		l3.setBounds(120,90,250,50);
		l1.add(l3);
		
		p3 = new JPanel();
		p3.setLayout(null);
		p3.setBounds(30,40,420,330);
		p3.setBackground(col1);
		p2.add(p3);
		
		l4 = new JLabel();
		l4.setText("Enter Name:");
		l4.setFont(f4);
		l4.setForeground(Color.white);
		l4.setBounds(10,10,80,30);
		p3.add(l4);
		
		t1 = new JTextField();
		t1.setBounds(120,12,200,20);
		p3.add(t1);
		
		l5 = new JLabel();
		l5.setText("Enter ID number:");
		l5.setFont(f4);
		l5.setForeground(Color.white);
		l5.setBounds(10,50,110,30);
		p3.add(l5);

		t2 = new JTextField();
		t2.setBounds(120,53,200,20);
		p3.add(t2);
		
		l6 = new JLabel();
		l6.setText("Enter Gender:");
		l6.setFont(f4);
		l6.setForeground(Color.white);
		l6.setBounds(10,90,110,30);
		p3.add(l6);
		
		c1 = new JCheckBox();
		c1.setText("Male");
		c1.setBounds(100,90,70,30);
		c1.setFocusable(false);
		c1.setBackground(col1);
		c1.setForeground(Color.white);
		p3.add(c1);
		
		c2 = new JCheckBox();
		c2.setText("Female");
		c2.setBounds(165,90,70,30);
		c2.setFocusable(false);
		c2.setBackground(col1);
		c2.setForeground(Color.white);
		p3.add(c2);
		
		c3 = new JCheckBox();
		c3.setText("Other");
		c3.setBounds(235,90,70,30);
		c3.setFocusable(false);
		c3.setBackground(col1);
		c3.setForeground(Color.white);
		p3.add(c3);
		
		b5 = new ButtonGroup();
		b5.add(c1);
		b5.add(c2);
		b5.add(c3);
		
		l7 = new JLabel();
		l7.setText("Enter DOB:");
		l7.setFont(f4);
		l7.setForeground(Color.white);
		l7.setBounds(10,130,110,30);
		p3.add(l7);
		
		l8 = new JLabel();
		l8.setText("Day");
		l8.setFont(f4);
		l8.setForeground(Color.white);
		l8.setBounds(90,133,50,20);
		p3.add(l8);
		
		b1 =  new JComboBox<String>(day);
		b1.setBounds(120,133,50,20);
		b1.setFocusable(false);
		p3.add(b1);
		
		l8 = new JLabel();
		l8.setText("Month");
		l8.setFont(f4);
		l8.setForeground(Color.white);
		l8.setBounds(180,133,50,20);
		p3.add(l8);
		
		b2 =  new JComboBox<String>(month);
		b2.setBounds(230,133,55,20);
		b2.setFocusable(false);
		p3.add(b2);
		
		l9 = new JLabel();
		l9.setText("Year");
		l9.setFont(f4);
		l9.setForeground(Color.white);
		l9.setBounds(300,133,50,20);
		p3.add(l9);
		
		t3 = new JTextField();
		t3.setBounds(340,133,50,20);
		p3.add(t3);
		
		l10 = new JLabel();
		l10.setText("Enter Department:");
		l10.setFont(f4);
		l10.setForeground(Color.white);
		l10.setBounds(10,170,150,30);
		p3.add(l10);
		
		b3 =  new JComboBox<String>(dep);
		b3.setBounds(130,175,90,20);
		b3.setFocusable(false);
		p3.add(b3);
		
		l11 = new JLabel();
		l11.setText("Enter Major:");
		l11.setFont(f4);
		l11.setForeground(Color.white);
		l11.setBounds(10,200,150,30);
		p3.add(l11);
		
		b4 =  new JComboBox<String>(maj);
		b4.setBounds(130,210,90,20);
		b4.setFocusable(false);
		p3.add(b4);
		
		l12 = new JLabel();
		l12.setText("Enter Password:");
		l12.setFont(f4);
		l12.setForeground(Color.white);
		l12.setBounds(10,230,150,30);
		p3.add(l12);
		
		pass1 = new JPasswordField();
		pass1.setBounds(130,235,200,20);
		p3.add(pass1);
		
		l13 = new JLabel();
		l13.setText("Confirm Password:");
		l13.setFont(f4);
		l13.setForeground(Color.white);
		l13.setBounds(10,260,150,30);
		p3.add(l13);
		
		pass2 = new JPasswordField();
		pass2.setBounds(130,265,200,20);
		p3.add(pass2);
		
		a1 = new JButton();
		a1.setText("Create Account");
		a1.setBounds(110,375,250,30);
		a1.setFocusable(false);
		a1.setBackground(col2);
		a1.setForeground(Color.white);
		a1.addActionListener(this);
		p2.add(a1);
		
		a2 = new JButton();
		a2.setText("Back");
		a2.setBounds(185,415,100,30);
		a2.setFocusable(false);
		a2.setBackground(col2);
		a2.setForeground(Color.white);
		a2.addActionListener(this);
		p2.add(a2);
		
		
		
		
		f.setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==a2) {
			f.dispose();
			Login_Window log = new Login_Window();
			
		}
		
		if(e.getSource()==a1) {
			try {
				FileWriter fw = new FileWriter("login.txt",true);
				fw.write("Name:"+t1.getText()+"\t"+"ID:"+t2.getText()+"\t"+"Password:"+String.valueOf(pass1.getPassword())+"\n");
				fw.close();
				JFrame fr = new JFrame();
				JOptionPane.showMessageDialog(fr, "Registration completed");
				f.dispose();
			}catch(IOException ev) {
				ev.printStackTrace();
			}
			
		}
		
		
	}
	
}
