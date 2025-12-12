import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

class Account {
    String username;
    String password;
    double balance;

    Account(String username, String password, double balance) {
        this.username = username;
        this.password = password;
        this.balance = balance;
    }
}

public class BankGUI {

    static HashMap<String, Account> accounts = new HashMap<>();

    public static void main(String[] args) {

        // --- 10 Predefined Users ---
        accounts.put("user1", new Account("user1", "pass1", 1000));
        accounts.put("user2", new Account("user2", "pass2", 2000));
        accounts.put("user3", new Account("user3", "pass3", 3000));
        accounts.put("user4", new Account("user4", "pass4", 4000));
        accounts.put("user5", new Account("user5", "pass5", 5000));
        accounts.put("user6", new Account("user6", "pass6", 6000));
        accounts.put("user7", new Account("user7", "pass7", 7000));
        accounts.put("user8", new Account("user8", "pass8", 8000));
        accounts.put("user9", new Account("user9", "pass9", 9000));
        accounts.put("user10", new Account("user10", "pass10", 10000));

        SwingUtilities.invokeLater(() -> showMainMenu());
    }

    // =======================
    // MAIN MENU WINDOW
    // =======================
    static void showMainMenu() {
        JFrame frame = new JFrame("Bank System");
        frame.setSize(350, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new GridLayout(4, 1, 10, 10));

        JButton btnLogin = new JButton("Login");
        JButton btnCreate = new JButton("Create Account");
        JButton btnExit = new JButton("Exit");

        frame.add(new JLabel("   BANK MANAGEMENT SYSTEM", SwingConstants.CENTER));
        frame.add(btnLogin);
        frame.add(btnCreate);
        frame.add(btnExit);

        btnLogin.addActionListener(e -> {
            frame.dispose();
            showLoginWindow();
        });

        btnCreate.addActionListener(e -> {
            frame.dispose();
            showCreateAccountWindow();
        });

        btnExit.addActionListener(e -> System.exit(0));

        frame.setVisible(true);
    }

    // =======================
    // LOGIN WINDOW
    // =======================
    static void showLoginWindow() {
        JFrame frame = new JFrame("Login");
        frame.setSize(350, 200);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new GridLayout(4, 2, 10, 10));

        JTextField txtUser = new JTextField();
        JPasswordField txtPass = new JPasswordField();
        JButton btnLogin = new JButton("Login");
        JButton btnBack = new JButton("Back");

        frame.add(new JLabel("Username:"));
        frame.add(txtUser);

        frame.add(new JLabel("Password:"));
        frame.add(txtPass);

        frame.add(btnLogin);
        frame.add(btnBack);

        btnLogin.addActionListener(e -> {
            String user = txtUser.getText();
            String pass = new String(txtPass.getPassword());

            if (!accounts.containsKey(user)) {
                JOptionPane.showMessageDialog(frame, "User does not exist!");
                return;
            }

            Account acc = accounts.get(user);

            if (!acc.password.equals(pass)) {
                JOptionPane.showMessageDialog(frame, "Incorrect Password!");
                return;
            }

            JOptionPane.showMessageDialog(frame, "Login successful!");
            frame.dispose();
            showUserMenu(acc);
        });

        btnBack.addActionListener(e -> {
            frame.dispose();
            showMainMenu();
        });

        frame.setVisible(true);
    }

    // =======================
    // CREATE ACCOUNT WINDOW
    // =======================
    static void showCreateAccountWindow() {
        JFrame frame = new JFrame("Create Account");
        frame.setSize(350, 250);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new GridLayout(5, 2, 10, 10));

        JTextField txtUser = new JTextField();
        JTextField txtPass = new JTextField();
        JTextField txtBal = new JTextField();

        JButton btnCreate = new JButton("Create");
        JButton btnBack = new JButton("Back");

        frame.add(new JLabel("New Username:"));
        frame.add(txtUser);

        frame.add(new JLabel("Password:"));
        frame.add(txtPass);

        frame.add(new JLabel("Initial Deposit:"));
        frame.add(txtBal);

        frame.add(btnCreate);
        frame.add(btnBack);

        btnCreate.addActionListener(e -> {
            String user = txtUser.getText();
            String pass = txtPass.getText();

            if (accounts.containsKey(user)) {
                JOptionPane.showMessageDialog(frame, "Username already exists!");
                return;
            }

            try {
                double bal = Double.parseDouble(txtBal.getText());
                accounts.put(user, new Account(user, pass, bal));
                JOptionPane.showMessageDialog(frame, "Account created!");
                frame.dispose();
                showMainMenu();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid amount!");
            }
        });

        btnBack.addActionListener(e -> {
            frame.dispose();
            showMainMenu();
        });

        frame.setVisible(true);
    }

    // =======================
    // USER MENU WINDOW
    // =======================
    static void showUserMenu(Account acc) {
        JFrame frame = new JFrame("Welcome " + acc.username);
        frame.setSize(350, 250);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new GridLayout(5, 1, 10, 10));

        JButton btnBal = new JButton("Check Balance");
        JButton btnDep = new JButton("Deposit");
        JButton btnWdr = new JButton("Withdraw");
        JButton btnLogout = new JButton("Logout");

        frame.add(new JLabel("   Logged in as: " + acc.username, SwingConstants.CENTER));
        frame.add(btnBal);
        frame.add(btnDep);
        frame.add(btnWdr);
        frame.add(btnLogout);

        btnBal.addActionListener(e ->
                JOptionPane.showMessageDialog(frame, "Balance: ₹" + acc.balance));

        btnDep.addActionListener(e -> {
            String amount = JOptionPane.showInputDialog("Enter deposit amount:");
            try {
                acc.balance += Double.parseDouble(amount);
                JOptionPane.showMessageDialog(frame, "Deposited!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input!");
            }
        });

        btnWdr.addActionListener(e -> {
            String amount = JOptionPane.showInputDialog("Enter withdrawal amount:");
            try {
                double amt = Double.parseDouble(amount);
                if (amt > acc.balance) {
                    JOptionPane.showMessageDialog(frame, "Insufficient funds!");
                } else {
                    acc.balance -= amt;
                    JOptionPane.showMessageDialog(frame, "Withdrawn!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input!");
            }
        });

        btnLogout.addActionListener(e -> {
            frame.dispose();
            showMainMenu();
        });

        frame.setVisible(true);
}
}