import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class MainWindow extends JFrame {

    private JTable table;
    private DefaultTableModel tableModel;

    private JButton btnAdd;

    public MainWindow() {

        setTitle("System Rejestracji Usterek");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // MODEL TABELI
        tableModel = new DefaultTableModel();

        tableModel.addColumn("ID");
        tableModel.addColumn("Sprzęt");
        tableModel.addColumn("Koszt naprawy");

        // TABELA
        table = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        // PRZYCISK
        btnAdd = new JButton("Dodaj nowe zgłoszenie");

        add(btnAdd, BorderLayout.SOUTH);

        // OBSŁUGA PRZYCISKU
        btnAdd.addActionListener(e -> openDialog());

        // PIERWSZE ŁADOWANIE DANYCH
        refreshTable();
    }

    // OTWARCIE DIALOGU
    private void openDialog() {

        RepairDialog dialog = new RepairDialog(this);

        dialog.setVisible(true);

        // po zamknięciu dialogu
        if (dialog.isConfirmed()) {

            insertToDatabase(
                    dialog.getSprzet(),
                    dialog.getKoszt()
            );

            refreshTable();
        }
    }

    // INSERT DO BAZY
    private void insertToDatabase(String sprzet, double koszt) {

        String sql =
                "INSERT INTO zgloszenia(sprzet, koszt_naprawy) VALUES(?, ?)";

        try (
                Connection conn = DbConnector.connect();
                PreparedStatement pstmt = conn.prepareStatement(sql)
        ) {

            pstmt.setString(1, sprzet);
            pstmt.setDouble(2, koszt);

            pstmt.executeUpdate();

        } catch (SQLException ex) {

            ex.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Błąd zapisu do bazy danych!"
            );
        }
    }

    // ODSWIEŻANIE TABELI
    private void refreshTable() {

        tableModel.setRowCount(0);

        String sql =
                "SELECT id, sprzet, koszt_naprawy FROM zgloszenia";

        try (
                Connection conn = DbConnector.connect();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)
        ) {

            while (rs.next()) {

                int id = rs.getInt("id");
                String sprzet = rs.getString("sprzet");
                double koszt = rs.getDouble("koszt_naprawy");

                tableModel.addRow(new Object[]{
                        id,
                        sprzet,
                        koszt
                });
            }

        } catch (SQLException ex) {

            ex.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Błąd odczytu danych!"
            );
        }
    }
}