package ui;

import database.DBConnection;

import javax.swing.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegisterForm extends JFrame {

    JTextField txtName;
    JTextField txtEmail;
    JPasswordField txtPassword;
    JButton btnRegister;

    public RegisterForm() {

        setTitle("AI Interview Coach - Registration");
        setSize(400,300);
        setLayout(null);

        JLabel lblName = new JLabel("Name");
        lblName.setBounds(50,50,100,30);
        add(lblName);

        txtName = new JTextField();
        txtName.setBounds(150,50,180,30);
        add(txtName);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(50,100,100,30);
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(150,100,180,30);
        add(txtEmail);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setBounds(50,150,100,30);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(150,150,180,30);
        add(txtPassword);

        btnRegister = new JButton("Register");
        btnRegister.setBounds(130,210,120,35);
        add(btnRegister);

        btnRegister.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                registerUser();

            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void registerUser() {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO users(name,email,password) VALUES(?,?,?)");

            ps.setString(1, txtName.getText());
            ps.setString(2, txtEmail.getText());
            ps.setString(3,
                    String.valueOf(txtPassword.getPassword()));

            int result = ps.executeUpdate();

            if(result > 0) {

                JOptionPane.showMessageDialog(
                        null,
                        "Registration Successful");

                dispose(); // Close Register Form

                new LoginForm(); // Open Login Form
            }

        } catch(Exception ex) {

            ex.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "Registration Failed");

        }
    }

    public static void main(String[] args) {

        new RegisterForm();

    }
}