import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class myFrame extends JFrame implements ActionListener {
    JLabel lblName, lblCourse, lblQ1, lblQ2, lblQ3, lblTitle;
    JTextField txtName, txtCourse, txtSearch;

    JRadioButton reading, gaming, sports, biking, walking;
    JRadioButton pizza, burger, fries, spaghetti, adobo;
    JRadioButton math, science, filipino, ict, pe;

    JButton btnSubmit, btnUpdate, btnDelete, btnSearch, btnView;

    DefaultTableModel model;
    JTable table;

    Connection con;
    Statement st;
    ResultSet rs;

    Font titleFont = new Font("Arial", Font.BOLD, 24);
    Font qFont = new Font("Arial", Font.BOLD, 14);
    Font labelFont = new Font("Arial", Font.PLAIN, 13);

    myFrame() {
        this.setTitle("Survey Form");
        this.setSize(700, 580);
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
        lblTitle = new JLabel("SURVEY FORM");
        lblTitle.setFont(titleFont);
        titlePanel.add(lblTitle);
        add(titlePanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 8));
        JLabel lblSearch = new JLabel("Search:");
        lblSearch.setFont(qFont);
        txtSearch = new JTextField(18);
        txtSearch.setFont(labelFont);
        btnSearch = new JButton("Search");
        btnSearch.setFont(labelFont);

        btnSearch.addActionListener(this);

        searchPanel.add(lblSearch);
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);

        JPanel mainPanel = new JPanel(new GridLayout(2, 2, 15, 5));

        JPanel namePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 10));
        lblName = new JLabel("Name:  ");
        lblName.setFont(qFont);
        txtName = new JTextField(22);
        txtName.setFont(labelFont);
        lblCourse = new JLabel("Course:");
        lblCourse.setFont(qFont);
        txtCourse = new JTextField(22);
        txtCourse.setFont(labelFont);
        namePanel.add(lblName);
        namePanel.add(txtName);
        namePanel.add(lblCourse);
        namePanel.add(txtCourse);

        // Hobby
        JPanel hobbyPanel = new JPanel(new GridLayout(6, 1, 0, 0));
        lblQ1 = new JLabel("1. What is your Favorite Hobby?");
        lblQ1.setFont(qFont);
        ButtonGroup bgH = new ButtonGroup();
        reading = new JRadioButton("Reading"); reading.setFont(labelFont);
        gaming  = new JRadioButton("Gaming");  gaming.setFont(labelFont);
        sports  = new JRadioButton("Sports");  sports.setFont(labelFont);
        biking  = new JRadioButton("Biking");  biking.setFont(labelFont);
        walking = new JRadioButton("Walking"); walking.setFont(labelFont);
        bgH.add(reading); bgH.add(gaming); bgH.add(sports); bgH.add(biking); bgH.add(walking);
        hobbyPanel.add(lblQ1); hobbyPanel.add(reading); hobbyPanel.add(gaming);
        hobbyPanel.add(sports); hobbyPanel.add(biking); hobbyPanel.add(walking);

        // Food
        JPanel foodPanel = new JPanel(new GridLayout(6, 1, 0, 0));
        lblQ2 = new JLabel("2. What is your Favorite Food?");
        lblQ2.setFont(qFont);
        ButtonGroup bgF = new ButtonGroup();
        pizza     = new JRadioButton("Pizza");     pizza.setFont(labelFont);
        burger    = new JRadioButton("Burger");    burger.setFont(labelFont);
        fries     = new JRadioButton("Fries");     fries.setFont(labelFont);
        spaghetti = new JRadioButton("Spaghetti"); spaghetti.setFont(labelFont);
        adobo     = new JRadioButton("Adobo");     adobo.setFont(labelFont);
        bgF.add(pizza); bgF.add(burger); bgF.add(fries); bgF.add(spaghetti); bgF.add(adobo);
        foodPanel.add(lblQ2); foodPanel.add(pizza); foodPanel.add(burger);
        foodPanel.add(fries); foodPanel.add(spaghetti); foodPanel.add(adobo);

        // Subject
        JPanel subjectPanel = new JPanel(new GridLayout(6, 1, 0, 0));
        lblQ3 = new JLabel("3. What is your Favorite Subject?");
        lblQ3.setFont(qFont);
        ButtonGroup bgS = new ButtonGroup();
        math     = new JRadioButton("Math");     math.setFont(labelFont);
        science  = new JRadioButton("Science");  science.setFont(labelFont);
        filipino = new JRadioButton("Filipino"); filipino.setFont(labelFont);
        ict      = new JRadioButton("ICT");      ict.setFont(labelFont);
        pe       = new JRadioButton("PE");       pe.setFont(labelFont);
        bgS.add(math); bgS.add(science); bgS.add(filipino); bgS.add(ict); bgS.add(pe);
        subjectPanel.add(lblQ3); subjectPanel.add(math); subjectPanel.add(science);
        subjectPanel.add(filipino); subjectPanel.add(ict); subjectPanel.add(pe);

        mainPanel.add(namePanel);
        mainPanel.add(hobbyPanel);
        mainPanel.add(foodPanel);
        mainPanel.add(subjectPanel);

        // ── TABLE ──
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

        // ── NEW: searchPanel placed on top (NORTH of centerPanel) ──
        centerPanel.add(searchPanel, BorderLayout.NORTH);
        centerPanel.add(mainPanel, BorderLayout.CENTER);
        centerPanel.add(scrollPane, BorderLayout.SOUTH);
        add(centerPanel, BorderLayout.CENTER);

        // ── BUTTONS ──
        JPanel submitPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        btnSubmit = new JButton("Submit");  btnSubmit.setFont(labelFont);
        btnView = new JButton("View All");  btnView.setFont(labelFont);
        btnUpdate = new JButton("Update");  btnUpdate.setFont(labelFont);
        btnDelete = new JButton("Delete");  btnDelete.setFont(labelFont);

        btnSubmit.addActionListener(this);
        btnView.addActionListener(this);
        btnUpdate.addActionListener(this);
        btnDelete.addActionListener(this);

        submitPanel.add(btnSubmit);
        submitPanel.add(btnView);
        submitPanel.add(btnUpdate);
        submitPanel.add(btnDelete);
        add(submitPanel, BorderLayout.SOUTH);
    }

    public void connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost/surveyform", "root", "");
            st  = con.createStatement();
            System.out.println("Connected to database successfully");
        } catch (Exception e) {
            System.out.println(e + " Error in connecting to database");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSubmit) saveData();
        if (e.getSource() == btnUpdate) updateInfo();
        if (e.getSource() == btnDelete) deleteData();

        // ── NEW: Search & View All ──
        if (e.getSource() == btnSearch) searchFunction();
        if (e.getSource() == btnView) viewData();
    }

    public void saveData() {
        String name   = txtName.getText().trim();
        String course = txtCourse.getText().trim();

        if (name.isEmpty() || course.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all the fields", "Warning Message", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String hobbies = "";
        if (reading.isSelected())  hobbies = "Reading";
        if (gaming.isSelected())   hobbies = "Gaming";
        if (sports.isSelected())   hobbies = "Sports";
        if (biking.isSelected())   hobbies = "Biking";
        if (walking.isSelected())  hobbies = "Walking";

        String food = "";
        if (pizza.isSelected())     food = "Pizza";
        if (burger.isSelected())    food = "Burger";
        if (fries.isSelected())     food = "Fries";
        if (spaghetti.isSelected()) food = "Spaghetti";
        if (adobo.isSelected())     food = "Adobo";

        String subject = "";
        if (math.isSelected())     subject = "Math";
        if (science.isSelected())  subject = "Science";
        if (filipino.isSelected()) subject = "Filipino";
        if (ict.isSelected())      subject = "ICT";
        if (pe.isSelected())       subject = "PE";

        if (hobbies.isEmpty() || food.isEmpty() || subject.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please answer all questions!", "Incomplete answer", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to submit?", "Confirm Submit",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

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

                JOptionPane.showMessageDialog(this, "Survey Successfully Submitted!", "Saved", JOptionPane.INFORMATION_MESSAGE);
                System.out.println("SAVED");
                viewData();
            } catch (Exception ex) {
                System.out.println("Error in saving data"+ ex);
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
            System.out.println("Error in viewing data"+ exc);
        }
    }

    // ── NEW: Search & Filter function ──
    public void searchFunction() {
        String keyword = "%" + txtSearch.getText().trim() + "%";
        model.setRowCount(0);
        try {
            String sql = "SELECT * FROM survey WHERE name LIKE ? OR course LIKE ? "
                    + "OR hobbies LIKE ? OR food LIKE ? OR subject LIKE ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, keyword);
            ps.setString(2, keyword);
            ps.setString(3, keyword);
            ps.setString(4, keyword);
            ps.setString(5, keyword);

            ResultSet rsSearch = ps.executeQuery();

            int count = 0;
            while (rsSearch.next()) {
                count++;
                model.addRow(new Object[]{
                        rsSearch.getInt("surveyID"),
                        rsSearch.getString("name"),
                        rsSearch.getString("course"),
                        rsSearch.getString("hobbies"),
                        rsSearch.getString("food"),
                        rsSearch.getString("subject")
                });
            }

            if (count == 0) {
                JOptionPane.showMessageDialog(this, "NO RECORD FOUND", "No Record", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception ex) {
            System.out.println("Error in seaching data"+ ex);
        }
    }

    public void updateInfo() {
        try {
            String id = JOptionPane.showInputDialog(this, "ID YOU WANT TO CHANGE:");
            if (id == null || id.trim().isEmpty()) return;

            String sql = "SELECT * FROM survey WHERE surveyID = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(id));
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                SurveyUpdate uf = new SurveyUpdate(
                        this, con,
                        rs.getInt("surveyID"),
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getString("hobbies"),
                        rs.getString("food"),
                        rs.getString("subject")
                );
                uf.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Record not found.");
            }
        } catch (Exception e) {
            System.out.println("Error in updating data"+ e);
        }
    }

    public void deleteData() {
        try {
            String id = JOptionPane.showInputDialog(this, "ID YOU WANT TO DELETE:");
            if (id == null || id.trim().isEmpty()) return;

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete ID " + id + "?",
                    "Confirm Delete", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                String sql = "DELETE FROM survey WHERE surveyID = ?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setInt(1, Integer.parseInt(id));
                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Deleted successfully!");
                System.out.println("DELETED");
                viewData();
            }
        } catch (Exception e) {
            System.out.println("Error in deleting data"+ e);
        }
    }
}