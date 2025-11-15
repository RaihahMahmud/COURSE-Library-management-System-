import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.io.*;
import java.util.ArrayList;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.text.SimpleDateFormat;


public class TodoListApp {
	private static JFrame frame;
    private static JTextArea taskTextArea;
    private static JTextField taskField;
    
    TodoListApp(){
    	

        frame = new JFrame("To-Do List");

        frame.setSize(700, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ImageIcon image = new ImageIcon("ToDoIcon.png");
        frame.setIconImage(image.getImage());

        taskTextArea = new JTextArea(18, 30);
        taskTextArea.setBackground(new Color(41,54,64));
        taskTextArea.setForeground(new Color(214,209,196));
        taskTextArea.setFont(new Font("Quicksand",Font.BOLD,17));
        taskTextArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(taskTextArea);

        JPanel panel = new JPanel();
        taskField = new JTextField(20);
        taskField.setBorder(BorderFactory.createMatteBorder(2,2,2,2, new Color(41,54,64)));


        taskField.setFont(new Font("Arial", Font.PLAIN, 16));

//  placeholder text
        taskField.setText("Enter a task...");
        taskField.setForeground(Color.GRAY);


        UIManager.put("TextField.caretForeground", Color.BLACK);

// Focus border
        taskField.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                taskField.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, new Color(0, 120, 215))); // Customize the focus border
                if (taskField.getText().equals("Enter a task...")) {
                    taskField.setText("");
                    taskField.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (taskField.getText().isEmpty()) {
                    taskField.setText("Enter a task...");
                    taskField.setForeground(Color.GRAY);
                }
                taskField.setBorder(BorderFactory.createMatteBorder(2, 2, 2, 2, new Color(41, 54, 64))); // Restore the original border
            }
        });






        JButton addButton = new JButton("ADD");
        addButton.setBackground(new Color(41,54,64));
        addButton.setForeground(new Color(159,164,163));
        addButton.setFont(new Font("Arial",Font.BOLD,18));
        JButton deleteButton = new JButton("DELETE");
        deleteButton.setBackground(new Color(41,54,64));
        deleteButton.setForeground(new Color(159,164,163));
        deleteButton.setFont(new Font("Arial",Font.BOLD,18));
        
        JButton backButton = new JButton("BACK");
        backButton.setBackground(new Color(41,54,64));
        backButton.setForeground(new Color(159,164,163));
        backButton.setFont(new Font("Arial",Font.BOLD,18));

        panel.add(taskField);
        panel.add(addButton);
        panel.add(deleteButton);
        panel.add(backButton);

        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(panel, BorderLayout.SOUTH);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addTask(taskField.getText());
                taskField.setText("");
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteTask();
            }
        });
        
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                Menu m1 = new Menu();
            }
        });

        loadTasksFromFile();

        frame.setVisible(true);
       
        
   }
    
    private static void addTask(String task) {
        if (!task.isEmpty()) {
            Date currentDate = new Date();
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd"); // You can customize the date format

            String formattedDate = dateFormat.format(currentDate);
            String taskWithDate = " " + formattedDate + " || " + task;

            taskTextArea.append(taskWithDate + "\n");
            saveTaskToFile(taskWithDate);
            taskField.setText("");
        }
    }




    private static void deleteTask() {
        String wordToDelete = JOptionPane.showInputDialog("Enter a word to delete");
        if (wordToDelete != null) {
            ArrayList<String> tasks = loadTasksFromFile();
            ArrayList<String> tasksToDelete = new ArrayList<>();
            for (String task : tasks) {
                if (task.contains(wordToDelete)) {
                    String confirmation = JOptionPane.showInputDialog("Do you want to delete this task? (yes/no)\n" + task);
                    if ("yes".equalsIgnoreCase(confirmation)) {
                        tasksToDelete.add(task);
                    }
                }
            }

            if (tasksToDelete.isEmpty()) {
                try {
                    throw new TaskNotFoundException("Sorry, seems like the exact task you are looking for with keyword '" + wordToDelete + "'is not here.");
                } catch (TaskNotFoundException e) {
                    JOptionPane.showMessageDialog(null, e.getMessage(), "Not Found ", JOptionPane.ERROR_MESSAGE);
                }
            }

            tasks.removeAll(tasksToDelete);
            saveTasksToFile(tasks);
            taskTextArea.setText("");
            for (String task : tasks) {
                taskTextArea.append(task + "\n");
            }
        }
    }


    private static void saveTaskToFile(String task) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("task.txt", true));
            writer.write(task + "\n");
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void saveTasksToFile(ArrayList<String> tasks) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("task.txt"));
            for (String task : tasks) {
                writer.write(task + "\n");
            }
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }



    private static ArrayList<String> loadTasksFromFile() {
        ArrayList<String> tasks = new ArrayList<>();
        try {
            BufferedReader reader = new BufferedReader(new FileReader("task.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                tasks.add(line);
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        taskTextArea.setText("");
        for (String task : tasks) {
            taskTextArea.append(task + "\n");
        }
        return tasks;
    }


    
}
