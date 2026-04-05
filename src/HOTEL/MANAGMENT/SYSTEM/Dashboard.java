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

public class Dashboard extends JFrame implements ActionListener{

    JButton receptionbtn,addminbtn;

    Dashboard(){
        super(" ----THAKUR~~~~RESIDENCY---- ");

        receptionbtn = new JButton("RECEPTION");
        receptionbtn.setBounds(425,510,150,60);
        receptionbtn.setFont(new Font("Tahoma",Font.BOLD,19));
        receptionbtn.setBackground(new Color(255,98,0));
        receptionbtn.setForeground(Color.WHITE);
        receptionbtn.addActionListener(this);
        add(receptionbtn);

        addminbtn = new JButton("ADDMIN");
        addminbtn.setBounds(1025,510,140,60);
        addminbtn.setFont(new Font("Tahoma",Font.BOLD,19));
        addminbtn.setBackground(new Color(255,98,0));
        addminbtn.setForeground(Color.WHITE);
        addminbtn.addActionListener(this);
        add(addminbtn);

        //set to addmin logo on the dashboard screen 
        ImageIcon addmin = new ImageIcon(ClassLoader.getSystemResource("icon/addmin2.png"));
        Image addmin2 = addmin.getImage().getScaledInstance(220, 220,Image.SCALE_DEFAULT);
        ImageIcon imageaddmin = new ImageIcon(addmin2);
        JLabel addminlabel1 = new JLabel(imageaddmin);
        addminlabel1.setBounds(1000,300,200,195);
        add(addminlabel1);
        
        // set to reception logo on the dashboard screen 
        ImageIcon reception = new ImageIcon(ClassLoader.getSystemResource("icon/Reception2.png"));
        Image reception2 = reception.getImage().getScaledInstance(220, 220,Image.SCALE_DEFAULT);
        ImageIcon receptionIcon = new ImageIcon(reception2);
        JLabel receptionlabel1 = new JLabel(receptionIcon);
        receptionlabel1.setBounds(400,300,200,195);
        add(receptionlabel1);



        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/Dashboard.gif"));
        Image I1 = imageIcon.getImage().getScaledInstance(1950, 1090,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(I1);
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(0,0,1950,1090);
        add(label);



        
        setLayout(null);
        setSize(1950,1090 );
        setVisible(true);

    }

    @Override

    public void actionPerformed(ActionEvent e){
        if (e.getSource()==receptionbtn) {
            new Reception();   //  used of this to open the reception screen 
        this.setVisible(false);
        }else{
            new Login2();   //  used of this to open the reception screen
        this.setVisible(false);
        }


    }
    public static void main(String[] args) {
        new Dashboard();
        
        
    }
    
}
