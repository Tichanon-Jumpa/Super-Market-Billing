import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SuperMarketBilling {
    public static void main(String[] args) {
        new SuperMarketBilling_GUI();
    }
}

class SuperMarketBilling_GUI extends JFrame {
    private JCheckBox egg, pt, tf, ck, fa,
            jr, in, apf, gc, fs,
            ts, csc, clis, bs, sticp,
            sd, foj, dw, gt, cc,
            pc, cb, cd, bc, cp,
            vc, cs, fo, pp, vdvcd;

    private JTextField eggQty, ptQty, tfQty, ckQty, faQty,
            jrQty, inQty, apfQty, gcQty, fsQty,
            tsQty, cscQty, clisQty, bsQty, sticpQty,
            sdQty, fojQty, dwQty, gtQty, ccQty,
            pcQty, cbQty, cdQty, bcQty, cpQty,
            vcQty, csQty, foQty, ppQty, vdvcdQty;

    private JLabel tax, subTotal, total;
    private JTextArea displayArea;

    public SuperMarketBilling_GUI() {
        setTitle("Super Market Billing");
        setSize(1300, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setupComponents();
        setupButtons();
        setVisible(true);
    }

    private void setupComponents() {
        JPanel selectPanel = new JPanel(new GridLayout(2, 3, 10, 10));
        selectPanel.setBackground(new Color(58, 57, 58));
        add(selectPanel, BorderLayout.CENTER);
        addCategory(selectPanel, "Fresh food", new JCheckBox[] {egg = new JCheckBox("Egg"),
                        pt = new JCheckBox("Pork tenderloin"),
                        tf = new JCheckBox("Tilapia fish"),
                        ck = new JCheckBox("Chinese kale"),
                        fa = new JCheckBox("Fuji apple")},
                new JTextField[] {eggQty = createQtyField(egg),
                        ptQty = createQtyField(pt),
                        tfQty = createQtyField(tf),
                        ckQty = createQtyField(ck),
                        faQty = createQtyField(fa)});

        addCategory(selectPanel, "Dry food", new JCheckBox[] {jr = new JCheckBox("Jasmine rice"),
                        in = new JCheckBox("Instant noodles"),
                        apf = new JCheckBox("All-purpose flour"),
                        gc = new JCheckBox("Ground chili"),
                        fs = new JCheckBox("Fish sauce")},
                new JTextField[] {jrQty = createQtyField(jr),
                        inQty = createQtyField(in),
                        apfQty = createQtyField(apf),
                        gcQty = createQtyField(gc),
                        fsQty = createQtyField(fs)});

        addCategory(selectPanel, "Canned and packaged food", new JCheckBox[] {ts = new JCheckBox("Canned sardines in tomato sauce"),
                        csc = new JCheckBox("Canned sweet corn"),
                        clis = new JCheckBox("Canned lychee in syrup"),
                        bs = new JCheckBox("Bottled chicken essence"),
                        sticp = new JCheckBox("Steamed tuna in curry paste")},
                new JTextField[] {tsQty = createQtyField(ts),
                        cscQty = createQtyField(csc),
                        clisQty = createQtyField(clis),
                        bsQty = createQtyField(bs),
                        sticpQty = createQtyField(sticp)});

        addCategory(selectPanel, "Beverages", new JCheckBox[] {sd = new JCheckBox("Soft drink"),
                        foj = new JCheckBox("Fresh orange juice"),
                        dw = new JCheckBox("Drinking water"),
                        gt = new JCheckBox("Ready-to-drink green tea"),
                        cc = new JCheckBox("Canned coffee")},
                new JTextField[] {sdQty = createQtyField(sd),
                        fojQty = createQtyField(foj),
                        dwQty = createQtyField(dw),
                        gtQty = createQtyField(gt),
                        ccQty = createQtyField(cc)});

        addCategory(selectPanel, "Snacks", new JCheckBox[] {pc = new JCheckBox("Potato chips"),
                        cb = new JCheckBox("Chocolate bar"),
                        cd = new JCheckBox("Candy"),
                        bc = new JCheckBox("Butter cookies"),
                        cp = new JCheckBox("Caramel popcorn")},
                new JTextField[] {pcQty = createQtyField(pc),
                        cbQty = createQtyField(cb),
                        cdQty = createQtyField(cd),
                        bcQty = createQtyField(bc),
                        cpQty = createQtyField(cp)});

        addCategory(selectPanel, "Supplements", new JCheckBox[] {vc = new JCheckBox("Vitamin C"),
                        cs = new JCheckBox("Calcium supplement"),
                        fo = new JCheckBox("Fish oil"),
                        pp = new JCheckBox("Protein powder"),
                        vdvcd = new JCheckBox("Vita Day Vitamin C drink")},
                new JTextField[] {vcQty = createQtyField(vc),
                        csQty = createQtyField(cs),
                        foQty = createQtyField(fo),
                        ppQty = createQtyField(pp),
                        vdvcdQty = createQtyField(vdvcd)});

        JPanel productPanel = new JPanel();
        productPanel.setLayout(new BorderLayout());
        displayArea = new JTextArea(10, 40);
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        displayArea.setBackground(new Color(214, 212, 212));
        JScrollPane scrollPane = new JScrollPane(displayArea);
        productPanel.add(scrollPane, BorderLayout.CENTER);
        add(productPanel, BorderLayout.EAST);

        JPanel summaryPanel = new JPanel(new GridLayout(3, 1, 0, 0));
        summaryPanel.setBackground(new Color(243, 183, 161));
        subTotal = new JLabel("SubTotal: 0.00");
        tax = new JLabel("Tax (7% VAT): 0.00");
        total = new JLabel("Total: 0.00");

        subTotal.setFont(new Font("Arial", Font.PLAIN, 16));
        tax.setFont(new Font("Arial", Font.PLAIN, 16));
        total.setFont(new Font("Arial", Font.BOLD, 18));

        summaryPanel.add(subTotal);
        summaryPanel.add(tax);
        summaryPanel.add(total);

        productPanel.add(summaryPanel, BorderLayout.SOUTH);
    }

    private void setupButtons() {
        JButton totalBtn = new JButton("Calculate Total");
        JButton resetBtn = new JButton("Reset");

        totalBtn.setBackground(new Color(121, 214, 17));  // Forest Green
        totalBtn.setForeground(Color.WHITE);
        totalBtn.setFont(new Font("Arial", Font.BOLD, 14));

        resetBtn.setBackground(new Color(225, 79, 174));  // Tomato Red
        resetBtn.setForeground(Color.WHITE);
        resetBtn.setFont(new Font("Arial", Font.BOLD, 14));

        totalBtn.addActionListener(e -> calculateTotal());
        resetBtn.addActionListener(e -> resetFields());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(totalBtn);
        buttonPanel.add(resetBtn);
        buttonPanel.setBackground(new Color(106, 131, 237));

        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void addCategory(JPanel panel, String title, JCheckBox[] items, JTextField[] quantities) {
        JPanel categoryPanel = new JPanel();
        categoryPanel.setLayout(new GridLayout(0, 1, 0, 0));
        categoryPanel.add(new JLabel(title));
        categoryPanel.setBackground(new Color(210, 239, 217));

        for (int i = 0; i < items.length; i++) {
            JPanel itemPanel = new JPanel();
            itemPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
            itemPanel.add(items[i]).setBackground(new Color(239, 225, 130));
            itemPanel.add(quantities[i]).setBackground(new Color(239, 190, 213, 255));
            categoryPanel.add(itemPanel);
            itemPanel.setBackground(new Color(165, 205, 234));
        }
        panel.add(categoryPanel);
    }

    private JTextField createQtyField(JCheckBox checkBox) {
        JTextField qtyField = new JTextField("0");
        qtyField.setPreferredSize(new Dimension(65, 30  ));
        qtyField.setFont(new Font("Arial", Font.PLAIN, 14));

        qtyField.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                try {
                    int qty = Integer.parseInt(qtyField.getText());
                    if (qty <= 0) {
                        qtyField.setText("0");
                        checkBox.setSelected(false);
                    }
                    else{
                        checkBox.setSelected(true);
                    }
                } catch (NumberFormatException ex) {
                    qtyField.setText("");
                    checkBox.setSelected(false);
                }
            }
        });

