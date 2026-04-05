package HOTEL.MANAGMENT.SYSTEM;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.util.Date;

public class NewCustomer extends JFrame implements ActionListener {

    JComboBox<String> comboBox;
    Choice choice1;

    JTextField textNumber, textName, textCountry, textDeposit;
    JRadioButton male, female;
    JButton add, back;

    NewCustomer(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,890,590);
        panel.setLayout(null);
        panel.setBackground(new Color(3,45,48));
        add(panel);

// IMAGE
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/customer.png"));
        Image image = imageIcon.getImage().getScaledInstance(220, 220, Image.SCALE_DEFAULT);
        JLabel imglabel = new JLabel(new ImageIcon(image));
        imglabel.setBounds(560, 140, 220, 220);
        panel.add(imglabel);

// HEADING
        JLabel heading = new JLabel("NEW CUSTOMER FORM");
        heading.setBounds(100, 11, 500, 60);
        heading.setFont(new Font("Tahoma", Font.BOLD, 30)); 
        heading.setForeground(Color.WHITE);
        panel.add(heading);
// ID
        JLabel labelID = new JLabel("Customer ID :");
        labelID.setBounds(35, 90, 250, 30);
        labelID.setFont(new Font("Tahoma", Font.BOLD, 20)); 
        labelID.setForeground(Color.WHITE);
        panel.add(labelID);

        comboBox = new JComboBox<>(new String[] {"Passport","Aadhar Card","Voter Id","Driving License"});
        comboBox.setBounds(300, 90, 200, 30);
        panel.add(comboBox);
// NUMBER
        JLabel labelNumber = new JLabel("Customer Number :");
        labelNumber.setBounds(35, 140, 250, 30);
        labelNumber.setFont(new Font("Tahoma", Font.BOLD, 20));
        labelNumber.setForeground(Color.WHITE);
        panel.add(labelNumber);

        textNumber = new JTextField();
        textNumber.setBounds(300, 140, 200, 30);
        panel.add(textNumber);

// NAME
        JLabel labelName = new JLabel("Customer Name :");
        labelName.setBounds(35, 190, 250, 30);
        labelName.setFont(new Font("Tahoma", Font.BOLD, 20));
        labelName.setForeground(Color.WHITE);
        panel.add(labelName);

        textName = new JTextField();
        textName.setBounds(300, 190, 200, 30);
        panel.add(textName);

// GENDER
        JLabel labelGender = new JLabel("Gender :");
        labelGender.setBounds(35, 240, 250, 30);
        labelGender.setFont(new Font("Tahoma", Font.BOLD, 20));
        labelGender.setForeground(Color.WHITE);
        panel.add(labelGender);

        male = new JRadioButton("Male");
        male.setBounds(300, 240, 80, 30);
        male.setBackground(new Color(3,45,48));
        male.setForeground(Color.WHITE);

        female = new JRadioButton("Female");
        female.setBounds(390, 240, 100, 30);
        female.setBackground(new Color(3,45,48));
        female.setForeground(Color.WHITE);

        ButtonGroup bg = new ButtonGroup();
        bg.add(male);
        bg.add(female);

        panel.add(male);
        panel.add(female);

// COUNTRY
        JLabel labelCountry = new JLabel("Country :");
        labelCountry.setBounds(35, 290, 250, 30);
        labelCountry.setFont(new Font("Tahoma", Font.BOLD, 20));
        labelCountry.setForeground(Color.WHITE);
        panel.add(labelCountry);

        textCountry = new JTextField();
        textCountry.setBounds(300, 290, 200, 30);
        panel.add(textCountry);

 // ROOM
        JLabel labelRoom = new JLabel("Room :");
        labelRoom.setBounds(35, 330, 250, 30);
        labelRoom.setFont(new Font("Tahoma", Font.BOLD, 20));
        labelRoom.setForeground(Color.WHITE);
        panel.add(labelRoom);

        choice1 = new Choice();
        choice1.setBounds(300, 330, 200, 30);
        panel.add(choice1);

        try{
            DBConnection c = new DBConnection();
            ResultSet rs = c.statement.executeQuery("select * from room where availability='Available'");
            while(rs.next()){
                choice1.add(rs.getString("room_number"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }

// DATE
        JLabel labelDate = new JLabel("Check-In :");
        labelDate.setBounds(40, 370, 200, 30);
        labelDate.setFont(new Font("Tahoma", Font.BOLD, 20));
        labelDate.setForeground(Color.WHITE);
        panel.add(labelDate);

        JLabel dateLabel = new JLabel(""+new Date());
        dateLabel.setBounds(300, 370, 250, 30);
        dateLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
        dateLabel.setForeground(Color.WHITE);
        panel.add(dateLabel);

        // DEPOSIT
        JLabel labelDeposit = new JLabel("Deposit :");
        labelDeposit.setBounds(40, 410, 200, 30);
        labelDeposit.setFont(new Font("Tahoma", Font.BOLD, 20));
        labelDeposit.setForeground(Color.WHITE);
        panel.add(labelDeposit);

        textDeposit = new JTextField();
        textDeposit.setBounds(300, 410, 150, 30);
        panel.add(textDeposit);

// BUTTONS
        add = new JButton("ADD");
        add.setBounds(100, 500, 120, 30);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        panel.add(add);

        back = new JButton("BACK");
        back.setBounds(260, 500, 120, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        panel.add(back);

        setUndecorated(true);
        setLayout(null);
        setLocation(500,150);
        setSize(900,600);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){

        if(e.getSource() == add){

            try{
                DBConnection c = new DBConnection();

                String document = (String) comboBox.getSelectedItem();
                String number = textNumber.getText();
                String name = textName.getText();
                String country = textCountry.getText();
                String room = choice1.getSelectedItem();
                String checkin = new Date().toString();
                String deposit = textDeposit.getText();

                String gender = "";
                if(male.isSelected()) gender = "Male";
                else if(female.isSelected()) gender = "Female";

                String query = "INSERT INTO customer VALUES('"+document+"','"+number+"','"+name+"','"+gender+"','"+country+"','"+room+"','"+checkin+"','"+deposit+"')";
                c.statement.executeUpdate(query);

                // update room
                c.statement.executeUpdate("UPDATE room SET availability='Occupied' WHERE room_number='"+room+"'");

                JOptionPane.showMessageDialog(null, "Customer Added Successfully");

                setVisible(false);

            }catch(Exception ex){
                ex.printStackTrace();
            }
        }

        else if(e.getSource() == back){
            setVisible(false);
            new Reception();
        }
    }

    public static void main(String[] args) {
        new NewCustomer();
    }
}
