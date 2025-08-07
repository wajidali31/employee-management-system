import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;
import net.proteanit.sql.DbUtils;

public class ViewEmployee extends JFrame {
    JTable table;
    ViewEmployee(){

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        table= new JTable();
        try{
            Conn c= new Conn();
            ResultSet rs=c.s.executeQuery("select * from employee");
            table.setModel(DbUtils.resultSetToTableModel(rs));

        } catch (Exception e) {
           e.printStackTrace();
        }
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0,100,900,600);
        add(jsp);
        setSize(900,700);
        setLocation(300,100);
        setVisible(true);

    }


    public static void main(String args[]){
        new ViewEmployee();


    }
}
