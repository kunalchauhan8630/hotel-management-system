package HOTEL.MANAGMENT.SYSTEM;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class addmin extends JFrame implements ActionListener{
    JButton add_Employee,add_Room,add_Drivers,logout,back;


    addmin(){
        add_Employee=new JButton("Add_Employee");
        add_Employee.setBounds(150,260,200,30);
        add_Employee.setBackground(Color.WHITE);
        add_Employee.setForeground(Color.BLACK);
        add_Employee.setFont(new Font("Tahoma",Font.BOLD,20));
        add_Employee.addActionListener(this);
        add(add_Employee);


        add_Room=new JButton("Add_Room");
        add_Room.setBounds(150,450,200,30);
        add_Room.setBackground(Color.WHITE);
        add_Room.setForeground(Color.BLACK);
        add_Room.setFont(new Font("Tahoma",Font.BOLD,22));
        add_Room.addActionListener(this);
        add(add_Room);


        add_Drivers=new JButton("Add_Drivers");
        add_Drivers.setBounds(150,650,200,30);
        add_Drivers.setBackground(Color.WHITE);
        add_Drivers.setForeground(Color.BLACK);
        add_Drivers.setFont(new Font("Tahoma",Font.BOLD,22));
        add_Drivers.addActionListener(this);
        add(add_Drivers);



        logout=new JButton("Logout");
        logout.setBounds(220,750,200,30);
        logout.setBackground(Color.BLACK);
        logout.setForeground(Color.WHITE);
        logout.setFont(new Font("Tahoma",Font.BOLD,25));
        logout.addActionListener(this);
        add(logout);


        back=new JButton("Back");
        back.setBounds(10,750,200,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Tahoma",Font.BOLD,25));
        back.addActionListener(this);
        add(back);




        ImageIcon e1 = new ImageIcon(ClassLoader.getSystemResource("icon/employees.png"));
        Image ee1 = e1.getImage().getScaledInstance(150,150,Image.SCALE_DEFAULT);
        ImageIcon imageIcon = new ImageIcon(ee1);
        JLabel label = new JLabel(imageIcon);
        label.setBounds(180,100,120,150);
        add(label);




        ImageIcon room1 = new ImageIcon(ClassLoader.getSystemResource("icon/room.png"));
        Image roomroom1 = room1.getImage().getScaledInstance(150,150,Image.SCALE_DEFAULT);
        ImageIcon imageIconroom = new ImageIcon(roomroom1);
        JLabel labelroom = new JLabel(imageIconroom);
        labelroom.setBounds(180,320,120,150);
        add(labelroom);


        ImageIcon Drivers1 = new ImageIcon(ClassLoader.getSystemResource("icon/driver.png"));
        Image DriversDrivers1 = Drivers1.getImage().getScaledInstance(150,150,Image.SCALE_DEFAULT);
        ImageIcon imageIconDrivers = new ImageIcon(DriversDrivers1);
        JLabel labelDrivers = new JLabel(imageIconDrivers);
        labelDrivers.setBounds(180,490,120,150);
        add(labelDrivers);



        ImageIcon Login1 = new ImageIcon(ClassLoader.getSystemResource("icon/thakur_residency_.gif"));
        Image LoginLogin1 = Login1.getImage().getScaledInstance(400,400,Image.SCALE_DEFAULT);
        ImageIcon imageIconLogin = new ImageIcon(LoginLogin1);
        JLabel labelLogin = new JLabel(imageIconLogin);
        labelLogin.setBounds(600,300,400,400);
        add(labelLogin);

















        getContentPane().setBackground(new Color(3,45,48));
        setLayout(null);
        setSize(1950,1090);
        setVisible(true);

    }
@Override
public void actionPerformed(ActionEvent e){


    if (e.getSource()==add_Employee){
        new Add_Employee();
    }else if (e.getSource()==add_Room){
        new add_room();
    }else if(e.getSource()==add_Drivers){
        new Add_Drivers();
    }else if(e.getSource()==logout){
        System.exit(102);
    }else if (e.getSource()==back){
        new Dashboard();
        this.setVisible(false);
    }

}
    public static void main(String[] args) {
        new addmin();
        
    }
    
}
