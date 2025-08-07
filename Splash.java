

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Splash extends JFrame implements ActionListener {
    Splash() {
        getContentPane().setBackground(Color.white);
        setLayout(null);

        JLabel heading = new JLabel("EMPLOYEE MANAGEMENT SYSTEM");
        heading.setBounds(80, 30, 1200, 60);
        heading.setForeground(Color.red);
        heading.setFont(new Font("Serif", Font.PLAIN, 60)); // Added font for better visibility
        add(heading);

        ImageIcon il= new ImageIcon(ClassLoader.getSystemResource("icons/front.jpg"));
         Image i2= il.getImage().getScaledInstance(1100,700,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(50, 100, 1050, 500);
        add(image);

        JButton button= new JButton("Click Here");
        button.setBounds(500, 620, 150, 30);
        button. setBackground(Color.BLACK);
        button.setForeground(Color.WHITE);
        button.addActionListener(this);
       add(button);

        setSize(1170, 650);
        setLocation(200, 50);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Ensure window closes properly
        setVisible(true);
        while (true) {
            try {
                Thread.sleep(500);
            } catch (Exception e) {
                // Handle exception
            }

            heading.setVisible(false);
            heading.setVisible(true);
            try {
                Thread.sleep(500);
            } catch (Exception e) {
                // Handle exception
            }
        }

    }
public void actionPerformed(ActionEvent ae){
        setVisible(false);
        new Login();

}
    public static void main(String args[]) {
        new Splash();
    }
}
