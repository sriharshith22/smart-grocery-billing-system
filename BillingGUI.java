import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JTextArea;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JPanel;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.Dimension;
import java.awt.FlowLayout;

//import java.awt.event.ActionListener;
//import java.awt.event.ActionEvent;

public class BillingGUI extends JFrame {
    private JTextField itemNameField, priceField, quantityField, discountField;
    private JComboBox<String> discountTypeBox;
    private DefaultTableModel tableModel;
    private JTextArea receiptArea;

    public BillingGUI() {
        setTitle("🛒 Smart Grocery Billing System");
        setSize(900, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(245, 247, 250));

        // Title
        JLabel title = new JLabel("🛍 Grocery Billing System", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setOpaque(true);
        title.setBackground(new Color(66, 135, 245));
        title.setForeground(Color.WHITE);
        add(title, BorderLayout.NORTH);

        // Left Panel
        JPanel leftPanel = new JPanel(new GridBagLayout());
        leftPanel.setBorder(BorderFactory.createTitledBorder("Add Items"));
        leftPanel.setBackground(new Color(250, 250, 255));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.fill = GridBagConstraints.HORIZONTAL;

        JLabel itemLabel = new JLabel("Item Name:");
        itemNameField = new JTextField(12);
        JLabel priceLabel = new JLabel("Price (₹):");
        priceField = new JTextField(12);
        JLabel quantityLabel = new JLabel("Quantity:");
        quantityField = new JTextField(12);
        JLabel discountLabel = new JLabel("Discount:");
        discountField = new JTextField(6);
        discountTypeBox = new JComboBox<>(new String[]{"%", "₹"});
        JButton addButton = new JButton("➕ Add Item");
        JButton removeButton = new JButton("🗑 Remove Item");
        JButton generateButton = new JButton("🧾 Generate Bill");
        JButton exitButton = new JButton("🚪 Exit");
        Font btnFont = new Font("Segoe UI", Font.BOLD, 13);
        JButton[] buttons = {addButton, removeButton, generateButton, exitButton};
        Color[] colors = {
            new Color(76, 175, 80),
            new Color(244, 67, 54),
            new Color(33, 150, 243),
            new Color(158, 158, 158)
        };
        for (int i = 0; i < buttons.length; i++) {
            buttons[i].setFont(btnFont);
            buttons[i].setBackground(colors[i]);
            buttons[i].setForeground(Color.WHITE);
        }
        c.gridx = 0; c.gridy = 0; leftPanel.add(itemLabel, c);
        c.gridx = 1; c.gridy = 0; leftPanel.add(itemNameField, c);
        c.gridx = 0; c.gridy = 1; leftPanel.add(priceLabel, c);
        c.gridx = 1; c.gridy = 1; leftPanel.add(priceField, c);
        c.gridx = 0; c.gridy = 2; leftPanel.add(quantityLabel, c);
        c.gridx = 1; c.gridy = 2; leftPanel.add(quantityField, c);
        c.gridx = 0; c.gridy = 3; leftPanel.add(discountLabel, c);

        JPanel discountPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        discountPanel.setBackground(new Color(250, 250, 255));
        discountPanel.add(discountField);
        discountPanel.add(discountTypeBox);
        c.gridx = 1; c.gridy = 3; leftPanel.add(discountPanel, c);

        c.gridx = 0; c.gridy = 4; leftPanel.add(addButton, c);
        c.gridx = 1; c.gridy = 4; leftPanel.add(removeButton, c);
        c.gridx = 0; c.gridy = 5; leftPanel.add(generateButton, c);
        c.gridx = 1; c.gridy = 5; leftPanel.add(exitButton, c);

        add(leftPanel, BorderLayout.WEST);

        // Table
        String[] columns = {"Item", "Price (₹)", "Qty", "Discount", "Final (₹)"};
        tableModel = new DefaultTableModel(columns, 0);
        JTable table = new JTable(tableModel);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(22);
        JScrollPane tableScroll = new JScrollPane(table);
        add(tableScroll, BorderLayout.CENTER);

        // Receipt Area
        receiptArea = new JTextArea();
        receiptArea.setEditable(false);
        receiptArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        JScrollPane receiptScroll = new JScrollPane(receiptArea);
        receiptScroll.setPreferredSize(new Dimension(300, 0));
        add(receiptScroll, BorderLayout.EAST);

        // Button Actions
        addButton.addActionListener(e -> addItem());
        removeButton.addActionListener(e -> removeItem(table));
        generateButton.addActionListener(e -> generateBill());
        exitButton.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private void addItem() {
        try {
            String item = itemNameField.getText().trim();
            double price = Double.parseDouble(priceField.getText());
            int qty = Integer.parseInt(quantityField.getText());
            double discount = discountField.getText().isEmpty() ? 0 : Double.parseDouble(discountField.getText());
            String type = (String) discountTypeBox.getSelectedItem();

            double total = price * qty;
            double finalPrice = type.equals("%") ? total - (total * discount / 100) : total - discount;
            if (finalPrice < 0) finalPrice = 0;

            tableModel.addRow(new Object[]{item, price, qty, discount + type, finalPrice});

            itemNameField.setText("");
            priceField.setText("");
            quantityField.setText("");
            discountField.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter valid item details!");
        }
    }

    private void removeItem(JTable table) {
        int row = table.getSelectedRow();
        if (row != -1) tableModel.removeRow(row);
        else JOptionPane.showMessageDialog(this, "Select a row to remove!");
    }

    private void generateBill() {
        double total = 0;
        StringBuilder receipt = new StringBuilder();
        receipt.append("============ 🧾 GROCERY BILL RECEIPT ============\n");
        receipt.append(String.format("%-12s %-8s %-6s %-10s %-10s\n", "Item", "Price", "Qty", "Disc", "Final"));
        receipt.append("-------------------------------------------------\n");

        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String item = (String) tableModel.getValueAt(i, 0);
            double price = (double) tableModel.getValueAt(i, 1);
            int qty = (int) tableModel.getValueAt(i, 2);
            String discount = tableModel.getValueAt(i, 3).toString();
            double finalPrice = (double) tableModel.getValueAt(i, 4);

            receipt.append(String.format("%-12s %-8.2f %-6d %-10s %-10.2f\n",
                    item, price, qty, discount, finalPrice));
            total += finalPrice;
        }

        receipt.append("-------------------------------------------------\n");
        receipt.append(String.format("TOTAL AMOUNT: ₹%.2f\n", total));
        receipt.append("=================================================\n");
        receiptArea.setText(receipt.toString());

        // Save bill asynchronously in background thread
        AsyncBillSaver saver = new AsyncBillSaver(receipt.toString());
        saver.start();
        JOptionPane.showMessageDialog(this, "Bill generated!\nSaving to bill.txt in background...");

        // Voice
        try {
            Runtime.getRuntime().exec("cmd.exe /c PowerShell -Command \"Add-Type –AssemblyName System.Speech; (New-Object System.Speech.Synthesis.SpeechSynthesizer).Speak('Your total amount is " + total + " rupees');\"");
        } catch (Exception ex) {
            System.out.println("Voice feature not supported on this system.");
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(BillingGUI::new);
    }
}
