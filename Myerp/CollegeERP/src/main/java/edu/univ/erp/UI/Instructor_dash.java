package edu.univ.erp.UI;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import java.util.*;
import java.util.List;
import java.awt.*;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import edu.univ.erp.service.Instructor_Service;

public class Instructor_dash extends JFrame {
	private final Instructor_Service instructorService;
	private final int professorId;
	private final String username;

	public Instructor_dash(int professorId, String username) {

    this.instructorService = new Instructor_Service();
    this.professorId = professorId;
	this.username = username;

    setTitle("Instructor Dashboard");
    setSize(900,650);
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

    JLabel role = new JLabel("Instructor : " + username);

    role.setForeground(Color.WHITE);

    role.setFont(new Font("Segoe UI",Font.BOLD,20));

    header.add(logoLabel,BorderLayout.WEST);
    header.add(title,BorderLayout.CENTER);
    header.add(role,BorderLayout.EAST);

    add(header,BorderLayout.NORTH);

    JPanel center = new JPanel(new GridLayout(2,2,30,30));

    center.setBackground(bg);

    center.setBorder(new EmptyBorder(40,50,40,50));

    JButton coursesBtn = createCardButton(
            "Assigned Courses",
            "/icons/register-course.png");

    JButton marksBtn = createCardButton(
            "Grade Students",
            "/icons/grades.png");

    JButton letterBtn = createCardButton(
            "Assign Letter Grades",
            "/icons/letter-grade.png");

    JButton logoutBtn = createCardButton(
            "Logout",
            "/icons/logout.png");

    center.add(coursesBtn);
    center.add(marksBtn);
    center.add(letterBtn);
    center.add(logoutBtn);

    add(center,BorderLayout.CENTER);

    JPanel footer = new JPanel();

    footer.setBackground(bg);

    JLabel copy = new JLabel("© 2025 IIITD ERP");

    copy.setFont(new Font("Segoe UI",Font.PLAIN,14));

    footer.add(copy);

    add(footer,BorderLayout.SOUTH);


    coursesBtn.addActionListener(e -> showCourses());

    marksBtn.addActionListener(e -> openGradeStudentsWindow());

    letterBtn.addActionListener(e -> openAssignLetterWindow());

    logoutBtn.addActionListener(e -> logout());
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
private JButton createCardButton(String text, String path) {

    ImageIcon icon = new ImageIcon(getClass().getResource(path));

    Image img = icon.getImage().getScaledInstance(48,48,Image.SCALE_SMOOTH);

    JButton btn = new JButton(text,new ImageIcon(img));

    btn.setVerticalTextPosition(SwingConstants.BOTTOM);
    btn.setHorizontalTextPosition(SwingConstants.CENTER);

    btn.setFont(new Font("Segoe UI",Font.BOLD,18));

    btn.setBackground(Color.WHITE);

    btn.setFocusPainted(false);

    btn.setIconTextGap(12);

    btn.setBorder(BorderFactory.createLineBorder(
            new Color(220,220,220)));

    btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

    return btn;
}

	private void showCourses() {
		List<String> courses = instructorService.getAssignedCourses(professorId);
		if (courses.isEmpty()) {
			showMessage("Assigned Courses", "No courses assigned.");
		} else {
			showMessage("Assigned Courses", String.join("\n", courses));
		}
	}

	private void openGradeStudentsWindow() {

    List<String> courses = instructorService.getAssignedCourses(professorId);

    if(courses.isEmpty()){
        showMessage("Grade Students","No courses assigned.");
        return;
    }

    String course = (String) JOptionPane.showInputDialog(
            this,
            "Select Course:",
            "Grade Students",
            JOptionPane.PLAIN_MESSAGE,
            null,
            courses.toArray(),
            null);

    if(course==null)
        return;

    int courseId=Integer.parseInt(course.split(":")[0].trim());

    List<String> students=instructorService.getStudentsInCourse(courseId);

    if(students.isEmpty()){

        showMessage(
                "Grade Students",
                "No students are registered in this course.");

        return;
    }

    for(String student:students){

        int studentId=Integer.parseInt(
                student.split(":")[0].trim());

        String marks=JOptionPane.showInputDialog(
                this,
                "Enter marks (0-100) for\n"+student);

        if(marks==null)
            continue;

        try{

            int mark=Integer.parseInt(marks);

            if(mark<0 || mark>100){

                showMessage(
                        "Invalid Marks",
                        "Marks should be between 0 and 100.");

                continue;
            }

            boolean success=
                    instructorService.assignMarks(
                            studentId,
                            courseId,
                            mark);

            if(!success){

                showMessage(
                        "Error",
                        "Failed to save marks for\n"+student);

            }

        }
        catch(NumberFormatException ex){

            showMessage(
                    "Invalid Input",
                    "Please enter numbers only.");

        }

    }

    showMessage(
            "Success",
            "Marks assigned successfully.");

}

	private void openAssignLetterWindow() {

    List<String> courses=instructorService.getAssignedCourses(professorId);

    if(courses.isEmpty()){

        showMessage(
                "Letter Grades",
                "No courses assigned.");

        return;
    }

    String course=(String)JOptionPane.showInputDialog(
            this,
            "Select Course:",
            "Letter Grades",
            JOptionPane.PLAIN_MESSAGE,
            null,
            courses.toArray(),
            null);

    if(course==null)
        return;

    int courseId=Integer.parseInt(course.split(":")[0].trim());

    List<String> students=instructorService.getStudentsInCourse(courseId);

    if(students.isEmpty()){

        showMessage(
                "Letter Grades",
                "No students are registered.");

        return;
    }

    String[] grades={"A","B","C","D","F"};

    for(String student:students){

        int studentId=Integer.parseInt(
                student.split(":")[0].trim());

        String grade=(String)JOptionPane.showInputDialog(
                this,
                "Assign grade for\n"+student,
                "Letter Grade",
                JOptionPane.PLAIN_MESSAGE,
                null,
                grades,
                grades[0]);

        if(grade==null)
            continue;

        boolean success=
                instructorService.assignLetterGrade(
                        studentId,
                        courseId,
                        grade);

        if(!success){

            showMessage(
                    "Error",
                    "Failed to save grade for\n"+student);

        }

    }

    showMessage(
            "Success",
            "Letter grades assigned successfully.");

}

	private void logout() {
		dispose();

	}
}
