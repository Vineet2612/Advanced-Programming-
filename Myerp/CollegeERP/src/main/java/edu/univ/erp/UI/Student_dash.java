package edu.univ.erp.UI;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import javax.swing.border.EmptyBorder;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import java.util.*;
import java.util.List;

import edu.univ.erp.service.Student_Service;

public class Student_dash extends JFrame {
	private final Student_Service studentService;
	private final int studentId;
	private final String username;

	public Student_dash(int studentId, String username) {

    this.studentService = new Student_Service();
    this.studentId = studentId;
    this.username = username;

    setTitle("Student Dashboard");
    setSize(900, 650);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

    Color blue = new Color(40,116,240);
    Color bg = new Color(245,247,250);

    setLayout(new BorderLayout());


    JPanel header = new JPanel(new BorderLayout());

    header.setBackground(blue);

    header.setPreferredSize(new Dimension(0,110));

    header.setBorder(BorderFactory.createEmptyBorder(15,20,15,20));

    ImageIcon logo = new ImageIcon(
            getClass().getResource("/icons/erp-icon.png"));

    logo = new ImageIcon(
            logo.getImage().getScaledInstance(
                    45,45,Image.SCALE_SMOOTH));

    JLabel logoLabel = new JLabel(logo);

    JLabel title = new JLabel("IIITD ERP SYSTEM");

    title.setForeground(Color.WHITE);

    title.setFont(new Font("Segoe UI",Font.BOLD,28));

    JLabel role = new JLabel("Student : " + username);

    role.setForeground(Color.WHITE);

    role.setFont(new Font("Segoe UI",Font.BOLD,20));

    header.add(logoLabel,BorderLayout.WEST);

    header.add(title,BorderLayout.CENTER);

    header.add(role,BorderLayout.EAST);

    add(header,BorderLayout.NORTH);


    JPanel center = new JPanel(new GridLayout(2,2,30,30));

    center.setBackground(bg);

    center.setBorder(new EmptyBorder(40,50,40,50));

    JButton registeredBtn =
            createCardButton(
                    "View My Courses",
                    "/icons/register-course.png");

    JButton registerBtn =
            createCardButton(
                    "Register course",
                    "/icons/add-course.png");

    JButton dropBtn =
            createCardButton(
                    "Drop Course",
                    "/icons/drop-course.png");

    JButton gradesBtn =
            createCardButton(
                    "View Grades",
                    "/icons/grades.png");
	JButton logoutBtn = createCardButton(
        "Logout",
        "/icons/logout.png");

    center.add(registeredBtn);
    center.add(registerBtn);
    center.add(dropBtn);
    center.add(gradesBtn);
    center.add(logoutBtn);
    add(center,BorderLayout.CENTER);

    JPanel footer = new JPanel();

    footer.setBackground(bg);

    JLabel copy = new JLabel("© 2025 IIITD ERP");

    copy.setFont(new Font("Segoe UI",Font.PLAIN,14));

    footer.add(copy);

    add(footer,BorderLayout.SOUTH);

    registeredBtn.addActionListener(e -> showRegisteredCourses());

    registerBtn.addActionListener(e -> openRegisterCourseWindow());

    dropBtn.addActionListener(e -> openDropCourseWindow());

    gradesBtn.addActionListener(e -> showGrades());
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

	private void showRegisteredCourses() {
		List<String> courses = studentService.getRegisteredCourses(studentId);
		if (courses.isEmpty()) {
                        showMessage("Registered Courses", "No registered courses.");
                        return;
                }
		showMessage("Registered Courses", String.join("\n", courses));
	}

	private void openRegisterCourseWindow() {
		List<String> available = studentService.getAvailableCourses(studentId);
		if (available.isEmpty()) {
			showMessage("Available Courses", "No available courses.");
			return;
		}
		String course = (String) JOptionPane.showInputDialog(this, "Select Course to Register:", "Available Courses",
                                JOptionPane.PLAIN_MESSAGE, null, available.toArray(), null);
		if (course == null)
			return;
		int courseId = Integer.parseInt(course.split(":")[0].trim());
		boolean s = studentService.registerCourse(username, courseId);
		showMessage("Registration", s ? "Registered!" : "Failed ( credit limit or already registered)");
	}

	private void openDropCourseWindow() {
		List<String> registered = studentService.getRegisteredCourses(studentId);
		if (registered.isEmpty()) {
			showMessage("Registered Courses", "No registered courses.");
			return;
		}
		String course = (String) JOptionPane.showInputDialog(this, "Select Course to Drop:", "Registered Courses",
                                JOptionPane.PLAIN_MESSAGE, null, registered.toArray(), null);
		if (course == null)
			return;
		int courseId = Integer.parseInt(course.split(":")[0].trim());
		boolean s = studentService.dropCourse(studentId, courseId);
		showMessage("Drop Course", s ? "Dropped!" : "Failed to drop course.");
	}

	private void showGrades() {
		List<String> grades = studentService.getGrades(studentId);
		showMessage("Grades", String.join("\n", grades));
	}
	private void logout() {
		dispose();

	}
}
