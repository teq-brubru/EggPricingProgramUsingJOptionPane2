


import java.awt.*;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.*;
import javax.swing.border.*;

public class EggPricingProgramUsingJOptionPane2 extends JFrame {

   
    JTextField txtName, txtQuantity;
    JComboBox<String> cmbEggClass;

    JLabel lblPrice, lblSubtotal, lblVAT, lblTotal;

   
    String[] eggClasses = {
        "Jumbo",
        "Extra Large",
        "Large",
        "Medium",
        "Small"
    };

    
    double[] prices = {
        120.00,
        110.00,
        100.00,
        90.00,
        80.00
    };

    double pricePerTray = 120.00;
    double subtotal = 0;
    double vat = 0;
    double total = 0;

    final double VAT_RATE = 0.12;

    DecimalFormat money = new DecimalFormat("#,##0.00");

 
    Color brown = new Color(112, 67, 33);
    Color cream = new Color(255, 249, 237);
    Color orange = new Color(218, 145, 65);

  
    public EggPricingProgramUsingJOptionPane2() {

        setTitle("EGG HOUSE - Ordering System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // FULL SCREEN
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setUndecorated(false);

        setLayout(new BorderLayout());

        // =========================
        // HEADER
        // =========================

        JPanel header = new JPanel(new GridLayout(2, 1));

        header.setBackground(brown);
        header.setBorder(
            new EmptyBorder(20, 20, 20, 20)
        );

        JLabel title = new JLabel(
            "EGG HOUSE",
            SwingConstants.CENTER
        );

        title.setForeground(Color.WHITE);
        title.setFont(
            new Font("Arial", Font.BOLD, 36)
        );

        JLabel subtitle = new JLabel(
            "EGG ORDERING AND PRICING SYSTEM",
            SwingConstants.CENTER
        );

        subtitle.setForeground(Color.WHITE);
        subtitle.setFont(
            new Font("Arial", Font.PLAIN, 16)
        );

        header.add(title);
        header.add(subtitle);

        add(header, BorderLayout.NORTH);

        JPanel main = new JPanel();

        main.setBackground(cream);
        main.setLayout(
            new GridBagLayout()
        );

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(12, 20, 12, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;


        JLabel customerLabel = new JLabel(
            "CUSTOMER INFORMATION"
        );

        customerLabel.setFont(
            new Font("Arial", Font.BOLD, 20)
        );

        txtName = new JTextField();

        styleTextField(txtName);

       

        JLabel classLabel = new JLabel(
            "SELECT EGG CLASS"
        );

        classLabel.setFont(
            new Font("Arial", Font.BOLD, 20)
        );

        cmbEggClass = new JComboBox<>(eggClasses);

        cmbEggClass.setFont(
            new Font("Arial", Font.PLAIN, 18)
        );

        cmbEggClass.setBackground(Color.WHITE);



        JLabel priceLabel = new JLabel(
            "PRICE PER TRAY (12 EGGS)"
        );

        priceLabel.setFont(
            new Font("Arial", Font.BOLD, 17)
        );

        lblPrice = new JLabel("PHP 120.00");

        lblPrice.setFont(
            new Font("Arial", Font.BOLD, 25)
        );

        lblPrice.setForeground(brown);



        JLabel quantityLabel = new JLabel(
            "NUMBER OF WHOLE TRAYS"
        );

        quantityLabel.setFont(
            new Font("Arial", Font.BOLD, 20)
        );

        txtQuantity = new JTextField("1");

        styleTextField(txtQuantity);



        JPanel summary = new JPanel(
            new GridLayout(3, 2, 15, 20)
        );

        summary.setBackground(Color.WHITE);

        summary.setBorder(
            new CompoundBorder(
                new LineBorder(orange, 2),
                new EmptyBorder(25, 25, 25, 25)
            )
        );

        JLabel subtotalLabel = new JLabel("SUBTOTAL:");

        JLabel vatLabel = new JLabel("VAT (12%):");

        JLabel totalLabel = new JLabel("TOTAL AMOUNT:");

        lblSubtotal = new JLabel("PHP 0.00");

        lblVAT = new JLabel("PHP 0.00");

        lblTotal = new JLabel("PHP 0.00");

        subtotalLabel.setFont(
            new Font("Arial", Font.BOLD, 17)
        );

        vatLabel.setFont(
            new Font("Arial", Font.BOLD, 17)
        );

        totalLabel.setFont(
            new Font("Arial", Font.BOLD, 20)
        );

        lblSubtotal.setFont(
            new Font("Arial", Font.PLAIN, 18)
        );

        lblVAT.setFont(
            new Font("Arial", Font.PLAIN, 18)
        );

        lblTotal.setFont(
            new Font("Arial", Font.BOLD, 25)
        );

        lblTotal.setForeground(brown);

        summary.add(subtotalLabel);
        summary.add(lblSubtotal);

        summary.add(vatLabel);
        summary.add(lblVAT);

        summary.add(totalLabel);
        summary.add(lblTotal);


        JButton btnCalculate = new JButton("CALCULATE");

        JButton btnProcess = new JButton("PROCESS ORDER");

        JButton btnClear = new JButton("CLEAR");

        JButton btnExit = new JButton("EXIT");

        styleButton(btnCalculate);
        styleButton(btnProcess);
        styleButton(btnClear);
        styleButton(btnExit);

        JPanel buttons = new JPanel(
            new GridLayout(1, 4, 15, 15)
        );

        buttons.setBackground(cream);

        buttons.add(btnCalculate);
        buttons.add(btnProcess);
        buttons.add(btnClear);
        buttons.add(btnExit);

        // =========================
        // ADD COMPONENTS
        // =========================

        gbc.gridx = 0;
        gbc.gridy = 0;
        main.add(customerLabel, gbc);

        gbc.gridy = 1;
        main.add(txtName, gbc);

        gbc.gridy = 2;
        main.add(classLabel, gbc);

        gbc.gridy = 3;
        main.add(cmbEggClass, gbc);

        gbc.gridy = 4;
        main.add(priceLabel, gbc);

        gbc.gridy = 5;
        main.add(lblPrice, gbc);

        gbc.gridy = 6;
        main.add(quantityLabel, gbc);

        gbc.gridy = 7;
        main.add(txtQuantity, gbc);

        gbc.gridy = 8;
        main.add(summary, gbc);

        gbc.gridy = 9;
        main.add(buttons, gbc);

        JScrollPane mainScroll = new JScrollPane(main);

        mainScroll.setBorder(null);

        mainScroll.getVerticalScrollBar().setUnitIncrement(20);

        add(mainScroll, BorderLayout.CENTER);


        cmbEggClass.addActionListener(e -> {

            updatePrice();
            calculateTotal();

        });

        txtQuantity.addActionListener(e -> calculateTotal());

        btnCalculate.addActionListener(e -> calculateTotal());

        btnProcess.addActionListener(e -> processOrder());

        btnClear.addActionListener(e -> clearFields());

        btnExit.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to exit?",
                "EXIT SYSTEM",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }

        });

