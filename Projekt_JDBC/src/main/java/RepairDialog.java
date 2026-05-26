import javax.swing.*;
import java.awt.*;

public class RepairDialog extends JDialog {

    private JTextField txtSprzet;
    private JTextField txtKoszt;

    private JButton btnOK;
    private JButton btnCancel;

    private boolean confirmed = false;

    private String sprzet;
    private double koszt;

    public RepairDialog(Frame parent) {
        super(parent, "Nowe zgłoszenie", true);

        setSize(300, 200);
        setLocationRelativeTo(parent);
        setLayout(new GridLayout(3, 2, 10, 10));

        JLabel lblSprzet = new JLabel("Sprzęt:");
        JLabel lblKoszt = new JLabel("Koszt naprawy:");

        txtSprzet = new JTextField();
        txtKoszt = new JTextField();

        btnOK = new JButton("Zatwierdź");
        btnCancel = new JButton("Anuluj");

        add(lblSprzet);
        add(txtSprzet);

        add(lblKoszt);
        add(txtKoszt);

        add(btnOK);
        add(btnCancel);

        btnOK.addActionListener(e -> validateAndSave());

        btnCancel.addActionListener(e -> {
            confirmed = false;
            dispose();
        });
    }

    private void validateAndSave() {

        String sprzetInput = txtSprzet.getText().trim();
        String kosztInput = txtKoszt.getText().trim();

        if (sprzetInput.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Pole sprzęt nie może być puste!"
            );
            return;
        }

        try {
            double parsedKoszt = Double.parseDouble(kosztInput);

            if (parsedKoszt < 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Koszt nie może być ujemny!"
                );
                return;
            }

            sprzet = sprzetInput;
            koszt = parsedKoszt;

            confirmed = true;

            dispose();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Podaj poprawną liczbę!"
            );
        }
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public String getSprzet() {
        return sprzet;
    }

    public double getKoszt() {
        return koszt;
    }
}