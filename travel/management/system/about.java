package travel.management.system;

import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

public class about extends JFrame implements ActionListener{
    
    about(){
        setBounds(600,200,500,550);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        JLabel l1 = new JLabel("ABOUT");
        l1.setBounds(200,10,100,40);
        l1.setForeground(Color.RED);
        l1.setFont(new Font("Tahoma",Font.PLAIN,20));
        add(l1);
        
        String s = "The Tourism Management System is a Javabased desktop application designed to streamline and automate key functions within the tourism industry such as booking travel packages "
                + "hotel reservations and managing customer data Built using Java SE  with a Swingbased GUI and backed by a MySQL database the system offers a userfriendly secure and efficient "
                + "InTerface For both tourists and administrators Core features include user registration and login "
                + "CRUD operations on customer profiles hotel and Package bookings cancellation capabilities and an administrator dashboard For centralized control "
                + "The system ensures data integrity through the use of stored procedures and triggers While supporting multiuser access with rolebased privileges "
                + "Testing confirms that essential operations like login insertion deletion and updates function correctly with appropriate validation prompts "
                + "Future enhancements aim to integrate online payment gateways enable realtime availability checks through "
                + "APIs and develop responsive web and mobile interfaces using technologies like React "
                + "The project also references a range of educational resources including tutorials from W3Schools "
                + "JavaTpoint Codecademy and YouTube to guide development and troubleshooting efforts";
        
        TextArea area = new TextArea(s,10,40,Scrollbar.VERTICAL);
        area.setEditable(false);
        area.setBounds(20,100,450,300);
        add(area);
        
        JButton back = new JButton("back");
        back.setBounds(200,420,100,25);
        back.addActionListener(this);
        add(back);
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent e){
        setVisible(false);
    }
    
    public static void main(String[] args){
        new about();
    }
}
