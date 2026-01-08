package ASimulatorSystem;

import javax.swing.*;
import java.awt.*;

public class Login extends JFrame{

    Login(){
        setTitle("AUTOMATED TELLER MACHINE");

        ImageIcon i1 = new ImageIcon(Login.class.getResource("/ASimulatorSystem/icons/logo.jpg")); // If we want to put the image on our frame we need to use this class so we use it by making its object;
        // Image apne pass agyi but hum is img ko directly frame pe place nahi kr skte we need to first add it to the JLabel

        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT); // This we used to scale and fit our image as we need in our fram. Image class is not present in swing package so we imported awt package

        JLabel label = new JLabel(i1);
        add(label);

        setSize(800, 480); // sets frame length and breadth frame bnane ke lie ek function use hota hai that we would use here

        setVisible(true); // by default frame is not visible we need to call this function to make it visible

        setLocation(350, 200); // Every frame by default has origin from top left so we can change it
    }

    public static void main(String[] args) {

        new Login(); // here we made the object for our class and when we call the object, constructors get called so we would write our code in constructor.

    }
}
