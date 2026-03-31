import javax.swing.*;

public class DashboardForm extends JFrame {
    private JButton button1;
    private JButton button2;
    private JButton button3;
    private JPanel dashiboard;
    private JLabel ngalan;
    private JLabel greetings;

    public DashboardForm() {
        setTitle("Dashboard");
        setContentPane(dashiboard);
        setSize(700, 600);
        setLocationRelativeTo(null);
        setVisible(true);

        button1.addActionListener(e -> new InvoiceForm());

        button2.addActionListener(e -> new RecordForm());

            button3.addActionListener(e -> { new LoginForm();
            new LoginForm();
            dispose();
        });
    }
}
