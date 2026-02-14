package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Department extends JFrame {
    Department(){
        JPanel panel=new JPanel();
        panel.setBounds(5,5,900,490);
        panel.setLayout(null);
        panel.setBackground(new Color(196,  250, 199));
        add(panel);

        JTable table=new JTable();
        table.setBounds(0,40,700,350);
        table.setBackground(new Color(196,  250, 199));
        table.setFont(new Font("Tahoma",Font.BOLD,13));
        panel.add(table);

        try{
            conn c = new conn();
            String q = "SELECT * FROM department";
            ResultSet resultSet=c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel label1=new JLabel("Department");
        label1.setBounds(38,11,105,20);
        label1.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label1);

        JLabel label2=new JLabel("Phone No");
        label2.setBounds(390,11,80,15);
        label2.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label2);

        JButton b1=new JButton("Back");
        b1.setBounds(400,410,120,30);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.DARK_GRAY);
        panel.add(b1);
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        setUndecorated(true);
        setSize(700,500);
        setLayout(null);
        setLocation(350,200);
        setVisible(true);
    }
    public static void main(String[] args) {
        new Department();
    }
}
