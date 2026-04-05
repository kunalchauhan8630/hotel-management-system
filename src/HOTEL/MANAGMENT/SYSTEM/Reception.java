package HOTEL.MANAGMENT.SYSTEM;
//import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;



import java.awt.Font;
import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Reception extends JFrame{

    Reception(){
        JPanel panel1 = new JPanel();
        panel1.setLayout(null);
        panel1.setBounds(250,0,1300,850);
        panel1.setBackground(new Color(3,45,48));
        add(panel1);
// add image gif file on panel1(ye bada panel hai )
       ImageIcon reception = new ImageIcon(ClassLoader.getSystemResource("icon/cccc.gif"));
       Image reception2 = reception.getImage().getScaledInstance(1300, 850,Image.SCALE_DEFAULT);
       ImageIcon receptionIcon = new ImageIcon(reception2);
       JLabel receptionlabel1 = new JLabel(receptionIcon);
       receptionlabel1.setBounds(0,0,1300,850);
       panel1.add(receptionlabel1);




        JPanel panel2 = new JPanel();
        panel2.setLayout(null);
        panel2.setBounds(0,0,245,850);
        panel2.setBackground(new Color(3,45,48));
        add(panel2);
//add image on panel 2(ye chota bala panel hai)
        ImageIcon hotellogo = new ImageIcon(ClassLoader.getSystemResource("icon/thakur_residency_.gif"));
        Image logo = hotellogo.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon hotelIcon = new ImageIcon(logo);
        JLabel hotellogoicon = new JLabel(hotelIcon);
        hotellogoicon.setBounds(0,565,250,250);
        panel2.add(hotellogoicon);



// 1.use the button to perform the action (button 1(new customer form))
        JButton NewCustomerform=new JButton("New-Customer-Form");// create button box for the text 
        NewCustomerform.setBounds(10, 20, 200, 40);// set the bounderies of box 
        NewCustomerform.setFont(new Font("Tahoma", Font.BOLD, 16));// set the text style and set the font of text and set the size of text 
        NewCustomerform.setForeground(Color.WHITE);//set the text color in box 
        NewCustomerform.setBackground(Color.BLACK);// set the color of the box 
        panel2.add(NewCustomerform);//add the button on the panel to show on the button by using this 
        NewCustomerform.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                try{
                    new NewCustomer(); 
                }catch(Exception E){

                }

            }
        }); 

// 2. use the button to perform the action (button 2(Room))             
        JButton Room=new JButton("Room");// create button box for the text 
        Room.setBounds(10, 70, 200, 40);// set the bounderies of box 
        Room.setFont(new Font("Tahoma", Font.BOLD, 17));// set the text style and set the font of text and set the size of text 
        Room.setForeground(Color.WHITE);//set the text color in box 
        Room.setBackground(Color.BLACK);// set the color of the box 
        panel2.add(Room);//add the button on the panel to show on the button by using this 
        Room.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                try{
                    new Room();
                }catch(Exception E){

                }

            }
        });


// 3.use the button to perform the action (button 3(Department)) 
        JButton Department=new JButton("Department");// create button box for the text 
        Department.setBounds(10, 120, 200, 40);// set the bounderies of box 
        Department.setFont(new Font("Tahoma", Font.BOLD, 17));// set the text style and set the font of text and set the size of text 
        Department.setForeground(Color.WHITE);//set the text color in box 
        Department.setBackground(Color.BLACK);// set the color of the box 
        panel2.add(Department);//add the button on the panel to show on the button by using this 
        Department.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                try{
                    new Department();
                }catch(Exception E){

                }

            }
        });
// 4. use the button to perform the action (button 4(All Employee Information))
        JButton AllEmployeeInformation=new JButton("All Employee Informa..");// create button box for the text 
        AllEmployeeInformation.setBounds(10, 170, 230, 40);// set the bounderies of box 
        AllEmployeeInformation.setFont(new Font("Tahoma", Font.BOLD, 17));// set the text style and set the font of text and set the size of text 
        AllEmployeeInformation.setForeground(Color.WHITE);//set the text color in box 
        AllEmployeeInformation.setBackground(Color.BLACK);// set the color of the box 
        panel2.add(AllEmployeeInformation);//add the button on the panel to show on the button by using this 
        AllEmployeeInformation.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                try{
                    new Employee_Details();
                }catch(Exception E){

                }

            }
        });
// 5. use the button to perform the action (button 5(All Customer Information))
        JButton AllCustomerInformation=new JButton("All Customer Inform..");// create button box for the text 
        AllCustomerInformation.setBounds(10, 220, 230, 40);// set the bounderies of box 
        AllCustomerInformation.setFont(new Font("Tahoma", Font.BOLD, 17));// set the text style and set the font of text and set the size of text 
        AllCustomerInformation.setForeground(Color.WHITE);//set the text color in box 
        AllCustomerInformation.setBackground(Color.BLACK);// set the color of the box 
        panel2.add(AllCustomerInformation);//add the button on the panel to show on the button by using this 
        AllCustomerInformation.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                try{
                    new CustomerInfo();
                }catch(Exception E){

                }

            }
        });
