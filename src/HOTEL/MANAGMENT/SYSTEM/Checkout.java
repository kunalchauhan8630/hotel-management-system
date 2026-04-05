package HOTEL.MANAGMENT.SYSTEM;
import java.awt.Choice;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import java.sql.ResultSet;
import java.util.Date;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;



public class Checkout extends JFrame  {

    JPanel panel;
    JButton checkOut,backbutton,checkbutton;
    JLabel label,customerID,room_number,labelRoom_number,checkInTime,labelcheckInTime,checkOutTime,labelcheckOutTime;
    Choice customer;
    Date date ;
    DBConnection c;
    ResultSet resultSet;

    Checkout(){



        panel = new JPanel();
        panel.setBounds(5,5,790,390);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

    // =====label for headings======
        label = new JLabel("CHECK--OUT");
        label.setBounds(100,10,150,30);
        label.setFont(new Font("Tahoma", Font.BOLD, 20));
        label.setBackground(Color.BLACK);
        label.setForeground(Color.WHITE);
        panel.add(label);

//id customer

        customerID = new JLabel("CUSTOMER-ID :");
        customerID.setBounds(30,70,150,30);
        customerID.setFont(new Font("Tahoma", Font.BOLD, 17));
        customerID.setBackground(Color.BLACK);
        customerID.setForeground(Color.WHITE);
        panel.add(customerID);


        customer = new Choice();
        customer.setBounds(230, 75,150,25);
        panel.add(customer);

// room number

        room_number = new JLabel("ROOM_NUMBER :");
        room_number.setBounds(30,120,150,30);
        room_number.setFont(new Font("Tahoma", Font.BOLD, 17));
        room_number.setBackground(Color.BLACK);
        room_number.setForeground(Color.WHITE);
        panel.add(room_number);


        labelRoom_number = new JLabel();
        labelRoom_number.setBounds(200,120,150,30);
        labelRoom_number.setFont(new Font("Tahoma", Font.BOLD, 17));
        labelRoom_number.setForeground(Color.WHITE);
        panel.add(labelRoom_number);

//in time 
        checkInTime = new JLabel("CHECK-IN-TIME :");
        checkInTime.setBounds(30,170,150,30);
        checkInTime.setFont(new Font("Tahoma", Font.BOLD, 17));
        checkInTime.setBackground(Color.BLACK);
        checkInTime.setForeground(Color.WHITE);
        panel.add(checkInTime);


        labelcheckInTime = new JLabel();
        labelcheckInTime.setBounds(200,170,150,30);
        labelcheckInTime.setFont(new Font("Tahoma", Font.BOLD, 17));
        labelcheckInTime.setForeground(Color.WHITE);
        panel.add(labelcheckInTime);



//out time 
        checkOutTime = new JLabel("CHECK-OUT-TIME :");
        checkOutTime.setBounds(30,220,200,30);
        checkOutTime.setFont(new Font("Tahoma", Font.BOLD, 17));
        checkOutTime.setBackground(Color.BLACK);
        checkOutTime.setForeground(Color.WHITE);
        panel.add(checkOutTime);


        date = new Date();



        labelcheckOutTime = new JLabel(""+date);
        labelcheckOutTime.setBounds(230,220,300,30);
        labelcheckOutTime.setFont(new Font("Tahoma", Font.BOLD, 17));
        labelcheckOutTime.setForeground(Color.WHITE);
        panel.add(labelcheckOutTime);



        try{
            c = new DBConnection();
            String query = "select*from Customer";
            ResultSet resultSet = c.statement.executeQuery(query);

            while (resultSet.next()) {
                customer.add(resultSet.getString("number"));
            }
        }catch(Exception E){
            E.printStackTrace();
        }


        
        checkOut = new JButton("CHECK-OUT");
        checkOut.setBounds(30,300,150,30);
        checkOut.setForeground(Color.WHITE);
        checkOut.setBackground(Color.BLACK);
        checkOut.setFont(new Font("Tahoma",Font.BOLD,17));
        panel.add(checkOut);
        checkOut.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                try{
                     c = new DBConnection();
                     c.statement.executeUpdate("delete from customer where number ='"+customer.getSelectedItem()+ "'");
                     c.statement.executeUpdate("update room set availability = 'Available' where room_number= '"+labelRoom_number.getText()+"'");
                     JOptionPane.showMessageDialog(null,"Done");
                     setVisible(false);
                    }catch(Exception E){
                    E.printStackTrace();
                }
            }
        });



        checkbutton = new JButton("CHECK");
        checkbutton.setBounds(360,300,150,30);
        checkbutton.setForeground(Color.WHITE);
        checkbutton.setBackground(Color.BLACK);
        checkbutton.setFont(new Font("Tahoma",Font.BOLD,17));
        panel.add(checkbutton);

        checkbutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                DBConnection c = new DBConnection();
                try{
                    ResultSet resultSet = c.statement.executeQuery("select*from customer where number ='"+customer.getSelectedItem()+"'");
                    while (resultSet.next()) {
                        labelRoom_number.setText(resultSet.getString("room"));
                        labelcheckInTime.setText(resultSet.getString("checkin"));
                        
                    }
                }catch(Exception E){
                    E.printStackTrace();

                }
            }
        });



        backbutton = new JButton("BACK");
        backbutton.setBounds(200,300,150,30);
        backbutton.setForeground(Color.WHITE);
        backbutton.setBackground(Color.BLACK);
        backbutton.setFont(new Font("Tahoma",Font.BOLD,17));
        panel.add(backbutton);
         backbutton.addActionListener(new ActionListener() { 
            @Override 
            public void actionPerformed(ActionEvent e){ 
                new Reception();
                setVisible(false); 
            } 
        });


        setUndecorated(true);
        setLayout(null);
        setSize(800,400);
        setLocation(500,210);
        setVisible(true);

    }
    
    public static void main(String[] args) {
        new Checkout();
    }
    
}