        checkBox.addActionListener(e -> {
            if (checkBox.isSelected()) {
                qtyField.setText("1");
            } else {
                qtyField.setText("0");
            }
        });
        return qtyField;
    }

    private void calculateTotal() {
        double totalCost = 0;
        double taxableCost = 0;
        JTextField[] qtyFieldstotalCost = {eggQty, ptQty, tfQty, ckQty, faQty, jrQty, inQty, apfQty, gcQty, fsQty, tsQty, cscQty, clisQty, bsQty, sticpQty};

        JCheckBox[] checkboxestotalCost = {egg, pt, tf, ck, fa, jr, in, apf, gc, fs, ts, csc, clis, bs, sticp};

        double[] pricestotalCost = {4, 24, 90, 4, 25, 30, 6, 35, 20, 25, 18, 25, 45, 35, 30};

        for (int i = 0; i < checkboxestotalCost.length; i++) {
            totalCost += calculateItemCost(checkboxestotalCost[i], qtyFieldstotalCost[i], pricestotalCost[i]);
        }

        JTextField[] qtyFieldstaxableCost = {sdQty, fojQty, dwQty, gtQty, ccQty,pcQty, cbQty, cdQty, bcQty, cpQty, vcQty, csQty, foQty, ppQty, vdvcdQty};

        JCheckBox[] checkboxestaxableCost = {sd, foj, dw, gt, cc, pc, cb, cd, bc, cp, vc, cs, fo, pp, vdvcd};

        double[] pricestaxableCost = {30, 20, 13, 20, 15, 20, 25, 1, 25, 20, 12, 6.7, 5, 1200, 15};

        for (int i = 0; i < checkboxestaxableCost.length; i++) {
            taxableCost += calculateItemCost(checkboxestaxableCost[i], qtyFieldstaxableCost[i], pricestaxableCost[i]);
        }

        double taxVal = taxableCost * 0.07;
        double subTotalVal = totalCost + taxableCost;
        double totalVal = subTotalVal + taxVal;

        subTotal.setText("SubTotal: " + String.format("%.2f", subTotalVal));
        tax.setText("Tax (7% VAT): " + String.format("%.2f", taxVal));
        total.setText("Total: " + String.format("%.2f", totalVal));
        updateDisplayArea();
    }

    private double calculateItemCost(JCheckBox item, JTextField qtyField, double price) {
        if (item.isSelected()) {
            int qty = Integer.parseInt(qtyField.getText());
            return qty * price;
        }
        return 0;
    }

    private void resetFields() {
        JTextField[] qtyFields = {eggQty, ptQty, tfQty, ckQty, faQty, jrQty, inQty, apfQty, gcQty, fsQty,
                tsQty, cscQty, clisQty, bsQty, sticpQty, sdQty, fojQty, dwQty, gtQty, ccQty,
                pcQty, cbQty, cdQty, bcQty, cpQty, vcQty, csQty, foQty, ppQty, vdvcdQty};

        JCheckBox[] checkboxes = {egg, pt, tf, ck, fa, jr, in, apf, gc, fs, ts, csc, clis, bs,
                sticp, sd, foj, dw, gt, cc, pc, cb, cd, bc, cp, vc, cs, fo, pp, vdvcd};

        for (JTextField field : qtyFields) {
            field.setText("0");
        }

        for (JCheckBox checkbox : checkboxes) {
            checkbox.setSelected(false);
        }
        subTotal.setText("SubTotal: 0.00");
        tax.setText("Tax (7% VAT): 0.00");
        total.setText("Total: 0.00");

        displayArea.setText("");
    }

    private void updateDisplayArea() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-15s %-8s %-8s %-7s", "Item", "Price", "Qty", "Total"))
            .append("\n----------------------------------------\n");
        JCheckBox[] checkboxes = {egg, pt, tf, ck, fa, jr, in, apf, gc, fs, ts, csc, clis, bs,
                sticp, sd, foj, dw, gt, cc, pc, cb, cd, bc, cp, vc, cs, fo, pp, vdvcd};

        JTextField[] qtyFields = {eggQty, ptQty, tfQty, ckQty, faQty, jrQty, inQty, apfQty, gcQty, fsQty,
                tsQty, cscQty, clisQty, bsQty, sticpQty, sdQty, fojQty, dwQty, gtQty, ccQty,
                pcQty, cbQty, cdQty, bcQty, cpQty, vcQty, csQty, foQty, ppQty, vdvcdQty};

        double[] prices = {4, 24, 90, 4, 25, 30, 6, 35, 20, 25, 18, 25, 45, 35, 30, 30, 20, 13, 20, 15, 20, 25, 1, 25, 20, 12, 6.7, 5, 1200, 15};

        for (int i = 0; i < checkboxes.length; i++) {
            appendItemDetails(sb, checkboxes[i], qtyFields[i], prices[i]);
        }

        sb.append("\n----------------------------------------\n")
                .append(subTotal.getText()).append(System.lineSeparator())
                .append(tax.getText()).append(System.lineSeparator())
                .append(total.getText()).append(System.lineSeparator());
        displayArea.setText(sb.toString());
    }

    private void appendItemDetails(StringBuilder sb, JCheckBox item, JTextField qtyField, double price) {
        if (item.isSelected() && !qtyField.getText().isEmpty()) {
            int qty = Integer.parseInt(qtyField.getText());
            double total = calculateItemCost(item, qtyField, price);
            String itemText = item.getText();

            String formattedPrice = String.format("%.2f", price);
            String formattedTotal = String.format("%.2f", total);
            if (itemText.length() > 15) {
                int lastSpaceIndex = itemText.lastIndexOf(' ', 15);
                if (lastSpaceIndex == -1) lastSpaceIndex = 15;
                String firstPart = itemText.substring(0, lastSpaceIndex);
                String secondPart = itemText.substring(lastSpaceIndex).trim();

                sb.append(String.format("%-15s %-8s %-8s %-7s\n", firstPart, formattedPrice, qty, formattedTotal))
                    .append(String.format("%-15s\n", secondPart));
            } else {
                sb.append(String.format("%-15s %-8s %-8s %-7s\n", itemText, formattedPrice, qty, formattedTotal));
            }
        }
    }
}
