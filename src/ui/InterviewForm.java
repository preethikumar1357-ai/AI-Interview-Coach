package ui;

import database.DBConnection;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class InterviewForm extends JFrame {

    JLabel lblQuestion;
    JTextArea txtAnswer;
    JButton btnSubmit;

    String currentQuestion = "";

    int currentId = 1;
    int totalQuestions = 0;

    public InterviewForm() {

        setTitle("AI Interview Coach");
        setSize(600,450);
        setLayout(null);

        lblQuestion = new JLabel();
        lblQuestion.setBounds(50,30,500,30);
        add(lblQuestion);

        txtAnswer = new JTextArea();

        JScrollPane scroll =
                new JScrollPane(txtAnswer);

        scroll.setBounds(50,80,500,180);
        add(scroll);

        btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(220,300,120,40);
        add(btnSubmit);

        getTotalQuestions();
        loadQuestion();

        btnSubmit.addActionListener(e -> {

            saveAnswer();

        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void getTotalQuestions() {

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "SELECT COUNT(*) FROM questions");

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                totalQuestions =
                        rs.getInt(1);

            }

        } catch(Exception e) {

            e.printStackTrace();

        }
    }

    private void loadQuestion() {

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "SELECT question FROM questions WHERE id=?");

            ps.setInt(1, currentId);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                currentQuestion =
                        rs.getString("question");

                lblQuestion.setText(currentQuestion);

            }

        } catch(Exception e) {

            e.printStackTrace();

        }
    }

    private void saveAnswer() {

        try {

            String answer =
                    txtAnswer.getText();

            int score =
                    evaluateAnswer(answer);

            String feedback =
                    generateFeedback(score);

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "INSERT INTO results(question,answer,score,feedback) VALUES(?,?,?,?)");

            ps.setString(1, currentQuestion);
            ps.setString(2, answer);
            ps.setInt(3, score);
            ps.setString(4, feedback);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    null,
                    "Score : " + score +
                    "\nFeedback : " + feedback);

            currentId++;

            txtAnswer.setText("");

            if(currentId <= totalQuestions) {

                loadQuestion();

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Interview Completed");

                dispose();
            }

        } catch(Exception e) {

            e.printStackTrace();

        }
    }

    private int evaluateAnswer(String answer) {

        if(answer.length() > 100)
            return 9;

        if(answer.length() > 50)
            return 7;

        return 5;
    }

    private String generateFeedback(int score) {

        if(score >= 8)
            return "Excellent Answer";

        if(score >= 6)
            return "Good Answer";

        return "Needs Improvement";
    }

    public static void main(String[] args) {

        new InterviewForm();

    }
}