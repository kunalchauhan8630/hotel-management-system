package HOTEL.MANAGMENT.SYSTEM;
import javax.swing.*;

public class Splash extends JFrame {

    
    Splash(){
        super(" ----THAKUR~~~~RESIDENCY---- ");



        // set splash screen by using this 
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/splash.gif"));
        JLabel label = new JLabel(imageIcon);
        label.setBounds(0,0,858,680);// set boundaries of splash screen 
        add(label);
        

        setLayout(null);
        setLocation(300,80);
        setSize(858,680);
        setVisible(true);// set visiblity is hidden by default so we want true to visible the frame 
        try{
            // timing for splash screen ki kitne time hme splash screen dekhane hai 
            Thread.sleep(5000);
            new Login();
            setVisible(false); // set visiblity is off after the time over 
        }catch (Exception e){
            e.printStackTrace();

        }
        

         

    }
    public static void main(String[] args) {//main class 
        new Splash();
        
    }
    
}
