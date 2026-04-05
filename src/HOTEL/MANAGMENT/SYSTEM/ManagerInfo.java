package HOTEL.MANAGMENT.SYSTEM;

import java.sql.ResultSet;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import net.proteanit.sql.DbUtils;

public class ManagerInfo extends JFrame {

    JTable table;

    ManagerInfo() {

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 990, 590);
        panel.setBackground(new Color(3, 45, 48));
        panel.setLayout(null);
        add(panel);

        // ================= HEADING =================
        JLabel title1 = new JLabel("MANAGER DETAILS");
        title1.setBounds(10, 10, 300, 30);
        title1.setForeground(Color.WHITE);
        title1.setFont(new Font("Tahoma", Font.BOLD, 20));
        panel.add(title1);

        // ===== HEADING LABELS =====
        JLabel name = new JLabel("NAME");
        name.setBounds(20, 30, 100, 20);
        name.setForeground(Color.WHITE);
        name.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(name);

        JLabel age = new JLabel("AGE");
        age.setBounds(120, 30, 100, 20);
        age.setForeground(Color.WHITE);
        age.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(age);

        JLabel gender = new JLabel("GENDER");
        gender.setBounds(200, 30, 100, 20);
        gender.setForeground(Color.WHITE);
        gender.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(gender);

        JLabel job = new JLabel("JOB");
        job.setBounds(300, 30, 100, 20);
        job.setForeground(Color.WHITE);
        job.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(job);

        JLabel salary = new JLabel("SALARY");
        salary.setBounds(380, 30, 100, 20);
        salary.setForeground(Color.WHITE);
        salary.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(salary);

        JLabel phone = new JLabel("PHONE");
        phone.setBounds(480, 30, 100, 20);
        phone.setForeground(Color.WHITE);
        phone.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(phone);

        JLabel aadhar = new JLabel("AADHAR");
        aadhar.setBounds(580, 30, 100, 20);
        aadhar.setForeground(Color.WHITE);
        aadhar.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(aadhar);

        JLabel email = new JLabel("EMAIL");
        email.setBounds(700, 30, 100, 20);
        email.setForeground(Color.WHITE);
        email.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(email);

        // ================= TABLE =================
        table = new JTable();
        table.setBackground(new Color(4, 45, 48));
        table.setForeground(Color.WHITE);
        table.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(10, 50, 950, 350);
        panel.add(scrollPane);

        // Header style
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setBackground(Color.BLACK);

        // ================= DATABASE =================
        try {
            DBConnection c = new DBConnection();

            //  Only managers show
            String query = "select * from employee where job = 'Manager'";
            ResultSet resultSet = c.statement.executeQuery(query);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        } catch (Exception e) {
            e.printStackTrace();
        }

        // ================= BACK BUTTON =================
        JButton back = new JButton("BACK");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Tahoma", Font.BOLD, 18));
        back.setBounds(420, 450, 150, 35);
        panel.add(back);

        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                new Reception();
            }
        });

        // ================= FRAME =================
        setUndecorated(true);
        setLayout(null);
        setLocation(430, 100);
        setSize(1000, 600);
        setVisible(true);
    }

    public static void main(String[] args) {
        new ManagerInfo();
    }
}
