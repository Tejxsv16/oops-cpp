import javax.swing.*;
import java.awt.*;

public class StudentGUI extends JFrame {

    JTextField nameField, rollField, emailField, courseField, ageField;

    public StudentGUI() {

        setTitle("Student Management System");
        setSize(550, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel heading = new JLabel(
            "STUDENT MANAGEMENT SYSTEM",
            JLabel.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 20));

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 15));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        formPanel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Roll Number:"));
        rollField = new JTextField();
        formPanel.add(rollField);

        formPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        formPanel.add(emailField);

        formPanel.add(new JLabel("Course:"));
        courseField = new JTextField();
        formPanel.add(courseField);

        formPanel.add(new JLabel("Age:"));
        ageField = new JTextField();
        formPanel.add(ageField);

        JButton addButton = new JButton("Add Student");
        JButton viewButton = new JButton("View Students");
        JButton clearButton = new JButton("Clear");
        JButton searchButton = new JButton("Search Student");
        JButton updateButton = new JButton("update Student");
        JButton deleteButton = new JButton("delete Student");
        
        

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);

        add(heading, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // ADD STUDENT
        addButton.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                String roll = rollField.getText().trim();
                String email = emailField.getText().trim();
                String course = courseField.getText().trim();

                if (name.isEmpty() || roll.isEmpty() ||
                    email.isEmpty() || course.isEmpty() ||
                    ageField.getText().trim().isEmpty()) {

                    JOptionPane.showMessageDialog(this, "Fill all fields!");
                    return;
                }

                int age = Integer.parseInt(ageField.getText().trim());

               if (age < 1 || age > 100) {
    JOptionPane.showMessageDialog(
        this, "Age must be between 1 and 100!"
    );
    return;
}
       if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
    JOptionPane.showMessageDialog(
        this,
        "Please enter a valid email address!"
    );
    return;
}

                StudentDAO dao = new StudentDAO();

                boolean result = dao.addStudent(
                    name, roll, email, course, age
                );

                if (result) {
                    JOptionPane.showMessageDialog(this,
                        "Student Added Successfully!");
                } else {
                    JOptionPane.showMessageDialog(this,
                        "Student Not Added!");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Age must be a number!");
            }
        });

     
       viewButton.addActionListener(e -> {

    StudentDAO dao = new StudentDAO();

    String[] columns = {
        "ID", "Name", "Roll No", "Email", "Course", "Age"
    };

    String[][] data = dao.getAllStudents();

    JTable table = new JTable(data, columns);

    JScrollPane scrollPane = new JScrollPane(table);

    JFrame frame = new JFrame("Student Records");

    frame.add(scrollPane);
    frame.setSize(750, 350);
    frame.setLocationRelativeTo(this);
    frame.setVisible(true);
});

        
        clearButton.addActionListener(e -> {
            nameField.setText("");
            rollField.setText("");
            emailField.setText("");
            courseField.setText("");
            ageField.setText("");
        
        });
        searchButton.addActionListener(e -> {

    String rollNo = JOptionPane.showInputDialog(
        this, "Enter Roll Number to Search:"
    );

    if (rollNo == null || rollNo.trim().isEmpty()) {
        return;
    }

    StudentDAO dao = new StudentDAO();
    String[] student = dao.searchStudent(rollNo.trim());

    if (student != null) {

        String[] columns = {
            "ID", "Name", "Roll No", "Email", "Course", "Age"
        };

        String[][] data = {student};

        JTable table = new JTable(data, columns);

        JOptionPane.showMessageDialog(
            this, new JScrollPane(table), "Student Found",
            JOptionPane.INFORMATION_MESSAGE
        );

    } else {
        JOptionPane.showMessageDialog(
            this, "No student found with this Roll Number."
        );
    }
});
     updateButton.addActionListener(e -> {

    String rollNo = JOptionPane.showInputDialog(
        this, "Enter Roll Number:"
    );

    if (rollNo == null || rollNo.trim().isEmpty()) {
        return;
    }

    String newCourse = JOptionPane.showInputDialog(
        this, "Enter New Course:"
    );

    if (newCourse == null || newCourse.trim().isEmpty()) {
        return;
    }

    StudentDAO dao = new StudentDAO();

    boolean result = dao.updateStudent(
        rollNo.trim(), newCourse.trim()
    );

    if (result) {
        JOptionPane.showMessageDialog(this, "Student Updated Successfully!");
    } else {
        JOptionPane.showMessageDialog(this, "Update Failed!");
    }
});
deleteButton.addActionListener(e -> {

    String rollNo = JOptionPane.showInputDialog(
        this, "Enter Roll Number to Delete:"
    );

    if (rollNo == null || rollNo.trim().isEmpty()) {
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(
        this,
        "Are you sure you want to delete this student?",
        "Confirm Delete",
        JOptionPane.YES_NO_OPTION
    );

    if (confirm == JOptionPane.YES_OPTION) {

        StudentDAO dao = new StudentDAO();
        boolean result = dao.deleteStudent(rollNo.trim());

        if (result) {
            JOptionPane.showMessageDialog(this, "Student Deleted Successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Student not found or deletion failed.");
        }
    }
});
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StudentGUI().setVisible(true);
        });
    }
}