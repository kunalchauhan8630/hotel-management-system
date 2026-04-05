package HOTEL.MANAGMENT.SYSTEM;

import javax.swing.*;
import java.awt.*;
//import java.awt.event.ActionEvent;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Add_Employee extends JFrame implements ActionListener {

    JTextField nameField, ageField, salaryField, phoneField, aadharField, emailField;
    JRadioButton male, female;
    JComboBox<String> jobBox;
    JButton Add, back;

    Add_Employee(){

        JPanel panel = new JPanel();
        panel.setBounds(0,0,900,500);
        panel.setLayout(null);
        panel.setBackground(new Color(3,45,48));
        add(panel);

        // Heading
        JLabel heading = new JLabel("ADD EMPLOYEE DETAILS");
        heading.setBounds(250,20,400,30);
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Tahoma",Font.BOLD,22));
        panel.add(heading);

        // NAME
        JLabel name = new JLabel("NAME :");
        name.setBounds(50,80,100,30);
        name.setForeground(Color.WHITE);
        name.setFont(new Font("Tahoma",Font.BOLD,18));
        panel.add(name);
//text box 
        nameField = new JTextField();
        nameField.setBounds(150,80,150,25);
        panel.add(nameField);

        // AGE
        JLabel age = new JLabel("AGE :");
        age.setBounds(50,120,100,30);
        age.setForeground(Color.WHITE);
        age.setFont(new Font("Tahoma",Font.BOLD,18));
        panel.add(age);
//text box
        ageField = new JTextField();
        ageField.setBounds(150,120,150,25);
        panel.add(ageField);

        // GENDER
        JLabel gender = new JLabel("GENDER:");
        gender.setBounds(50,160,100,30);
        gender.setForeground(Color.WHITE);
        gender.setFont(new Font("Tahoma",Font.BOLD,18));
        panel.add(gender);

        male = new JRadioButton("Male");
        male.setBounds(150,160,70,25);
        male.setBackground(new Color(3,45,48));
        male.setForeground(Color.WHITE);
        male.setFont(new Font("Tahoma",Font.BOLD,15));
        panel.add(male);

        female = new JRadioButton("Female");
        female.setBounds(230,160,80,25);
        female.setBackground(new Color(3,45,48));
        female.setForeground(Color.WHITE);
        female.setFont(new Font("Tahoma",Font.BOLD,15));
        panel.add(female);

        ButtonGroup bg = new ButtonGroup();
        bg.add(male);
        bg.add(female);

        // JOB
        JLabel job = new JLabel("JOB :");
        job.setBounds(50,200,100,30);
        job.setForeground(Color.WHITE);
        job.setFont(new Font("Tahoma",Font.BOLD,18));
        panel.add(job);
//text box
        jobBox = new JComboBox<>(new String[]{"Front Desk","Housekeeping","Kitchen Staff","Room Service","Manager","Accountant","chef"});
        jobBox.setBounds(150,200,150,25);
        jobBox.setFont(new Font("Tahoma",Font.BOLD,18));
        panel.add(jobBox);

        // SALARY
        JLabel salary = new JLabel("SALARY :");
        salary.setBounds(50,240,100,30);
        salary.setForeground(Color.WHITE);
        salary.setFont(new Font("Tahoma",Font.BOLD,18));
        panel.add(salary);
// text box
        salaryField = new JTextField();
        salaryField.setBounds(150,240,150,25);
        panel.add(salaryField);

        // PHONE
        JLabel phone = new JLabel("PHONE :");
        phone.setBounds(50,280,100,30);
        phone.setForeground(Color.WHITE);
        phone.setFont(new Font("Tahoma",Font.BOLD,18));
        panel.add(phone);
// text box
        phoneField = new JTextField();
        phoneField.setBounds(150,280,150,25);
        panel.add(phoneField);

        // AADHAR
        JLabel aadhar = new JLabel("AADHAR :");
        aadhar.setBounds(50,320,100,30);
        aadhar.setForeground(Color.WHITE);
        aadhar.setFont(new Font("Tahoma",Font.BOLD,18));
        panel.add(aadhar);

        aadharField = new JTextField();
        aadharField.setBounds(150,320,150,25);
        panel.add(aadharField);

        // EMAIL
        JLabel email = new JLabel("EMAIL :");
        email.setBounds(50,360,100,30);
        email.setForeground(Color.WHITE);
        email.setFont(new Font("Tahoma",Font.BOLD,18));
        panel.add(email);

        emailField = new JTextField();
        emailField.setBounds(150,360,150,25);
        panel.add(emailField);

        // BUTTONS
        Add = new JButton("ADD");
        Add.setBounds(100,410,100,30);
        Add.setBackground(Color.BLACK);
        Add.setForeground(Color.WHITE);
        Add.setFont(new Font("Tahoma",Font.BOLD,18));
        Add.addActionListener(this);
        panel.add(Add);

        back = new JButton("BACK");
        back.setBounds(220,410,100,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Tahoma",Font.BOLD,18));
        back.addActionListener(this);
        panel.add(back);

        // IMAGE 
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icon/addemp.png"));
        Image img = icon.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
        JLabel image = new JLabel(new ImageIcon(img));
        image.setBounds(500,120,200,200);
        panel.add(image);



        setUndecorated(true);
        setSize(900,500);
        setLocation(300,200);
        setLayout(null);
        setVisible(true);
    }


    @Override
public void actionPerformed(ActionEvent e){

    if(e.getSource() == Add){
        


        try{
                DBConnection c = new DBConnection();

                String name = nameField.getText();
                String age = ageField.getText();
                String gender = male.isSelected() ? "Male" : "Female";
                String job = (String) jobBox.getSelectedItem();
                String salary = salaryField.getText();
                String phone = phoneField.getText();
                String aadhar = aadharField.getText();
                String email = emailField.getText();

                String query = "insert into employee " +
                        "(name, age, gender, job, salary, phone, aadhar, email) values(" +"'"+name+"','"+age+"','"+gender+"','"+job+"',"+salary+"," +"'"+phone+"','"+aadhar+"','"+email+"')";

                c.statement.executeUpdate(query);

                JOptionPane.showMessageDialog(null,"Employee details  Added Successfully");

                new addmin();
                this.setVisible(false);

            }catch(Exception ex){
                ex.printStackTrace();
            }
        
    }
    else if(e.getSource() == back){
        new addmin();   // next screen open
        this.setVisible(false);
        
    }
}


    public static void main(String[] args) {
        new Add_Employee();
    }
}


