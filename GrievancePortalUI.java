package portal.gui;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class GrievancePortalUI extends JFrame {
    static class Grievance {
        static int counter = 1;

        int id;
        String email;
        String contact;
        String name;
        String category;
        String place;
        String message;
        String status;

        Grievance(String email, String contact, String name, String category,
                  String place, String message) {

            this.id = counter++;
            this.email = email;
            this.contact = contact;
            this.name = name;
            this.category = category;
            this.place = place;
            this.message = message;
            this.status = "Pending";
        }
    }

    static ArrayList<Grievance> grievanceList = new ArrayList<>();
    public GrievancePortalUI() {
        setTitle("Grievance Redressal Portal");
        setSize(600, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel title = new JLabel("Grievance Redressal Portal");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(150, 20, 350, 30);
        add(title);

        JButton userLoginBtn = new JButton("User Login");
        userLoginBtn.setBounds(200, 120, 180, 40);
        add(userLoginBtn);

        userLoginBtn.addActionListener(e -> openUserLogin());

        setVisible(true);
    }

 
    void openUserLogin() {
        JFrame f = new JFrame("User Login");
        f.setSize(400, 250);
        f.setLayout(null);
        f.setLocationRelativeTo(null);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(40, 40, 120, 25);
        f.add(lblEmail);

        JTextField emailField = new JTextField();
        emailField.setBounds(150, 40, 180, 25);
        f.add(emailField);

        JLabel lblContact = new JLabel("Contact No:");
        lblContact.setBounds(40, 80, 120, 25);
        f.add(lblContact);

        JTextField contactField = new JTextField();
        contactField.setBounds(150, 80, 180, 25);
        f.add(contactField);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(150, 130, 120, 30);
        f.add(btnLogin);

      
        JLabel loginSuccessLabel = new JLabel("");
        loginSuccessLabel.setForeground(new Color(0, 128, 0)); // green color
        loginSuccessLabel.setBounds(150, 170, 200, 25);
        f.add(loginSuccessLabel);

        btnLogin.addActionListener(e -> {
            String email = emailField.getText().trim();
            String contact = contactField.getText().trim();

            if (email.isEmpty() || contact.isEmpty()) {
                JOptionPane.showMessageDialog(f, "Both fields are required!");
                return;
            }

          
            loginSuccessLabel.setText("Login Successful!");

            Timer timer = new Timer(800, ev -> {
                f.dispose();
                openSubmitGrievance(email, contact);
            });
            timer.setRepeats(false);
            timer.start();
        });

        f.setVisible(true);
    }

  
    void openSubmitGrievance(String email, String contact) {

        JFrame f = new JFrame("Submit Grievance");
        f.setSize(650, 550);
        f.setLocationRelativeTo(null);
        f.setLayout(null);

        
        JLabel lbl = new JLabel("Logged in: " + email);
        lbl.setBounds(20, 10, 400, 25);
        f.add(lbl);

        
        JButton adminBtn = new JButton("Admin Login");
        adminBtn.setBounds(480, 10, 130, 25);
        f.add(adminBtn);

        adminBtn.addActionListener(e -> openAdminLogin());

        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(50, 60, 120, 25);
        f.add(lblName);

        JTextField nameField = new JTextField();
        nameField.setBounds(180, 60, 280, 25);
        f.add(nameField);

        JLabel lblCat = new JLabel("Category:");
        lblCat.setBounds(50, 100, 120, 25);
        f.add(lblCat);

        String[] categories = {"IT", "Finance", "HR", "Maintenance"};
        JComboBox<String> catBox = new JComboBox<>(categories);
        catBox.setBounds(180, 100, 280, 25);
        f.add(catBox);

        JLabel lblPlace = new JLabel("Place:");
        lblPlace.setBounds(50, 140, 120, 25);
        f.add(lblPlace);

        JTextField placeField = new JTextField();
        placeField.setBounds(180, 140, 280, 25);
        f.add(placeField);

        JLabel lblMsg = new JLabel("Grievance:");
        lblMsg.setBounds(50, 180, 120, 25);
        f.add(lblMsg);

        JTextArea msgArea = new JTextArea();
        msgArea.setLineWrap(true);
        msgArea.setWrapStyleWord(true);
        JScrollPane sp = new JScrollPane(msgArea);
        sp.setBounds(180, 180, 280, 150);
        f.add(sp);

        JButton submitBtn = new JButton("Submit");
        submitBtn.setBounds(180, 350, 150, 35);
        submitBtn.setBackground(Color.BLUE);
        submitBtn.setForeground(Color.WHITE);
        f.add(submitBtn);

        submitBtn.addActionListener(e -> {

            String name = nameField.getText().trim();
            String category = catBox.getSelectedItem().toString();
            String place = placeField.getText().trim();
            String msg = msgArea.getText().trim();

            if (name.isEmpty() || place.isEmpty() || msg.isEmpty()) {
                JOptionPane.showMessageDialog(f, "All fields are required!");
                return;
            }

        
            for (Grievance g : grievanceList) {
                if (g.category.equalsIgnoreCase(category)
                        && g.message.equalsIgnoreCase(msg)) {

                    JOptionPane.showMessageDialog(f,
                            "Grievance already exists in same category!");
                    return;
                }
            }

            
            grievanceList.add(new Grievance(email, contact, name, category, place, msg));
            JOptionPane.showMessageDialog(f, "Grievance Submitted Successfully!");
        });

        f.setVisible(true);
    }

    
    void openAdminLogin() {
        JFrame f = new JFrame("Admin Login");
        f.setSize(400, 250);
        f.setLayout(null);
        f.setLocationRelativeTo(null);

        JLabel userLbl = new JLabel("Username:");
        userLbl.setBounds(40, 40, 100, 25);
        f.add(userLbl);

        JTextField userField = new JTextField();
        userField.setBounds(150, 40, 180, 25);
        f.add(userField);

        JLabel passLbl = new JLabel("Password:");
        passLbl.setBounds(40, 80, 100, 25);
        f.add(passLbl);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(150, 80, 180, 25);
        f.add(passField);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(150, 130, 120, 30);
        f.add(btnLogin);

        btnLogin.addActionListener(e -> {
            f.dispose();
            openAdminDashboard();
        });

        f.setVisible(true);
    }
    
    void openAdminDashboard() {

        JFrame f = new JFrame("Admin Dashboard");
        f.setSize(800, 450);
        f.setLocationRelativeTo(null);
        f.setLayout(new BorderLayout());

        String[] cols = {"ID", "Email", "Name", "Category", "Place", "Message", "Status"};
        String[][] data = new String[grievanceList.size()][7];

        for (int i = 0; i < grievanceList.size(); i++) {
            Grievance g = grievanceList.get(i);
            data[i][0] = String.valueOf(g.id);
            data[i][1] = g.email;
            data[i][2] = g.name;
            data[i][3] = g.category;
            data[i][4] = g.place;
            data[i][5] = g.message;
            data[i][6] = g.status;
        }

        JTable table = new JTable(data, cols);
        JScrollPane sp = new JScrollPane(table);
        f.add(sp, BorderLayout.CENTER);

        
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        JLabel lbl = new JLabel("Select ID to Update Status:");
        panel.add(lbl);

        JTextField idField = new JTextField(5);
        panel.add(idField);

        String[] statuses = {"Pending", "In Progress", "Resolved"};
        JComboBox<String> statusBox = new JComboBox<>(statuses);
        panel.add(statusBox);

        JButton updateBtn = new JButton("Update");
        panel.add(updateBtn);

        updateBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText().trim());
                String newStatus = statusBox.getSelectedItem().toString();

                boolean found = false;

                for (Grievance g : grievanceList) {
                    if (g.id == id) {
                        g.status = newStatus;
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    JOptionPane.showMessageDialog(f, "Invalid Grievance ID!");
                    return;
                }

                JOptionPane.showMessageDialog(f, "Status Updated Successfully!");
                f.dispose();
                openAdminDashboard();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(f, "Enter a valid ID!");
            }
        });

        f.add(panel, BorderLayout.SOUTH);
        f.setVisible(true);
    }

    public static void main(String[] args) {
        new GrievancePortalUI();
    }
}
