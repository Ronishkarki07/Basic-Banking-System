import java.awt.*;
import java.util.*;
import javax.swing.*;
import java.awt.event.*;

public class GUI extends JFrame {
    private Transaction transferObject = new Transaction();
    private StringBuilder sbAllData = new StringBuilder();
    private LinkedList<Account> globalAccounts;
    private JLabel showAllData;
    private JButton showAllButton, depositButton, withdrawButton, transferButton;
    private JButton depositSectionButton, withdrawSectionButton, transferSectionButton;
    private JTextField accDeposit, accWithdraw, acc1Transfer, acc2Transfer, depositInput, withdrawInput, transferAmount;

    private ReadAccounts fileWriter;
    private JLabel statusLabel;

    private JPanel showAllPanel, depositPanel, withdrawPanel, transferPanel;

    public GUI(LinkedList<Account> accounts, ReadAccounts writer) {
        super("Banking System");
        this.globalAccounts = accounts;
        this.fileWriter = writer;

        getContentPane().setBackground(new Color(215, 250, 215)); // Soft green
        setSize(1000, 700);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        updateAccountDataString();

        JLabel titleLabel = new JLabel("Banking System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setOpaque(true);
        titleLabel.setBackground(new Color(102, 204, 102));
        titleLabel.setForeground(Color.black);
        titleLabel.setBounds(0, 0, 1000, 50);
        add(titleLabel);

        showAllButton = new JButton("Show All");
        showAllButton.setBounds(50, 80, 150, 40);
        add(showAllButton);

        depositSectionButton = new JButton("Deposit");
        depositSectionButton.setBounds(200, 80, 150, 40);
        add(depositSectionButton);

        withdrawSectionButton = new JButton("Withdraw");
        withdrawSectionButton.setBounds(350, 80, 150, 40);
        add(withdrawSectionButton);

        transferSectionButton = new JButton("Transfer");
        transferSectionButton.setBounds(500, 80, 150, 40);
        add(transferSectionButton);

        showAllPanel = new JPanel();
        showAllPanel.setLayout(null);
        showAllPanel.setBounds(100, 140, 800, 150);
        showAllPanel.setBackground(getContentPane().getBackground());

        showAllData = new JLabel();
        showAllData.setBounds(130, 0, 800, 140);
        showAllData.setFont(new Font("Arial", Font.PLAIN, 14));
        showAllData.setVerticalAlignment(JLabel.TOP);
        showAllData.setOpaque(true);
        showAllData.setBackground(getContentPane().getBackground());
        showAllPanel.add(showAllData);
        showAllPanel.setVisible(false);
        add(showAllPanel);

        depositPanel = new JPanel(null);
        depositPanel.setBounds(150, 225, 800, 175);
        depositPanel.setBackground(getContentPane().getBackground());

        accDeposit = new JTextField();
        accDeposit.setBounds(70, 60, 120, 40);
        addPlaceholder(accDeposit, "Account Number");
        depositPanel.add(accDeposit);

        depositInput = new JTextField();
        depositInput.setBounds(200, 60, 120, 40);
        addPlaceholder(depositInput, "Amount");
        depositPanel.add(depositInput);

        depositButton = new JButton("Deposit");
        depositButton.setBounds(135, 120, 120, 40);
        depositButton.setBackground(new Color(0, 153, 0));
        depositButton.setForeground(Color.WHITE);
        depositButton.setOpaque(true);
        depositButton.setBorderPainted(false);
        depositPanel.add(depositButton);

        depositPanel.setVisible(false);
        add(depositPanel);

        withdrawPanel = new JPanel(null);
        withdrawPanel.setBounds(150, 225, 800, 175);
        withdrawPanel.setBackground(getContentPane().getBackground());

        accWithdraw = new JTextField();
        accWithdraw.setBounds(70, 60, 120, 40);
        addPlaceholder(accWithdraw, "Account Number");
        withdrawPanel.add(accWithdraw);

        withdrawInput = new JTextField();
        withdrawInput.setBounds(200, 60, 120, 40);
        addPlaceholder(withdrawInput, "Amount");
        withdrawPanel.add(withdrawInput);

        withdrawButton = new JButton("Withdraw");
        withdrawButton.setBounds(135, 120, 120, 40);
        withdrawButton.setBackground(new Color(204, 0, 0));
        withdrawButton.setForeground(Color.WHITE);
        withdrawButton.setOpaque(true);
        withdrawButton.setBorderPainted(false);
        withdrawPanel.add(withdrawButton);

        withdrawPanel.setVisible(false);
        add(withdrawPanel);

        transferPanel = new JPanel(null);
        transferPanel.setBounds(150, 225, 800, 175);
        transferPanel.setBackground(getContentPane().getBackground());

        acc1Transfer = new JTextField();
        acc1Transfer.setBounds(0, 60, 120, 40);
        addPlaceholder(acc1Transfer, "From Account");
        transferPanel.add(acc1Transfer);

        acc2Transfer = new JTextField();
        acc2Transfer.setBounds(130, 60, 120, 40);
        addPlaceholder(acc2Transfer, "To Account");
        transferPanel.add(acc2Transfer);

        transferAmount = new JTextField();
        transferAmount.setBounds(260, 60, 120, 40);
        addPlaceholder(transferAmount, "Amount");
        transferPanel.add(transferAmount);

        transferButton = new JButton("Transfer");
        transferButton.setBounds(130, 120, 120, 40);
        transferButton.setBackground(new Color(0, 153, 0));
        transferButton.setForeground(Color.WHITE);
        transferButton.setOpaque(true);
        transferButton.setBorderPainted(false);
        transferPanel.add(transferButton);

        transferPanel.setVisible(false);
        add(transferPanel);

        statusLabel = new JLabel();
        statusLabel.setForeground(Color.BLACK);
        statusLabel.setBounds(130, 400, 800, 80);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        add(statusLabel);

        showAllButton.addActionListener(e -> {
            updateAccountDataString();
            showAllData.setText("<html>" + sbAllData.toString().replace("||", "<br>") + "</html>");
            showAllData.setVisible(true);
            showAllPanel.setVisible(true);
            depositPanel.setVisible(false);
            withdrawPanel.setVisible(false);
            transferPanel.setVisible(false);
        });

        depositSectionButton.addActionListener(e -> {
            statusLabel.setText("");
            showAllPanel.setVisible(true);
            depositPanel.setVisible(true);
            withdrawPanel.setVisible(false);
            transferPanel.setVisible(false);
        });

        withdrawSectionButton.addActionListener(e -> {
            statusLabel.setText("");
            showAllPanel.setVisible(true);
            depositPanel.setVisible(false);
            withdrawPanel.setVisible(true);
            transferPanel.setVisible(false);
        });

        transferSectionButton.addActionListener(e -> {
            statusLabel.setText("");
            showAllPanel.setVisible(true);
            depositPanel.setVisible(false);
            withdrawPanel.setVisible(false);
            transferPanel.setVisible(true);
        });

        depositButton.addActionListener(e -> {
            try {
                int accNum = Integer.parseInt(accDeposit.getText().trim());
                int amount = Integer.parseInt(depositInput.getText().trim());
                for (Account acc : globalAccounts) {
                    if (acc.getAccountNum() == accNum) {
                        acc.deposit(amount);
                        System.out.println("\nDeposited Rs." + amount + " to " + acc.getFirstName() + " " + acc.getLastName() +
                                " account number " + acc.getAccountNum() +
                                " \nYour new Balance of account number "+ acc.getAccountNum() + " is Rs." + acc.getBalance());
                        statusLabel.setText("<html>" + "Deposited Rs." + amount + " to " + acc.getFirstName() + " " + acc.getLastName() +
                                " account number " + acc.getAccountNum() +
                                " <br> Your new Balance of account number "+ acc.getAccountNum() + " is Rs." + acc.getBalance() + "<html>");
                        fileWriter.updateAllAccountsCSV(globalAccounts);
                        updateAccountDataString();
                        showAllData.setText("<html>" + sbAllData.toString().replace("||", "<br>") + "</html>");
                        break;
                    }else{
                        statusLabel.setText("Account not found");
                    }
                }
            } catch (Exception ex) {
                statusLabel.setText("Invalid input.");
            }
        });

        withdrawButton.addActionListener(e -> {
            try {
                int accNum = Integer.parseInt(accWithdraw.getText().trim());
                int amount = Integer.parseInt(withdrawInput.getText().trim());
                for (Account acc : globalAccounts) {
                    if (acc.getAccountNum() == accNum) {
                        if (acc.getBalance() >= amount) {
                            acc.withdraw(amount);
                            System.out.println("\n" + acc.getFirstName() + " " + acc.getLastName() +
                                    " withdrew Rs." + amount + " from account number " + acc.getAccountNum() +
                                    " \nYour remaining Balance of account number " + acc.getAccountNum() + " is Rs." + acc.getBalance() );
                            statusLabel.setText("<html>" +acc.getFirstName() + " " + acc.getLastName() +
                                    " withdrew Rs." + amount + " from account number " + acc.getAccountNum() +
                                    " <br> Your remaining Balance of account number " + acc.getAccountNum() + " is Rs." + acc.getBalance() + "<html>");
                            fileWriter.updateAllAccountsCSV(globalAccounts);
                            updateAccountDataString();
                            showAllData.setText("<html>" + sbAllData.toString().replace("||", "<br>") + "</html>");
                        } else {
                            statusLabel.setText("Insufficient balance in account number" + accNum);
                        }
                        break;
                    }else{
                        statusLabel.setText("Account not found");
                    }
                }
            } catch (Exception ex) {
                statusLabel.setText("Invalid input.");
            }
        });

        transferButton.addActionListener(e -> {
            try {
                int from = Integer.parseInt(acc1Transfer.getText().trim());
                int to = Integer.parseInt(acc2Transfer.getText().trim());
                int amount = Integer.parseInt(transferAmount.getText().trim());

                Account acc1 = null, acc2 = null;
                for (Account acc : globalAccounts) {
                    if (acc.getAccountNum() == from) acc1 = acc;
                    if (acc.getAccountNum() == to) acc2 = acc;
                }

                if (acc1 != null && acc2 != null) {
                    if (acc1.getBalance() >= amount) {
                        transferObject.transfer(acc1, acc2, amount);
                        System.out.println("\nTransferred Rs." + amount + " from account number " + acc1.getAccountNum() +
                                " to account number " + acc2.getAccountNum() + " \nYour new balance of account number " + acc1.getAccountNum()+
                                        " is Rs." + acc1.getBalance());
                        statusLabel.setText("<html>Transferred Rs." + amount + " from account number " + acc1.getAccountNum() +
                            " to account number " + acc2.getAccountNum() + " <br> Your new balance of account number " + acc1.getAccountNum()+
                            " is Rs." + acc1.getBalance() +"<html>");
                        fileWriter.updateAllAccountsCSV(globalAccounts);
                        updateAccountDataString();
                        showAllData.setText("<html>" + sbAllData.toString().replace("||", "<br>") + "</html>");
                    } else {
                        statusLabel.setText("Insufficient balance in account number" + from);
                    }
                } else {
                    statusLabel.setText("Account not found.");
                }
            } catch (Exception ex) {
                statusLabel.setText("Invalid input.");
            }
        });

        setVisible(true);
    }

    private void updateAccountDataString() {
        sbAllData.setLength(0);
        for (Account acc : globalAccounts) {
            sbAllData.append(acc.getFirstName()).append(" ")
                    .append(acc.getLastName()).append(" | Acc: ")
                    .append(acc.getAccountNum()).append(" | Balance: Rs.")
                    .append(acc.getBalance()).append(" || ");
        }
    }

    private void addPlaceholder(JTextField textField, String placeholder) {
        textField.setForeground(Color.GRAY);
        textField.setText(placeholder);
        textField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (textField.getText().equals(placeholder)) {
                    textField.setText("");
                    textField.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (textField.getText().isEmpty()) {
                    textField.setForeground(Color.GRAY);
                    textField.setText(placeholder);
                }
            }
        });
    }
}



