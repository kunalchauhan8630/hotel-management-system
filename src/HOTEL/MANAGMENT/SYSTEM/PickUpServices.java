package HOTEL.MANAGMENT.SYSTEM;
import java.awt.Choice;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import net.proteanit.sql.DbUtils;

public class PickUpServices extends JFrame {

    JPanel panel;
    JLabel label,typeofcar;
    Choice choice;
    DBConnection c;
    ResultSet resultSet;
    JButton displaybutton,backbutton;
    String query;

    PickUpServices(){

// panel on frame
        panel = new JPanel();
        panel.setBounds(5,5,790,590);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);


// =====label for headings======
        label = new JLabel("PICK-UP-SERVICE");
        label.setBounds(90,12,200,16);
        label.setFont(new Font("Tahoma", Font.BOLD, 20));
        label.setForeground(Color.WHITE);
        panel.add(label);


        JLabel name = new JLabel("Name");
        name.setBounds(30, 200, 120, 30);
        name.setForeground(Color.WHITE);
        name.setFont(new Font("Tahoma", Font.BOLD, 16));
        panel.add(name);
        
        JLabel age = new JLabel("Age");
        age.setBounds(150, 200, 100, 30);
        age.setForeground(Color.WHITE);
        age.setFont(new Font("Tahoma", Font.BOLD, 16));
        panel.add(age);
        
        JLabel gender = new JLabel("Gender");
        gender.setBounds(240, 200, 120, 30);
        gender.setForeground(Color.WHITE);
        gender.setFont(new Font("Tahoma", Font.BOLD, 15));
        panel.add(gender);
        
        JLabel company = new JLabel("Company");
        company.setBounds(340, 200, 140, 30);
        company.setForeground(Color.WHITE);
        company.setFont(new Font("Tahoma", Font.BOLD, 15));
        panel.add(company);
        
        JLabel carname = new JLabel("Car Name");
        carname.setBounds(450, 200, 140, 30);
        carname.setForeground(Color.WHITE);
        carname.setFont(new Font("Tahoma", Font.BOLD, 15));
        panel.add(carname);
        
        JLabel available = new JLabel("Available");
        available.setBounds(560, 200, 120, 30);
        available.setForeground(Color.WHITE);
        available.setFont(new Font("Tahoma", Font.BOLD, 15));
        panel.add(available);
        
        JLabel location = new JLabel("Location");
        location.setBounds(670, 200, 140, 30);
        location.setForeground(Color.WHITE);
        location.setFont(new Font("Tahoma", Font.BOLD, 15));
        panel.add(location);
















        typeofcar = new JLabel("TYPE-OF-CAR :");
        typeofcar.setBounds(40,40,150,18);
        typeofcar.setFont(new Font("Tahoma", Font.BOLD, 17));
        typeofcar.setForeground(Color.WHITE);
        panel.add(typeofcar);

// choice 
        choice = new Choice();
        choice.setBounds(200, 40,150,25);
        choice.setFont(new Font("Tahoma", Font.BOLD, 17));
        panel.add(choice);

        try{
            c = new DBConnection();
            String query = "select*from driver";
            resultSet = c.statement.executeQuery(query);
            while (resultSet.next()) {
                choice.add(resultSet.getString("carname"));
            }

        }catch(Exception e){
            e.printStackTrace();

        }



        JTable table = new JTable();
        table.setBackground(new Color(3, 45, 48));
        table.setForeground(Color.WHITE);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(6, 233, 750, 100);
        panel.add(sp);


        try{
            c = new DBConnection();
            String query = "select*from driver";
            resultSet = c.statement.executeQuery(query);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        }catch(Exception e){
            e.printStackTrace();

        }








//button
        displaybutton = new JButton("DISPLAY");
        displaybutton.setBounds(600, 150, 120, 30);
        displaybutton.setFont(new Font("Tahoma", Font.BOLD, 15));
        displaybutton.setBackground(Color.BLACK);
        displaybutton.setForeground(Color.WHITE);
        panel.add(displaybutton);

        displaybutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                query = "select*from driver where carname = '"+choice.getSelectedItem()+"'";

                try{
                    c = new DBConnection();
                    resultSet = c.statement.executeQuery(query);
                    table.setModel(DbUtils.resultSetToTableModel(resultSet));
                }catch(Exception E){
                    E.printStackTrace();
                }
            }
            
        });        

//button
        backbutton = new JButton("BACK");
        backbutton.setBounds(470, 150, 120, 30);
        backbutton.setFont(new Font("Tahoma", Font.BOLD, 15));
        backbutton.setBackground(Color.BLACK);
        backbutton.setForeground(Color.WHITE);
        panel.add(backbutton);
        backbutton.addActionListener(new ActionListener() { 
            @Override 
            public void actionPerformed(ActionEvent e){ 
                new Reception();
                setVisible(false); 
            } 
        });




       // setUndecorated(true);
        setLayout(null);
        setSize(800,400);
        setLocation(500,210);
        setVisible(true);
    }
    public static void main(String[] args) {
        new PickUpServices();
    }
    
}
