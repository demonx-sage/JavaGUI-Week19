import javax.swing.*;
import java.awt.*;

public class Form extends JFrame
{
    public Form()
    {
        setTitle("Layout Demo");
        setSize(500,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        JPanel titlePanel= new JPanel();
        JLabel titleLabel= new JLabel("Welcome to Admin Dashboard!");
        
        titlePanel.add(titleLabel);
        
        JPanel sidePanel= new JPanel();
        sidePanel.setLayout(new BoxLayout(sidePanel, BoxLayout.Y_AXIS));
        sidePanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        
        String[] buttons= {"Add", "Edit", "Delete", "View"};
        
        sidePanel.add(Box.createVerticalGlue());
        
        for(String btn: buttons)
        {
            JButton button= new JButton(btn);
            button.setMaximumSize(new Dimension(100,30));
            sidePanel.add(button);
            sidePanel.add(Box.createVerticalStrut(10));
        }
        
        sidePanel.add(Box.createVerticalGlue());
        
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        
        JPanel row1 = new JPanel();
        row1.setLayout(new BoxLayout(row1, BoxLayout.X_AXIS));
        row1.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel nameLabel = new JLabel("Name: ");
        JTextField txtName = new JTextField();
        txtName.setMaximumSize(new Dimension(100, 30));
        
        row1.add(nameLabel);
        row1.add(txtName);
        
        JPanel row2 = new JPanel();
        row2.setLayout(new BoxLayout(row2, BoxLayout.X_AXIS));
        row2.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel genderLabel = new JLabel("Gender: ");
        row2.add(genderLabel);
        
        String[] genders = {"Male", "Female", "Others"};
        ButtonGroup genderGrp = new ButtonGroup();
        
        for(String gender: genders)
        {
            JRadioButton btn = new JRadioButton(gender);
            genderGrp.add(btn);
            row2.add(btn);
        }
        
        JPanel row3 = new JPanel();
        row3.setLayout(new BoxLayout(row3, BoxLayout.X_AXIS));
        row3.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel courseLabel = new JLabel("Courses: ");
        row3.add(courseLabel);
        
        String[] courses = {"Computing", "Business", "Medical", "Entertainment"};
        JComboBox<String> box = new JComboBox(courses);
        row3.add(box);
        
        JPanel row4 = new JPanel();
        row4.setLayout(new BoxLayout(row4, BoxLayout.X_AXIS));
        row4.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel hobbiesLabel= new JLabel("Hobbies: ");
        row4.add(hobbiesLabel);

        String[] hobbies = {"Gaming", "Sports", "Writing", "Riding"};

        for(String hobby : hobbies){
            JCheckBox hb = new JCheckBox(hobby);
            row4.add(hb);
        }
        
        JPanel row5 = new JPanel();
        row5.setLayout(new BoxLayout(row5, BoxLayout.X_AXIS));
        row5.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton submitBtn = new JButton("Register");
        row5.add(submitBtn);
        
        formPanel.add(row1);
        formPanel.add(row2);
        formPanel.add(row3);
        formPanel.add(row4);
        formPanel.add(row5);
        
        add(formPanel, BorderLayout.CENTER);
        
        add(sidePanel, BorderLayout.WEST);
        add(titlePanel, BorderLayout.NORTH);
        
        pack();
    }
    
    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(()->
        {
           new Form().setVisible(true); 
        });
    }
}
