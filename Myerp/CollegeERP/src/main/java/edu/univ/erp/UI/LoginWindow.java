package edu.univ.erp.UI;
import edu.univ.erp.auth.Auth;
import javax.swing.*;
import java.awt.*;


public class LoginWindow extends JFrame {

    private JTextField userField;
    private JPasswordField passField;
    private JButton loginButton;

    private Auth authService;

    public LoginWindow() {

    authService = new Auth();
    ImageIcon userIcon = new ImageIcon(getClass().getResource("/icons/username.png"));
    ImageIcon passwordIcon = new ImageIcon(getClass().getResource("/icons/password.png"));
    //ImageIcon loginIcon = new ImageIcon(getClass().getResource("/icons/login-button.png"));
    ImageIcon logoIcon = new ImageIcon(getClass().getResource("/icons/erp-icon.png"));
    userIcon = new ImageIcon(
    userIcon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));

    passwordIcon = new ImageIcon(
    passwordIcon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH));

    //loginIcon = new ImageIcon(
    //loginIcon.getImage().getScaledInstance(18, 18, Image.SCALE_SMOOTH));

    logoIcon = new ImageIcon(
    logoIcon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH));

    setTitle("IIITD ERP Portal");
    setIconImage(logoIcon.getImage());
    setSize(600, 420);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setResizable(true);

    Color blue = new Color(33, 118, 210);
    Color bg = new Color(245, 247, 250);

    JPanel main = new JPanel(new BorderLayout());
    main.setBackground(bg);

    JPanel header = new JPanel();
    header.setBackground(blue);
    header.setPreferredSize(new Dimension(600, 85));
    JLabel heading = new JLabel("Welcome to IIITD ERP Portal", SwingConstants.CENTER);

    heading.setHorizontalTextPosition(SwingConstants.RIGHT);
    heading.setIconTextGap(15);

    heading.setForeground(Color.WHITE);
    heading.setFont(new Font("Segoe UI", Font.BOLD, 30));
    heading.setForeground(Color.WHITE);
    heading.setFont(new Font("Segoe UI", Font.BOLD, 30));

    header.add(heading);

    JPanel form = new JPanel();
    form.setBackground(bg);
    form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
    form.setBorder(BorderFactory.createEmptyBorder(30, 120, 30, 120));

    JLabel userLabel = new JLabel("Enter Username");
    userLabel.setIcon(userIcon);
    userLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
    userLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
    form.add(userLabel);

    form.add(Box.createVerticalStrut(8));

    userField = new JTextField();
    userField.setAlignmentX(Component.CENTER_ALIGNMENT);
    userField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
    userField.setPreferredSize(new Dimension(350, 42));
    userField.setFont(new Font("Segoe UI", Font.PLAIN, 16));

    form.add(userField);

    form.add(Box.createVerticalStrut(20));

    JLabel passLabel = new JLabel("Enter Password");
    passLabel.setIcon(passwordIcon);
    passLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
    passLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
    form.add(passLabel);

    form.add(Box.createVerticalStrut(8));

    passField = new JPasswordField();
    passField.setAlignmentX(Component.CENTER_ALIGNMENT);
    passField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
    passField.setPreferredSize(new Dimension(350, 42));
    passField.setFont(new Font("Segoe UI", Font.PLAIN, 16));

    form.add(passField);

    form.add(Box.createVerticalStrut(30));

    loginButton = new JButton("LOGIN");
    loginButton.setHorizontalTextPosition(SwingConstants.RIGHT);
    loginButton.setIconTextGap(10);
    loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
    loginButton.setPreferredSize(new Dimension(180, 45));
    loginButton.setMaximumSize(new Dimension(180, 45));

    loginButton.setFont(new Font("Segoe UI", Font.BOLD, 17));
    loginButton.setBackground(blue);
    loginButton.setForeground(Color.WHITE);
    loginButton.setFocusPainted(false);

    form.add(loginButton);

    form.add(Box.createVerticalGlue());

    JLabel footer = new JLabel("© 2025 IIITD. All rights reserved.");
    footer.setHorizontalAlignment(SwingConstants.CENTER);
    footer.setFont(new Font("Segoe UI", Font.PLAIN, 12));

    main.add(header, BorderLayout.NORTH);
    main.add(form, BorderLayout.CENTER);
    main.add(footer, BorderLayout.SOUTH);

    add(main);

    loginButton.addActionListener(e -> handleLogin());

    getRootPane().setDefaultButton(loginButton);
}
 private void showMessage(String title, String message) {

    JDialog dialog = new JDialog(this, true);

    dialog.setTitle(title);
    dialog.setLayout(new BorderLayout());
    dialog.setResizable(false);

    Color blue = new Color(40,116,240);
    Color bg = new Color(245,247,250);


    JPanel header = new JPanel();
    header.setBackground(blue);
    header.setPreferredSize(new Dimension(0,60));

    JLabel heading = new JLabel(title);
    heading.setForeground(Color.WHITE);
    heading.setFont(new Font("Segoe UI", Font.BOLD, 24));

    header.add(heading);

    JTextArea area = new JTextArea(message);

    area.setEditable(false);
    area.setLineWrap(true);
    area.setWrapStyleWord(true);
    area.setOpaque(false);

    area.setFont(new Font("Segoe UI", Font.PLAIN, 18));

    JScrollPane scroll = new JScrollPane(area);

    scroll.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
    scroll.setBackground(bg);
    scroll.getViewport().setBackground(bg);

    JPanel bottom = new JPanel();
    bottom.setBackground(bg);

    JButton ok = new JButton("OK");

    ok.setBackground(blue);
    ok.setForeground(Color.WHITE);
    ok.setFocusPainted(false);

    ok.setFont(new Font("Segoe UI", Font.BOLD, 16));

    ok.setPreferredSize(new Dimension(120,40));

    ok.addActionListener(e -> dialog.dispose());

    bottom.add(ok);

    dialog.add(header, BorderLayout.NORTH);
    dialog.add(scroll, BorderLayout.CENTER);
    dialog.add(bottom, BorderLayout.SOUTH);

    dialog.setSize(520,320);

    dialog.setLocationRelativeTo(this);

    dialog.setVisible(true);
}
    private void handleLogin() {
        String username = userField.getText();
        String password = new String(passField.getPassword());

        String[] loginResult = authService.checkUserLogin(username, password);

        if (loginResult == null) {
            showMessage("Login Failed", "User does not exist or password is incorrect.");
            return;
        }
        showMessage("Login Successful", "Welcome, " + username + "! You are logged in as " + loginResult[0] + ".");
        switch (loginResult[0].toLowerCase()) {
            case "admin":
                new Admin_dash().setVisible(true);
                break;
            case "professor":
                new Instructor_dash(Integer.parseInt(loginResult[1]), username).setVisible(true);
                break;
            case "student":
                new Student_dash(Integer.parseInt(loginResult[1]), username).setVisible(true);
                break;
            default:
                showMessage("Login Failed", "Unknown role: " + loginResult[0]);
                return;
        }
        userField.setText("");
        passField.setText("");
    }
    

}