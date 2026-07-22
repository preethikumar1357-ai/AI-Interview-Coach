package ui;

import javax.swing.*;

public class CategoryForm extends JFrame {

    JComboBox<String> categoryBox;
    JButton btnStart;

    public CategoryForm() {

        setTitle("Select Interview Category");
        setSize(400,250);
        setLayout(null);

        JLabel lbl = new JLabel("Choose Category");
        lbl.setBounds(120,40,150,30);
        add(lbl);

        categoryBox = new JComboBox<>();

        categoryBox.addItem("Java");
        categoryBox.addItem("HR");

        categoryBox.setBounds(100,80,180,30);
        add(categoryBox);

        btnStart = new JButton("Start Interview");
        btnStart.setBounds(110,140,150,35);
        add(btnStart);

        btnStart.addActionListener(e -> {

            String category =
                    categoryBox.getSelectedItem().toString();

            dispose();
            new InterviewForm();

        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}