package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class viewCostumer extends JFrame implements ActionListener {

    JButton back;
    String username;

    public viewCostumer(String username) {
        this.username = username;

        setTitle("Customer Details");
        //setSize(900 ,650);
        setBounds(550, 200, 1000, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main panel with scroll
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(230, 230, 250)); // Lavender

        // Header
        JLabel heading = new JLabel("Customer Details", JLabel.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 26));
        heading.setForeground(Color.WHITE);
        heading.setOpaque(true);
        heading.setBackground(new Color(70, 130, 180));
        heading.setPreferredSize(new Dimension(870, 50));
        mainPanel.add(heading, BorderLayout.NORTH);

        // Content panel inside scroll
        JPanel content = new JPanel(new GridBagLayout());
        content.setBackground(new Color(230, 230, 250));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 20, 10, 20);
        gbc.anchor = GridBagConstraints.WEST;

        Font labelFont = new Font("Segoe UI", Font.PLAIN, 15);
        Color labelColor = new Color(25, 25, 112); // Midnight Blue
        Color fieldColor = new Color(245, 245, 255); // Lavender White

        String[] labels = { "Username", "Id", "Number", "Name", "Gender", "Country", "Address", "Phone", "Email" };
        JLabel[] fields = new JLabel[labels.length];

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0;
            gbc.gridy = i;

            JLabel lbl = new JLabel(labels[i] + ": ");
            lbl.setFont(labelFont);
            lbl.setForeground(labelColor);
            content.add(lbl, gbc);

            gbc.gridx = 1;
            fields[i] = new JLabel();
            fields[i].setFont(labelFont);
            fields[i].setOpaque(true);
            fields[i].setBackground(fieldColor);
            fields[i].setPreferredSize(new Dimension(250, 25));
            fields[i].setBorder(BorderFactory.createLineBorder(Color.GRAY));
            content.add(fields[i], gbc);
        }

        // Back button
        back = new JButton("Back");
        back.setBackground(new Color(70, 130, 180));
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Segoe UI", Font.BOLD, 14));
        back.addActionListener(this);

        gbc.gridx = 1;
        gbc.gridy = labels.length;
        content.add(back, gbc);

        // Image (optional decorative)
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icons/viewall.jpg"));
        Image scaledImage = icon.getImage().getScaledInstance(800, 200, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(scaledImage));

        gbc.gridx = 0;
        gbc.gridy = labels.length + 1;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        content.add(imageLabel, gbc);

        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        mainPanel.add(scrollPane, BorderLayout.CENTER);
        add(mainPanel);

        // Fetch data
        try {
            conn c = new conn();
            String query = "SELECT * FROM costumer WHERE username = '" + username + "'";
            ResultSet rs = c.s.executeQuery(query);
            if (rs.next()) {
                fields[0].setText(rs.getString("username"));
                fields[1].setText(rs.getString("id"));
                fields[2].setText(rs.getString("number"));
                fields[3].setText(rs.getString("name"));
                fields[4].setText(rs.getString("gender"));
                fields[5].setText(rs.getString("country"));
                fields[6].setText(rs.getString("address"));
                fields[7].setText(rs.getString("phone"));
                fields[8].setText(rs.getString("email"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
    }

    public static void main(String[] args) {
        new viewCostumer("mdmurtaza");
    }
}
