import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class InventorySystem extends JFrame {
    private JTextField idField, nameField, qtyField, priceField, totalField;
    private JTable table;
    private DefaultTableModel model;
    private ArrayList<Item> itemList;

    public InventorySystem() {
        setTitle("Inventory Management System");
        setSize(950, 540);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        itemList = new ArrayList<>();

        JLabel header = new JLabel("Inventory Management System", JLabel.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setForeground(new Color(30, 75, 120));
        add(header, BorderLayout.NORTH);

        String[] cols = {"Item ID", "Item Name", "Quantity", "Price per Item", "Total "};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        table.setRowHeight(22);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(30, 75, 120));
        table.getTableHeader().setForeground(Color.WHITE);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Item Details"));
        formPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel idLabel = new JLabel("Item ID:");
        JLabel nameLabel = new JLabel("Item Name:");
        JLabel qtyLabel = new JLabel("Quantity:");
        JLabel priceLabel = new JLabel("Price per Item :");
        JLabel totalLabel = new JLabel("Total:");

        idField = new JTextField(12);
        nameField = new JTextField(12);
        qtyField = new JTextField(12);
        priceField = new JTextField(12);
        totalField = new JTextField(12);
        totalField.setEditable(false);
        totalField.setBackground(new Color(245, 245, 245));

        Font labelFont = new Font("Segoe UI", Font.PLAIN, 14);
        idLabel.setFont(labelFont);
        nameLabel.setFont(labelFont);
        qtyLabel.setFont(labelFont);
        priceLabel.setFont(labelFont);
        totalLabel.setFont(labelFont);

        gbc.gridx = 0; gbc.gridy = 0; formPanel.add(idLabel, gbc);
        gbc.gridx = 1; formPanel.add(idField, gbc);

        gbc.gridx = 0; gbc.gridy = 1; formPanel.add(nameLabel, gbc);
        gbc.gridx = 1; formPanel.add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; formPanel.add(qtyLabel, gbc);
        gbc.gridx = 1; formPanel.add(qtyField, gbc);

        gbc.gridx = 0; gbc.gridy = 3; formPanel.add(priceLabel, gbc);
        gbc.gridx = 1; formPanel.add(priceField, gbc);

        gbc.gridx = 0; gbc.gridy = 4; formPanel.add(totalLabel, gbc);
        gbc.gridx = 1; formPanel.add(totalField, gbc);

        add(formPanel, BorderLayout.WEST);

        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        buttonPanel.setBackground(Color.WHITE);

        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");
        JButton clearBtn = new JButton("Clear");

        JButton[] btns = {addBtn, updateBtn, deleteBtn, clearBtn};
        Color theme = new Color(30, 75, 120);
        for (JButton b : btns) {
            b.setFont(new Font("Segoe UI", Font.BOLD, 14));
            b.setBackground(theme);
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
            b.setCursor(new Cursor(Cursor.HAND_CURSOR));
            buttonPanel.add(b);
        }
        add(buttonPanel, BorderLayout.EAST);

        qtyField.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                calculateTotal();
            }
        });
        priceField.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                calculateTotal();
            }
        });

        addBtn.addActionListener(e -> addItem());
        updateBtn.addActionListener(e -> updateItem());
        deleteBtn.addActionListener(e -> deleteItem());
        clearBtn.addActionListener(e -> clearFields());

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int i = table.getSelectedRow();
                if (i >= 0) {
                    idField.setText(model.getValueAt(i, 0).toString());
                    nameField.setText(model.getValueAt(i, 1).toString());
                    qtyField.setText(model.getValueAt(i, 2).toString());
                    priceField.setText(model.getValueAt(i, 3).toString());
                    totalField.setText(model.getValueAt(i, 4).toString());
                }
            }
        });

        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
    }

    private void calculateTotal() {
        try {
            int qty = Integer.parseInt(qtyField.getText().trim());
            double price = Double.parseDouble(priceField.getText().trim());
            double total = qty * price;
            totalField.setText(String.format("%.2f", total));
        } catch (NumberFormatException ex) {
            totalField.setText("");
        }
    }

    private void addItem() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            String name = nameField.getText().trim();
            int qty = Integer.parseInt(qtyField.getText().trim());
            double price = Double.parseDouble(priceField.getText().trim());
            double total = qty * price;

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter Item Name");
                return;
            }

            Item item = new Item(id, name, qty, price, total);
            itemList.add(item);
            model.addRow(new Object[]{id, name, qty, price, total});
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid numeric values");
        }
    }

    private void updateItem() {
        int i = table.getSelectedRow();
        if (i >= 0) {
            try {
                int id = Integer.parseInt(idField.getText().trim());
                String name = nameField.getText().trim();
                int qty = Integer.parseInt(qtyField.getText().trim());
                double price = Double.parseDouble(priceField.getText().trim());
                double total = qty * price;
                itemList.set(i, new Item(id, name, qty, price, total));
                model.setValueAt(id, i, 0);
                model.setValueAt(name, i, 1);
                model.setValueAt(qty, i, 2);
                model.setValueAt(price, i, 3);
                model.setValueAt(total, i, 4);
                clearFields();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter valid details");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Select a row to update");
        }
    }

    private void deleteItem() {
        int i = table.getSelectedRow();
        if (i >= 0) {
            itemList.remove(i);
            model.removeRow(i);
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Select a row to delete");
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        qtyField.setText("");
        priceField.setText("");
        totalField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(InventorySystem::new);
    }
}