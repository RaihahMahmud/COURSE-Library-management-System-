
import javax.swing.JFrame;
import javax.swing.table.DefaultTableModel;
import javax.swing.*;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.EtchedBorder;

public class CGPA {


    public static double a;
    public static double b;
    public static double add=0;
    public static float calc;
    public static double count=0;
	Color c1 = new Color(109,158,207);
	Color c2 = new Color(3,110,163);
	Font f1 = new Font("Serif",Font.BOLD,22);
	Font f2 = new Font("Serif",Font.BOLD,16);
    
    JFrame j1;
    JPanel p;
    JPanel p1;
    JPanel p2;
    JLabel l1;
    JTextField t1;
    JLabel l2;
    JTextField t2;
    JLabel l3;
    JLabel l4;
    JLabel l5;
    String[] grade= {"A","A-","B+","B","B-","C+","C","C-","D+","D","F"};
    JComboBox cb;
    DefaultTableModel dm;
    JScrollPane jp;
    JTextField ad;
    JButton b1;
    JButton b2;
    JButton b3;
    JTable tb;
    
    CGPA(){
    	j1=new JFrame("CGPA Calculator");
        j1.getContentPane().setLayout(null);
        j1.setSize(750,500);
        j1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        p=new JPanel();
        p.setLayout(null);
        p.setBounds(0, 0, 800, 500);
        p.setBackground(new Color(95, 158, 160));
        j1.getContentPane().add(p);
        
        l4= new JLabel();
        l4.setText("CGPA Calculator");
        l4.setBounds(70,10,300,50);
        l4.setFont(f1);
        l4.setForeground(Color.white);
        p.add(l4);
        
        p1 = new JPanel();
        p1.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
        p1.setBounds(20,50,250,390);
        p1.setBackground(new Color(112, 128, 144));
        p1.setLayout(null);
        p.add(p1);
        
        l1=new JLabel("Enter Course");
        l1.setBounds(10, 20, 150, 50);
        l1.setText("Enter Course name:");
        l1.setFont(f2);
        p1.add(l1);
        
        t1=new JTextField();
        t1.setBounds(150, 35, 90, 20);
        p1.add(t1);
        
        l2=new JLabel("Enter Credits");
        l2.setBounds(10, 60, 100, 50);
        l2.setText("Enter Credits:");
        l2.setFont(f2);
        p1.add(l2);
        
        t2=new JTextField();
        t2.setBounds(150, 80, 90, 20);
        p1.add(t2);
        
        l3=new JLabel("Enter Grade");
        l3.setBounds(10, 100, 150, 50);
        l3.setText("Choose Grade:");
        l3.setFont(f2);
        
        JComboBox<String> cb=new JComboBox<String>(grade);
        cb.setBounds(150, 115, 90, 20);
        
    	   
        p1.add(l3);
        p1.add(cb);
       
        
       
        dm=new DefaultTableModel();
        dm.addColumn("Course Name");
        dm.addColumn("Course Credit");
        dm.addColumn("Grade");
        tb=new JTable(dm);
        tb.getColumnModel().getColumn(0).setPreferredWidth(100);
    	   tb.getColumnModel().getColumn(1).setPreferredWidth(60);
    	   tb.getColumnModel().getColumn(2).setPreferredWidth(50);
        
        jp=new JScrollPane(tb);
        jp.setBounds(280, 35, 400, 200);
        p.add(jp);
        
        
        p2 = new JPanel();
        p2.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
        p2.setBounds(290,250,370,150);
        p2.setBackground(new Color(112, 128, 144));
        p2.setLayout(null);
        p.add(p2);
        
        ad=new JTextField();
        ad.setBounds(200, 50, 100, 50);
        p2.add(ad);
        
        l5= new JLabel();
        l5.setText("Your CGPA:");
        l5.setBounds(50,50,250,50);
        l5.setFont(f1);
        p2.add(l5);
        
        b1=new JButton("Add");
        b1.setBounds(70, 180, 100, 60);
        b1.setText("Add");
        b1.setBackground(c2);
        b1.setFocusable(false);
        b1.setForeground(Color.white);
        b1.addActionListener(new ActionListener() {
     	   public void actionPerformed(ActionEvent e) {
     		  dm.addRow(new Object[] {t1.getText(),t2.getText(),cb.getSelectedItem()});
     	   if(cb.getSelectedItem().equals("A"))
     			  b=4.00;
     	   else if(cb.getSelectedItem().equals("A-"))
     		     b=3.70;
     	   else if(cb.getSelectedItem().equals("B+"))
     		     b=3.30;
     	   else if(cb.getSelectedItem().equals("B"))
     		     b=3.00;
     	   else if(cb.getSelectedItem().equals("B-"))
     		     b=2.70;
     	   else if(cb.getSelectedItem().equals("C+"))
     		     b=2.30;
     	   else if(cb.getSelectedItem().equals("C"))
     		     b=2.00;
     	   else if(cb.getSelectedItem().equals("C-"))
     		     b=1.70;
     	   else if(cb.getSelectedItem().equals("D+"))
     		     b=1.30;
     	   else if(cb.getSelectedItem().equals("D"))
     		     b=1.00;
     	   else if(cb.getSelectedItem().equals("F"))
     		     b=0;
     		  a=Double.parseDouble(t2.getText());
     		  add=add+(a*b);
     		  count=count+a;
     		  t1.setText(null);
     		  t2.setText(null);
     		  cb.setSelectedItem("A");
     		  ;
        }});
        p1.add(b1);
        
        b2=new JButton("Calculate");
        b2.setBounds(70,250,100,60);
        b2.setText("Calculate");
        b2.setBackground(c2);
        b2.setFocusable(false);
        b2.setForeground(Color.white);
        b2.addActionListener(new ActionListener() {
    			public void actionPerformed(ActionEvent e)
    			{
    				
    				calc=(float)add/(float)count;
    				ad.setText(String.valueOf(calc));
    				
    			}
    		});
        p1.add(b2);
        
        b3=new JButton("Back");
        b3.setBounds(70, 320, 100, 60);
        b3.setText("Back");
        b3.setBackground(c2);
        b3.setFocusable(false);
        b3.setForeground(Color.white);
        b3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e)
			{
				j1.dispose();
				Menu m1 = new Menu();
				
			}
		});
        p1.add(b3);
        
        j1.setVisible(true);
        
        
    }

}