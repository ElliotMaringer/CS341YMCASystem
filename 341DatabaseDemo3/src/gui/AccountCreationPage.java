package gui;

import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.regex.Pattern;

import javax.swing.*;

import database.Database;
import model.User;
import security.PasswordHash;

/**
 * GUI window for user account creation.
 * Allows input for username, password (with confirmation), and email,
 * includes validation checks, and inserts new user into the database.
 */
public class AccountCreationPage extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel creationPane;
    private JTextField userNameText;
    private JTextField emailText;
    private JPasswordField passwordText;
    private JPasswordField passConfirmText;
    private JLabel uniqueUserLabel = new JLabel("*must be unique*");
    private JLabel uniqueEmailLabel = new JLabel("*must be unique*");
    private boolean goodPass = false;
    private boolean matchPass = false;
    private boolean goodUser;
    private boolean goodEmail;
    private User user = new User();

    public AccountCreationPage() {
        setResizable(false);
        setTitle("Account Creation");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        creationPane = new JPanel();
        creationPane.setBackground(new Color(49, 49, 49));
        setContentPane(creationPane);
        creationPane.setLayout(null);

        initializeComponents();

        setSize(1280, 720);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Initializes and lays out all form components.
     * Adds input validation and create button logic.
     */
    private void initializeComponents() {
        // UI layout and labels
        JComponent navBar = new NavBar();
        navBar.setBounds(0, 0, 1280, 30);
        creationPane.add(navBar);

        JLabel lblNewLabel = new JLabel("<html><center>Create an Account!</html>");
        lblNewLabel.setForeground(Color.WHITE);
        lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 30));
        lblNewLabel.setBounds(553, 125, 157, 84);
        creationPane.add(lblNewLabel);

        // Username input
        JLabel userNameLabel = new JLabel("Username:");
        userNameLabel.setForeground(Color.WHITE);
        userNameLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
        userNameLabel.setHorizontalAlignment(SwingConstants.TRAILING);
        userNameLabel.setBounds(407, 243, 115, 47);
        creationPane.add(userNameLabel);

        userNameText = new JTextField();
        userNameText.setFont(new Font("Tahoma", Font.PLAIN, 18));
        userNameText.setBounds(533, 251, 198, 30);
        creationPane.add(userNameText);

        // Email input
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setHorizontalAlignment(SwingConstants.TRAILING);
        emailLabel.setForeground(Color.WHITE);
        emailLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
        emailLabel.setBounds(407, 417, 115, 47);
        creationPane.add(emailLabel);

        emailText = new JTextField();
        emailText.setFont(new Font("Tahoma", Font.PLAIN, 18));
        emailText.setBounds(532, 425, 198, 30);
        creationPane.add(emailText);

        // Password inputs
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setHorizontalAlignment(SwingConstants.TRAILING);
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
        passwordLabel.setBounds(407, 301, 115, 47);
        creationPane.add(passwordLabel);

        passwordText = new JPasswordField();
        passwordText.setBounds(533, 312, 198, 30);
        creationPane.add(passwordText);

        JLabel passConfirmLabel = new JLabel("Confirm Password:");
        passConfirmLabel.setHorizontalAlignment(SwingConstants.TRAILING);
        passConfirmLabel.setForeground(Color.WHITE);
        passConfirmLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
        passConfirmLabel.setBounds(324, 359, 198, 47);
        creationPane.add(passConfirmLabel);

        passConfirmText = new JPasswordField();
        passConfirmText.setBounds(533, 370, 198, 30);
        creationPane.add(passConfirmText);

        // Validation error labels
        JLabel passLengthLabel = new JLabel("*must be between 8-15 character long*");
        passLengthLabel.setForeground(Color.RED);
        passLengthLabel.setFont(new Font("Tahoma", Font.PLAIN, 16));
        passLengthLabel.setBounds(741, 311, 513, 28);
        creationPane.add(passLengthLabel);
        passLengthLabel.setVisible(false);

        JLabel passMatchLabel = new JLabel("*must match*");
        passMatchLabel.setForeground(Color.RED);
        passMatchLabel.setFont(new Font("Tahoma", Font.PLAIN, 16));
        passMatchLabel.setBounds(741, 372, 513, 28);
        creationPane.add(passMatchLabel);
        passMatchLabel.setVisible(false);

        uniqueEmailLabel.setForeground(Color.RED);
        uniqueEmailLabel.setFont(new Font("Tahoma", Font.PLAIN, 16));
        uniqueEmailLabel.setBounds(740, 418, 514, 47);
        creationPane.add(uniqueEmailLabel);
        uniqueEmailLabel.setVisible(false);

        uniqueUserLabel.setForeground(Color.RED);
        uniqueUserLabel.setFont(new Font("Tahoma", Font.PLAIN, 16));
        uniqueUserLabel.setBounds(741, 253, 513, 28);
        creationPane.add(uniqueUserLabel);
        uniqueUserLabel.setVisible(false);

        // Create account button
        JButton createButton = new JButton("Create Account");
        createButton.setFont(new Font("Tahoma", Font.PLAIN, 18));
        createButton.setBounds(553, 492, 157, 23);
        creationPane.add(createButton);
        createButton.setEnabled(false);

        // Username validation pattern
        String pattern1 = "[A-Za-z0-9]{5,16}";

        userNameText.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                if (!userNameText.getText().matches(pattern1)) {
                    uniqueUserLabel.setText("Username must be length between 5-15 characters, " +
                            "with letters, numbers, and no spaces");
                    uniqueUserLabel.setVisible(true);
                    goodUser = false;
                } else {
                    goodUser = true;
                    uniqueUserLabel.setVisible(false);
                    if (goodPass && matchPass && goodEmail) {
                        createButton.setEnabled(true);
                    }
                }
            }
        });

        passwordText.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                char[] input = passwordText.getPassword();
                if (input.length < 8) {
                    passLengthLabel.setVisible(true);
                    goodPass = false;
                } else {
                    passLengthLabel.setVisible(false);
                    goodPass = true;
                }
            }
        });

        passConfirmText.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                if (!Arrays.equals(passwordText.getPassword(), passConfirmText.getPassword())) {
                    passMatchLabel.setVisible(true);
                    matchPass = false;
                } else {
                    passMatchLabel.setVisible(false);
                    matchPass = true;
                }
            }
        });

        // Email validation pattern
        String pattern2 = "[A-Za-z0-9._!$?&%+-]+@[A-Za-z0-9.-]+\\.(com|org|edu|example|mail){1}";

        emailText.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                if (!emailText.getText().matches(pattern2)) {
                    uniqueEmailLabel.setText("<html>Invalid email, must contain [localName] \"@\" [domainName] " +
                            "and either .com, .org, .edu, .example, or .mail</html>");
                    uniqueEmailLabel.setVisible(true);
                    goodEmail = false;
                } else {
                    goodEmail = true;
                    uniqueEmailLabel.setVisible(false);
                    if (goodPass && matchPass && goodUser) {
                        createButton.setEnabled(true);
                    }
                }
            }
        });

        createButton.addMouseListener(new MouseAdapter() {
            public void mouseReleased(MouseEvent e) {
                if (createButton.isEnabled()) {
                    addUserToDatabase();
                }
            }
        });
    }

    /**
     * Checks for username/email uniqueness and adds user to the database if valid.
     */
    public void addUserToDatabase() {
        Database db = new Database();
        try {
            db.connect();
            ResultSet stmt = db.getUsernameAndEmail(userNameText.getText(), emailText.getText());

            if (stmt.next()) {
                if (stmt.getString(1) != null && stmt.getString(1).equals(userNameText.getText())) {
                    uniqueUserLabel.setText("Must be Unique");
                    uniqueUserLabel.setVisible(true);
                } else {
                    uniqueUserLabel.setVisible(false);
                }

                if (stmt.getString(2) != null && stmt.getString(2).equals(emailText.getText())) {
                    uniqueEmailLabel.setText("Must be Unique");
                    uniqueEmailLabel.setVisible(true);
                } else {
                    uniqueEmailLabel.setVisible(false);
                }
            }

            // If both username and email are unique, encrypt password and insert user
            if (!uniqueEmailLabel.isVisible() && !uniqueUserLabel.isVisible()) {
                String stringPass = new String(passwordText.getPassword());
                String hashed = PasswordHash.encrypt(stringPass);
                user.setPassword(hashed);

                user.setUsername(userNameText.getText());
                user.setEmail(emailText.getText());
                user.setUserType("User");
                user.setUserBalance(0.00);
                user.setStatus("active");

                db.addUser(user);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        } finally {
            db.disconnect();
            dispose();
            new LoginPage();
        }
    }
}