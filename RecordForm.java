import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class RecordForm extends JFrame {
    private JTable table;
    private JButton backButton;
    private JScrollPane scrollpane;
    private JPanel mengmeng;

    private static DefaultTableModel model;

    public RecordForm() {
        setTitle("Invoice Records");
        setContentPane(mengmeng);
        setSize(700,600);
        setLocationRelativeTo(null);
        setVisible(true);

        if(model == null) {
            model = new DefaultTableModel();
            model.addColumn("Client");
            model.addColumn("Project");
            model.addColumn("Total");
            model.addColumn("Status");
        }

        table.setModel(model);

        backButton.addActionListener(e -> { dispose();});
    }

    public static void addRecord(String kliyent, String proyekto, String tutal, String status){
        model.addRow(new Object[]{kliyent,proyekto,tutal,status});
    }
}
