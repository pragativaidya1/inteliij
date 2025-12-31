package gui_pkg;
import javax.swing.*;
import java.awt.*;
public class MyFirstGui {

        JFrame jFrame;
        JLabel jLabelname;
        JTextField jTextFieldname;
        Font font;

        public MyFirstGui()
        {

            font = new Font("Consolas",Font.BOLD,18);

            //region Frame
            jFrame = new JFrame();
            jFrame.setTitle("Binary Brains");

            // jFrame.getContentPane().setBackground(Color.red);

            jFrame.setBounds(100,50,500,500);
            //endregion


            jLabelname = new JLabel();
            jLabelname.setText("Enter Name :" );
            jLabelname.setBounds(10,20,150,50);
            jLabelname.setFont(font);

            jTextFieldname = new JTextField();
            jTextFieldname.setBounds(180,20,150,50);
            jTextFieldname.setFont(font);

            jFrame.add(jLabelname);
            jFrame.add(jTextFieldname);



            jFrame.setLayout(null);
            jFrame.setVisible(true);




}



    }


