package hospital.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
public class Login extends JFrame implements ActionListener {
    JTextField textField;
    JPasswordField jPasswordField;
    JButton b1, b2;

    Login(){
        JLabel namelabel = new JLabel("Username");
        namelabel.setBounds(40, 20, 100, 30);
        namelabel.setFont(new java.awt.Font("Arial", Font.BOLD, 16));
        add(namelabel);

        JLabel password = new JLabel("Password");
        password.setBounds(40, 70, 100, 30);
        password.setFont(new java.awt.Font("Arial", Font.BOLD, 16));
        add(password);

        textField=new JTextField();
        textField.setBounds(150, 20, 200, 30);
        textField.setFont(new java.awt.Font("Tahoma", Font.PLAIN, 14));
        textField.setBackground(new Color(255, 255, 255));
        add(textField);

        jPasswordField= new JPasswordField();
        jPasswordField.setBounds(150, 70, 200, 30);
        jPasswordField.setFont(new Font("Tahoma", Font.PLAIN, 14));
        jPasswordField.setBackground(new Color(255, 255, 255));
        add(jPasswordField);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/logo.png"));
        Image i1 = imageIcon.getImage().getScaledInstance(500, 500, Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(i1);
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(200, 50,500, 200);
        add(label);

        b1=new JButton("Login");
        b1.setBounds(150, 120, 100, 30);
        b1.setFont(new Font("serif", java.awt.Font.BOLD, 16));
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.DARK_GRAY);
        b1.addActionListener(this);
        add(b1);

        b2=new JButton("Cancel");
        b2.setBounds(250, 120, 100, 30);
        b2.setFont(new java.awt.Font("serif", Font.BOLD, 16));
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.DARK_GRAY);
        b2.addActionListener(this);
        add(b2);

        getContentPane().setBackground(new Color(188,188,188));
        setSize(750, 300);
        setLocation(400, 270);
        setTitle("Hospital Management System:Login");
        setLayout(null);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == b1) {
            try{
                conn c = new conn();
                String user = textField.getText();
                char[] passwordChars = jPasswordField.getPassword();
                String pass = new String(passwordChars);
                String Pass = pass;


                String q = "SELECT * FROM login WHERE ID = '" + user + "' AND PW = '" + Pass + "'";
                ResultSet resultSet=c.statement.executeQuery(q);
                if (resultSet.next()) {
                    new Reception();
                    setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Username or Password");
                }
            }catch (Exception E) {
                E.printStackTrace();
            }
        } else {
            System.exit(10);
        }
        //throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
    }
    public static void main(String[] args){
        System.out.println("Welcome to the Hospital Management System Login");
        new Login();
    }
}
