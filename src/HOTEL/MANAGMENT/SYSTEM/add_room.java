package HOTEL.MANAGMENT.SYSTEM;

//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.Statement;



import java.awt.event.ActionEvent;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;


public class add_room extends JFrame implements ActionListener{

    JTextField room_NumberField,blank_room_priceField;
    JComboBox<String> blank_room_NumberField,clean_statusField,BedTypeField;
    JButton Add_Button,Back_Button;
    


    add_room(){


        JPanel panel = new JPanel();
        panel.setBounds(0,0,890,500);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);
        JLabel Add_Room = new JLabel("Add Room");
        Add_Room.setBounds(194,10,160,22);
        Add_Room.setForeground(Color.WHITE);
        Add_Room.setFont(new Font("Tahoma",Font.BOLD,22));
        panel.add(Add_Room);




        JLabel Room_number = new JLabel("Room Number");
        Room_number.setBounds(65,70,250,30);
        Room_number.setForeground(Color.WHITE);
        Room_number.setFont(new Font("Tahoma",Font.BOLD,22));
        panel.add(Room_number);

//text box for taking input 
        room_NumberField = new JTextField();
        room_NumberField.setBounds(280,70,156,30);
        room_NumberField.setForeground(Color.WHITE);
        room_NumberField.setFont(new Font("Tahoma",Font.PLAIN,22));
        room_NumberField.setBackground(new Color(16,108,115));
        panel.add(room_NumberField);


        JLabel blank_room_number = new JLabel("Availability");
        blank_room_number.setBounds(65,140,250,30);
        blank_room_number.setForeground(Color.WHITE);
        blank_room_number.setFont(new Font("Tahoma",Font.BOLD,22));
        panel.add(blank_room_number);
//text box for taking input 
        blank_room_NumberField = new JComboBox<String>(new String[]{"Available","Occupied"});
        blank_room_NumberField.setBounds(280,140,156,30);
        blank_room_NumberField.setForeground(Color.WHITE);
        blank_room_NumberField.setFont(new Font("Tahoma",Font.PLAIN,22));
        blank_room_NumberField.setBackground(new Color(16,108,115));
        panel.add(blank_room_NumberField);





        JLabel room_rent = new JLabel("Room Price");
        room_rent.setBounds(65,210,250,30);
        room_rent.setForeground(Color.WHITE);
        room_rent.setFont(new Font("Tahoma",Font.BOLD,22));
        panel.add(room_rent);

        blank_room_priceField = new JTextField();
        blank_room_priceField.setBounds(280,210,156,30);
        blank_room_priceField.setForeground(Color.WHITE);
        blank_room_priceField.setFont(new Font("Tahoma",Font.PLAIN,22));
        blank_room_priceField.setBackground(new Color(16,108,115));
        panel.add(blank_room_priceField);


        JLabel room_clean_status = new JLabel("Room Clean Status");
        room_clean_status.setBounds(65,280,250,30);
        room_clean_status.setForeground(Color.WHITE);
        room_clean_status.setFont(new Font("Tahoma",Font.BOLD,22));
        panel.add(room_clean_status);

        clean_statusField = new JComboBox<String>(new String[]{"Clean","Dirty"});
        clean_statusField.setBounds(280,280,156,30);
        clean_statusField.setForeground(Color.WHITE);
        clean_statusField.setFont(new Font("Tahoma",Font.PLAIN,22));
        clean_statusField.setBackground(new Color(16,108,115));
        panel.add(clean_statusField);

//bed type
        JLabel Bed_roomType = new JLabel("Bed Type");
        Bed_roomType.setBounds(65,350,250,30);
        Bed_roomType.setForeground(Color.WHITE);
        Bed_roomType.setFont(new Font("Tahoma",Font.BOLD,22));
        panel.add(Bed_roomType);

        BedTypeField = new JComboBox<String>(new String[]{"Single Bed","Double Bed"});
        BedTypeField.setBounds(280,350,156,30);
        BedTypeField.setForeground(Color.WHITE);
        BedTypeField.setFont(new Font("Tahoma",Font.PLAIN,22));
        BedTypeField.setBackground(new Color(16,108,115));
        panel.add(BedTypeField);



// add button to add the room after fill the detail of room 
        
        Add_Button=new JButton("Add Room");
        Add_Button.setBounds(150,420,200,30);
        Add_Button.setBackground(Color.BLACK);
        Add_Button.setForeground(Color.WHITE);
        Add_Button.setFont(new Font("Tahoma",Font.BOLD,25));
        Add_Button.addActionListener(this);
        panel.add(Add_Button);

// back buton add on screen 
        Back_Button=new JButton("Back");
        Back_Button.setBounds(380,420,200,30);
        Back_Button.setBackground(Color.BLACK);
        Back_Button.setForeground(Color.WHITE);
        Back_Button.setFont(new Font("Tahoma",Font.BOLD,25));
        Back_Button.addActionListener(this);
        panel.add(Back_Button);

//Add the image on add_room screen 

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/roomser.png"));
        Image image = imageIcon.getImage().getScaledInstance(300,300,Image.SCALE_DEFAULT);
        ImageIcon imageIconroom = new ImageIcon(image);
        JLabel labelroom = new JLabel(imageIconroom);
        labelroom.setBounds(500,60,300,300);
        panel.add(labelroom);



        setUndecorated(true);
        setLayout(null);
        setSize(885,500);
        setLocation(20,200);
        setVisible(true);


    }
@Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==Add_Button){
                try{
                        DBConnection c = new DBConnection();


                        String Room_number =room_NumberField.getText();
                        String availability = (String) blank_room_NumberField.getSelectedItem();
                        String price = blank_room_priceField.getText();
                        String cleanStatus = (String) clean_statusField.getSelectedItem();
                        String bedType = (String) BedTypeField.getSelectedItem();

// query databe ko comad dene ke leye ye nhi banaya toh data store hi ne hoga 
                        String query = "insert into room (room_number, availability, cleaning_status, price, bed_type) "
                        +"values('"+Room_number+"','"+availability+"','"+cleanStatus+"','"+price+"','"+bedType+"')";

                        c .statement.executeUpdate(query);

                        System.out.println("Room Added Successfully");

//new screen open krne ke leye taki fer se agr koi driver ya room ya emmployee add krna ho toh kr ske 
                        new addmin();      // second screen open
                        this.setVisible(false);  



                }catch(Exception E){
                        E.printStackTrace();
                }
        }else if(e.getSource()==Back_Button){
                new addmin();
                this.setVisible(false);
        }

    }

    public static void main(String[] args) {
        new add_room();
        
    }
    
}
