package HOTEL.MANAGMENT.SYSTEM;
import java.awt.Color;
//import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

//import javax.naming.spi.DirStateFactory.Result;
import javax.swing.*;
public class Login2 extends JFrame implements ActionListener{

//for create textbox on the login page for loger
    JTextField textField1;
//for create textbox on the login page for loger
    JPasswordField passwordField1;
//show button on login to do the login
    JButton button1,button2;   //button1 for login and buton2 for cancel


    Login2(){
        
        super(" ----THAKUR~~~~RESIDENCY---- ");
        //ye hai login page  taki koi manager ya hotel honour login krke kise room vgera ko jor sake ya fer kise romm ko hata sake ya kise driver ko jor sake 

        JLabel label1 = new JLabel("UserName :");
        label1.setBounds(20,40,200,40);
        label1.setFont(new Font("Tahoma",Font.BOLD,25));
        label1.setForeground(Color.WHITE);
        add(label1);

        // ye hai user ke password ke leye 
        JLabel label2 = new JLabel("Password :");
        label2.setBounds(20,100,200,40);
        label2.setFont(new Font("tahoma",Font.BOLD,25));
        label2.setForeground(Color.WHITE);
        add(label2);

//text box for taking username for that person thats want to login 
        textField1 = new JTextField();
        textField1.setBounds(170,50,150,30);
        textField1.setForeground(Color.white);
        textField1.setFont(new Font("Tahoma",Font.PLAIN,15));
        textField1.setBackground(new Color(56,50,110));
        add(textField1);


// password box for taking password from tha person that want to login 
        passwordField1= new JPasswordField();
        passwordField1.setBounds(170,100,150,30);
        passwordField1.setForeground(Color.WHITE);
        passwordField1.setFont(new Font("Tahoma",Font.PLAIN,15));
        passwordField1.setBackground(new Color(50,60,110));
        add(passwordField1);


//  show logo of hotel on the login screen 
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/thakur_residency_.gif"));
        JLabel label = new JLabel(imageIcon);
        label.setBounds(355,35,210,190);
        add(label);


// button 1 is login button on screen 
        button1 = new JButton("LOGIN");
        button1.setBackground(Color.BLACK);
        button1.setBounds(40,180,120,30);
        button1.setFont(new Font("serif",Font.BOLD,25));
        button1.setForeground(Color.WHITE);
        button1.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        button1.addActionListener(this);
        add(button1);



// button 2 is cancel button on login screen 
        button2 = new JButton("CANCEL");
        button2.setBackground(Color.BLACK);
        button2.setBounds(190,180,120,30);
        button2.setFont(new Font("serif",Font.BOLD,25));
        button2.setForeground(Color.WHITE);
        button2.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        button2.addActionListener(this);
        add(button2);





// frame colour by using getpane because that is bydefault white color 
        getContentPane().setBackground(new Color(3,45,48));
        setLayout(null);
        setLocation(400,270);
        setSize(600,300);
        setVisible(true);

    }
    @Override
    // for 
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == button1){
            // user jo bi apna username type krega voh get krne ke leye or match karane ke leye ki 
            // user ne keya username deya hai agr sahi deya hai toh next step pe access denge user ko
            // other wise we will not give the access to user and exit to our code if username not found in our recorde 

            try{
            DBConnection c = new DBConnection();
            String username = textField1.getText();   
            String password = new String(passwordField1.getPassword());

            String q = "select * from login2 where user_name = '"+username+"' and password = '"+password+"'";
            ResultSet resultSet = c .statement.executeQuery(q);

            if(resultSet.next()){
                new addmin();
                setVisible(false);
            }else{
                JOptionPane.showMessageDialog(null, "invalid");
            }
            }catch(Exception E){
                E.printStackTrace();
            }      
        }else{
            new Dashboard();
            setVisible(false);
        }

    }
    public static void main(String[] args) {
        new Login2();
        
    }
    
}

