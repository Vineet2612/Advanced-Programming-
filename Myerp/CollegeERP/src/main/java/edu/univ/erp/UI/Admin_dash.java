package edu.univ.erp.UI;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import java.util.*;
import java.util.List;
import java.awt.*;
import javax.swing.border.EmptyBorder;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.RowFilter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import edu.univ.erp.service.Admin_Service;

public class Admin_dash extends JFrame {
	private Admin_Service adminService;

	public Admin_dash() {
		this.adminService = new Admin_Service();
		setTitle("Admin Dashboard");
		setSize(900,650);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		Color blue = new Color(40,116,240);
		Color bg = new Color(245,247,250);

		setLayout(new BorderLayout());

		JPanel header = new JPanel();
		header.setBackground(blue);
		header.setPreferredSize(new Dimension(0,90));

		ImageIcon logo = new ImageIcon(getClass().getResource("/icons/erp-icon.png"));
		logo = new ImageIcon(
        logo.getImage().getScaledInstance(40,40,Image.SCALE_SMOOTH));

		JLabel logoLabel = new JLabel(logo);

		JLabel title = new JLabel("IIITD ERP SYSTEM");
		title.setForeground(Color.WHITE);
		title.setFont(new Font("Segoe UI", Font.BOLD, 26));

		JLabel subtitle = new JLabel("ADMIN DASHBOARD");
		subtitle.setForeground(Color.WHITE);
		subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));

		JPanel titlePanel = new JPanel();
		titlePanel.setOpaque(false);
		titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
		titlePanel.add(title);
		titlePanel.add(subtitle);

		JLabel adminLabel = new JLabel("Administrator");
		adminLabel.setForeground(Color.WHITE);
		adminLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));

		header.setLayout(new BorderLayout(20,0));

		header.add(logoLabel, BorderLayout.WEST);
		header.add(titlePanel, BorderLayout.CENTER);
		header.add(adminLabel, BorderLayout.EAST);

		header.setBorder(BorderFactory.createEmptyBorder(20,25,20,25));
		title.setForeground(Color.WHITE);
		title.setFont(new Font("Segoe UI",Font.BOLD,30));

		header.add(title);

		add(header,BorderLayout.NORTH);

		JPanel center = new JPanel(new GridLayout(3,2,30,30));
		center.setBorder(new EmptyBorder(40,50,40,50));
		center.setBackground(bg);
		JButton createUserBtn = createCardButton(
        "Create User",
        "/icons/add-users.png");

		JButton createCourseBtn = createCardButton(
        "Create Course",
        "/icons/add-course.png");

		JButton viewUsersBtn = createCardButton(
        "View Users",
        "/icons/view-users.png");

		JButton viewCoursesBtn = createCardButton(
        "View Courses",
        "/icons/view-courses.png");

		JButton maintenanceBtn = createCardButton(
        "Maintenance",
        "/icons/settings.png");

		JButton logoutBtn = createCardButton(
        "Logout",
        "/icons/logout.png");
		center.add(createUserBtn);
		center.add(createCourseBtn);
		center.add(viewUsersBtn);
		center.add(viewCoursesBtn);
		center.add(maintenanceBtn);
		center.add(logoutBtn);
		JPanel footer = new JPanel();

		footer.setBackground(bg);

		JLabel copy = new JLabel("© 2025 IIITD ERP");

		copy.setFont(new Font("Segoe UI",Font.PLAIN,14));

		footer.add(copy);

		add(footer,BorderLayout.SOUTH);

		add(center,BorderLayout.CENTER);
		createUserBtn.addActionListener(e -> openCreateUserWindow());
		createCourseBtn.addActionListener(e -> openCreateCourseWindow());
		viewUsersBtn.addActionListener(e -> showUsers());
		viewCoursesBtn.addActionListener(e -> showCourses());
		maintenanceBtn.addActionListener(e -> toggleMaintenance());
		logoutBtn.addActionListener(e -> logout());
	}
	private JButton createCardButton(String text,String path){

		
    ImageIcon icon=new ImageIcon(
            getClass().getResource(path));

    Image img=icon.getImage().getScaledInstance(
            48,48,Image.SCALE_SMOOTH);

    JButton btn=new JButton(text,new ImageIcon(img));

    btn.setVerticalTextPosition(SwingConstants.BOTTOM);
    btn.setHorizontalTextPosition(SwingConstants.CENTER);

    btn.setFont(new Font("Segoe UI",Font.BOLD,18));

    btn.setBackground(Color.WHITE);

    btn.setFocusPainted(false);

    btn.setIconTextGap(12);

    btn.setBorder(BorderFactory.createLineBorder(
            new Color(220,220,220)));

    btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
	Color normal = Color.WHITE;
Color hover = new Color(225,238,255);

btn.addMouseListener(new java.awt.event.MouseAdapter() {

    public void mouseEntered(java.awt.event.MouseEvent e) {

        btn.setBackground(hover);

    }

    public void mouseExited(java.awt.event.MouseEvent e) {

        btn.setBackground(normal);

    }

});

    return btn;
}
	

	private void openCreateUserWindow() {

    JFrame frame = new JFrame("Create User");
    frame.setSize(500, 500);
    frame.setLocationRelativeTo(this);
    frame.setResizable(false);
    frame.setLayout(new BorderLayout());

    Color blue = new Color(40,116,240);
    Color bg = new Color(245,247,250);

    JPanel header = new JPanel();
    header.setBackground(blue);
    header.setPreferredSize(new Dimension(0,70));

    JLabel title = new JLabel("CREATE USER");
    title.setForeground(Color.WHITE);
    title.setFont(new Font("Segoe UI", Font.BOLD, 26));

    header.add(title);

    frame.add(header, BorderLayout.NORTH);

    JPanel center = new JPanel();
    center.setBackground(bg);
    center.setBorder(BorderFactory.createEmptyBorder(25,40,25,40));
    center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

    JLabel userLabel = new JLabel("Username");
    userLabel.setFont(new Font("Segoe UI",Font.BOLD,16));
    userLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

    JTextField usernameField = new JTextField();
    usernameField.setMaximumSize(new Dimension(350,40));
    usernameField.setFont(new Font("Segoe UI",Font.PLAIN,16));

    JLabel passLabel = new JLabel("Password");
    passLabel.setFont(new Font("Segoe UI",Font.BOLD,16));
    passLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

    JPasswordField passwordField = new JPasswordField();
    passwordField.setMaximumSize(new Dimension(350,40));
    passwordField.setFont(new Font("Segoe UI",Font.PLAIN,16));

    JLabel roleLabel = new JLabel("Role");
    roleLabel.setFont(new Font("Segoe UI",Font.BOLD,16));
    roleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

    String[] roles = {"admin","student","professor"};

    JComboBox<String> roleBox = new JComboBox<>(roles);
    roleBox.setMaximumSize(new Dimension(350,40));
    roleBox.setFont(new Font("Segoe UI",Font.PLAIN,16));

    JButton createBtn = new JButton("CREATE USER");
    createBtn.setBackground(blue);
    createBtn.setForeground(Color.WHITE);
    createBtn.setFocusPainted(false);
    createBtn.setFont(new Font("Segoe UI",Font.BOLD,17));
    createBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
    createBtn.setPreferredSize(new Dimension(220,45));
    createBtn.setMaximumSize(new Dimension(220,45));

    center.add(userLabel);
    center.add(Box.createRigidArea(new Dimension(0,8)));
    center.add(usernameField);

    center.add(Box.createRigidArea(new Dimension(0,20)));

    center.add(passLabel);
    center.add(Box.createRigidArea(new Dimension(0,8)));
    center.add(passwordField);

    center.add(Box.createRigidArea(new Dimension(0,20)));

    center.add(roleLabel);
    center.add(Box.createRigidArea(new Dimension(0,8)));
    center.add(roleBox);

    center.add(Box.createRigidArea(new Dimension(0,35)));

    center.add(createBtn);

    frame.add(center, BorderLayout.CENTER);


    createBtn.addActionListener(e -> {

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String role = (String) roleBox.getSelectedItem();

        if(username.isEmpty() || password.isEmpty()){

            showMessage("Validation","Please fill all fields.");
            return;

        }

        boolean success =
                adminService.createUser(username,password,role);

        if(success){

            showMessage("Success",
                    "User created successfully.");

            frame.dispose();

        }else{

            showMessage("Error",
                    "Failed to create user.");

        }

    });

    frame.setVisible(true);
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

	private void openCreateCourseWindow() {

    JFrame frame = new JFrame("Create Course");
    frame.setSize(500, 560);
    frame.setLocationRelativeTo(this);
    frame.setResizable(false);
    frame.setLayout(new BorderLayout());

    Color blue = new Color(40,116,240);
    Color bg = new Color(245,247,250);


    JPanel header = new JPanel();
    header.setBackground(blue);
    header.setPreferredSize(new Dimension(0,80));

    JLabel title = new JLabel("CREATE COURSE");
    title.setForeground(Color.WHITE);
    title.setFont(new Font("Segoe UI",Font.BOLD,28));

    header.add(title);

    frame.add(header,BorderLayout.NORTH);


    JPanel center = new JPanel();
    center.setBackground(bg);
    center.setBorder(BorderFactory.createEmptyBorder(25,45,25,45));
    center.setLayout(new BoxLayout(center,BoxLayout.Y_AXIS));

    JLabel codeLabel = new JLabel("Course Code");
    codeLabel.setFont(new Font("Segoe UI",Font.BOLD,16));

    JTextField codeField = new JTextField();
    codeField.setMaximumSize(new Dimension(Integer.MAX_VALUE,40));
    codeField.setFont(new Font("Segoe UI",Font.PLAIN,16));

    JLabel nameLabel = new JLabel("Course Name");
    nameLabel.setFont(new Font("Segoe UI",Font.BOLD,16));

    JTextField nameField = new JTextField();
    nameField.setMaximumSize(new Dimension(Integer.MAX_VALUE,40));
    nameField.setFont(new Font("Segoe UI",Font.PLAIN,16));

    JLabel creditLabel = new JLabel("Credits");
    creditLabel.setFont(new Font("Segoe UI",Font.BOLD,16));

    JTextField creditsField = new JTextField();
    creditsField.setMaximumSize(new Dimension(Integer.MAX_VALUE,40));
    creditsField.setFont(new Font("Segoe UI",Font.PLAIN,16));

    JLabel profLabel = new JLabel("Professor");
    profLabel.setFont(new Font("Segoe UI",Font.BOLD,16));

    List<String> users = adminService.getAllUsers();
    List<String> profUsernames = new ArrayList<>();

    for(String user : users){

        if(user.contains("(professor)")){

            String username = user.substring(
                    user.indexOf(":")+1,
                    user.indexOf("(")).trim();

            profUsernames.add(username);
        }
    }

    JComboBox<String> profBox =
            new JComboBox<>(profUsernames.toArray(new String[0]));

    profBox.setMaximumSize(new Dimension(Integer.MAX_VALUE,40));
    profBox.setFont(new Font("Segoe UI",Font.PLAIN,16));

    JButton createBtn = new JButton("CREATE COURSE");
    createBtn.setBackground(blue);
    createBtn.setForeground(Color.WHITE);
    createBtn.setFocusPainted(false);
    createBtn.setFont(new Font("Segoe UI",Font.BOLD,18));
    createBtn.setPreferredSize(new Dimension(220,45));
    createBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

    center.add(codeLabel);
    center.add(Box.createVerticalStrut(8));
    center.add(codeField);

    center.add(Box.createVerticalStrut(20));

    center.add(nameLabel);
    center.add(Box.createVerticalStrut(8));
    center.add(nameField);

    center.add(Box.createVerticalStrut(20));

    center.add(creditLabel);
    center.add(Box.createVerticalStrut(8));
    center.add(creditsField);

    center.add(Box.createVerticalStrut(20));

    center.add(profLabel);
    center.add(Box.createVerticalStrut(8));
    center.add(profBox);

    center.add(Box.createVerticalStrut(35));

    center.add(createBtn);

    frame.add(center,BorderLayout.CENTER);

    createBtn.addActionListener(e->{

        try{

            String code = codeField.getText().trim();
            String name = nameField.getText().trim();
            int credits = Integer.parseInt(creditsField.getText());

            String selected = (String)profBox.getSelectedItem();

            if(selected==null){

                showMessage("Create Course",
                        "Please select a professor.");
                return;
            }

            int profId = adminService.getUserIdByUsername(selected);

            boolean success =
                    adminService.createCourse(code,name,credits,profId);

            if(success){

                showMessage("Success",
                        "Course created successfully.");

                frame.dispose();

            }else{

                showMessage("Failed",
                        "Unable to create course.");
            }

        }catch(NumberFormatException ex){

            showMessage("Invalid Input",
                    "Credits must be a number.");

        }

    });

    frame.setVisible(true);
}

	private void showUsers() {

    JFrame frame = new JFrame("All Users");

    frame.setSize(700, 500);
    frame.setLocationRelativeTo(this);
    frame.setLayout(new BorderLayout());

    Color blue = new Color(40,116,240);
    Color bg = new Color(245,247,250);


    JPanel header = new JPanel();
    header.setBackground(blue);

    JLabel title = new JLabel("ALL USERS");
    title.setForeground(Color.WHITE);
    title.setFont(new Font("Segoe UI", Font.BOLD, 24));


    String[] columns = {"ID","Username","Role"};

    DefaultTableModel model = new DefaultTableModel(columns,0){

        @Override
        public boolean isCellEditable(int row,int column){
            return false;
        }

    };

    List<String> users = adminService.getAllUsers();

    for(String user : users){

        try{

            String[] first = user.split(":");

            String id = first[0].trim();

            String remaining = first[1].trim();

            int start = remaining.indexOf("(");

            int end = remaining.indexOf(")");

            String username = remaining.substring(0,start).trim();

            String role = remaining.substring(start+1,end);

            model.addRow(new Object[]{
                    id,
                    username,
                    role
            });

        }catch(Exception e){

            System.out.println(user);

        }

    }

    JTable table = new JTable(model);

    table.setRowHeight(28);

    table.setFont(new Font("Segoe UI",Font.PLAIN,15));

    table.getTableHeader().setFont(
            new Font("Segoe UI",Font.BOLD,16));

    JScrollPane scroll = new JScrollPane(table);

    //---------------- SEARCH Panel----------------//

    JPanel top = new JPanel(new BorderLayout(10,10));

    top.setBackground(bg);

    top.setBorder(BorderFactory.createEmptyBorder(
            10,15,10,15));

    JLabel searchLabel = new JLabel("Search :");

    JTextField searchField = new JTextField();

    top.add(searchLabel,BorderLayout.WEST);

    top.add(searchField,BorderLayout.CENTER);

    TableRowSorter<DefaultTableModel> sorter =
            new TableRowSorter<>(model);

    table.setRowSorter(sorter);

    searchField.getDocument().addDocumentListener(
            new DocumentListener(){

                public void insertUpdate(DocumentEvent e){

                    filter();

                }

                public void removeUpdate(DocumentEvent e){

                    filter();

                }

                public void changedUpdate(DocumentEvent e){

                    filter();

                }

                private void filter(){

                    String text = searchField.getText();

                    if(text.trim().length()==0){

                        sorter.setRowFilter(null);

                    }

                    else{

                        sorter.setRowFilter(
                                RowFilter.regexFilter(
                                        "(?i)"+text));

                    }

                }

            });

    JPanel center = new JPanel(new BorderLayout());

    center.add(top,BorderLayout.NORTH);

    center.add(scroll,BorderLayout.CENTER);

    frame.add(center,BorderLayout.CENTER);

    JPanel bottom = new JPanel();

    bottom.setBackground(bg);

    JButton close = new JButton("Close");

    close.addActionListener(e->frame.dispose());

    bottom.add(close);

    frame.add(bottom,BorderLayout.SOUTH);

    frame.setVisible(true);

}

	private void showCourses() {

    JFrame frame = new JFrame("All Courses");

    frame.setSize(900, 550);
    frame.setLocationRelativeTo(this);
    frame.setLayout(new BorderLayout());

    Color blue = new Color(40,116,240);
    Color bg = new Color(245,247,250);


    JPanel header = new JPanel();
    header.setBackground(blue);

    JLabel title = new JLabel("ALL COURSES");
    title.setForeground(Color.WHITE);
    title.setFont(new Font("Segoe UI", Font.BOLD, 24));

    header.add(title);

    frame.add(header, BorderLayout.NORTH);


    String[] columns = {
            "ID",
            "Code",
            "Course Name",
            "Credits",
            "Professor"
    };

    DefaultTableModel model = new DefaultTableModel(columns,0){

        @Override
        public boolean isCellEditable(int row,int column){
            return false;
        }

    };

    List<String> courses = adminService.getAllCourses();

    for(String course : courses){

        try{

            String[] first = course.split(":");

            String id = first[0].trim();

            String remaining = first[1].trim();

            String[] parts = remaining.split(" - ",2);

            String code = parts[0].trim();

            String afterCode = parts[1];

            int creditsStart = afterCode.indexOf("(");
            int creditsEnd = afterCode.indexOf("credits");

            String name = afterCode.substring(0,creditsStart).trim();

            String credits = afterCode.substring(
                    creditsStart+1,
                    creditsEnd).trim();

            credits = credits.replace("(","").trim();

            int profIndex = afterCode.indexOf("Prof:");

            String professor = afterCode.substring(profIndex+5).trim();

            model.addRow(new Object[]{
                    id,
                    code,
                    name,
                    credits,
                    professor
            });

        }
        catch(Exception e){

            System.out.println(course);

        }

    }

    JTable table = new JTable(model);

    table.setRowHeight(28);
    table.setFont(new Font("Segoe UI",Font.PLAIN,15));

    table.getTableHeader().setFont(
            new Font("Segoe UI",Font.BOLD,16));

    JScrollPane scroll = new JScrollPane(table);

    JPanel top = new JPanel(new BorderLayout(10,10));

    top.setBackground(bg);

    top.setBorder(BorderFactory.createEmptyBorder(
            10,15,10,15));

    JLabel searchLabel = new JLabel("Search :");

    JTextField searchField = new JTextField();

    top.add(searchLabel,BorderLayout.WEST);
    top.add(searchField,BorderLayout.CENTER);

    TableRowSorter<DefaultTableModel> sorter =
            new TableRowSorter<>(model);

    table.setRowSorter(sorter);

    searchField.getDocument().addDocumentListener(
            new DocumentListener(){

                public void insertUpdate(DocumentEvent e){
                    filter();
                }

                public void removeUpdate(DocumentEvent e){
                    filter();
                }

                public void changedUpdate(DocumentEvent e){
                    filter();
                }

                private void filter(){

                    String text = searchField.getText();

                    if(text.trim().isEmpty()){

                        sorter.setRowFilter(null);

                    }else{

                        sorter.setRowFilter(
                                RowFilter.regexFilter(
                                        "(?i)"+text));

                    }

                }

            });

    JPanel center = new JPanel(new BorderLayout());

    center.add(top,BorderLayout.NORTH);
    center.add(scroll,BorderLayout.CENTER);

    frame.add(center,BorderLayout.CENTER);

    JPanel bottom = new JPanel();

    bottom.setBackground(bg);

    JButton close = new JButton("Close");

    close.addActionListener(e->frame.dispose());

    bottom.add(close);

    frame.add(bottom,BorderLayout.SOUTH);

    frame.setVisible(true);

}

	private void toggleMaintenance() {
		boolean current = adminService.isMaintenanceMode();
		adminService.setMaintenanceMode(!current);
		showMessage("Maintenance Mode", "Maintenance mode is now " + (!current ? "ON" : "OFF") + ".");
	}

	private void logout() {
		dispose();

	}
}
