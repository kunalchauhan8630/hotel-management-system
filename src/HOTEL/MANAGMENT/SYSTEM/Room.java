package HOTEL.MANAGMENT.SYSTEM;
import java.awt.Image;


import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import java.sql.ResultSet;
import javax.swing.JScrollPane;
import net.proteanit.sql.DbUtils;

//import com.mysql.cj.protocol.Resultset;

public class Room extends JFrame {

    JTable table;
    JButton back;

    Room(){
// panel frame
        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 890, 590);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);
// image 
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/roomm.png"));
        Image image = imageIcon.getImage().getScaledInstance(220, 200, Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(image);
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(600, 200, 220, 200);
        panel.add(label);

    


// table add
        table = new JTable();
        table.setBackground(new Color(3, 45, 48));
        table.setForeground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(10, 50, 600, 350);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setBackground(Color.BLACK);

        panel.add(scrollPane);

        try{
            DBConnection c = new DBConnection();

            String query = "select * from room";
            ResultSet resultSet = c.statement.executeQuery(query);

            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch(Exception e){
            e.printStackTrace();
        }



        // ===== HEADING LABELS (TOP) =====
        JLabel room = new JLabel("Room No.");
        room.setBounds(30, 10, 100, 30);
        room.setForeground(Color.WHITE);
        room.setFont(new Font("Tahoma", Font.BOLD, 15));
        panel.add(room);
        
        JLabel availability = new JLabel("Availability");
        availability.setBounds(150, 10, 120, 30);
        availability.setForeground(Color.WHITE);
        availability.setFont(new Font("Tahoma", Font.BOLD, 15));
        panel.add(availability);
        
        JLabel clean = new JLabel("Clean Status");
        clean.setBounds(270, 10, 120, 30);
        clean.setForeground(Color.WHITE);
        clean.setFont(new Font("Tahoma", Font.BOLD, 15));
        panel.add(clean);
        
        JLabel price = new JLabel("Price");
        price.setBounds(400, 10, 100, 30);
        price.setForeground(Color.WHITE);
        price.setFont(new Font("Tahoma", Font.BOLD, 15));
        panel.add(price);
        
        JLabel bed = new JLabel("Bed Type");
        bed.setBounds(500, 10, 120, 30);
        bed.setForeground(Color.WHITE);
        bed.setFont(new Font("Tahoma", Font.BOLD, 15));
        panel.add(bed);


// add back button on panel to perform a new action 
        
        back = new JButton("BACK");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Tahoma", Font.BOLD, 25));
        back.setBounds(200, 500, 120, 30);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);   // current window band
                new Reception();     // next window open
            }
        });

        setUndecorated(true);
        setLayout(null);
        setSize(900, 600);
        setLocation(300, 100);
        setVisible(true);
    }

    
    
    public static void main(String[] args) {
        new Room();
    }
    
}
