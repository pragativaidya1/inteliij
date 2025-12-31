package guicolor_pkg;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ColorAndStyleForm {

        private JFrame frame;
        private JTextField textField;

        public ColorAndStyleForm() {
            frame = new JFrame("Color and Style Form");
            frame.setSize(300, 200);
            frame.setLayout(new BorderLayout());

            // North Panel
            JPanel northPanel = new JPanel();
            textField = new JTextField("Hello Pragati Welcome in Binanry Brains Class!", 20);
            northPanel.add(textField);
            frame.add(northPanel, BorderLayout.NORTH);

            // Center Panel
            JPanel centerPanel = new JPanel();
            centerPanel.setLayout(new GridLayout(2, 2));

            JRadioButton redButton = new JRadioButton("Red");
            JRadioButton blueButton = new JRadioButton("Blue");
            JRadioButton greenButton = new JRadioButton("Green");
            JRadioButton yellowButton = new JRadioButton("Yellow");

            ButtonGroup group = new ButtonGroup();
            group.add(redButton);
            group.add(blueButton);
            group.add(greenButton);
            group.add(yellowButton);

            centerPanel.add(redButton);
            centerPanel.add(blueButton);
            centerPanel.add(greenButton);
            centerPanel.add(yellowButton);

            frame.add(centerPanel, BorderLayout.CENTER);

            // East Panel
            JPanel eastPanel = new JPanel();
            eastPanel.setLayout(new GridLayout(2, 1));

            JCheckBox boldCheckBox = new JCheckBox("Bold");
            JCheckBox italicCheckBox = new JCheckBox("Italic");

            eastPanel.add(boldCheckBox);
            eastPanel.add(italicCheckBox);

            frame.add(eastPanel, BorderLayout.EAST);

            // South Panel
            JPanel southPanel = new JPanel();
            JButton okButton = new JButton("OK");
            okButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    Color color = null;
                    if (redButton.isSelected()) color = Color.RED;
                    else if (blueButton.isSelected()) color = Color.BLUE;
                    else if (greenButton.isSelected()) color = Color.GREEN;
                    else if (yellowButton.isSelected()) color = Color.YELLOW;

                    int style = 0;
                    if (boldCheckBox.isSelected()) style |= Font.BOLD;
                    if (italicCheckBox.isSelected()) style |= Font.ITALIC;

                    textField.setForeground(color);
                    textField.setFont(new Font("Arial", style, 14));
                }
            });
            southPanel.add(okButton);
            frame.add(southPanel, BorderLayout.SOUTH);

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        }


    }
