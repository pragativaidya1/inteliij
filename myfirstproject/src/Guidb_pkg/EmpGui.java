package Guidb_pkg;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmpGui implements ActionListener
{
    //region Controls
    JFrame jFrame;
    JLabel labelid , labelname , labelsal , labeldesgn , labelexp;
    JTextField idbox , namebox , salbox , desgnbox , expbox;
    JButton firstbtn , nxtbtn , prevbtn , lastbtn , newbtn, updatebtn , delbtn , insertbtn ;
    //endregion
    Font font;

    Connection con;
    PreparedStatement preparedStatement;
    ResultSet rs;


    public EmpGui()
    {
        //region design
        font = new Font("Consolas",Font.BOLD,20);
        jFrame = new JFrame();
        jFrame.setBounds(10 , 20 , 480 , 550);

        jFrame = new JFrame();
        jFrame.setTitle("Binary Brains");
        jFrame.getContentPane().setBackground(Color.pink);
        jFrame.setBounds(10,20,600,800);


        labelid = new JLabel();
        labelid.setBounds(20 , 20 , 130 , 30);
        labelid.setText("ID :");
        labelid.setFont(new Font("Aerial" , Font.BOLD , 15));

        labelname = new JLabel();
        labelname.setBounds(20 , 60 , 130 , 30);
        labelname.setText("Name :");
        labelname.setFont(new Font("Aerial" , Font.BOLD , 15));

        labelsal = new JLabel();
        labelsal.setBounds( 20 , 100 , 130 , 30 );
        labelsal.setText("SALARY :");
        labelsal.setFont(new Font("Aerial" , Font.BOLD , 15));

        labeldesgn = new JLabel();
        labeldesgn.setBounds(20 , 140 , 130 , 30 );
        labeldesgn.setText("DESIGNATION :");

        labeldesgn.setFont(new Font("Aerial" , Font.BOLD , 15));

        labelexp = new JLabel();
        labelexp.setBounds(20 , 180 , 130, 30);
        labelexp.setText("EXPERIENCE :");
        labelexp.setFont(new Font("Aerial" , Font.BOLD , 15));

        idbox = new JTextField();
        idbox.setBounds(160 , 20 , 200 , 30);
        idbox.setFont(font);

        namebox = new JTextField();
        namebox.setBounds(160 , 60 , 200 , 30);
        namebox.setFont(font);

        salbox = new JTextField();
        salbox.setBounds( 160 , 100 , 200 , 30);
        salbox.setFont(font);

        desgnbox = new JTextField();
        desgnbox.setBounds(160 , 140 , 200 ,30);
        desgnbox.setFont(font);

        expbox = new JTextField();
        expbox.setBounds(160 , 180 , 200 , 30);
        expbox.setFont(font);


        firstbtn = new JButton("FIRST");
        firstbtn.setBounds(40 , 230 , 90 , 40);
        firstbtn.setFont(new Font("Aerial" , Font.BOLD , 17));

        nxtbtn = new JButton("NEXT");
        nxtbtn.setBounds(140 , 230 , 80 , 40);
        nxtbtn.setFont(new Font("Aerial" , Font.BOLD , 17));

        prevbtn = new JButton("PREV");
        prevbtn.setBounds(230 , 230 , 90 , 40);
        prevbtn.setFont(new Font("Aerial" , Font.BOLD , 17));

        lastbtn = new JButton("LAST");
        lastbtn.setBounds(330 , 230 , 80 , 40);
        lastbtn.setFont(new Font("Aerial" , Font.BOLD , 17));

        newbtn = new JButton("NEW");
        newbtn.setBounds(10 , 280 , 100 , 40);
        newbtn.setFont(new Font("Aerial" , Font.BOLD , 17));

        updatebtn = new JButton("UPDATE");
        updatebtn.setBounds(120 , 280 , 110 , 40);
        updatebtn.setFont(new Font("Aerial" , Font.BOLD , 17));

        insertbtn = new JButton("INSERT");
        insertbtn.setBounds(240  ,  280 , 100 , 40);
        insertbtn.setFont(new Font("Aerial" , Font.BOLD , 17));

        delbtn = new JButton("DELETE");
        delbtn.setBounds(350 , 280 , 100 , 40);
        delbtn.setFont(new Font("Aerial" , Font.BOLD , 17));
        //endregion

        firstbtn.addActionListener(this);
        nxtbtn.addActionListener(this);
        prevbtn.addActionListener(this);
        newbtn.addActionListener(this);
        firstbtn.addActionListener(this);
        lastbtn.addActionListener(this);
        insertbtn.addActionListener(this);
        updatebtn.addActionListener(this);
        delbtn.addActionListener(this);


        //region adding component to frame
        jFrame.add(labelid);
        jFrame.add(labelname);
        jFrame.add(labelsal);
        jFrame.add(labeldesgn);
        jFrame.add(labelexp);
        jFrame.add(idbox);
        jFrame.add(namebox);
        jFrame.add(salbox);
        jFrame.add(desgnbox);
        jFrame.add(expbox);
        jFrame.add(firstbtn);
        jFrame.add(nxtbtn);
        jFrame.add(prevbtn);
        jFrame.add(lastbtn);
        jFrame.add(newbtn);
        jFrame.add(updatebtn);
        jFrame.add(insertbtn);
        jFrame.add(delbtn);

        jFrame.setLayout(null);
        jFrame.setVisible(true);

        //endregion


        connectToDb();

    }


    private void connectToDb()
    {
        try
        {
            //step 1: load the driver class
            Class.forName("com.mysql.cj.jdbc.Driver");

            //Step 2 : connection Establish
            con = DriverManager.getConnection
                    ("jdbc:mysql://localhost:3306/empdb?useTimezone=true&serverTimezone=UTC",
                            "root","sa123");

            getData();
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }
    }

    private void getData()
    {
        try
        {
            //Step 3: create Statment Obj
            preparedStatement = con.prepareStatement("select * from emp",
                    ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY);
            rs = preparedStatement.executeQuery();
            if(rs.next())
            {
                showData();
            }
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }
    }

    private void showData()
    {
        try
        {
            idbox.setText(rs.getString(1));
            namebox.setText(rs.getString(2));
            salbox.setText(rs.getString(3));
            desgnbox.setText(rs.getString(4));
            expbox.setText(rs.getString(5));
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }
    }


    private void clearAll()
    {
        idbox.setText("");
        namebox.setText("");
        salbox.setText("");
        desgnbox.setText("");
        expbox.setText("");
    }

    private void insertData()
    {
        try
        {
            int id,exp;
            String name,desig;
            float sal;

            id = Integer.parseInt(idbox.getText());
            name = namebox.getText();
            sal = Float.parseFloat(salbox.getText());
            desig = desgnbox.getText();
            exp = Integer.parseInt(expbox.getText());

            String qry = "insert into emp(id,name,salary,designation,exp) values(?, ?, ?, ?, ?)" ;
            PreparedStatement insertpreparedStatement = con.prepareStatement(qry);
            insertpreparedStatement.setInt(1,id);
            insertpreparedStatement.setString(2,name);
            insertpreparedStatement.setFloat(3,sal);
            insertpreparedStatement.setString(4,desig);
            insertpreparedStatement.setInt(5,exp);

            int n = insertpreparedStatement.executeUpdate();
            if(n > 0)
            {
                JOptionPane.showMessageDialog(jFrame,"Data Inserted SuccessFully ");
                getData();
            }
            else
            {
                JOptionPane.showMessageDialog(jFrame,"Data Insertion Error ");
            }

        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }
    }

    private void updateData() {
        try {
            int id, exp;
            String name, desig;
            float sal;
            id = Integer.parseInt(idbox.getText());
            name = namebox.getText();
            sal = Float.parseFloat(salbox.getText());
            desig = desgnbox.getText();
            exp = Integer.parseInt(expbox.getText());
            String qry = "update emp set name = ?, salary = ?, designation = ?, exp = ? where id = ?";
            PreparedStatement updatePreparedStatement = con.prepareStatement(qry);
            updatePreparedStatement.setString(1, name);
            updatePreparedStatement.setFloat(2, sal);
            updatePreparedStatement.setString(3, desig);
            updatePreparedStatement.setInt(4, exp);
            updatePreparedStatement.setInt(5, id);
            int n = updatePreparedStatement.executeUpdate();
            if (n > 0) {
                JOptionPane.showMessageDialog(jFrame, "Data Updated Successfully");
                getData(); } else {
                JOptionPane.showMessageDialog(jFrame, "Data Update Error");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    private void deleteData() {
        try {
            int id = Integer.parseInt(idbox.getText());
            String qry = "delete from emp where id = ?";
            PreparedStatement deletePreparedStatement = con.prepareStatement(qry);
            deletePreparedStatement.setInt(1, id);

            int n = deletePreparedStatement.executeUpdate();
            if (n > 0) {
                JOptionPane.showMessageDialog(jFrame, "Data Deleted Successfully");
                getData();
            } else {
                JOptionPane.showMessageDialog(jFrame, "Data Deletion Error");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        try
        {
            if(e.getSource() == nxtbtn)
            {
                if(rs.next() == true)
                {
                    showData();
                }
                else
                {
                    JOptionPane.showMessageDialog(jFrame,"Last Record");
                }
            }
            else if(e.getSource() == prevbtn)
            {
                if(rs.previous() == true)
                {
                    showData();
                }
                else
                {
                    JOptionPane.showMessageDialog(jFrame,"First Record");
                }
            }
            else if(e.getSource() == newbtn)
            {
                clearAll();
            }

        else if (e.getSource() == firstbtn) {
                    if (rs.first()) {
                        showData();
                    } else {
                        JOptionPane.showMessageDialog(jFrame, "No records found");
                    }
                } else if (e.getSource() == lastbtn) {
                    if (rs.last()) {
                        showData();
                    }
                    else {
                        JOptionPane.showMessageDialog(jFrame, "No records found");
                    }
            } else if (e.getSource() == insertbtn) {
                insertData();
            }else if (e.getSource() == updatebtn) {
                updateData();
            } else if (e.getSource() == delbtn) {
                deleteData();
            }



    }
        catch (Exception ex)
        {
            ex.printStackTrace();
   }}
}









