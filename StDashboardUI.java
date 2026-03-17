import javax.swing.*;
import java.awt.*;

public class StDashboardUI extends JFrame{

    String[] buttons = {"Add Student", "View Student", "Update Student", "Delete Student"};
    String[] genderOptions = {"Male", "Female"};
    String[] skills = {"Java", "Python", "C++"};
    String[] courses = {"B.Tech", "M.Tech", "B.Sc", "M.Sc"};

    public StDashboardUI()
    {
        setTitle("Admin Dashboard");
        setSize(900,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        //Header
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headerPanel.setBackground(Color.LIGHT_GRAY);

        JLabel title = new JLabel("<html><h1>Student Admin Panel</h1></html>");
        headerPanel.add(title);

        add(headerPanel, BorderLayout.NORTH);

        //Footer
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footerPanel.setBackground(Color.LIGHT_GRAY);

        JLabel footer = new JLabel("© 2025 Student Management System");
        footerPanel.add(footer);

        add(footerPanel, BorderLayout.SOUTH);

        //Sidebar
        JPanel sideBar = new JPanel();
        sideBar.setBackground(new Color(220,220,220));
        sideBar.setPreferredSize(new Dimension(180,0));
        sideBar.setLayout(new BoxLayout(sideBar, BoxLayout.Y_AXIS));

        sideBar.add(Box.createVerticalStrut(20));

        for(String b : buttons)
        {
            JButton btn = new JButton(b);
            btn.setMaximumSize(new Dimension(150,30));
            sideBar.add(btn);
            sideBar.add(Box.createVerticalStrut(15));
        }

        add(sideBar, BorderLayout.WEST);

        // Form Panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));

        //Name -> Row 1
        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField(20);
        row1.add(nameLabel);
        row1.add(nameField);

        //Age -> Row 2
        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel ageLabel = new JLabel("Age:");
        JTextField ageField = new JTextField(20);
        row2.add(ageLabel);
        row2.add(ageField);

        //Gender -> Row 3
        JPanel row3 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel genderLabel = new JLabel("Gender:");
        row3.add(genderLabel);

        ButtonGroup genderGroup = new ButtonGroup();
        for(String go : genderOptions)
        {
            JRadioButton btn = new JRadioButton(go);
            genderGroup.add(btn);
            row3.add(btn);
        }

        //Skills -> Row 4
        JPanel row4 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel skillLabel = new JLabel("Skills:");
        row4.add(skillLabel);

        for(String s : skills)
        {
            JCheckBox box = new JCheckBox(s);
            row4.add(box);
        }

        //Course -> Row 5
        JPanel row5 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel courseLabel = new JLabel("Course:");
        JComboBox<String> courseBox = new JComboBox<>(courses);

        row5.add(courseLabel);
        row5.add(courseBox);

        //Button -> Row 6
        JPanel row6 = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton registerBtn = new JButton("Register");
        row6.add(registerBtn);

        // Adding the Rows
        formPanel.add(row1);
        formPanel.add(row2);
        formPanel.add(row3);
        formPanel.add(row4);
        formPanel.add(row5);
        formPanel.add(row6);

        add(formPanel, BorderLayout.CENTER);
    }

    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() ->
        {
                new StDashboardUI().setVisible(true);
        });
    }
}