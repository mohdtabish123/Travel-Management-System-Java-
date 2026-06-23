package travel.management.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Signup extends JFrame implements ActionListener {

    JButton create, back;
    JTextField tfname, tfusername, tfAnswer;
    JPasswordField tfPassword;
    Choice security;

    Signup() {
        setTitle("Signup - Travel Management System");
        setBounds(250, 200, 950, 400);
        setLayout(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Left Panel with Gradient Background
        JPanel p1 = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                Color color1 = new Color(58, 123, 213);
                Color color2 = new Color(0, 210, 255);
                GradientPaint gp = new GradientPaint(0, 0, color1, 500, 400, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        p1.setBounds(0, 0, 500, 400);
        p1.setLayout(null);
        add(p1);

        Font labelFont = new Font("Segoe UI", Font.BOLD, 15);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);

        JLabel lblusername = new JLabel("Username");
        lblusername.setFont(labelFont);
        lblusername.setForeground(Color.WHITE);
        lblusername.setBounds(50, 20, 150, 25);
        p1.add(lblusername);

        tfusername = new JTextField();
        tfusername.setBounds(190, 20, 220, 30);
        tfusername.setFont(fieldFont);
        tfusername.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));
        p1.add(tfusername);

        JLabel lblname = new JLabel("Name");
        lblname.setFont(labelFont);
        lblname.setForeground(Color.WHITE);
        lblname.setBounds(50, 60, 150, 25);
        p1.add(lblname);

        tfname = new JTextField();
        tfname.setBounds(190, 60, 220, 30);
        tfname.setFont(fieldFont);
        tfname.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));
        p1.add(tfname);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(labelFont);
        lblPassword.setForeground(Color.WHITE);
        lblPassword.setBounds(50, 100, 150, 25);
        p1.add(lblPassword);

        tfPassword = new JPasswordField();
        tfPassword.setBounds(190, 100, 220, 30);
        tfPassword.setFont(fieldFont);
        tfPassword.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));
        p1.add(tfPassword);

        JLabel lblSecurity = new JLabel("Security Question");
        lblSecurity.setFont(labelFont);
        lblSecurity.setForeground(Color.WHITE);
        lblSecurity.setBounds(50, 140, 150, 25);
        p1.add(lblSecurity);

        security = new Choice();
        security.setFont(fieldFont);
        security.add("Fav character from The Boys");
        security.add("Captain America or Thor");
        security.add("Your fav Marvel character");
        security.add("Your lucky number");
        security.add("Your childhood superhero");
        security.setBounds(190, 140, 220, 30);
        p1.add(security);

        JLabel lblAnswer = new JLabel("Answer");
        lblAnswer.setFont(labelFont);
        lblAnswer.setForeground(Color.WHITE);
        lblAnswer.setBounds(50, 180, 125, 25);
        p1.add(lblAnswer);

        tfAnswer = new JTextField();
        tfAnswer.setBounds(190, 180, 200, 30);
        tfAnswer.setFont(fieldFont);
        tfAnswer.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));
        p1.add(tfAnswer);

        create = new JButton("Create");
        styleButton(create);
        create.setBounds(80, 250, 120, 35);
        create.addActionListener(this);
        p1.add(create);

        back = new JButton("Back");
        styleButton(back);
        back.setBounds(240, 250, 120, 35);
        back.addActionListener(this);
        p1.add(back);

        // Right Panel (Image)
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/signup.jpg"));
        Image i2 = i1.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(580, 50, 300, 300);
        add(image);

        setVisible(true);
    }

    // Button styling
    private void styleButton(JButton btn) {
        btn.setBackground(Color.WHITE);
        btn.setForeground(new Color(58, 123, 213));
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(new Color(58, 123, 213), 2));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(new Color(58, 123, 213));
                btn.setForeground(Color.WHITE);
            }

            public void mouseExited(MouseEvent e) {
                btn.setBackground(Color.WHITE);
                btn.setForeground(new Color(58, 123, 213));
            }
        });
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == create) {
            String username = tfusername.getText();
            String name = tfname.getText();
            String password = String.valueOf(tfPassword.getPassword());
            String question = security.getSelectedItem();
            String answer = tfAnswer.getText();

            String query = "insert into account values('" + username + "','" + name + "','" + password + "','" + question + "','" + answer + "')";
            try {
                conn c = new conn();
                c.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "Account Created Successfully");

                setVisible(false);
                new Login();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
            new Login();
        }
    }

    public static void main(String[] args) {
        new Signup();
    }
}
