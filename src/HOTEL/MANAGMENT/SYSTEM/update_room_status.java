package HOTEL.MANAGMENT.SYSTEM;

import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import javax.swing.*;

public class update_room_status extends JFrame {

    JPanel panel;
    JLabel label, label1;
    JLabel id, room, name, checkin;
    JTextField roomField, nameField, checkField;
    JButton update, back, check;
    Choice choice;

    update_room_status(){

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // important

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
        label1 = new JLabel("Update-Room-Status");
        label1.setBounds(120,20,350,30);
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

        // Clean Status
        checkin = new JLabel("Clean-Status:");
        checkin.setBounds(50,200,150,25);
        checkin.setForeground(Color.WHITE);
        checkin.setFont(f);
        panel.add(checkin);

        checkField = new JTextField();
        checkField.setBounds(225,200,180,25); 
        panel.add(checkField);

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
                        String roomNo = rs.getString("room");

                        roomField.setText(roomNo);
                        nameField.setText(rs.getString("name"));

                        // room table se clean status + availability
                        String query2 = "select * from room where room_number = '" + roomNo + "'";
                        ResultSet rs2 = c.statement.executeQuery(query2);

                        if (rs2.next()) {
                            checkField.setText(rs2.getString("cleaning_status"));

                            String availability = rs2.getString("availability");
                            JOptionPane.showMessageDialog(null, "Room is: " + availability);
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

            String roomNo = roomField.getText();

            // 1. availability check
            String query2 = "select * from room where room_number = '" + roomNo + "'";
            ResultSet rs2 = c.statement.executeQuery(query2);

            if (rs2.next()) {
                String availability = rs2.getString("availability");

                // 2. अगर occupied है → cleaning_status update allow करो
                if (availability.equals("Occupied")) {

                    String cleanStatus = checkField.getText(); // Dirty / Clean

                    String updateRoom = "update room set cleaning_status = '" 
                            + cleanStatus + "' where room_number = '" + roomNo + "'";

                    c.statement.executeUpdate(updateRoom);

                    JOptionPane.showMessageDialog(null, "Cleaning Status Updated ✔");
                    return;
                }
            }

            // 3. अगर available है → normal customer update
            String query = "update customer set " +
                    "room = '"+roomField.getText()+"', " +
                    "name = '"+nameField.getText()+"' " +
                    "where number = '"+choice.getSelectedItem()+"'";

            c.statement.executeUpdate(query);

            JOptionPane.showMessageDialog(null, "Customer Updated ");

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
        setSize(950,450);
        setLocation(500,210);
        setVisible(true);
    }

    public static void main(String[] args) {
        new update_room_status();
    }
}
