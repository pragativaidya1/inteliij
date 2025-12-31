package NewGuiiDb_pack;

import javax.swing.*;
import java.awt.*;

public class Database {


    JFrame jFrame;
    JLabel jlabelid,jLabelname,jLabelsalry,
            jLabeldesignation,jLabelexperience;
    JTextField jTextFieldid,jTextFieldname,jTextFieldsalry,
            jTextFielddesignation,jTextFieldexperiece;
    JButton jButtonFirst,jButtonNext,
            jButtonPrevious,
            jButtonLast,jButtonNew,
            jButtonUpdate,jButtonDelete, jButtonInsert;

    Font font;

    public Database()
    {

        font = new Font("Aerial",Font.BOLD,20);

        jFrame = new JFrame();
        jFrame.setTitle("Binary Brains");
        jFrame.getContentPane().setBackground(Color.pink);
        jFrame.setBounds(10,20,600,800);

        jlabelid= new JLabel();
        jlabelid.setText("Employee id:" );
        jlabelid.setBounds(20,20,200,30);
        jlabelid.setFont(font);

        jTextFieldid = new JTextField();
        jTextFieldid.setBounds(190,20,150,30);
        jTextFieldid.setFont(font);


        jLabelname= new JLabel();
        jLabelname.setText("Employee name:" );
        jLabelname.setBounds(20,60,200,30);
        jLabelname.setFont(font);

        jTextFieldname = new JTextField();
        jTextFieldname.setBounds(190,60,150,30);
        jTextFieldname.setFont(font);

        jLabelsalry= new JLabel();
        jLabelsalry.setText("Employee salary:" );
        jLabelsalry.setBounds(20,100,200,30);
        jLabelsalry.setFont(font);

        jTextFieldsalry = new JTextField();
        jTextFieldsalry.setBounds(190,100,150,30);
        jTextFieldsalry.setFont(font);

        jLabeldesignation= new JLabel();
        jLabeldesignation.setText("Employee designation:" );
        jLabeldesignation.setBounds(20,140,200,30);
        jLabeldesignation.setFont(font);

        jTextFielddesignation = new JTextField();
        jTextFielddesignation.setBounds(220,140,150,30);
        jTextFielddesignation.setFont(font);

        jLabelexperience= new JLabel();
        jLabelexperience.setText("Employee experience:" );
        jLabelexperience.setBounds(20,180,200,30);
        jLabelexperience.setFont(font);

        jTextFieldexperiece = new JTextField();
        jTextFieldexperiece.setBounds(220,180,150,30);
        jTextFieldexperiece.setFont(font);


        jButtonFirst = new JButton();
        jButtonFirst.setText("First");
        jButtonFirst.setBounds(20,240,80,30);
        jButtonFirst.setFont(font);

        jButtonNext = new JButton();
        jButtonNext.setText("Next");
        jButtonNext.setBounds(120,240,80,30);
        jButtonNext.setFont(font);

        jButtonPrevious = new JButton();
        jButtonPrevious.setText("Previous");
        jButtonPrevious.setBounds(220,240,120,30);
        jButtonPrevious.setFont(font);

        jButtonLast = new JButton();
        jButtonLast.setText("Last");
        jButtonLast.setBounds(380,240,80,30);
        jButtonLast.setFont(font);

        jButtonNew = new JButton();
        jButtonNew.setText("New");
        jButtonNew.setBounds(20,300,80,30);
        jButtonNew.setFont(font);

        jButtonUpdate = new JButton();
        jButtonUpdate.setText("Update");
        jButtonUpdate.setBounds(120,300,120,30);
        jButtonUpdate.setFont(font);

        jButtonDelete = new JButton();
        jButtonDelete.setText("Delete");
        jButtonDelete.setBounds(250,300,120,30);
        jButtonDelete.setFont(font);

        jButtonInsert = new JButton();
        jButtonInsert.setText("Insert");
        jButtonInsert.setBounds(380,300,120,30);
        jButtonInsert.setFont(font);

        jFrame.add(jlabelid);
        jFrame.add(jTextFieldid);
        jFrame.add(jLabelname);
        jFrame.add(jTextFieldname);
        jFrame.add(jLabelsalry);
        jFrame.add(jTextFieldsalry);
        jFrame.add(jLabeldesignation);
        jFrame.add(jTextFielddesignation);
        jFrame.add(jLabelexperience);
        jFrame.add(jTextFieldexperiece);

        jFrame.add(jButtonFirst);
        jFrame.add(jButtonNext);
        jFrame.add(jButtonPrevious);
        jFrame.add(jButtonLast);
        jFrame.add(jButtonNew);
        jFrame.add(jButtonUpdate);
        jFrame.add(jButtonDelete);
        jFrame.add(jButtonInsert);

        jFrame.setLayout(null);
        jFrame.setVisible(true);

    }



}



