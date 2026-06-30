import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class myFrame extends JFrame implements  ActionListener {
    JLabel lblName, lblCourse, lblQ1, lblQ2, lblQ3, lblTitle;
    JTextField txtName, txtCourse;

    JRadioButton reading, gaming, sports, biking, walking;
    JRadioButton pizza, burger, fries, spaghetti, adobo;
    JRadioButton math, science, filipino, ict, pe;

    JButton btnSubmit, btnView, btnUpdate, btnDelete;

    DefaultTableModel model;
    JTable table;

    Connection con;
    Statement st;
    ResultSet rs;

    Font titleFont = new Font("Arial", Font.BOLD, 22);
    Font qFont = new Font("Arial", Font.BOLD, 14);
    Font labelFont = new Font("Arial", Font.PLAIN, 13);

    myFrame (){
        this.setTitle("Survey Form");
        this.setSize(700, 550);
        this.setLayout(new BorderLayout(5, 5));
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        myGUI();
        connect();
        viewData();

        this.setVisible(true);
    }

    private void myGUI() {
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        lblTitle = new JLabel("Survey Form");
        lblTitle.setFont(titleFont);
        titlePanel.add(lblTitle);
        add(titlePanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));

        JPanel mainPanel = new JPanel(new GridLayout(2, 2, 15, 5));

        JPanel namePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 10));
        lblName = new JLabel("Name :  ");
        lblName.setFont(qFont);
        txtName = new JTextField(22);
        txtName.setFont(labelFont);
        lblCourse = new JLabel("Course :");
        lblCourse.setFont(qFont);
        txtCourse = new JTextField(22);
        txtCourse.setFont(labelFont);
        namePanel.add(lblName);
        namePanel.add(txtName);
        namePanel.add(lblCourse);
        namePanel.add(txtCourse);

        JPanel hobbyPanel = new JPanel(new GridLayout(6, 1, 0, 0));
        lblQ1 = new JLabel("1. What is your Favorite Hobby?");
        lblQ1.setFont(qFont);

        ButtonGroup bgHobby = new ButtonGroup();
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

        bgHobby.add(reading);
        bgHobby.add(gaming);
        bgHobby.add(sports);
        bgHobby.add(biking);
        bgHobby.add(walking);

        hobbyPanel.add(lblQ1);
        hobbyPanel.add(reading);
        hobbyPanel.add(gaming);
        hobbyPanel.add(sports);
        hobbyPanel.add(biking);
        hobbyPanel.add(walking);

        JPanel foodPanel = new JPanel(new GridLayout(6, 1, 0, 0));
        lblQ2 = new JLabel("2. What is your Favorite Food?");
        lblQ2.setFont(qFont);

        ButtonGroup bgFood = new ButtonGroup();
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

        bgFood.add(pizza);
        bgFood.add(burger);
        bgFood.add(fries);
        bgFood.add(spaghetti);
        bgFood.add(adobo);

        foodPanel.add(lblQ2);
        foodPanel.add(pizza);
        foodPanel.add(burger);
        foodPanel.add(fries);
        foodPanel.add(spaghetti);
        foodPanel.add(adobo);

        JPanel subjectPanel = new JPanel(new GridLayout(6, 1, 0, 0));
        lblQ3 = new JLabel("3. What is your Favorite Subject?");
        lblQ3.setFont(qFont);

        ButtonGroup bgSubject = new ButtonGroup();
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

        bgSubject.add(math);
        bgSubject.add(science);
        bgSubject.add(filipino);
        bgSubject.add(ict);
        bgSubject.add(pe);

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

        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Course");
        model.addColumn("Hobby");
        model.addColumn("Food");
        model.addColumn("Subject");

        table = new JTable(model);
        table.setFont(labelFont);
        table.setRowHeight(22);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(660, 150));

        centerPanel.add(mainPanel, BorderLayout.CENTER);
        centerPanel.add(scrollPane, BorderLayout.SOUTH);
        add(centerPanel, BorderLayout.CENTER);

        // ── BUTTONS ──
        JPanel submitPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        btnSubmit = new JButton("Submit");  btnSubmit.setFont(labelFont);
        btnUpdate = new JButton("Update");  btnUpdate.setFont(labelFont);
        btnDelete = new JButton("Delete");  btnDelete.setFont(labelFont);

        btnSubmit.addActionListener(this);
        btnUpdate.addActionListener(this);
        btnDelete.addActionListener(this);

        submitPanel.add(btnSubmit);
        submitPanel.add(btnUpdate);
        submitPanel.add(btnDelete);
        add(submitPanel, BorderLayout.SOUTH);
    }

    public void connect(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost/surveyform","root","");
            st = con.createStatement();
            System.out.println("Connected to database successfully");
        }
        catch (Exception e){
            System.out.println(e + "Error in connecting to database");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btnSubmit){
            saveData();
        }

        if (e.getSource() == btnUpdate){
            updateData();
        }

        if (e.getSource() == btnDelete){
            deleteData();
        }
    }

    public void saveData(){
            String name = txtName.getText().trim();
            String course = txtCourse.getText().trim();

            if(name.isEmpty() || course.isEmpty()){
                JOptionPane.showMessageDialog(null, "Please fill all the fields", "Warning Message", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String hobbies = "";
            if(reading.isSelected())hobbies += "Reading";
            if(gaming.isSelected())hobbies += "Gaming";
            if(sports.isSelected())hobbies += "Sports";
            if(biking.isSelected())hobbies += "Biking";
            if(walking.isSelected())hobbies += "Walking";

            String food = "";
            if(pizza.isSelected())food += "Pizza";
            if (burger.isSelected())food += "Burger";
            if (fries.isSelected())food += "Fries";
            if (spaghetti.isSelected())food += "Spaghetti";
            if (adobo.isSelected())food += "Adobo";

            String subject = "";
            if(math.isSelected())subject += "Math";
            if(science.isSelected())subject += "Science";
            if (filipino.isSelected()) subject += "Filipino";
            if (ict.isSelected())subject += "ICT";
            if (pe.isSelected())subject += "PE";

            if (hobbies.isEmpty() || food.isEmpty() || subject.isEmpty()){
                JOptionPane.showMessageDialog(this,
                        "Please answer all questions!",
                        "Incomplete anwser",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to submit?",
                    "Confirm Submit",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                String sql = "INSERT INTO survey(name, course, hobbies, food, subject) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement ps = con.prepareStatement(sql);

                ps.setString(1, name);
                ps.setString(2, course);
                ps.setString(3, hobbies);
                ps.setString(4, food);
                ps.setString(5, subject);

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this,
                        "Survey Successfully Submitted!",
                        "Saved",
                        JOptionPane.INFORMATION_MESSAGE);

                System.out.println("SAVED");
                viewData();
            } catch (Exception ex) {
                System.out.println(ex);
            }
        }
    }

    public void viewData() {
        model.setRowCount(0);
        try {
            rs = st.executeQuery("SELECT * FROM survey");
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("surveyID"),
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getString("hobbies"),
                        rs.getString("food"),
                        rs.getString("subject")
                });
            }
        } catch (Exception exc) {
            System.out.println(exc);
        }
    }

    public void updateData() {
        try {
            String id = JOptionPane.showInputDialog(this, "ID YOU WANT TO CHANGE:");
            if (id == null || id.trim().isEmpty()) {
                return;
            }

            String sql = "SELECT * FROM survey WHERE surveyID = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(id));
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                SurveyUpdate update = new SurveyUpdate(
                        this, con,
                        rs.getInt("surveyID"),
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getString("hobbies"),
                        rs.getString("food"),
                        rs.getString("subject")
                );
                update.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Record not found.");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void deleteData() {
        try {
            String id = JOptionPane.showInputDialog(this, "ID YOU WANT TO DELETE:");
            if (id == null || id.trim().isEmpty()) {
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete ID " + id + "?",
                    "Confirm Delete", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                String sql = "DELETE FROM survey WHERE surveyID = ?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setInt(1, Integer.parseInt(id));
                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Record Successfully!");
                System.out.println("DELETED");
                viewData();
            }
        }
        catch (Exception exc) {
            System.out.println(exc);
        }
    }

    public static void  main (String[] args){
        new myFrame();
    }
}
