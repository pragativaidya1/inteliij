package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MyFirstGuiPage  implements ActionListener {

        JFrame jFrame;
        JLabel jLabelname;
        JTextField jTextFieldname;
        JButton jButtonok, jButtonclear;
        Font font;

        public MyFirstGuiPage()
        {

            font = new Font("Aerial",Font.BOLD,20);

            jFrame = new JFrame();
            jFrame.setTitle("Binary Brains");
            jFrame.setBounds(10,20,500,500);

            jLabelname = new JLabel();
            jLabelname.setText("Enter name :" );
            jLabelname.setBounds(20,20,150,30);
            jLabelname.setFont(font);

            jTextFieldname = new JTextField();
            jTextFieldname.setBounds(190,20,150,30);
            jTextFieldname.setFont(font);

            jButtonok = new JButton();
            jButtonok.setText("OK");
            jButtonok.setBounds(20,70,100,30);
            jButtonok.setFont(font);

            jButtonclear = new JButton();
            jButtonclear.setText("Clear");
            jButtonclear.setBounds(190,70,100,30);
            jButtonclear.setFont(font);


            jFrame.add(jLabelname);
            jFrame.add(jTextFieldname);
            jFrame.add(jButtonok);
            jFrame.add(jButtonclear);

            jButtonok.addActionListener(this);
            jButtonclear.addActionListener(this);

            jFrame.setLayout(null);
            jFrame.setVisible(true);

        }

        @Override
        public void actionPerformed(ActionEvent e) {
            try
            {
                if(e.getSource() == jButtonok)
                {
                    jTextFieldname.setText("Binary Brains");
                }
                else if(e.getSource() == jButtonclear)
                {
                    jTextFieldname.setText("");
                }



            }
            catch (Exception ex)
            {
                ex.printStackTrace();
            }


        }
    }



