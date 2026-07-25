import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainGUI extends JFrame {

    private JTextField txtNama;
    private JTextField txtBounty;
    private JButton btnTambah;
    private JTable table;
    private DefaultTableModel model;

    private TargetDAO dao;

    public MainGUI() {

        dao = new TargetDAO();

        setTitle("Database Buronan");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelInput = new JPanel(new GridLayout(3, 2, 5, 5));

        panelInput.add(new JLabel("Nama Target"));
        txtNama = new JTextField();
        panelInput.add(txtNama);

        panelInput.add(new JLabel("Harga Bounty"));
        txtBounty = new JTextField();
        panelInput.add(txtBounty);

        btnTambah = new JButton("Tambahkan");
        panelInput.add(new JLabel());
        panelInput.add(btnTambah);

        add(panelInput, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{"ID", "Nama Target", "Harga Bounty"}, 0);

        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);

        tampilData();

        // Lambda Listener
        btnTambah.addActionListener(e -> {

            try {

                String nama = txtNama.getText();
                int bounty = Integer.parseInt(txtBounty.getText());

                Target t = new Target(nama, bounty);

                dao.simpanTarget(t);

                // Refresh JTable
                model.setRowCount(0);
                tampilData();

                txtNama.setText("");
                txtBounty.setText("");

                JOptionPane.showMessageDialog(this,
                        "Data berhasil ditambahkan!");

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                        "Harga bounty harus berupa angka!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);

            }

        });

    }

    private void tampilData() {

        for (Target t : dao.getSemuaTarget()) {

            model.addRow(new Object[]{
                    t.getId(),
                    t.getNamaTarget(),
                    t.getHargaBounty()
            });

        }

    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new MainGUI().setVisible(true);

        });

    }

}