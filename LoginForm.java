import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginForm extends JFrame{
    private JTextField sulatngalan;
    private JPasswordField butangpassmo;
    private JButton loginnabutton;
    private JButton exitnabutton;
    private JPanel login;
    private JLabel loginform;
    private JLabel ngalan;
    private JLabel passmo;

    public LoginForm() {
        setTitle("Login");
        setContentPane(login);
        setSize(600,500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        loginnabutton.addActionListener(e -> {
            String user = sulatngalan.getText();
            String pass = String.valueOf(butangpassmo.getPassword());

            if(user.equals("admin") && pass.equals("1234")){
                new DashboardForm();
                dispose();
            } else {
                JOptionPane.showMessageDialog(null, "Invalid Username or Password");
            }
        });

        exitnabutton.addActionListener(e -> {
            System.exit(0);
        });
    }
    public static void main(String[] args) {
        new LoginForm();
    }
}

