package ui;

import database.DBConnection;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginForm extends JFrame {

    JTextField txtEmail;
    JPasswordField txtPassword;
    JButton btnLogin;

    public LoginForm() {

        setTitle("AI Interview Coach - Login");
        setSize(400,250);
        setLayout(null);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(50,50,100,30);
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(150,50,180,30);
        add(txtEmail);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setBounds(50,100,100,30);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(150,100,180,30);
        add(txtPassword);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(140,160,100,35);
        add(btnLogin);

        btnLogin.addActionListener(e -> loginUser());

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void loginUser() {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM users WHERE email=? AND password=?");

            ps.setString(1, txtEmail.getText());
            ps.setString(2,
                    String.valueOf(txtPassword.getPassword()));

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                JOptionPane.showMessageDialog(
                        null,
                        "Login Successful");

                dispose();

                new CategoryForm();

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Invalid Email or Password");

            }

        } catch(Exception ex) {

            ex.printStackTrace();

        }
    }

    public static void main(String[] args) {

        new LoginForm();

    }
}