// 6. use the button to perform the action (button 6(Manager Information))
        JButton ManagerInformation=new JButton("Manager Information");// create button box for the text 
        ManagerInformation.setBounds(10, 270, 230, 40);// set the bounderies of box 
        ManagerInformation.setFont(new Font("Tahoma", Font.BOLD, 17));// set the text style and set the font of text and set the size of text 
        ManagerInformation.setForeground(Color.WHITE);//set the text color in box 
        ManagerInformation.setBackground(Color.BLACK);// set the color of the box 
        panel2.add(ManagerInformation);//add the button on the panel to show on the button by using this 
        ManagerInformation.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                try{
                    new ManagerInfo();
                }catch(Exception E){

                }

            }
        });

// 7. use the button to perform the action (button 7(check out))
        JButton checkout=new JButton("Check Out");// create button box for the text 
        checkout.setBounds(10, 320, 200, 40);// set the bounderies of box 
        checkout.setFont(new Font("Tahoma", Font.BOLD, 17));// set the text style and set the font of text and set the size of text 
        checkout.setForeground(Color.WHITE);//set the text color in box 
        checkout.setBackground(Color.BLACK);// set the color of the box 
        panel2.add(checkout);//add the button on the panel to show on the button by using this 
        checkout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                try{
                    new Checkout();
                }catch(Exception E){

                }

            }
        });
// 8. use the button to perform the action (button 8(Update Check-In-Details))
        JButton UpdateCheck_In_Details=new JButton("Update Check-In-Details");// create button box for the text 
        UpdateCheck_In_Details.setBounds(10, 370, 230, 40);// set the bounderies of box 
        UpdateCheck_In_Details.setFont(new Font("Tahoma", Font.BOLD, 16));// set the text style and set the font of text and set the size of text 
        UpdateCheck_In_Details.setForeground(Color.WHITE);//set the text color in box 
        UpdateCheck_In_Details.setBackground(Color.BLACK);// set the color of the box 
        panel2.add(UpdateCheck_In_Details);//add the button on the panel to show on the button by using this 
        UpdateCheck_In_Details.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                try{
                     new check_in_details();
                }catch(Exception E){

                }

            }
        });

// 9. use the button to perform the action (button 9(Update Room Status))
        JButton UpdateRoomStatus=new JButton("Update Room Status");// create button box for the text 
        UpdateRoomStatus.setBounds(10, 420, 230, 40);// set the bounderies of box 
        UpdateRoomStatus.setFont(new Font("Tahoma", Font.BOLD, 18));// set the text style and set the font of text and set the size of text 
        UpdateRoomStatus.setForeground(Color.WHITE);//set the text color in box 
        UpdateRoomStatus.setBackground(Color.BLACK);// set the color of the box 
        panel2.add(UpdateRoomStatus);//add the button on the panel to show on the button by using this 
        UpdateRoomStatus.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                try{
                     new update_room_status();
                }catch(Exception E){

                }

            }
        });

// 10. use the button to perform the action (button 10(Pick Up Services))
        JButton PickUpServices=new JButton("Pick Up Services");// create button box for the text 
        PickUpServices.setBounds(10, 470, 200, 40);// set the bounderies of box 
        PickUpServices.setFont(new Font("Tahoma", Font.BOLD, 18));// set the text style and set the font of text and set the size of text 
        PickUpServices.setForeground(Color.WHITE);//set the text color in box 
        PickUpServices.setBackground(Color.BLACK);// set the color of the box 
        panel2.add(PickUpServices);//add the button on the panel to show on the button by using this 
        PickUpServices.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                try{
                     new PickUpServices();
                }catch(Exception E){

                }

            }
        });

// 11. use the button to perform the action (button 11(Search Room))
        JButton SearchRoom=new JButton("Search Room");// create button box for the text 
        SearchRoom.setBounds(10, 520, 200, 40);// set the bounderies of box 
        SearchRoom.setFont(new Font("Tahoma", Font.BOLD, 18));// set the text style and set the font of text and set the size of text 
        SearchRoom.setForeground(Color.WHITE);//set the text color in box 
        SearchRoom.setBackground(Color.BLACK);// set the color of the box 
        panel2.add(SearchRoom);//add the button on the panel to show on the button by using this 
        SearchRoom.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                try{
                    new SearchRoom();
                }catch(Exception E){

                }

            }
        });

// 12. use the button to perform the action (button 12(Log Out))
        JButton LogOut=new JButton("Log Out");// create button box for text
        LogOut.setBounds(5, 575, 110, 30);// set the bounderies of box 
        LogOut.setFont(new Font("Tahoma", Font.BOLD, 19));
        LogOut.setForeground(Color.BLACK);//set the text color in box 
        LogOut.setBackground(Color.WHITE);// set the color of the box 
        panel2.add(LogOut);//add the button on the panel to show on the button by using this 
        LogOut.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                new Login();
                setVisible(false);

            }
        });

//  use the button to perform the action (button 11(Back))
        JButton Back=new JButton("Back");// create button box for the text 
        Back.setBounds(150, 575, 100, 30);// set the bounderies of box 
        Back.setFont(new Font("Tahoma", Font.BOLD, 19));// set the text style and set the font of text and set the size of text 
        Back.setForeground(Color.BLACK);//set the text color in box 
        Back.setBackground(Color.WHITE);// set the color of the box 
        panel2.add(Back);//add the button on the panel to show on the button by using this 
        Back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                new Dashboard();
                setVisible(false);

            }
        });


        
        getContentPane().setBackground(Color.CYAN);
        setLayout(null);
        setSize(1950,1090);
        setVisible(true);

    }
    public static void main(String[] args) {
        new Reception();        
    }
    
}
