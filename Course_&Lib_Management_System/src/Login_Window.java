import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;



import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Login_Window implements ActionListener {
	
	JFrame log;
	
	JPanel p1;
	JPanel p2;
	JPanel p3;
	
	JLabel l1;
	JLabel l2;
	JLabel l3;
	JLabel l4;
	JLabel l5;
	JLabel l6;
	JLabel l7;
	JLabel l8;
	JLabel l9;
	
	JTextField t1;
	JTextField t2;
	JPasswordField t3;
	
	JButton b1;
	JButton b2;
	
	ImageIcon img;
	ImageIcon bac;
	
	Color c1 = new Color(109,158,207);
	Color c2 = new Color(3,110,163);
	
	Font font1 = new Font("Serif",Font.BOLD,20);
	Font font2 = new Font("Serif",Font.BOLD,12);
	
	Login_Window(){
		
		log = new JFrame("Student Companion");
		log.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		log.setSize(650,500);
		log.getContentPane().setLayout(null);
		
		p1 = new JPanel();
		p1.setSize(650,500);
		p1.setLayout(null);
		p1.setBackground(Color.darkGray);
		log.getContentPane().add(p1);
		
		p2 = new JPanel();
		p2.setBounds(0,0,200,500);
		p2.setLayout(null);
		p2.setBackground(c1);
		p1.add(p2);
		
		bac = new ImageIcon(getClass().getResource("BG_SCF.jpg"));
		l9 = new JLabel(bac);
		l9.setBackground(new Color(0, 0, 139));
		l9.setBounds(0,0,200,500);
		p2.add(l9);

		
		p3 = new JPanel();
		p3.setBounds(200,0,650,500);
		p3.setLayout(null);
		p3.setBackground(new Color(128, 128, 128));
		p1.add(p3);
		
		l1 = new JLabel();
		l1.setBounds(70, 200, 200, 50);
		l1.setFont(font1);
		l1.setText("Student");
		l1.setForeground(Color.white);
		l9.add(l1);
		
		l8 = new JLabel();
		l8.setBounds(55, 220, 200, 50);
		l8.setFont(font1);
		l8.setText("Companion");
		l8.setForeground(Color.WHITE);
		l9.add(l8);
		
		img = new ImageIcon(getClass().getResource("IDCARD2.png"));
		l7 = new JLabel(img);
		l7.setBounds(0,50,200,200);
		l9.add(l7);

		
		l2 = new JLabel();
		l2.setBounds(100,100,100,50);
		l2.setText("Sign in:");
		l2.setFont(font1);
		p3.add(l2);
		
		l3= new JLabel();
		l3.setBounds(50,150,45,50);
		l3.setText("Name");
		l3.setFont(new Font("Microsoft New Tai Lue", Font.BOLD, 14));
		p3.add(l3);
		
		l4= new JLabel();
		l4.setBounds(50,190,45,50);
		l4.setText("ID");
		l4.setFont(font2);
		p3.add(l4);
		
		l5= new JLabel();
		l5.setBounds(50,230,70,50);
		l5.setText("Password");
		l5.setFont(new Font("Microsoft JhengHei Light", Font.BOLD, 14));
		p3.add(l5);
		
		l6= new JLabel();
		l6.setBounds(24, 300, 176, 50);
		l6.setText("Dont have an account?");
		l6.setFont(new Font("Eras Medium ITC", Font.BOLD, 14));
		p3.add(l6);
		
		t1= new JTextField();
		t1.setBounds(130,155,170,30);
		p3.add(t1);
		
		t2 = new JTextField();
		t2.setBounds(130,195,170,30);
		p3.add(t2);
		
		t3= new JPasswordField();
		t3.setBounds(130,235,170,30);
		p3.add(t3);
		
		b1 = new JButton();
		b1.setBounds(130,275,100,30);
		b1.setText("Login");
		b1.setFont(font2);
		b1.setBackground(c1);
		p3.add(b1);
		b1.addActionListener(this);
		
		b2 = new JButton();
		b2.setBounds(130,340,100,30);
		b2.setText("Sign up");
		b2.setFont(font2);
		b2.setBackground(c2);
		b2.setForeground(Color.WHITE);
		b2.addActionListener(this);
		p3.add(b2);
		
		log.setVisible(true);
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==b1) {
			boolean match = false;
			String name = t1.getText();
			String id = t2.getText();
			String pass = String.valueOf(t3.getPassword());
			
			try {
			FileReader fr = new FileReader("login.txt");
			BufferedReader br = new BufferedReader(fr);
			String line;
			while((line=br.readLine())!=null) {
				if(line.equals("Name:"+name+"\t"+"ID:"+id+"\t"+"Password:"+pass)) {
					match=true;
					break;
				}
			}
			fr.close();
			}catch(IOException ev) {
				ev.printStackTrace();
			}
			
			if(match) {
				log.dispose();
				Menu menu1 = new Menu();
			}
			else {
				JFrame fr = new JFrame();
				JOptionPane.showMessageDialog(fr, "Invalid account");
				log.dispose();
			}
			
		}
		
		if(e.getSource()==b2) {
			log.dispose();
			Registration reg = new Registration();
		}
		
		
	}
	
	
	


}

