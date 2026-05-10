import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Student {
    int rollNumber;
    String name;
    String department;
    double marks;

    // Constructor
    Student(int rollNumber, String name, String department, double marks) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }

    // Method to return details
    String getDetails() {
        return "Roll Number : " + rollNumber +
                "\nName : " + name +
                "\nDepartment : " + department +
                "\nMarks : " + marks;
    }

    public static void main(String[] args) {

        // Student Objects
        Student s1 = new Student(101, "Disha", "Computer Science", 89.5);
        Student s2 = new Student(102, "Rahul", "Information Science", 91.0);

        // Frame
        JFrame frame = new JFrame("Student Management UI");
        frame.setSize(500, 400);
        frame.setLayout(new FlowLayout());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Heading
        JLabel heading = new JLabel("STUDENT INFORMATION SYSTEM");
        heading.setFont(new Font("Arial", Font.BOLD, 20));

        // Buttons
        JButton btn1 = new JButton("Show Student 1");
        JButton btn2 = new JButton("Show Student 2");
        JButton clearBtn = new JButton("Clear");

        // Text Area
        JTextArea area = new JTextArea(10, 35);
        area.setFont(new Font("Arial", Font.PLAIN, 16));
        area.setEditable(false);

        // Scroll Pane
        JScrollPane scroll = new JScrollPane(area);

        // Button Actions
        btn1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                area.setText(s1.getDetails());
            }
        });

        btn2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                area.setText(s2.getDetails());
            }
        });

        clearBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                area.setText("");
            }
        });

        // Add Components
        frame.add(heading);
        frame.add(btn1);
        frame.add(btn2);
        frame.add(clearBtn);
        frame.add(scroll);

        // Visible
        frame.setVisible(true);
    }
}