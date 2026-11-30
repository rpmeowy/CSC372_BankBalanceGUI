import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class BankBalanceGUI extends JFrame implements ActionListener {

    private JTextField balanceField;
    private JTextField amountField;
    private JLabel displayLabel;

    private JButton setBalanceButton;
    private JButton depositButton;
    private JButton withdrawButton;

    private BankAccount account;

    public BankBalanceGUI() {

        setTitle("Bank Balance Application");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2, 5, 5));

        panel.add(new JLabel("Starting Balance:"));
        balanceField = new JTextField();
        panel.add(balanceField);

        panel.add(new JLabel("Amount:"));
        amountField = new JTextField();
        panel.add(amountField);

        setBalanceButton = new JButton("Set Balance");
        setBalanceButton.addActionListener(this);
        panel.add(setBalanceButton);

        depositButton = new JButton("Deposit");
        depositButton.addActionListener(this);
        panel.add(depositButton);

        withdrawButton = new JButton("Withdraw");
        withdrawButton.addActionListener(this);
        panel.add(withdrawButton);

        panel.add(new JLabel(""));

        panel.add(new JLabel("Current Balance:"));

        displayLabel = new JLabel("$0.00");
        panel.add(displayLabel);

        add(panel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {

            if (e.getSource() == setBalanceButton) {

                double balance =
                        Double.parseDouble(balanceField.getText());

                account = new BankAccount(balance);

                displayLabel.setText(
                        String.format("$%.2f", account.getBalance()));
            }

            if (e.getSource() == depositButton) {

                if (account == null) {
                    JOptionPane.showMessageDialog(this,
                            "Please set the starting balance first.");
                    return;
                }

                double amount =
                        Double.parseDouble(amountField.getText());

                account.deposit(amount);

                displayLabel.setText(
                        String.format("$%.2f", account.getBalance()));
            }

            if (e.getSource() == withdrawButton) {

                if (account == null) {
                    JOptionPane.showMessageDialog(this,
                            "Please set the starting balance first.");
                    return;
                }

                double amount =
                        Double.parseDouble(amountField.getText());

                account.withdraw(amount);

                displayLabel.setText(
                        String.format("$%.2f", account.getBalance()));
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Please enter a valid number.");
        }
    }

    public static void main(String[] args) {

        new BankBalanceGUI();
    }
}