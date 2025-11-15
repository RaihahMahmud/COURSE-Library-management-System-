
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Scanner;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CourseRegistration extends JFrame {
	
    private LinkedList<Course> courseList = new LinkedList<Course>();
    private HashMap<String, Course> courseMap = new HashMap<String, Course>();
    private ArrayList<TimeSlot> timeSlots = new ArrayList<TimeSlot>();
    private double creditCount = 0.0;
    private double totalCredits = 0.0;
    
    
    private DefaultTableModel model;
    private JTable table;
    private JLabel label4;
    private JTextField txtID;


    public CourseRegistration(String windowTitle) {
        super(windowTitle);
        String[] day = {"ST", "MW", "RA"};
        for (int i = 0; i < 3; i++) {
            Time startTime = new Time(8, 00);
            Time endTime = new Time(9, 15);
            for (int j = 0; j < 7; j++) {
                timeSlots.add(new TimeSlot(day[i], startTime.clone(), endTime.clone()));
                startTime.addTime(85);
                endTime.addTime(85);
            }
        }
        model = new DefaultTableModel() {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        model.addColumn("SL");
        model.addColumn("Course ID");
        model.addColumn("Title");
        model.addColumn("TimeSlot");
        model.addColumn("Credit");
        model.addColumn("Saved?");

        for (int k = 0; k < 21; k++) {
            System.out.println(timeSlots.get(k));

        }

        courseMap.put("CSE115 ", new Course("CSE115 ", "Programming in C                 ", 3.0, 20, new int[]{2, 2, 6, 3, 6, 8, 5, 4, 13, 5, 16, 12, 3, 4, 9, 13, 14, 3, 8, 8}));
        courseMap.put("CSE115L", new Course("CSE115L", "Programming in C Lab             ", 1.0, 20, new int[]{4, 6, 4, 7, 5, 8, 4, 8, 12, 19, 20, 13, 13, 8, 4, 11, 11, 12, 16, 17}));
        courseMap.put("CSE173 ", new Course("CSE173 ", "Discrete Mathematics             ", 3.0, 14,
                new int[]{9, 1, 7, 10, 7, 6, 10, 6, 1, 7, 9, 2, 8, 7}));
        courseMap.put("CSE215 ", new Course("CSE215 ", "Programming in Java              ", 3.0, 24,
                new int[]{8, 4, 3, 18, 7, 12, 7, 11, 8, 2, 19, 10, 19, 10, 21, 17, 7, 20, 19, 1, 20, 6, 20, 10}));
        courseMap.put("CSE215L", new Course("CSE215L", "Programming in Java  Lab         ", 1.0, 24,
                new int[]{9, 15, 16, 10, 5, 6, 4, 9, 4, 2, 11, 1, 11, 16, 17, 9, 2, 19, 2, 16, 20, 11, 6, 19}));
        courseMap.put("MAT130 ", new Course("MAT130 ", "Calculus II                      ", 3.0, 13, new int[]{9, 1, 7, 10, 7, 6, 10, 6, 1, 7, 9, 2, 8,}));
        courseMap.put("EEE154 ", new Course("EEE154 ", "Engineering Drawing              ", 1.0, 14,
                new int[]{9, 1, 7, 10, 7, 6, 10, 6, 1, 7, 9, 2, 8, 7}));
        courseMap.put("CSE311 ", new Course("CSE311 ", "Database Systems                 ", 3.0, 24,
                new int[]{8, 4, 3, 18, 7, 12, 7, 11, 8, 2, 19, 10, 19, 10, 21, 17, 7, 20, 19, 1, 20, 6, 20, 10}));
        courseMap.put("ENG111 ", new Course("ENG111 ", "Public Speaking                  ", 3.0, 24,
                new int[]{8, 4, 3, 18, 7, 12, 7, 11, 8, 2, 19, 10, 19, 10, 21, 17, 7, 20, 19, 1, 20, 6, 20, 10}));
        courseMap.put("EEE141 ", new Course("EEE141 ", "Electrical Circuits I            ", 3.0, 24,
                new int[]{8, 4, 3, 18, 7, 12, 7, 11, 8, 2, 19, 10, 19, 10, 21, 17, 7, 20, 19, 1, 20, 6, 20, 10}));
        courseMap.put("EEE141L", new Course("EEE141L", "Electrical Circuits I Lab        ", 3.0, 24,
                new int[]{8, 4, 3, 18, 7, 12, 7, 11, 8, 2, 19, 10, 19, 10, 21, 17, 7, 20, 19, 1, 20, 6, 20, 10}));
        courseMap.put("PHY107 ", new Course("PHY107 ", "Physics I                        ", 3.0, 24,
                new int[]{8, 4, 3, 18, 7, 12, 7, 11, 8, 2, 19, 10, 19, 10, 21, 17, 7, 20, 19, 1, 20, 6, 20, 10}));
        courseMap.put("MAT125 ", new Course("MAT125 ", "Linear Algebra                   ", 3.0, 24,
                new int[]{8, 4, 3, 18, 7, 12, 7, 11, 8, 2, 19, 10, 19, 10, 21, 17, 7, 20, 19, 1, 20, 6, 20, 10}));
        courseMap.put("MAT120 ", new Course("MAT120 ", "Calculus I                       ", 3.0, 24,
                new int[]{8, 4, 3, 18, 7, 12, 7, 11, 8, 2, 19, 10, 19, 10, 21, 17, 7, 20, 19, 1, 20, 6, 20, 10}));
        courseMap.put("BIO103 ", new Course("BIO103 ", "Biology                          ", 3.0, 24,
                new int[]{8, 4, 3, 18, 7, 12, 7, 11, 8, 2, 19, 10, 19, 10, 21, 17, 7, 20, 19, 1, 20, 6, 20, 10}));
        courseMap.put("CSE445 ", new Course("CSE445 ", "Machine Learning                 ", 3.0, 24,
                new int[]{8, 4, 3, 18, 7, 12, 7, 11, 8, 2, 19, 10, 19, 10, 21, 17, 7, 20, 19, 1, 20, 6, 20, 10}));
    }


    public void createUI() {
    	JFrame frame = new JFrame();
        frame.setSize(620, 400);

        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        ImageIcon image = new ImageIcon("CourseIcon.png");
        frame.setIconImage(image.getImage());


        Point p = GraphicsEnvironment.getLocalGraphicsEnvironment().getCenterPoint();
        p.x -= 270;
        p.y -= 250;
        frame.setLocation(p);
        frame.getContentPane().setBackground(new Color(198, 222, 221)); //234, 231, 214  or 135, 175, 199


        JLabel label2 = new JLabel("Course: ");
        JLabel label3 = new JLabel("Section: ");
        JLabel label4 = new JLabel(" Credit:  " + totalCredits);
        


        label2.setBounds(20, 60, 70, 30);
        label3.setBounds(230, 60, 70, 30);
        label4.setBounds(485, 260, 100, 30);
        

        JTextField txtID = new JTextField();
        JComboBox<String> cmbxCourse = new JComboBox<String>();
        JComboBox<String> cmbxSection = new JComboBox<String>();


        cmbxCourse.setBounds(90, 60, 120, 30);
        cmbxSection.setBounds(290, 60, 70, 30);


        cmbxCourse.addItem("CSE115 ");
        cmbxCourse.addItem("CSE115L");
        cmbxCourse.addItem("CSE173 ");
        cmbxCourse.addItem("CSE215 ");
        cmbxCourse.addItem("CSE215L");
        cmbxCourse.addItem("CSE311 ");
        cmbxCourse.addItem("CSE445 ");

        cmbxCourse.addItem("BIO103 ");
        cmbxCourse.addItem("EEE154 ");
        cmbxCourse.addItem("EEE141 ");
        cmbxCourse.addItem("EEE141L");
        cmbxCourse.addItem("ENG111 ");

        cmbxCourse.addItem("MAT130 ");
        cmbxCourse.addItem("MAT125 ");
        cmbxCourse.addItem("MAT120 ");
        cmbxCourse.addItem("PHY107 ");

        cmbxCourse.setSelectedItem(null);
        cmbxSection.setSelectedItem(null);

        cmbxCourse.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cmbxSection.removeAllItems();
                Course c = courseMap.get((String) cmbxCourse.getSelectedItem());
                for (int i = 1; i <= c.getSectionCount(); i++) {
                    cmbxSection.addItem(Integer.toString(i));
                }
                cmbxSection.setSelectedItem(null);
            }
        });

        JButton btnAdd = new JButton("ADD");
        JButton btnSave = new JButton("SAVE");
        JButton btnRemove = new JButton("REMOVE");
        //JButton btnBack = new JButton("BACK");
        JButton btnExit = new JButton("Exit");
     
        
        btnExit.setBounds(176, 280, 95, 40);
        btnExit.setBackground(new Color(7, 112, 134));
        btnExit.setForeground(Color.white);
        btnExit.setFont(new Font("Sans serif", Font.BOLD, 15));
        
      
        btnAdd.setBounds(380, 60, 83, 30);
        btnAdd.setBackground(new Color(7, 112, 134));
        btnAdd.setForeground(Color.white);
        btnAdd.setFont(new Font("Sans serif", Font.BOLD, 15));

        
        btnSave.setBounds(280, 280, 95, 40);
        btnSave.setBackground(new Color(7, 112, 134));
        btnSave.setForeground(Color.white);
        btnSave.setFont(new Font("Sans serif", Font.BOLD, 15));
        
       /* btnBack.setBounds(378,280,85,40);
        btnBack.setBackground(new Color(7,112,134));
        btnBack.setForeground(Color.white);
        btnBack.setFont(new Font("Sans serif",Font.BOLD,12));*/
       
        
        
        btnRemove.setBounds(480, 60, 87, 30);
        btnRemove.setBackground(new Color(7, 112, 134));
        btnRemove.setForeground(Color.white);
        btnRemove.setFont(new Font("Sans serif", Font.BOLD, 12));

        btnAdd.setFocusPainted(false);
        btnSave.setFocusPainted(false);
               btnRemove.setFocusPainted(false);
        table = new JTable(model);


        JTable table = new JTable(model);
        table.setBorder(BorderFactory.createMatteBorder(1, 1, 2, 2, Color.BLACK));

        table.setBackground(new Color(7, 112, 134));
        table.setForeground(Color.white);

        table.getTableHeader().setReorderingAllowed(false);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);


        table.getColumnModel().getColumn(0).setPreferredWidth(40);
        table.getColumnModel().getColumn(1).setPreferredWidth(80);
        table.getColumnModel().getColumn(2).setPreferredWidth(190);
        table.getColumnModel().getColumn(3).setPreferredWidth(150);
        table.getColumnModel().getColumn(4).setPreferredWidth(60);
        table.getColumnModel().getColumn(5).setPreferredWidth(57);
        table.getColumnModel().getColumn(5).setCellRenderer(new CustomTableCellRenderer());

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 110, 580, 150);


        frame.add(label2);
        frame.add(txtID);
        frame.add(cmbxCourse);
        frame.add(label3);
        frame.add(cmbxSection);
        frame.add(btnAdd);
        frame.add(btnRemove);
        frame.add(sp);
        frame.add(label4);
        frame.add(btnSave);
        frame.add(btnExit);

        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (cmbxCourse.getSelectedItem() == null || cmbxSection.getSelectedItem() == null) {
                    JOptionPane.showMessageDialog(CourseRegistration.this, "Please enter all fields");
                    return;
                }

                for (int i = 0; i < courseList.size(); i++) {
                    Course c = courseList.get(i);
                    String str = c.getId().split("\\.")[0];
                    if (str.equals((String) cmbxCourse.getSelectedItem()))
                        continue;
                    if (TimeSlot.checkTimeClash(c.getTimeSlot(), timeSlots.get(courseMap.get((String) cmbxCourse.getSelectedItem()).getTimeSlots()[Integer.parseInt((String) cmbxSection.getSelectedItem()) - 1] - 1))) {
                        JOptionPane.showMessageDialog(CourseRegistration.this, "This input is invalid because the time is Clashing with another Course!" + c.getId());
                        return;
                    }
                }

                for (int i = 0; i < courseList.size(); i++) {
                    Course c = courseList.get(i);
                    String str = c.getId().split("\\.")[0];

                    if (((String) cmbxCourse.getSelectedItem()).equals(str)) {
                        int result = JOptionPane.showConfirmDialog(CourseRegistration.this, "Do you want to change section?", "Bruh", JOptionPane.YES_NO_OPTION);
                        if (result != 0) {
                            return;
                        } else {
                            int section = Integer.parseInt((String) cmbxSection.getSelectedItem());
                            TimeSlot t = timeSlots.get(courseMap.get(str).getTimeSlots()[section - 1] - 1);
                            c.setTimeSlot(t);
                            c.setId(cmbxCourse.getSelectedItem() + "." + cmbxSection.getSelectedItem());
                            model.removeRow(i);
                            model.insertRow(i, new Object[]{i + 1, c.getId(), c.getTitle(), c.getTimeSlot(), c.getCredit(), "No"});
                            return;
                        }
                    }
                }
                String course = (String) cmbxCourse.getSelectedItem();
                int section = Integer.parseInt((String) cmbxSection.getSelectedItem());
                TimeSlot t = timeSlots.get(courseMap.get(course).getTimeSlots()[section - 1] - 1);
                Course c = courseMap.get(course).clone(t);
                c.setId(c.getId() + "." + cmbxSection.getSelectedItem());
                courseList.add(c);
                model.addRow(new Object[]{courseList.size(), c.getId(), c.getTitle(), c.getTimeSlot(), c.getCredit(), "No"});
                creditCount += c.getCredit();
                label4.setText("Credit:  " + creditCount);
            }
        });


        btnRemove.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (table.getSelectedRow() == -1)
                    return;
                int index = table.getSelectedRow();
                creditCount -= courseList.get(index).getCredit();
                label4.setText("Credit:  " + creditCount);
                courseList.remove(index);
                model.removeRow(index);
                for (int i = 0; i < courseList.size(); i++) {
                    model.setValueAt(i + 1, i, 0);
                }
            }
        });

        
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }


        btnSave.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                File file = new File("src\\Courses.txt");
                FileWriter fr;
                try {
                    fr = new FileWriter(file, true);
                    fr.write(txtID.getText());
                    for (Course course : courseList) {
                        fr.write(course.getId() + "\t\"" + course.getTitle() + "\"\t" + course.getTimeSlot() + "\t" + course.getCredit() + "\n");
                    }
                    fr.close();
                    for (int i = 0; i < courseList.size(); i++) {
                        model.setValueAt("Yes", i, 5);
                    }
                    JOptionPane.showMessageDialog(CourseRegistration.this, "Saved Successfully!");
                } catch (IOException e1) {
                    System.out.println(" Eeeee");
                }
            }
        });
        
        
       /* btnBack.addActionListener(new ActionListener(){

     			@Override
     			public void actionPerformed(ActionEvent e) {
     				
     		        frame.setVisible(false);
     				Menu m1 = new Menu();
     				
     			}
             	
             });*/
            
             
             btnExit.addActionListener(new ActionListener(){

      			@Override
      			public void actionPerformed(ActionEvent e) {
     				System.exit(0);
      			
      			}
             
          	
    });
             
        frame.setVisible(true);
         
    }

}