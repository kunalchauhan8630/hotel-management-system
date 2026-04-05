package HOTEL.MANAGMENT.SYSTEM;

import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import javax.swing.*;

public class check_in_details extends JFrame {

    JPanel panel;
    JLabel label, label1;
    JLabel id, room, name, checkin, paid, pending;
    JTextField roomField, nameField, checkField, paidField, pendingField;
    JButton update, back, check;
    Choice choice;

    check_in_details(){

        panel = new JPanel();
        panel.setBounds(5,5,970,590);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);     

        // IMAGE
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/updated.png"));
        Image image = imageIcon.getImage().getScaledInstance(300, 300, Image.SCALE_DEFAULT);
        label = new JLabel(new ImageIcon(image));
        label.setBounds(550, 80, 300,300);
        panel.add(label);

        // HEADING
        label1 = new JLabel("Check-In Details");
        label1.setBounds(120,20,300,30);
        label1.setFont(new Font("Tahoma",Font.BOLD,25));
        label1.setForeground(Color.WHITE);
        panel.add(label1);    

        Font f = new Font("Tahoma", Font.PLAIN, 18);

        // ID
        id = new JLabel("ID :");
        id.setBounds(50,80,150,25);
        id.setForeground(Color.WHITE);
        id.setFont(f);
        panel.add(id);

        choice = new Choice();
        choice.setBounds(225, 80, 180, 25);
        panel.add(choice);
        
        try {
            DBConnection c = new DBConnection();
            ResultSet rs = c.statement.executeQuery("select * from customer");

            while (rs.next()) {
                choice.add(rs.getString("number"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Room
        room = new JLabel("Room Number :");
        room.setBounds(50,120,150,25);
        room.setForeground(Color.WHITE);
        room.setFont(f);
        panel.add(room);

        roomField = new JTextField();
        roomField.setBounds(225,120,180,25); 
        panel.add(roomField);

        // Name
        name = new JLabel("Name :");
        name.setBounds(50,160,150,25);
        name.setForeground(Color.WHITE);
        name.setFont(f);
        panel.add(name);

        nameField = new JTextField();
        nameField.setBounds(225,160,180,25); 
        panel.add(nameField);

        // Checkin
        checkin = new JLabel("Checked-in :");
        checkin.setBounds(50,200,150,25);
        checkin.setForeground(Color.WHITE);
        checkin.setFont(f);
        panel.add(checkin);

        checkField = new JTextField();
        checkField.setBounds(225,200,180,25); 
        panel.add(checkField);

        // Paid
        paid = new JLabel("Amount Paid (Rs) :");
        paid.setBounds(50,240,170,25);
        paid.setForeground(Color.WHITE);
        paid.setFont(f);
        panel.add(paid);

        paidField = new JTextField();
        paidField.setBounds(225,240,180,25); 
        panel.add(paidField);

        // Pending
        pending = new JLabel("Pending Amount (Rs) :");
        pending.setBounds(50,280,200,25);
        pending.setForeground(Color.WHITE);
        pending.setFont(f);
        panel.add(pending);

        pendingField = new JTextField();
        pendingField.setBounds(225,280,180,25); 
        panel.add(pendingField);

        // ================= BUTTONS =================

        // CHECK BUTTON
        check = new JButton("Check");
        check.setBounds(340,350,100,30);
        panel.add(check);

        check.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    DBConnection c = new DBConnection();

                    String query = "select * from customer where number = '" + choice.getSelectedItem() + "'";
                    ResultSet rs = c.statement.executeQuery(query);

                    if (rs.next()) {

                        String name = rs.getString("name");
                        String room = rs.getString("room");
                        String checkin = rs.getString("checkin");
                        String deposit = rs.getString("deposit");

                        nameField.setText(name);
                        roomField.setText(room);
                        checkField.setText(checkin);
                        paidField.setText(deposit);

                        int paid = Integer.parseInt(deposit);

                        // 🔥 FIXED LINE
                        String query2 = "select * from room where room_number = '" + room + "'";
                        ResultSet rs2 = c.statement.executeQuery(query2);

                        if (rs2.next()) {
                            int total = Integer.parseInt(rs2.getString("price"));
                            int pending = total - paid;
                            pendingField.setText(String.valueOf(pending));
                        } else {
                            pendingField.setText("Room Not Found");
                        }
                    }

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        // UPDATE BUTTON
        update = new JButton("Update");
        update.setBounds(100,350,100,30);
        panel.add(update);

        update.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    DBConnection c = new DBConnection();

                    String query = "update customer set " +
                            "room = '"+roomField.getText()+"', " +
                            "name = '"+nameField.getText()+"', " +
                            "checkin = '"+checkField.getText()+"', " +
                            "deposit = '"+paidField.getText()+"' " +
                            "where number = '"+choice.getSelectedItem()+"'";

                    c.statement.executeUpdate(query);

                    JOptionPane.showMessageDialog(null, "Updated Successfully");

                } catch (Exception ex){
                    ex.printStackTrace();
                }
            }
        });

        // BACK BUTTON
        back = new JButton("Back");
        back.setBounds(220,350,100,30);
        panel.add(back);

        back.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                new Reception();
            }
        });

        setLayout(null);
        setSize(950,500);
        setLocation(500,210);
        setVisible(true);
    }

    public static void main(String[] args) {
        new check_in_details();
    }
}
