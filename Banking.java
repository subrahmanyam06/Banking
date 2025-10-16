import javax.swing.*;
import java.awt.event.*;

public class Banking implements ActionListener {
    private int balance = 0;
    private JLabel balanceLabel;
    private JTextField inputField;

    public Banking() {
        JFrame frame = new JFrame("Bank App");
        frame.setSize(300, 200);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));

        inputField = new JTextField(10);
        balanceLabel = new JLabel("Balance: " + balance);
        JButton deposit = new JButton("Deposit");
        JButton withdraw = new JButton("Withdraw");

        frame.add(inputField);
        frame.add(deposit);
        frame.add(withdraw);
        frame.add(balanceLabel);

        deposit.addActionListener(this);
        withdraw.addActionListener(this);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        String text = inputField.getText();

        if (text.isEmpty()) {
            balanceLabel.setText("Enter an amount");
            return;
        }

        int amount;
        try {
            amount = Integer.parseInt(text);
            if (amount < 0) {
                balanceLabel.setText("Enter positive amount");
                inputField.setText("");
                return;
            }
        } catch (NumberFormatException ex) {
            balanceLabel.setText("Invalid input");
            inputField.setText("");
            return;
        }

        if (command.equals("Deposit")) {
            balance += amount;
            balanceLabel.setText("Balance: " + balance);
        } else if (command.equals("Withdraw")) {
            if (amount <= balance) {
                balance -= amount;
                balanceLabel.setText("Balance: " + balance);
            } else {
                balanceLabel.setText("Insufficient balance");
            }
        }
        inputField.setText("");
    }

    public static void main(String[] args) {
        new Banking();
    }
}
