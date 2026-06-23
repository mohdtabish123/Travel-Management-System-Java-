package travel.management.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class dashboard extends JFrame implements ActionListener {

    String username;
    JButton addPersonalDetails, viewPersonalDetails, updatePersonalDetails, checkPackages, bookPackages, bookHotels, viewPackages, viewHotels, destination, viewBookedHotel, payment, calculator, notepad, about, deletePersonalDetails, logout;

    dashboard(String username) {
        this.username = username;
        //setBounds(0,0,1600,1000);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(null);

        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBackground(new Color(0, 0, 102));
        p1.setBounds(0, 0, 1600, 65);
        add(p1);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/dashboard.png"));
        Image i2 = i1.getImage().getScaledInstance(70, 70, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel icon = new JLabel(i3);
        icon.setBounds(5, 0, 70, 70);
        p1.add(icon);

        JLabel heading = new JLabel("DASHBOARD");
        heading.setBounds(80, 10, 300, 40);
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("tahoma", Font.BOLD, 30));
        p1.add(heading);

        JPanel p2 = new JPanel();
        p2.setLayout(null);
        p2.setBackground(new Color(0, 0, 102));
        p2.setBounds(0, 65, 300, 900);
        add(p2);

        addPersonalDetails = new JButton("Add Personal Details");
        addPersonalDetails.setBounds(0, 0, 300, 48);
        addPersonalDetails.setBackground(new Color(0, 0, 102));
        addPersonalDetails.setForeground(Color.WHITE);
        addPersonalDetails.setFont(new Font("tahuma", Font.PLAIN, 20));
        addPersonalDetails.setMargin(new Insets(0, 0, 0, 60));
        addPersonalDetails.addActionListener(this);
        p2.add(addPersonalDetails);

        logout = new JButton("Logout");
        logout.setBounds(1300, 15, 150, 35);  // Adjust position and size
        logout.setBackground(Color.RED);
        logout.setForeground(Color.WHITE);
        logout.setFont(new Font("Tahoma", Font.BOLD, 16));
        logout.addActionListener(this);
        p1.add(logout);  // Add to top panel

        updatePersonalDetails = new JButton("Update Personal Details");
        updatePersonalDetails.setBounds(0, 50, 300, 48);
        updatePersonalDetails.setBackground(new Color(0, 0, 102));
        updatePersonalDetails.setForeground(Color.WHITE);
        updatePersonalDetails.setFont(new Font("tahuma", Font.PLAIN, 20));
        updatePersonalDetails.setMargin(new Insets(0, 0, 0, 30));
        updatePersonalDetails.addActionListener(this);
        p2.add(updatePersonalDetails);

        viewPersonalDetails = new JButton("View Personal Details");
        viewPersonalDetails.setBounds(0, 100, 300, 48);
        viewPersonalDetails.setBackground(new Color(0, 0, 102));
        viewPersonalDetails.setForeground(Color.WHITE);
        viewPersonalDetails.setFont(new Font("tahuma", Font.PLAIN, 20));
        viewPersonalDetails.setMargin(new Insets(0, 0, 0, 48));
        viewPersonalDetails.addActionListener(this);
        p2.add(viewPersonalDetails);

        deletePersonalDetails = new JButton("Delete Personal Details");
        deletePersonalDetails.setBounds(0, 150, 300, 48);
        deletePersonalDetails.setBackground(new Color(0, 0, 102));
        deletePersonalDetails.setForeground(Color.WHITE);
        deletePersonalDetails.setFont(new Font("tahuma", Font.PLAIN, 20));
        deletePersonalDetails.setMargin(new Insets(0, 0, 0, 40));
        deletePersonalDetails.addActionListener(this);
        p2.add(deletePersonalDetails);

        checkPackages = new JButton("Check Pacakages");
        checkPackages.setBounds(0, 200, 300, 48);
        checkPackages.setBackground(new Color(0, 0, 102));
        checkPackages.setForeground(Color.WHITE);
        checkPackages.setFont(new Font("tahuma", Font.PLAIN, 20));
        checkPackages.setMargin(new Insets(0, 0, 0, 85));
        checkPackages.addActionListener(this);
        p2.add(checkPackages);

        bookPackages = new JButton("Book Pacakages");
        bookPackages.setBounds(0, 250, 300, 48);
        bookPackages.setBackground(new Color(0, 0, 102));
        bookPackages.setForeground(Color.WHITE);
        bookPackages.setFont(new Font("tahuma", Font.PLAIN, 20));
        bookPackages.setMargin(new Insets(0, 0, 0, 95));
        bookPackages.addActionListener(this);
        p2.add(bookPackages);

        viewPackages = new JButton("View Booked Pacakages");
        viewPackages.setBounds(0, 300, 300, 48);
        viewPackages.setBackground(new Color(0, 0, 102));
        viewPackages.setForeground(Color.WHITE);
        viewPackages.setFont(new Font("tahuma", Font.PLAIN, 20));
        viewPackages.setMargin(new Insets(0, 0, 0, 20));
        viewPackages.addActionListener(this);
        p2.add(viewPackages);

        viewHotels = new JButton("View Hotels");
        viewHotels.setBounds(0, 350, 300, 48);
        viewHotels.setBackground(new Color(0, 0, 102));
        viewHotels.setForeground(Color.WHITE);
        viewHotels.setFont(new Font("tahuma", Font.PLAIN, 20));
        viewHotels.setMargin(new Insets(0, 0, 0, 138));
        viewHotels.addActionListener(this);
        p2.add(viewHotels);

        bookHotels = new JButton("Book Hotels");
        bookHotels.setBounds(0, 400, 300, 48);
        bookHotels.setBackground(new Color(0, 0, 102));
        bookHotels.setForeground(Color.WHITE);
        bookHotels.setFont(new Font("tahuma", Font.PLAIN, 20));
        bookHotels.setMargin(new Insets(0, 0, 0, 138));
        bookHotels.addActionListener(this);
        p2.add(bookHotels);

        viewBookedHotel = new JButton("View Booked Hotels");
        viewBookedHotel.setBounds(0, 450, 300, 48);
        viewBookedHotel.setBackground(new Color(0, 0, 102));
        viewBookedHotel.setForeground(Color.WHITE);
        viewBookedHotel.setFont(new Font("tahuma", Font.PLAIN, 20));
        viewBookedHotel.setMargin(new Insets(0, 0, 0, 65));
        viewBookedHotel.addActionListener(this);
        p2.add(viewBookedHotel);

        destination = new JButton("Destination");
        destination.setBounds(0, 500, 300, 48);
        destination.setBackground(new Color(0, 0, 102));
        destination.setForeground(Color.WHITE);
        destination.setFont(new Font("tahuma", Font.PLAIN, 20));
        destination.setMargin(new Insets(0, 0, 0, 145));
        destination.addActionListener(this);
        p2.add(destination);

        payment = new JButton("Payment");
        payment.setBounds(0, 550, 300, 48);
        payment.setBackground(new Color(0, 0, 102));
        payment.setForeground(Color.WHITE);
        payment.setFont(new Font("tahuma", Font.PLAIN, 20));
        payment.setMargin(new Insets(0, 0, 0, 165));
        payment.addActionListener(this);
        p2.add(payment);

        about = new JButton("About");
        //about.setBounds(0,700,300,48);
        about.setBounds(0, 600, 300, 46);
        about.setBackground(new Color(0, 0, 102));
        about.setForeground(Color.WHITE);
        about.setFont(new Font("tahuma", Font.PLAIN, 20));
        about.setMargin(new Insets(0, 0, 0, 180));
        about.addActionListener(this);
        p2.add(about);

        notepad = new JButton("Notepad");
        notepad.setBounds(0, 648, 300, 40);
        notepad.setBackground(new Color(0, 0, 102));
        notepad.setForeground(Color.WHITE);
        notepad.setFont(new Font("tahuma", Font.PLAIN, 20));
        notepad.setMargin(new Insets(0, 0, 0, 170));
        notepad.addActionListener(this);
        p2.add(notepad);

        calculator = new JButton("Calculator");
        //calculator.setBounds(0,600,300,48);
        calculator.setBounds(0, 690, 300, 40);
        calculator.setBackground(new Color(0, 0, 102));
        calculator.setForeground(Color.WHITE);
        calculator.setFont(new Font("tahuma", Font.PLAIN, 20));
        calculator.setMargin(new Insets(0, 0, 0, 160));
        calculator.addActionListener(this);
        p2.add(calculator);

        ImageIcon i4 = new ImageIcon(ClassLoader.getSystemResource("icons/home.jpg"));
        Image i5 = i4.getImage().getScaledInstance(1650, 1000, Image.SCALE_DEFAULT);
        ImageIcon i6 = new ImageIcon(i5);
        JLabel image = new JLabel(i6);
        image.setBounds(130, 0, 1650, 1000);
        add(image);

        JLabel text = new JLabel("Wonderway ....Explore the World, Your Way");
        text.setBounds(400, 70, 1000, 70);
        text.setForeground(Color.BLACK);
        text.setFont(new Font("Timenewroman", Font.PLAIN, 40));
        image.add(text);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == addPersonalDetails) {
            new addCostumer(username);
        } else if (ae.getSource() == viewPersonalDetails) {
            new viewCostumer(username);
        } else if (ae.getSource() == updatePersonalDetails) {
            new updateCostumer(username);
        } else if (ae.getSource() == checkPackages) {
            new checkPackage();
        } else if (ae.getSource() == bookPackages) {
            new bookPackage(username);
        } else if (ae.getSource() == viewPackages) {
            new viewPackage(username);
        } else if (ae.getSource() == viewHotels) {
            new checkHotels();
        } else if (ae.getSource() == destination) {
            new Destinations();
        } else if (ae.getSource() == bookHotels) {
            new bookHotel(username);
        } else if (ae.getSource() == viewBookedHotel) {
            new viewBookedHotel(username);
        } else if (ae.getSource() == payment) {
            new payment();
        } else if (ae.getSource() == calculator) {
            try {
                Runtime.getRuntime().exec("calc.exe");
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == notepad) {
            try {
                Runtime.getRuntime().exec("notepad.exe");
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == about) {
            new about();
        } else if (ae.getSource() == deletePersonalDetails) {
            new deleteDetails(username);
        } else if (ae.getSource() == logout) {
            setVisible(false);
            new Login();
        }

    }

    public static void main(String[] args) {
        new dashboard("");
    }
}
