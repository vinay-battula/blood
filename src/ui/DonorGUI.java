package ui;

import model.BloodDonor;
import dao.DonorDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class DonorGUI extends JFrame {
    private DonorDAO dao = new DonorDAO();
    private JTable donorTable;
    private JTextField idField, nameField, ageField, bloodField, phoneField, addressField;
    private DefaultTableModel tableModel;

    public DonorGUI() {
        setTitle("Blood Donor Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        initializeUI();
        loadDonors();
    }

    private void initializeUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        setContentPane(mainPanel);

        JPanel inputPanel = createInputPanel();
        JPanel tablePanel = createTablePanel();
        JPanel buttonPanel = createButtonPanel();

        mainPanel.add(inputPanel, BorderLayout.NORTH);
        mainPanel.add(tablePanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
    }

    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 6, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Donor Information"));

        panel.add(new JLabel("ID:"));
        idField = new JTextField();
        idField.setEditable(false);
        panel.add(idField);

        panel.add(new JLabel("Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Age:"));
        ageField = new JTextField();
        panel.add(ageField);

        panel.add(new JLabel("Blood Type:"));
        bloodField = new JTextField();
        panel.add(bloodField);

        panel.add(new JLabel("Phone:"));
        phoneField = new JTextField();
        panel.add(phoneField);

        panel.add(new JLabel("Address:"));
        addressField = new JTextField();
        panel.add(addressField);

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        tableModel = new DefaultTableModel(
            new String[]{"ID", "Name", "Age", "Blood Type", "Phone", "Address"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        donorTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(donorTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        donorTable.getSelectionModel().addListSelectionListener(e -> {
            int row = donorTable.getSelectedRow();
            if (row >= 0) {
                idField.setText(donorTable.getValueAt(row, 0).toString());
                nameField.setText(donorTable.getValueAt(row, 1).toString());
                ageField.setText(donorTable.getValueAt(row, 2).toString());
                bloodField.setText(donorTable.getValueAt(row, 3).toString());
                phoneField.setText(donorTable.getValueAt(row, 4).toString());
                addressField.setText(donorTable.getValueAt(row, 5).toString());
            }
        });

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton addBtn = new JButton("Add");
        addBtn.addActionListener(e -> addDonor());
        panel.add(addBtn);

        JButton updateBtn = new JButton("Update");
        updateBtn.addActionListener(e -> updateDonor());
        panel.add(updateBtn);

        JButton deleteBtn = new JButton("Delete");
        deleteBtn.addActionListener(e -> deleteDonor());
        panel.add(deleteBtn);

        JButton clearBtn = new JButton("Clear");
        clearBtn.addActionListener(e -> clearFields());
        panel.add(clearBtn);

        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> loadDonors());
        panel.add(refreshBtn);

        return panel;
    }

    private void addDonor() {
        if (nameField.getText().isEmpty() || ageField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields");
            return;
        }

        try {
            BloodDonor donor = new BloodDonor(
                nameField.getText(),
                Integer.parseInt(ageField.getText()),
                bloodField.getText(),
                phoneField.getText(),
                addressField.getText()
            );
            dao.addDonor(donor);
            clearFields();
            loadDonors();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid age format");
        }
    }

    private void updateDonor() {
        if (idField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a donor to update");
            return;
        }

        try {
            int id = Integer.parseInt(idField.getText());
            BloodDonor donor = new BloodDonor(
                nameField.getText(),
                Integer.parseInt(ageField.getText()),
                bloodField.getText(),
                phoneField.getText(),
                addressField.getText()
            );
            dao.updateDonor(id, donor);
            clearFields();
            loadDonors();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid input format");
        }
    }

    private void deleteDonor() {
        if (idField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a donor to delete");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Delete this donor?");
        if (confirm == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(idField.getText());
            dao.deleteDonor(id);
            clearFields();
            loadDonors();
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        bloodField.setText("");
        phoneField.setText("");
        addressField.setText("");
    }

    private void loadDonors() {
        tableModel.setRowCount(0);
        List<BloodDonor> donors = dao.getAllDonors();
        for (BloodDonor donor : donors) {
            tableModel.addRow(new Object[]{
                donor.getId(),
                donor.getName(),
                donor.getAge(),
                donor.getBloodType(),
                donor.getPhone(),
                donor.getAddress()
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DonorGUI().setVisible(true));
    }
}
