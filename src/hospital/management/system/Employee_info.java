package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Employee_info extends JFrame {
    Employee_info(){
        JPanel panel=new JPanel();
        panel.setBounds(5,5,980,600);
        panel.setLayout(null);
        panel.setBackground(new Color(196,  250, 199));
        add(panel);

        JTable table=new JTable();
        table.setBounds(10,34,980,400);
        table.setBackground(new Color(196,  250, 199));
        table.setFont(new Font("Tahoma",Font.BOLD,13));
        panel.add(table);

        try{
            conn c = new conn();
            String q = "SELECT * FROM EMP_INFO";
            ResultSet resultSet=c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel label1=new JLabel("Name");
        label1.setBounds(15,9,70,20);
        label1.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label1);

        JLabel label2=new JLabel("Age");
        label2.setBounds(180,12,80,17);
        label2.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label2);

        JLabel label3=new JLabel("Phone No");
        label3.setBounds(340,15,150,15);
        label3.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label3);

        JLabel label4=new JLabel("Salary");
        label4.setBounds(500,15,80,15);
        label4.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label4);

        JLabel label5=new JLabel(" Gmail");
        label5.setBounds(660,15,80,15);
        label5.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label5);

        JLabel label6=new JLabel("Aadhar No");
        label6.setBounds(830,15,80,15);
        label6.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label6);

        JButton button=new JButton("Back");
        button.setBounds(420,460,120,30);
        button.setBackground(Color.BLACK);
        button.setForeground(Color.DARK_GRAY);
        panel.add(button);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setSize(1000,600);
        setLayout(null);
        setLocation(350,230);
        setVisible(true);
    }
    public static void main(String[] args) {
        new Employee_info();
    }
}
