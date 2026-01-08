package ASimulatorSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// user kuch action perform krta hai agr UI p i need to implement logic for it and this done using interface called ActionListener

public class Login extends JFrame implements ActionListener{

    JButton login, signup, clear;
    JTextField cardTextField;
    JPasswordField pinTextField;

    Login(){
        setTitle("AUTOMATED TELLER MACHINE");


        setLayout(null); // humne custom layout create kia hai so we will set default layout to null taki custom wala show ho sake


        ImageIcon i1 = new ImageIcon(Login.class.getResource("/ASimulatorSystem/icons/logo.jpg")); 
        // If we want to put the image on our frame we need to use this class so we use it by making its object;
        

        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT); // This we used to scale and fit our image as we need in our frame. Image class is not present in swing package so we imported awt package


        ImageIcon i3 = new ImageIcon(i2); // we need jlabels to add image we can't directly add them to screen but we can only add ImageIcon to JLabel. Therefore we again need to convert our image to ImageIcon


        // Image apne pass agyi but hum is img ko directly frame pe place nahi kr skte we need to first add it to the JLabel
        JLabel label = new JLabel(i3);
        label.setBounds(70, 10, 100, 100); // now image scale hoke we have got it but we need it particular location on the fram this is where this particular line helps. But still this image doest not show where we want it. We need to use layouts for it
        add(label);


        // Using JLabel we can add image to the UI that is secondary use but primary use is ki we can add labels to our UI using it
        JLabel text = new JLabel("Welcome to ATM");
        text.setFont(new Font("Osward", Font.BOLD, 38)); // changed font size and family
        text.setBounds(200, 40, 400, 40); // hume khud set krna pdega wrna show nhi hoga bcz humne layout ko null set kia hai
        add(text);

        JLabel cardNo = new JLabel("Card No:");
        cardNo.setFont(new Font("Raleway", Font.BOLD, 28));
        cardNo.setBounds(120, 150, 150, 30);
        add(cardNo);

        cardTextField = new JTextField(); 
        cardTextField.setBounds(300, 150, 230, 30);
        cardTextField.setFont(new Font("Arial", Font.BOLD, 14));
        add(cardTextField);

        JLabel pin = new JLabel("PIN:");
        pin.setFont(new Font("Raleway", Font.BOLD, 28));
        pin.setBounds(120, 220, 250, 30);
        add(pin);

        pinTextField = new JPasswordField(); 
        pinTextField.setBounds(300, 220, 230, 30);
        pinTextField.setFont(new Font("Arial", Font.BOLD, 14));
        add(pinTextField);


        login = new JButton("SIGN IN");
        login.setBounds(300, 300, 100, 30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        add(login);

        clear = new JButton("CLEAR");
        clear.setBounds(430, 300, 100, 30);
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        clear.addActionListener(this);
        add(clear);

        signup = new JButton("SIGN UP");
        signup.setBounds(300, 350, 230, 30);
        signup.setBackground(Color.BLACK);
        signup.setForeground(Color.WHITE);
        signup.addActionListener(this);
        add(signup);

        // Now we will change the color of the frame
        getContentPane().setBackground(Color.WHITE);

        setSize(800, 480); // sets frame length and breadth ... frame bnane ke lie ek function use hota hai that we would use here

        setVisible(true); // by default frame is not visible we need to call this function to make it visible

        setLocation(350, 200); // Every frame by default has origin from top left so we can change it
    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == clear){
            cardTextField.setText("");
            pinTextField.setText("");
        }else if(ae.getSource() == login){

        }else if(ae.getSource() == signup){

        }
    }

    public static void main(String[] args) {

        new Login(); // here we made the object for our class and when we call the object, constructors get called so we would write our code in constructor.

    }
}
