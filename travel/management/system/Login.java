package travel.management.system;

import javax.swing.*;  //ye java ka frame work h using swing
import javax.swing.border.*; 
import java.awt.*;  //it's also java frame work
import java.awt.event.*;// this is use to perform action by click on buttons
import java.sql.*;  // y java m sql query chalane k liye import krte hai

public class Login extends JFrame implements ActionListener{

    JTextField tfpassword, tfusername;
    JButton login, signup, passward;
    
    Login() {
        setSize(900, 400);
        setLocation(350, 200);
        setLayout(null);
        
        // Background color and gradient
        getContentPane().setBackground(new Color(230, 230, 250));
        
        JPanel p1 = new JPanel();
        p1.setBackground(new Color(60,60, 80)); // Deep blue
        p1.setBounds(0, 0, 400, 400);
        p1.setLayout(null);
        add(p1);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/login.png"));
        Image i2 = i1.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(100, 90, 200, 200);
        p1.add(image);
        
        JPanel p2 = new JPanel();
        p2.setLayout(null);
        p2.setBounds(400, 30, 450, 300);
        p2.setBackground(new Color(245, 245, 255)); // Light background for the form
        add(p2);
        
        // Username label
        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(60, 20, 100, 25);
        lblusername.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        lblusername.setForeground(new Color(25, 25, 112)); // Midnight blue
        p2.add(lblusername);
        
        // Username text field
        tfusername = new JTextField();
        tfusername.setBounds(60, 60, 300, 30);
        tfusername.setBorder(BorderFactory.createLineBorder(new Color(133, 193, 233), 2)); // Light blue border
        tfusername.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        tfusername.setBackground(new Color(245, 245, 255));
        p2.add(tfusername);
        
        // Password label
        JLabel lblpassword = new JLabel("Password");
        lblpassword.setBounds(60, 110, 100, 25);
        lblpassword.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        lblpassword.setForeground(new Color(25, 25, 112)); // Midnight blue
        p2.add(lblpassword);
        
        // Password text field
        tfpassword = new JTextField();
        tfpassword.setBounds(60, 150, 300, 30);
        tfpassword.setBorder(BorderFactory.createLineBorder(new Color(133, 193, 233), 2)); // Light blue border
        tfpassword.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        tfpassword.setBackground(new Color(245, 245, 255));
        p2.add(tfpassword);
        
        // Login button with better styling
        login = new JButton("Login");
        login.setBounds(60, 200, 130, 40);
        login.setBackground(new Color(70, 130, 180)); // Steel blue
        login.setForeground(Color.WHITE);
        login.setFont(new Font("Segoe UI", Font.BOLD, 16));
        login.setBorder(BorderFactory.createLineBorder(new Color(70, 130, 180)));
        login.addActionListener(this);
        p2.add(login);
        
        // Signup button
        signup = new JButton("Signup");
        signup.setBounds(230, 200, 130, 40);
        signup.setBackground(new Color(70, 130, 180)); // Steel blue
        signup.setForeground(Color.WHITE);
        signup.setFont(new Font("Segoe UI", Font.BOLD, 16));
        signup.setBorder(BorderFactory.createLineBorder(new Color(70, 130, 180)));
        signup.addActionListener(this);
        p2.add(signup);
        
        // Forgot password button
        passward = new JButton("Forget Password");
        passward.setBounds(130, 250, 130, 40);
        passward.setBackground(new Color(70, 130, 180)); // Steel blue
        passward.setForeground(Color.WHITE);
        passward.setFont(new Font("Segoe UI", Font.BOLD, 14));
        passward.setBorder(BorderFactory.createLineBorder(new Color(70, 130, 180)));
        passward.addActionListener(this);
        p2.add(passward);
        
        // Trouble in login message with a red color
        JLabel text = new JLabel("Trouble in login...");
        text.setBounds(300, 255, 150, 20);
        text.setForeground(Color.RED);
        p2.add(text);

        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == login){
          try{
              String username = tfusername.getText();
              String pass = tfpassword.getText();
              
              String query = "select * from account where username =  '"+username+"' AND password = '"+pass+"' ";
              conn c = new conn();
              ResultSet rs= c.s.executeQuery(query);
              if(rs.next()){
                  setVisible(false);
                  new Loading(username);
              }else {
                  JOptionPane.showMessageDialog(null, "Incorrect username or password");
              }
          }catch(Exception e){
              e.printStackTrace();
          }  
        }else if(ae.getSource() == signup){
            setVisible(false);
            new Signup();
        }else{
            setVisible(false);
            new ForgetPassword();
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
