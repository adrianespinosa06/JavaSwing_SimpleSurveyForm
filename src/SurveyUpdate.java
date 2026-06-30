import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class SurveyUpdate extends JFrame implements ActionListener {

    myFrame parent;
    Connection con;
    int surveyID;

    JLabel lblTitle, lblName, lblCourse, lblQ1, lblQ2, lblQ3;
    JTextField txtName, txtCourse;

    JRadioButton reading, gaming, sports, biking, walking;
    JRadioButton pizza, burger, fries, spaghetti, adobo;
    JRadioButton math, science, filipino, ict, pe;

    JButton btnUpdate, btnCancel;

    Font titleFont = new Font("Arial", Font.BOLD, 22);
    Font qFont     = new Font("Arial", Font.BOLD, 14);
    Font labelFont = new Font("Arial", Font.PLAIN, 13);

    SurveyUpdate(myFrame parent, Connection con, int surveyID,
                 String name, String course,
                 String hobbies, String food, String subject) {
        this.parent   = parent;
        this.con      = con;
        this.surveyID = surveyID;

        setTitle("Update Survey");
        setSize(500, 410 );
        setLayout(new BorderLayout(5, 5));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        lblTitle = new JLabel("Update Survey Record");
        lblTitle.setFont(titleFont);
        titlePanel.add(lblTitle);
        add(titlePanel, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new GridLayout(2, 2, 15, 5));

        JPanel namePanel = new JPanel(new GridLayout(2, 2, 0, 0));
        JPanel nameInputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 10));
        lblName = new JLabel(" Name    :");
        lblName.setFont(qFont);
        txtName = new JTextField(name, 14);
        txtName.setFont(labelFont);
        nameInputPanel.add(lblName);
        nameInputPanel.add(txtName);

        lblCourse = new JLabel(" Course  :");
        lblCourse.setFont(qFont);
        txtCourse = new JTextField(course, 14);
        txtCourse.setFont(labelFont);
        nameInputPanel.add(lblCourse);
        nameInputPanel.add(txtCourse);

        namePanel.add(nameInputPanel);

        JPanel hobbyPanel = new JPanel(new GridLayout(6, 1, 0, 0));
        lblQ1 = new JLabel("1. What is your Favorite Hobby?");
        lblQ1.setFont(qFont);

        ButtonGroup buttonHobby = new ButtonGroup();
        reading = new JRadioButton("Reading");
        reading.setFont(labelFont);
        gaming  = new JRadioButton("Gaming");
        gaming.setFont(labelFont);
        sports  = new JRadioButton("Sports");
        sports.setFont(labelFont);
        biking  = new JRadioButton("Biking");
        biking.setFont(labelFont);
        walking = new JRadioButton("Walking");
        walking.setFont(labelFont);

        buttonHobby.add(reading);
        buttonHobby.add(gaming);
        buttonHobby.add(sports);
        buttonHobby.add(biking);
        buttonHobby.add(walking);

        hobbyPanel.add(lblQ1);
        hobbyPanel.add(reading);
        hobbyPanel.add(gaming);
        hobbyPanel.add(sports);
        hobbyPanel.add(biking);
        hobbyPanel.add(walking);

        JPanel foodPanel = new JPanel(new GridLayout(6, 1, 0, 0));
        lblQ2 = new JLabel(" 2. What is your Favorite Food?");
        lblQ2.setFont(qFont);

        ButtonGroup buttonFood = new ButtonGroup();

        pizza     = new JRadioButton("Pizza");
        pizza.setFont(labelFont);
        burger    = new JRadioButton("Burger");
        burger.setFont(labelFont);
        fries     = new JRadioButton("Fries");
        fries.setFont(labelFont);
        spaghetti = new JRadioButton("Spaghetti");
        spaghetti.setFont(labelFont);
        adobo     = new JRadioButton("Adobo");
        adobo.setFont(labelFont);

        buttonFood.add(pizza);
        buttonFood.add(burger);
        buttonFood.add(fries);
        buttonFood.add(spaghetti);
        buttonFood.add(adobo);

        foodPanel.add(lblQ2);
        foodPanel.add(pizza);
        foodPanel.add(burger);
        foodPanel.add(fries);
        foodPanel.add(spaghetti);
        foodPanel.add(adobo);

        JPanel subjectPanel = new JPanel(new GridLayout(6, 1, 0, 0));
        lblQ3 = new JLabel("3. What is your Favorite Subject?");
        lblQ3.setFont(qFont);

        ButtonGroup buttonSubject = new ButtonGroup();

        math     = new JRadioButton("Math");
        math.setFont(labelFont);
        science  = new JRadioButton("Science");
        science.setFont(labelFont);
        filipino = new JRadioButton("Filipino");
        filipino.setFont(labelFont);
        ict      = new JRadioButton("ICT");
        ict.setFont(labelFont);
        pe       = new JRadioButton("PE");
        pe.setFont(labelFont);

        buttonSubject.add(math);
        buttonSubject.add(science);
        buttonSubject.add(filipino);
        buttonSubject.add(ict);
        buttonSubject.add(pe);

        subjectPanel.add(lblQ3);
        subjectPanel.add(math);
        subjectPanel.add(science);
        subjectPanel.add(filipino);
        subjectPanel.add(ict);
        subjectPanel.add(pe);

        mainPanel.add(namePanel);
        mainPanel.add(hobbyPanel);
        mainPanel.add(foodPanel);
        mainPanel.add(subjectPanel);
        this.add(mainPanel, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnUpdate = new JButton("Update");
        btnUpdate.setFont(labelFont);
        btnUpdate.addActionListener(this);

        btnCancel = new JButton("Cancel");
        btnCancel.setFont(labelFont);
        btnCancel.addActionListener(this);

        btnPanel.add(btnUpdate);
        btnPanel.add(btnCancel);
        this.add(btnPanel, BorderLayout.SOUTH);

        if (hobbies.equals("Reading")) reading.setSelected(true);
        if (hobbies.equals("Gaming"))  gaming.setSelected(true);
        if (hobbies.equals("Sports"))  sports.setSelected(true);
        if (hobbies.equals("Biking"))  biking.setSelected(true);
        if (hobbies.equals("Walking")) walking.setSelected(true);

        if (food.equals("Pizza"))     pizza.setSelected(true);
        if (food.equals("Burger"))    burger.setSelected(true);
        if (food.equals("Fries"))     fries.setSelected(true);
        if (food.equals("Spaghetti")) spaghetti.setSelected(true);
        if (food.equals("Adobo"))     adobo.setSelected(true);

        if (subject.equals("Math"))     math.setSelected(true);
        if (subject.equals("Science"))  science.setSelected(true);
        if (subject.equals("Filipino")) filipino.setSelected(true);
        if (subject.equals("ICT"))      ict.setSelected(true);
        if (subject.equals("PE"))       pe.setSelected(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnUpdate) {
            updateFunction();
        }
        if (e.getSource() == btnCancel) {
            dispose();
        }
    }

    public void updateFunction() {
        String newHobby = "";
        if (this.reading.isSelected())  newHobby = "Reading";
        if (this.gaming.isSelected())   newHobby = "Gaming";
        if (this.sports.isSelected())   newHobby = "Sports";
        if (this.biking.isSelected())   newHobby = "Biking";
        if (this.walking.isSelected())  newHobby = "Walking";

        String newFood = "";
        if (this.pizza.isSelected())     newFood = "Pizza";
        if (this.burger.isSelected())    newFood = "Burger";
        if (this.fries.isSelected())     newFood = "Fries";
        if (this.spaghetti.isSelected()) newFood = "Spaghetti";
        if (this.adobo.isSelected())     newFood = "Adobo";

        String newSubject = "";
        if (this.math.isSelected())     newSubject = "Math";
        if (this.science.isSelected())  newSubject = "Science";
        if (this.filipino.isSelected()) newSubject = "Filipino";
        if (this.ict.isSelected())      newSubject = "ICT";
        if (this.pe.isSelected())       newSubject = "PE";

        if (this.txtName.getText().trim().isEmpty() || this.txtCourse.getText().trim().isEmpty()
                || newHobby.isEmpty() || newFood.isEmpty() || newSubject.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            String sql = "UPDATE survey SET name=?, course=?, hobbies=?, food=?, subject=? WHERE surveyID=?";
            PreparedStatement ps = this.con.prepareStatement(sql);
            ps.setString(1, this.txtName.getText().trim());
            ps.setString(2, this.txtCourse.getText().trim());
            ps.setString(3, newHobby);
            ps.setString(4, newFood);
            ps.setString(5, newSubject);
            ps.setInt(6, this.surveyID);
            ps.executeUpdate();


            JOptionPane.showMessageDialog(this, "Updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            this.parent.viewData();
            dispose();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

}
