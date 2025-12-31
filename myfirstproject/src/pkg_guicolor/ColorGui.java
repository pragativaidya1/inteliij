package pkg_guicolor;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ColorGui implements ActionListener {
    JFrame jFrame;
    JTextField t1;
    JButton jButtonOK;
    JCheckBox Bold, Italic;
    JRadioButton Red, Orange, Yellow, Green,Blue;//instance variable
    Font font;

    public ColorGui() {

        font = new Font("Aerial", Font.BOLD, 20);

        jFrame = new JFrame();
        jFrame.setTitle("Binary Brains");
        jFrame.setBounds(10, 20, 500, 500);


        t1 = new JTextField();
        t1.setText("Welcome To Binary Brains");
        t1.setBounds(500, 50, 290, 30);
        jFrame.add(t1);

        jButtonOK = new JButton();
        jButtonOK.setText("OK");
        jButtonOK.setBounds(500, 250, 100, 30);
        jButtonOK.setFont(font);
        jFrame.add(jButtonOK);
        jButtonOK.addActionListener(this);

        Bold = new JCheckBox("Bold");
        Bold.setBounds(450, 190, 100, 20);
        Italic = new JCheckBox("Italic");
        Italic.setBounds(550, 190, 100, 20);

        jFrame.add(Bold);
        jFrame.add(Italic);


        Red = new JRadioButton("Red");
        Red.setBounds(460, 130, 70, 20);

        Orange = new JRadioButton("Orange");
        Orange.setBounds(540, 130, 90, 20);

        Yellow = new JRadioButton("Yellow");
        Yellow.setBounds(630, 130, 110, 20);

        Green = new JRadioButton("Green");
        Green.setBounds(730, 130, 130, 20);

        Blue= new JRadioButton("Blue");
        Blue.setBounds(840, 130, 150, 20);

        ButtonGroup colorGroup = new ButtonGroup();
        colorGroup.add(Red);
        colorGroup.add(Orange);
        colorGroup.add(Yellow);
        colorGroup.add(Green);
        colorGroup.add(Blue);
        jFrame.add(Red);
        jFrame.add(Orange);
        jFrame.add(Yellow);
        jFrame.add(Green);
        jFrame.add(Blue);


        jFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);

        jFrame.setLayout(null);
        jFrame.setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            int style = Font.PLAIN;
            if (Bold.isSelected() && Italic.isSelected()) {
                style = Font.BOLD | Font.ITALIC;
            } else if (Bold.isSelected()) {
                style = Font.BOLD;
            } else if (Italic.isSelected()) {
                style = Font.ITALIC;
            }

            // Set the font
            Font updatedFont = new Font("Arial", style, 20);
            t1.setFont(updatedFont);

            // Set the color use setForeground for color change and set.
            if (Red.isSelected()) {
                t1.setForeground(Color.RED);
            } else if (Orange.isSelected()) {
                t1.setForeground(Color.ORANGE);
            } else if (Yellow.isSelected()) {
                t1.setForeground(Color.YELLOW);
            }else if (Green.isSelected()) {
                t1.setForeground(Color.GREEN);
            } else if (Blue.isSelected()) {
                    t1.setForeground(Color.BLUE);

                }
        } catch (Exception ex) {
            ex.printStackTrace();

        }
    }
}


