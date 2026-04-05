package HOTEL.MANAGMENT.SYSTEM;


// import packages 
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import java.awt.Color;
import java.awt.Image;
import javax.swing.*;
import java.awt.Font;
import java.sql.ResultSet;
import net.proteanit.sql.DbUtils;





public class Department extends JFrame {

    JTable table;
    JButton back;

    Department() {

        // panel
        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 890, 590);
        panel.setBackground(new Color(4,45,48));
        panel.setLayout(null);
        add(panel);

        // image
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/roomm.png"));
        Image image = imageIcon.getImage().getScaledInstance(220, 200, Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(image);
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(600, 200, 220, 200);
        panel.add(label);

 // table
        table = new JTable();
        table.setBackground(new Color(4,45,48));
        table.setForeground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(10, 50, 600, 350);
        panel.add(scrollPane);
 // header style
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setBackground(Color.BLACK);
// find the data from database
        try {
            DBConnection c = new DBConnection();

            String query = "select * from department";
            ResultSet resultSet = c.statement.executeQuery(query);

            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        } catch(Exception e) {
            e.printStackTrace();
        }



        JLabel department = new JLabel("DEPARTMENT");
        department.setBounds(10, 10, 200, 30);
        department.setForeground(Color.WHITE);
        department.setFont(new Font("Tahoma", Font.BOLD, 25));
        panel.add(department);


        JLabel budget = new JLabel("BUDGET");
        budget.setBounds(310, 10, 200, 30);
        budget.setForeground(Color.WHITE);
        budget.setFont(new Font("Tahoma", Font.BOLD, 25));
        panel.add(budget);









        // BACK BUTTON
        back = new JButton("BACK");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Tahoma", Font.BOLD, 25));
        back.setBounds(250, 450, 120, 30);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);   
                new Reception();     
            }
        });
       


        setLayout(null);
        setSize(900, 600);
        setLocation(550, 150);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Department();
    }
}
