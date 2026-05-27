package project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class StudentForm extends JFrame implements ActionListener {

    JLabel l1, l2, l3, l4;

    JTextField t1, t2, t3, t4;

    JButton addBtn, viewBtn, updateBtn, deleteBtn;

    JTable table;
    JScrollPane scrollPane;

    Connection con;
    PreparedStatement pst;

    StudentForm() {

        setTitle("Student Management System");

        setSize(700, 600);

        setLayout(null);

        getContentPane().setBackground(Color.LIGHT_GRAY);

        // LABELS

        l1 = new JLabel("Name");
        l1.setBounds(50, 50, 100, 30);
        add(l1);

        l2 = new JLabel("Department");
        l2.setBounds(50, 100, 100, 30);
        add(l2);

        l3 = new JLabel("Email");
        l3.setBounds(50, 150, 100, 30);
        add(l3);

        l4 = new JLabel("Phone");
        l4.setBounds(50, 200, 100, 30);
        add(l4);

        // TEXTFIELDS

        t1 = new JTextField();
        t1.setBounds(150, 50, 200, 30);
        add(t1);

        t2 = new JTextField();
        t2.setBounds(150, 100, 200, 30);
        add(t2);

        t3 = new JTextField();
        t3.setBounds(150, 150, 200, 30);
        add(t3);

        t4 = new JTextField();
        t4.setBounds(150, 200, 200, 30);
        add(t4);

        // BUTTONS

        addBtn = new JButton("ADD");
        addBtn.setBounds(50, 280, 100, 40);
        add(addBtn);

        viewBtn = new JButton("VIEW");
        viewBtn.setBounds(170, 280, 100, 40);
        add(viewBtn);

        updateBtn = new JButton("UPDATE");
        updateBtn.setBounds(290, 280, 100, 40);
        add(updateBtn);

        deleteBtn = new JButton("DELETE");
        deleteBtn.setBounds(410, 280, 100, 40);
        add(deleteBtn);

        // ACTION LISTENERS

        addBtn.addActionListener(this);
        viewBtn.addActionListener(this);
        updateBtn.addActionListener(this);
        deleteBtn.addActionListener(this);

        // TABLE

        table = new JTable();

        scrollPane = new JScrollPane(table);

        scrollPane.setBounds(50, 350, 580, 180);

        add(scrollPane);

        // FRAME SETTINGS

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setVisible(true);

        // DATABASE CONNECTION

        con = DBConnection.getConnection();
    }

    public void actionPerformed(ActionEvent e) {

        try {

            // ADD RECORD

            if (e.getSource() == addBtn) {

                pst = con.prepareStatement(
                        "INSERT INTO student(name,department,email,phone) VALUES(?,?,?,?)");

                pst.setString(1, t1.getText());
                pst.setString(2, t2.getText());
                pst.setString(3, t3.getText());
                pst.setString(4, t4.getText());

                pst.executeUpdate();

                JOptionPane.showMessageDialog(this, "Record Added Successfully");

                clearFields();
            }

            // VIEW RECORDS

            if (e.getSource() == viewBtn) {

                Statement st = con.createStatement();

                ResultSet rs = st.executeQuery("SELECT * FROM student");

                String data[][] = new String[100][5];

                String column[] = {
                        "ID",
                        "Name",
                        "Department",
                        "Email",
                        "Phone"
                };

                int i = 0;

                while (rs.next()) {

                    data[i][0] = rs.getString("id");
                    data[i][1] = rs.getString("name");
                    data[i][2] = rs.getString("department");
                    data[i][3] = rs.getString("email");
                    data[i][4] = rs.getString("phone");

                    i++;
                }

                table = new JTable(data, column);

                scrollPane.setViewportView(table);
            }

            // UPDATE RECORD

            if (e.getSource() == updateBtn) {

                String id = JOptionPane.showInputDialog(
                        this,
                        "Enter Student ID to Update"
                );

                pst = con.prepareStatement(
                        "UPDATE student SET name=?, department=?, email=?, phone=? WHERE id=?");

                pst.setString(1, t1.getText());
                pst.setString(2, t2.getText());
                pst.setString(3, t3.getText());
                pst.setString(4, t4.getText());
                pst.setInt(5, Integer.parseInt(id));

                int rows = pst.executeUpdate();

                if (rows > 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Record Updated Successfully"
                    );

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Student ID Not Found"
                    );
                }

                clearFields();
            }

            // DELETE RECORD USING ID

            if (e.getSource() == deleteBtn) {

                String id = JOptionPane.showInputDialog(
                        this,
                        "Enter Student ID to Delete"
                );

                pst = con.prepareStatement(
                        "DELETE FROM student WHERE id=?"
                );

                pst.setInt(1, Integer.parseInt(id));

                int rows = pst.executeUpdate();

                if (rows > 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Record Deleted Successfully"
                    );

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Student ID Not Found"
                    );
                }

                clearFields();
            }

        } catch (Exception ex) {

            System.out.println(ex);
        }
    }

    // CLEAR TEXTFIELDS

    void clearFields() {

        t1.setText("");
        t2.setText("");
        t3.setText("");
        t4.setText("");
    }

    public static void main(String[] args) {

        try {

            UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName());

        } catch (Exception e) {

            System.out.println(e);
        }

        new StudentForm();
    }
}