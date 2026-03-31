import javax.swing.*;

public class InvoiceForm extends JFrame {
    private JTextField kliyentfield;
    private JTextField proyektofield;
    private JTextField ritfield;
    private JTextField orasfield;
    private JButton calculateButton;
    private JButton saveButton;
    private JButton clearButton;
    private JTextField tutalfield;
    private JComboBox statusbox;
    private JLabel invoice;
    private JPanel invoicepanel;
    private JLabel kliyent;
    private JLabel proyekto;
    private JLabel rit;
    private JLabel oras;
    private JLabel tutal;
    private JLabel status;
    private JButton backit;

    public InvoiceForm() {
        setTitle("Invoice");
        setContentPane(invoicepanel);
        setSize(900, 700);
        setLocationRelativeTo(null);
        setVisible(true);

        calculateButton.addActionListener(e -> {
            try {
                double rate = Double.parseDouble(ritfield.getText());
                double hours = Double.parseDouble(orasfield.getText());
                double total = rate * hours;

                tutalfield.setText(String.valueOf(total));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Invalid Input!");
            }
        });

        saveButton.addActionListener(e -> {
            String kliyent = kliyentfield.getText();
            String proyekto = proyektofield.getText();
            String tutal = tutalfield.getText();

            String status = (String) statusbox.getSelectedItem();

            new RecordForm();
            RecordForm.addRecord(kliyent, proyekto, tutal, status);

            JOptionPane.showMessageDialog(null, "Saved Successfully!");
        });

        clearButton.addActionListener(e -> {
            kliyentfield.setText("");
            proyektofield.setText("");
            ritfield.setText("");
            orasfield.setText("");
            tutalfield.setText("");
        });

        backit.addActionListener(e -> {
            new DashboardForm();
            dispose();
        });
    }
}
