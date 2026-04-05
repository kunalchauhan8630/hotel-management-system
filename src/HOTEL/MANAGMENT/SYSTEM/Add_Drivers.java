package HOTEL.MANAGMENT.SYSTEM;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Add_Drivers extends JFrame implements ActionListener {

    JTextField nameField, ageField, companyField, carNameField, locationField;
    JComboBox<String> genderBox, availableBox;
    JButton add, back;

    Add_Drivers(){

        JPanel panel = new JPanel();
        panel.setBounds(0,0,1020,600);
        panel.setLayout(null);
        panel.setBackground(new Color(3,45,48));
        add(panel);

// Heading
        JLabel heading = new JLabel("ADD DRIVERS");
        heading.setBounds(350,20,400,40);
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Tahoma",Font.BOLD,30));
        panel.add(heading);

// NAME
        JLabel name = new JLabel("NAME :");
        name.setBounds(80,100,150,30);
        name.setForeground(Color.WHITE);
        name.setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(name);
//text box
        nameField = new JTextField();
        nameField.setBounds(250,100,200,30);
        panel.add(nameField);

 // AGE
        JLabel age = new JLabel("AGE :");
        age.setBounds(80,150,150,30);
        age.setForeground(Color.WHITE);
        age.setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(age);
// text box
        ageField = new JTextField();
        ageField.setBounds(250,150,200,30);
        panel.add(ageField);

// GENDER
        JLabel gender = new JLabel("GENDER :");
        gender.setBounds(80,200,150,30);
        gender.setForeground(Color.WHITE);
        gender.setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(gender);
//text box
        genderBox = new JComboBox<>(new String[]{"Male","Female"});
        genderBox.setBounds(250,200,200,30);
        genderBox.setFont(new Font("Tahoma",Font.BOLD,18));
        panel.add(genderBox);

// CAR COMPANY
        JLabel company = new JLabel("CAR COMPANY :");
        company.setBounds(80,250,200,30);
        company.setForeground(Color.WHITE);
        company.setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(company);
//text box
        companyField = new JTextField();
        companyField.setBounds(250,250,200,30);
        panel.add(companyField);

// CAR NAME
        JLabel carName = new JLabel("CAR NAME :");
        carName.setBounds(80,300,200,30);
        carName.setForeground(Color.WHITE);
        carName.setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(carName);

        carNameField = new JTextField();
        carNameField.setBounds(250,300,200,30);
        panel.add(carNameField);

// AVAILABLE
        JLabel available = new JLabel("AVAILABLE :");
        available.setBounds(80,350,200,30);
        available.setForeground(Color.WHITE);
        available.setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(available);
//text box
        availableBox = new JComboBox<>(new String[]{"YES","NO"});
        availableBox.setBounds(250,350,200,30);
        availableBox.setFont(new Font("Tahoma",Font.BOLD,18));
        panel.add(availableBox);

// LOCATION
        JLabel location = new JLabel("LOCATION :");
        location.setBounds(80,400,200,30);
        location.setForeground(Color.WHITE);
        location.setFont(new Font("Tahoma",Font.BOLD,20));
        panel.add(location);
// text box
        locationField = new JTextField();
        locationField.setBounds(250,400,200,30);
        panel.add(locationField);

// add BUTTONS
        add = new JButton("ADD");
        add.setBounds(150,480,120,35);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.setFont(new Font("Tahoma",Font.BOLD,20));
        add.addActionListener(this);
        panel.add(add);
// back button
        back = new JButton("BACK");
        back.setBounds(300,480,120,35);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Tahoma",Font.BOLD,20));
        back.addActionListener(this);
        panel.add(back);

// IMAGE
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icon/license.png"));
        Image img = icon.getImage().getScaledInstance(350,250,Image.SCALE_DEFAULT);
        JLabel image = new JLabel(new ImageIcon(img));
        image.setBounds(600,150,350,250);
        panel.add(image);

        setUndecorated(true);
        setSize(1020,600);
        setLocation(250,100);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){

        if(e.getSource() == add){

            try{
                DBConnection c = new DBConnection();

                String name = nameField.getText();
                String age = ageField.getText();
                String gender = (String) genderBox.getSelectedItem();
                String company = companyField.getText();
                String carname = carNameField.getText();
                String available = (String) availableBox.getSelectedItem();
                String location = locationField.getText();

                String query = "insert into driver " +"(name, age, gender, company, carname, available, location) values(" +"'"+name+"','"+age+"','"+gender+"','"+company+"','"+carname+"','"+available+"','"+location+"')";

                c.statement.executeUpdate(query);

                JOptionPane.showMessageDialog(null,"Driver Added Successfully");

                new addmin();
                this.setVisible(false);

            }catch(Exception ex){
                ex.printStackTrace();
            }

        }
        else if(e.getSource() == back){
            new addmin();
            this.setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Add_Drivers();
    }
}
