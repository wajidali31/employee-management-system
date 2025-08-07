import javax.swing.*;
import java.awt.*;
import com.toedter.calendar.JDateChooser;
import java.util.*;
import java.awt.event.*;


public class AddEmployee extends JFrame implements ActionListener {
 Random ran =new Random();
 int number= ran.nextInt(999999);
    JButton add, back;

    JTextField tfname,tffname,tfaddress,tfphone,tfcnic,tfemail,tfsalary,tfdesignation;
    JDateChooser dcdob;
    JComboBox cbeducation;


    AddEmployee(){

        getContentPane().setBackground(Color.white);
        setLayout(null);

        JLabel heading = new JLabel("Add Employee detail");
        heading.setBounds(320, 30, 500, 60);
        heading.setFont(new Font("Serif", Font.BOLD, 25));
        add(heading);

        JLabel labelname= new JLabel("Name");
        labelname.setBounds(50,150,150,30);
        labelname.setFont(new Font("Serif", Font.PLAIN, 20));
        add(labelname);


         tfname= new JTextField();
        tfname.setBounds(200,150,150,30);
        add(tfname);


        JLabel labelfname= new JLabel(" Father Name");
        labelfname.setBounds(400,150,150,30);
        labelfname.setFont(new Font("Serif", Font.PLAIN, 20));
        add(labelfname);


         tffname= new JTextField();
        tffname.setBounds(600,150,150,30);
        add(tffname);

        JLabel labeldob= new JLabel(" Date Of Birth");
        labeldob.setBounds(50,200,150,30);
        labeldob.setFont(new Font("Serif", Font.PLAIN, 20));
        add(labeldob);

         dcdob= new JDateChooser();
        dcdob.setBounds(200,200,150,30);
         add(dcdob);


        JLabel labelsalary= new JLabel(" Salary");
        labelsalary.setBounds(400,200,150,30);
        labelsalary.setFont(new Font("Serif", Font.PLAIN, 20));
        add(labelsalary);


        tfsalary= new JTextField();
        tfsalary.setBounds(600,200,150,30);
        add(tfsalary);

        JLabel labeladdress= new JLabel(" Address");
        labeladdress.setBounds(50,250,150,30);
        labeladdress.setFont(new Font("Serif", Font.PLAIN, 20));
        add(labeladdress);


         tfaddress= new JTextField();
        tfaddress.setBounds(200,250,150,30);
        add(tfaddress);


        JLabel labelphone= new JLabel(" Phone Number");
        labelphone.setBounds(400,250,150,30);
        labelphone.setFont(new Font("Serif", Font.PLAIN, 20));
        add(labelphone);


         tfphone= new JTextField();
        tfphone.setBounds(600,250,150,30);
        add(tfphone);


        JLabel labelemail= new JLabel(" Email");
        labelemail.setBounds(50,300,150,30);
        labelemail.setFont(new Font("Serif", Font.PLAIN, 20));
        add(labelemail);


        tfemail= new JTextField();
        tfemail.setBounds(200,300,150,30);
        add(tfemail);

        JLabel labeleducation = new JLabel("Higher Education");
        labeleducation.setBounds(400, 300, 150, 30);
        labeleducation.setFont(new Font("Serif", Font.PLAIN, 20));
        add(labeleducation);

        String courses[] = { "BS", "BA", "MS" }; // Corrected syntax for the array and removed the extra '=' sign.
        cbeducation = new JComboBox<>(courses);
        cbeducation.setBackground(Color.WHITE);
        cbeducation.setBounds(600, 300, 150, 30);
        add(cbeducation);

        JLabel labeldesignation= new JLabel(" Designation");
        labeldesignation.setBounds(50,350,150,30);
        labeldesignation.setFont(new Font("Serif", Font.PLAIN, 20));
        add(labeldesignation);

         tfdesignation = new JTextField();
        tfdesignation.setBounds(200, 350, 150, 30);
        add(tfdesignation);


        JLabel labelcnic= new JLabel(" CNIC");
        labelcnic.setBounds(400,350,150,30);
        labelcnic.setFont(new Font("Serif", Font.PLAIN, 20));
        add(labelcnic);


         tfcnic= new JTextField();
        tfcnic.setBounds(600,350,150,30);
        add(tfcnic);


       add= new JButton("Add Detail");
        add.setBounds(250,550,150,40);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        add(add);

         back= new JButton("Back");
        back.setBounds(450,550,150,40);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        add.addActionListener(this);
        add(back);

        setSize(900,700);
        setLocation(300,50);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == add ) {
            String name=tfname.getText();
            String fname= tffname.getText();
            String dob=((JTextField)dcdob.getDateEditor().getUiComponent()).getText();
            String salary=tfsalary.getText();
            String address= tfaddress.getText();
            String phone=tfphone.getText();
            String email= tfemail.getText();
            String education=(String) cbeducation.getSelectedItem();
            String cnic= tfcnic.getText();
            String designation= tfdesignation.getText();
try{
Conn conn= new Conn();
String query="insert into employee values('"+name+"', '"+fname+"','"+dob+"', '"+salary+"', '"+address+"','"+phone+"','"+email+"','"+education+"','"+designation+"','"+cnic+"');";
conn.s.executeUpdate(query);
JOptionPane.showMessageDialog(null,"details added successfully");
setVisible(false);
new Home();
}catch(Exception e){
    e.printStackTrace();
}


        } else {
            setVisible(false);
            new Home();
        }
    }

    public static void main(String args[]){

        new AddEmployee();
    }
}
