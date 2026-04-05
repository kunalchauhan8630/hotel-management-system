package HOTEL.MANAGMENT.SYSTEM;

import java.awt.Color;
import java.awt.Font;

import java.sql.ResultSet;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


import javax.swing.JButton;

import javax.swing.JFrame;

import javax.swing.JLabel;

import javax.swing.JPanel;

import javax.swing.JScrollPane;

import javax.swing.JTable;

import net.proteanit.sql.DbUtils;

public class CustomerInfo extends JFrame {
    JPanel panel;
    JTable table;
    JButton back;
    CustomerInfo(){
        panel = new JPanel();
        panel.setBounds(5,5,885,585);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);




        //===========HEADINGS================
        Font labelFont = new Font("Tahoma", Font.BOLD, 17);
        JLabel l1 = new JLabel("ID");
        l1.setBounds(40, 10, 100, 20);
        l1.setForeground(Color.WHITE);
        l1.setFont(labelFont);
        panel.add(l1);

        JLabel l2 = new JLabel("NUMBER");
        l2.setBounds(140, 10, 120, 20);
        l2.setForeground(Color.WHITE);
        l2.setFont(labelFont);
        panel.add(l2);

        JLabel l3 = new JLabel("NAME");
        l3.setBounds(260, 10, 120, 20);
        l3.setForeground(Color.WHITE);
        l3.setFont(labelFont);
        panel.add(l3);

        JLabel l4 = new JLabel("GENDER");
        l4.setBounds(360, 10, 120, 20);
        l4.setForeground(Color.WHITE);
        l4.setFont(labelFont);
        panel.add(l4);

        JLabel l5 = new JLabel("COUNTRY");
        l5.setBounds(480, 10, 120, 20);
        l5.setForeground(Color.WHITE);
        l5.setFont(labelFont);
        panel.add(l5);

        JLabel l6 = new JLabel("ROOM");
        l6.setBounds(600, 10, 100, 20);
        l6.setForeground(Color.WHITE);
        l6.setFont(labelFont);
        panel.add(l6);

        JLabel l7 = new JLabel("CHECK-IN");
        l7.setBounds(700, 10, 120, 20);
        l7.setForeground(Color.WHITE);
        l7.setFont(labelFont);
        panel.add(l7);

        JLabel l8 = new JLabel("DEPOSIT");
        l8.setBounds(800, 10, 120, 20);
        l8.setForeground(Color.WHITE);
        l8.setFont(labelFont);
        panel.add(l8);



// table add
        table = new JTable();
        table.setBackground(new Color(3, 45, 48));
        table.setForeground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(10, 40, 900, 450);
        panel.add(scrollPane);
        try{
            DBConnection c = new DBConnection();
            String query = "select*from Customer";
            ResultSet resultSet = c.statement.executeQuery(query);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch(Exception e){
            e.printStackTrace();
        }

        back = new JButton("Back");
        back.setBounds(450, 510, 120, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        panel.add(back);
        back.addActionListener(new ActionListener() { 
            @Override 
            public void actionPerformed(ActionEvent e){ 
                new Reception();
                setVisible(false); 
            } 
        });


        setUndecorated(true);
        setSize(900, 600);
        setLayout(null);
        setLocation(500, 100);
        setVisible(true);

    }
    public static void main(String[] args) {
        new CustomerInfo();
    }
    
}