        updatePrice();
        calculateTotal();

        setVisible(true);
    }

    // =========================
    // TEXT FIELD DESIGN
    // =========================

    private void styleTextField(JTextField field) {

        field.setFont(
            new Font("Arial", Font.PLAIN, 18)
        );

        field.setBorder(
            new CompoundBorder(
                new LineBorder(orange, 1),
                new EmptyBorder(12, 12, 12, 12)
            )
        );

    }


    private void styleButton(JButton button) {

        button.setBackground(brown);
        button.setForeground(Color.WHITE);

        button.setFont(
            new Font("Arial", Font.BOLD, 15)
        );

        button.setFocusPainted(false);

        button.setBorder(
            new EmptyBorder(15, 10, 15, 10)
        );

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

    }



    private void updatePrice() {

        int selectedIndex = cmbEggClass.getSelectedIndex();

        pricePerTray = prices[selectedIndex];

        lblPrice.setText(
            "PHP " + money.format(pricePerTray)
        );

    }


    private boolean calculateTotal() {

        try {

            int quantity = Integer.parseInt(
                txtQuantity.getText().trim()
            );

            if (quantity <= 0) {
                throw new NumberFormatException();
            }

            subtotal = pricePerTray * quantity;

            vat = subtotal * VAT_RATE;

            total = subtotal + vat;

            lblSubtotal.setText(
                "PHP " + money.format(subtotal)
            );

            lblVAT.setText(
                "PHP " + money.format(vat)
            );

            lblTotal.setText(
                "PHP " + money.format(total)
            );

            return true;

        } catch (NumberFormatException e) {

            lblSubtotal.setText("PHP 0.00");
            lblVAT.setText("PHP 0.00");
            lblTotal.setText("PHP 0.00");

            return false;

        }

    }


    private void processOrder() {

        String name = txtName.getText().trim();

        if (name.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter customer name."
            );

            txtName.requestFocus();
            return;

        }

        if (!calculateTotal()) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter a valid whole number of trays."
            );

            txtQuantity.requestFocus();
            return;

        }

        int quantity = Integer.parseInt(
            txtQuantity.getText().trim()
        );

        String eggClass = (String) cmbEggClass.getSelectedItem();

        String date = LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss")
        );


        JPanel receiptPanel = new JPanel();

        receiptPanel.setLayout(
            new BorderLayout(10, 10)
        );

        receiptPanel.setBackground(cream);

        receiptPanel.setBorder(
            new CompoundBorder(
                new LineBorder(brown, 2),
                new EmptyBorder(20, 25, 20, 25)
            )
        );

        // RECEIPT HEADER

        JPanel header = new JPanel(
            new GridLayout(3, 1)
        );

        header.setBackground(brown);

        JLabel storeName = new JLabel(
            "EGG HOUSE",
            SwingConstants.CENTER
        );

        storeName.setFont(
            new Font("Arial", Font.BOLD, 28)
        );

        storeName.setForeground(Color.WHITE);

        JLabel storeSubtitle = new JLabel(
            "FRESH EGGS - BEST QUALITY",
            SwingConstants.CENTER
        );

        storeSubtitle.setFont(
            new Font("Arial", Font.BOLD, 12)
        );

        storeSubtitle.setForeground(Color.WHITE);

        JLabel receiptTitle = new JLabel(
            "ORDER RECEIPT",
            SwingConstants.CENTER
        );

        receiptTitle.setFont(
            new Font("Arial", Font.BOLD, 15)
        );

        receiptTitle.setForeground(Color.WHITE);

        header.add(storeName);
        header.add(storeSubtitle);
        header.add(receiptTitle);

       

        JTextArea details = new JTextArea();

        details.setEditable(false);

        details.setBackground(cream);

        details.setFont(
            new Font("Monospaced", Font.PLAIN, 14)
        );

        details.setText(
            "\nCUSTOMER INFORMATION\n" +
            "----------------------------------------\n" +
            "Customer : " + name + "\n" +
            "Date     : " + date + "\n" +
            "----------------------------------------\n\n" +

            "ORDER DETAILS\n" +
            "----------------------------------------\n" +
            "Egg Class      : " + eggClass + "\n" +
            "Quantity       : " + quantity + " Tray(s)\n" +
            "Price per Tray : PHP " +
            money.format(pricePerTray) + "\n" +
            "----------------------------------------\n\n" +

            "PAYMENT SUMMARY\n" +
            "----------------------------------------\n" +
            "Subtotal       : PHP " +
            money.format(subtotal) + "\n" +

            "VAT (12%)      : PHP " +
            money.format(vat) + "\n" +

            "----------------------------------------\n"
        );

        // TOTAL AMOUNT

        JPanel totalPanel = new JPanel(
            new GridLayout(2, 1)
        );

        totalPanel.setBackground(
            new Color(245, 222, 179)
        );

        totalPanel.setBorder(
            new EmptyBorder(15, 10, 15, 10)
        );

        JLabel totalText = new JLabel(
            "TOTAL AMOUNT",
            SwingConstants.CENTER
        );

        totalText.setFont(
            new Font("Arial", Font.BOLD, 17)
        );

        totalText.setForeground(brown);

        JLabel totalAmount = new JLabel(
            "PHP " + money.format(total),
            SwingConstants.CENTER
        );

        totalAmount.setFont(
            new Font("Arial", Font.BOLD, 28)
        );

        totalAmount.setForeground(brown);

        totalPanel.add(totalText);
        totalPanel.add(totalAmount);

        // FOOTER

        JLabel footer = new JLabel(
            "<html><center>" +
            "THANK YOU FOR BUYING!<br>" +
            "PLEASE COME AGAIN!" +
            "</center></html>",
            SwingConstants.CENTER
        );

        footer.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        footer.setForeground(brown);

        // ASSEMBLE RECEIPT

        receiptPanel.add(
            header,
            BorderLayout.NORTH
        );

        receiptPanel.add(
            details,
            BorderLayout.CENTER
        );

        JPanel bottom = new JPanel(
            new BorderLayout(5, 10)
        );

        bottom.setBackground(cream);

        bottom.add(
            totalPanel,
            BorderLayout.NORTH
        );

        bottom.add(
            footer,
            BorderLayout.SOUTH
        );

        receiptPanel.add(
            bottom,
            BorderLayout.SOUTH
        );

        // DISPLAY RECEIPT

        JOptionPane.showMessageDialog(
            this,
            receiptPanel,
            "EGG HOUSE - CUSTOMER RECEIPT",
            JOptionPane.PLAIN_MESSAGE
        );

        // NEW ORDER

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Do you want to create another order?",
            "NEW ORDER",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            clearFields();

        }

    }

    // =========================
    // CLEAR FIELDS
    // =========================

    private void clearFields() {

        txtName.setText("");

        txtQuantity.setText("1");

        cmbEggClass.setSelectedIndex(0);

        updatePrice();

        calculateTotal();

        txtName.requestFocus();

    }

    

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new EggPricingProgramUsingJOptionPane2();

        });

    }

}
