

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BookSearchAdd extends JFrame {
    private JTextField searchField;
    private JButton searchButton;
    private JTable bookTable;
    private DefaultTableModel tableModel;
    private JList<String> bookList;
    private DefaultListModel<String> listModel;
    private List<Book> books;

    public BookSearchAdd() {
        setTitle("Course Search App");
        setSize(800, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        books = new ArrayList<>();
        books.add(new Book("Che101", "Introduction to inorganic chemistry by Walter"));
        books.add(new Book("Che101", "Organic chemistry by White"));
        books.add(new Book("Cse115", "Basic program by Jesse"));
        books.add(new Book("Cse215", "Crack the code by Resnick"));
        books.add(new Book("Phy107", "Basic Physics by Halliday"));
        books.add(new Book("Phy107", "Fundamental Physics by lee"));
        books.add(new Book("Mat125", "Linear Algebra by Anton"));
        books.add(new Book("Mat116", "Pre Calculus by Biven"));
        books.add(new Book("Mat130", "Calculus II by Michael Sullivan"));

        searchField = new JTextField(20);
        searchButton = new JButton("Search");
        tableModel = new DefaultTableModel(new Object[]{"Course Name", "Author"}, 0);
        bookTable = new JTable(tableModel);
        JScrollPane tableScrollPane = new JScrollPane(bookTable);

        JPanel searchPanel = new JPanel();
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchBooks();
            }
        });

        listModel = new DefaultListModel<>();
        bookList = new JList<>(listModel);
        JScrollPane listScrollPane = new JScrollPane(bookList);

        JButton addButton = new JButton("Add Selected Books");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addSelectedBooks();
            }
        });
        
        JButton backButton = new JButton("Back");
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	Menu m1 = new Menu();
            	
               
            }
        });


        JButton saveToFileButton = new JButton("Save to File");
        saveToFileButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveToFile();
            }
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(saveToFileButton);
        buttonPanel.add(backButton);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(searchPanel, BorderLayout.NORTH);
        mainPanel.add(tableScrollPane, BorderLayout.CENTER);
        mainPanel.add(listScrollPane, BorderLayout.EAST);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        setLayout(new BorderLayout());
        add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    private void searchBooks() {
        tableModel.setRowCount(0); // Clear the table
        String searchTerm = searchField.getText().toLowerCase();

        for (Book book : books) {
            if (book.getCourseName().toLowerCase().contains(searchTerm)) {
                tableModel.addRow(new Object[]{book.getCourseName(), book.getAuthor()});
            }
        }
    }

    private void addSelectedBooks() {
        int[] selectedRows = bookTable.getSelectedRows();
        if (selectedRows.length == 0) {
            JOptionPane.showMessageDialog(this, "Please select books to add.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        for (int row : selectedRows) {
            String courseName = (String) bookTable.getValueAt(row, 0);
            listModel.addElement(courseName);
        }
    }

    private void saveToFile() {
        JFileChooser fileChooser = new JFileChooser();
        int returnValue = fileChooser.showSaveDialog(this);

        if (returnValue == JFileChooser.APPROVE_OPTION) {
            try {
                String filePath = fileChooser.getSelectedFile().getAbsolutePath();
                FileWriter writer = new FileWriter(filePath);

                for (int i = 0; i < listModel.size(); i++) {
                    writer.write(listModel.getElementAt(i) + "\n");
                }

                writer.close();
                JOptionPane.showMessageDialog(this, "List saved to file.", "File Saved", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error saving to file.", "File Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }  class Book {
        private String courseName;
        private String author;

        public Book(String courseName, String author) {
            this.courseName = courseName;
            this.author = author;
        }

        public String getCourseName() {
            return courseName;
        }

        public String getAuthor() {
            return author;
        }
    }
}
