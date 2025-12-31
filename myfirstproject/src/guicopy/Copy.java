package guicopy;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Copy implements ActionListener {
    JFrame jFrame;
    JLabel jLabelname;
    JTextField jTextFieldname;
    JButton jButtoncopy, jButtonclear;
    Font font;

    public Copy() {
        font = new Font("Arial", Font.BOLD, 20);

        jFrame = new JFrame();
        jFrame.setTitle("Binary Brains");
        jFrame.setBounds(10, 20, 500, 500);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        jLabelname = new JLabel("Hello Pragati");
        jLabelname.setBounds(20, 20, 150, 30);
        jLabelname.setFont(font);

        jTextFieldname = new JTextField();
        jTextFieldname.setBounds(190, 20, 200, 30);
        jTextFieldname.setFont(font);

        jButtoncopy = new JButton("Copy");
        jButtoncopy.setBounds(20, 70, 120, 30);
        jButtoncopy.setFont(font);

        jButtonclear = new JButton("Clear");
        jButtonclear.setBounds(190, 70, 120, 30);
        jButtonclear.setFont(font);

        // Add components to frame
        jFrame.add(jLabelname);
        jFrame.add(jTextFieldname);
        jFrame.add(jButtoncopy);
        jFrame.add(jButtonclear);

        // Add action listeners
        jButtoncopy.addActionListener(this);
        jButtonclear.addActionListener(this);

        jFrame.setLayout(null);
        jFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == jButtoncopy) {
            // Copy label text into text field
            String labelText = jLabelname.getText();
            jTextFieldname.setText(labelText);
        } else if (e.getSource() == jButtonclear) {
            // Clear the text field
            jTextFieldname.setText("");
        }
    }
}