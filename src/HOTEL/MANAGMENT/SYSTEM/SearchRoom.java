package HOTEL.MANAGMENT.SYSTEM;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.awt.Choice;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import net.proteanit.sql.DbUtils;

public class SearchRoom extends JFrame implements ActionListener{
    JButton add, back;
    JTable table;
    JCheckBox checkBox;
    Choice choice;
    SearchRoom(){
        JPanel panel = new JPanel();
        panel.setBackground(new Color(3, 45, 48));
        panel.setBounds(5, 5, 690, 490);
        panel.setLayout(null);
        add(panel);

        JLabel searchForRoom = new JLabel("Search For Room");
        searchForRoom.setBounds(250, 11, 220, 31);
        searchForRoom.setForeground(Color.WHITE);
        searchForRoom.setFont(new Font("Tahoma", Font.BOLD, 25));
        panel.add(searchForRoom);



        JLabel RoomBedType = new JLabel("Room Bed Type:");
        RoomBedType.setBounds(30, 71, 150, 25);
        RoomBedType.setForeground(Color.WHITE);
        RoomBedType.setFont(new Font("Tahoma", Font.BOLD, 18));
        panel.add(RoomBedType);


// ===== HEADING LABELS (TOP) =====
        JLabel room = new JLabel("Room No.");
        room.setBounds(30, 160, 100, 30);
        room.setForeground(Color.WHITE);
        room.setFont(new Font("Tahoma", Font.BOLD, 17));
        panel.add(room);
        
        JLabel availability = new JLabel("Availability");
        availability.setBounds(150, 160, 120, 30);
        availability.setForeground(Color.WHITE);
        availability.setFont(new Font("Tahoma", Font.BOLD, 17));
        panel.add(availability);
        
        JLabel clean = new JLabel("Clean Status");
        clean.setBounds(300, 160, 120, 30);
        clean.setForeground(Color.WHITE);
        clean.setFont(new Font("Tahoma", Font.BOLD, 17));
        panel.add(clean);
        
        JLabel price = new JLabel("Price");
        price.setBounds(460, 160, 100, 30);
        price.setForeground(Color.WHITE);
        price.setFont(new Font("Tahoma", Font.BOLD, 17));
        panel.add(price);
        
        JLabel bed = new JLabel("Bed Type");
        bed.setBounds(560, 160, 120, 30);
        bed.setForeground(Color.WHITE);
        bed.setFont(new Font("Tahoma", Font.BOLD, 17));
        panel.add(bed);



        checkBox = new JCheckBox("Only Display Available");
        checkBox.setBounds(400, 69, 235, 23);
        checkBox.setForeground(Color.WHITE);
        checkBox.setBackground(new Color(3, 45, 48));
        checkBox.setFont(new Font("Tahoma", Font.BOLD, 18));
        panel.add(checkBox);


        choice = new Choice();
        choice.add("Single Bed");
        choice.add("Double Bed");
        choice.setBounds(200, 70, 120, 20);
        choice.setFont(new Font("Tahoma", Font.BOLD, 18));
        panel.add(choice);

        table = new JTable();
        table.setBackground(new Color(3, 45, 48));
        table.setForeground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(0, 187, 700, 150);
        panel.add(scrollPane);


        try{
            DBConnection c = new DBConnection();

            String query = "select * from room";
            ResultSet resultSet = c.statement.executeQuery(query);

            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch(Exception e){
            e.printStackTrace();
        } 

        add = new JButton("Search");
        add.setBounds(200, 400, 120, 30);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        panel.add(add);
        
        back = new JButton("Back");
        back.setBounds(380, 400, 120, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        panel.add(back);



        setLayout(null);
        setLocation(500,200);
        setSize(700, 500);
        setVisible(true);

    }

    @Override
public void actionPerformed(ActionEvent e) {
    if(e.getSource()==add){

        String query ="select * from room where bed_type = '"+choice.getSelectedItem()+"'";
        String query1 ="select * from room where availability = 'Available' and bed_type='"+choice.getSelectedItem()+"'";

        try{
            DBConnection c = new DBConnection();

            if(checkBox.isSelected()){
                ResultSet resultSet = c.statement.executeQuery(query1);
                table.setModel(DbUtils.resultSetToTableModel(resultSet));
            }else{
                ResultSet resultSet = c.statement.executeQuery(query);
                table.setModel(DbUtils.resultSetToTableModel(resultSet));
            }

        }catch(Exception E){
            E.printStackTrace();
        }

    }else{
        new Reception();
        setVisible(false);

    }
}

    public static void main(String[] args) {
        new SearchRoom();
        
    }
    
}
