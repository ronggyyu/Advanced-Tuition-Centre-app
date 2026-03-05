/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package laba.groupassignment;


/**
 *
 * @author 090
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import java.util.List;
import java.util.ArrayList;

public class Finalassm {

    private static final HashMap<String, String[]> users = new HashMap<>();
    private static final Map<String, String[]> scheduleData = new HashMap<>();
    private static final Map<String, String[]> pendingRequests = new HashMap<>();
    private static final Map<String, Map<String, String>> userProfiles = new HashMap<>();
    private static int attempts = 0;

    public Finalassm(String LoginUsername) {
    loadUsersFromFile("Userpassword.txt");
    loadScheduleFromInformationFile("Information.txt");

    String role = users.get(LoginUsername)[1]; 
    showOptionsWindow(LoginUsername, role);
}

    private static void loadUsersFromFile(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 6) {
                    users.put(parts[0], new String[]{parts[1], parts[2]});
                    Map<String, String> profile = new HashMap<>();
                    profile.put("Full Name", parts[3]);
                    profile.put("Email", parts[4]);
                    profile.put("Phone", parts[5]);
                    userProfiles.put(parts[0], profile);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading user file: " + e.getMessage());
        }
    }

    private static void loadScheduleFromInformationFile(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    String studentId = parts[0];
                    String[] subjects = Arrays.copyOfRange(parts, 1, parts.length);
                    scheduleData.put(studentId, subjects);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading schedule file: " + e.getMessage());
        }
    }

    private static void saveUsersToFile(String filename) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (String username : users.keySet()) {
                String[] credentials = users.get(username);
                Map<String, String> profile = userProfiles.get(username);
                String line = String.join(",",
                        username,
                        credentials[0],
                        credentials[1],
                        profile.get("Full Name"),
                        profile.get("Email"),
                        profile.get("Phone"));
                bw.write(line);
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error writing user file: " + e.getMessage());
        }
    }

    private static void showOptionsWindow(String username, String role) {
        JFrame frame = new JFrame("Welcome " + username + " (" + role + ")");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new GridLayout(7, 1, 10, 10));

        JLabel welcomeLabel = new JLabel("Please choose an option:", SwingConstants.CENTER);
        frame.add(welcomeLabel);

        String[] options = {
                "Option 1: View Schedule",
                "Option 2: Manage Subject Change Requests",
                "Option 3: View Payment Status",
                "Option 4: Update Profile",
                "Option 5: Exit System"
        };

        for (int i = 0; i < options.length; i++) {
            int choice = i;
            JButton button = new JButton(options[i]);
            button.addActionListener(e -> {
                frame.dispose();
                switch (choice) {
                    case 0 -> showSchedule(username);
                    case 1 -> showSubjectRequestManager(username);
                    case 2 -> showPaymentStatusFromFile(username);
                    case 3 -> {
                        showProfileEditor(username);
                        saveUsersToFile("Userpassword.txt");
                    }
                    case 4 -> new GroupAssignment();
                }
            });
            frame.add(button);
        }

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static void showSchedule(String username) {
        JFrame frame = new JFrame("Class Information");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(500, 400);
        frame.setLayout(new BorderLayout());

        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("SansSerif", Font.PLAIN, 14));

        StringBuilder userInfo = new StringBuilder("Your class schedule:\n\n");
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader("Information.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", 4);
                if (parts.length == 4 && parts[0].trim().equalsIgnoreCase(username.trim())) {
                    found = true;
                    String day = parts[1];
                    String time = parts[2];
                    String subject = parts[3];
                    userInfo.append(String.format("Subject: %s\nTime: %s %s\n\n", subject, day, time));
                }
            }
        } catch (IOException e) {
            textArea.setText("Failed to read class info: " + e.getMessage());
            return;
        }

        textArea.setText(found ? userInfo.toString() : "No class information found for this student.");

        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            frame.dispose();
            showOptionsWindow(username, users.get(username)[1]);
        });

        frame.add(new JScrollPane(textArea), BorderLayout.CENTER);
        frame.add(backButton, BorderLayout.SOUTH);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static void showPaymentStatusFromFile(String studentId) {
        JFrame frame = new JFrame("Payment Status");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(500, 400);

        JTextArea outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(outputArea);

        JButton backButton = new JButton("Back");

        try (BufferedReader br = new BufferedReader(new FileReader("Payment.txt"))) {
            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 11 && parts[0].equals(studentId)) {
                    found = true;
                    outputArea.setText(
                            "Student ID: " + parts[0] + "\n" +
                                    "Subject 1: " + parts[1] + " - RM " + parts[2] + "\n" +
                                    "Subject 2: " + parts[3] + " - RM " + parts[4] + "\n" +
                                    "Subject 3: " + parts[5] + " - RM " + parts[6] + "\n" +
                                    "Grade: " + parts[7] + "\n" +
                                    "Payment Month: " + parts[8] + "\n" +
                                    "Total Fee: RM " + parts[9] + "\n" +
                                    "Outstanding: RM " + parts[10]
                    );
                    break;
                }
            }

            if (!found) {
                outputArea.setText("No payment record found for this student.");
            }

        } catch (IOException e) {
            outputArea.setText("Failed to read Payment.txt: " + e.getMessage());
        }

        backButton.addActionListener(e -> {
            frame.dispose();
            showOptionsWindow(studentId, users.get(studentId)[1]);
        });

        frame.setLayout(new BorderLayout());
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(backButton, BorderLayout.SOUTH);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

   private static void showSubjectRequestManager(String studentName) {
    JFrame frame = new JFrame("Subject Change Request");
    frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    frame.setSize(550, 450);
    frame.setLayout(new BorderLayout(10, 10));
    frame.setLocationRelativeTo(null); 

    JLabel titleLabel = new JLabel("Subject Change Request", SwingConstants.CENTER);
    titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
    frame.add(titleLabel, BorderLayout.NORTH);

    JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
    formPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

    JLabel nameLabel = new JLabel("Student Name:");
    JTextField nameField = new JTextField(studentName);
    nameField.setEditable(false);

    JLabel currentSubjectLabel = new JLabel("Current Subject:");
    JTextField currentSubjectField = new JTextField();

    JLabel newSubjectLabel = new JLabel("New Subject:");
    JTextField newSubjectField = new JTextField();

    formPanel.add(nameLabel); formPanel.add(nameField);
    formPanel.add(currentSubjectLabel); formPanel.add(currentSubjectField);
    formPanel.add(newSubjectLabel); formPanel.add(newSubjectField);

    frame.add(formPanel, BorderLayout.CENTER);

    JTextArea outputArea = new JTextArea(5, 20);
    outputArea.setEditable(false);
    outputArea.setLineWrap(true);
    outputArea.setWrapStyleWord(true);
    JScrollPane scrollPane = new JScrollPane(outputArea);
    scrollPane.setBorder(BorderFactory.createTitledBorder("Request Status"));
    frame.add(scrollPane, BorderLayout.SOUTH);

    JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
    buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 10, 20));

    JButton sendButton = new JButton("Send Request");
    JButton deleteButton = new JButton("Delete Request");
    JButton viewButton = new JButton("View My Requests");
    JButton backButton = new JButton("Back");

    buttonPanel.add(sendButton);
    buttonPanel.add(deleteButton);
    buttonPanel.add(viewButton);
    buttonPanel.add(backButton);

    frame.add(buttonPanel, BorderLayout.NORTH);

    sendButton.addActionListener(e -> {
        String currentSubject = currentSubjectField.getText().trim();
        String newSubject = newSubjectField.getText().trim();

        if (currentSubject.isEmpty() || newSubject.isEmpty()) {
            outputArea.setText("Please fill in both current and new subject fields.");
            return;
        }

        String requestLine = studentName + "," + currentSubject + "," + newSubject + ",Pending";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Request.txt", true))) {
            writer.write(requestLine);
            writer.newLine();
            outputArea.setText("Request submitted:\n" + requestLine);
            currentSubjectField.setText("");
            newSubjectField.setText("");
        } catch (IOException ex) {
            outputArea.setText("Error writing to Request.txt: " + ex.getMessage());
        }
    });

    deleteButton.addActionListener(e -> {
        List<String> userRequests = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader("Request.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith(studentName + ",")) {
                    userRequests.add(line);
                }
            }
        } catch (IOException ex) {
            outputArea.setText("Error reading Request.txt: " + ex.getMessage());
            return;
        }

        if (userRequests.isEmpty()) {
            outputArea.setText("No requests found to delete.");
            return;
        }

        JList<String> requestList = new JList<>(userRequests.toArray(new String[0]));
        requestList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPaneList = new JScrollPane(requestList);

        int result = JOptionPane.showConfirmDialog(
            frame,
            scrollPaneList,
            "Select a request to delete",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION || requestList.getSelectedIndex() == -1) {
            outputArea.setText("Delete canceled or no request selected.");
            return;
        }

        String selectedRequest = requestList.getSelectedValue();
        File inputFile = new File("Request.txt");
        File tempFile = new File("Request_temp.txt");
        boolean deleted = false;

        try (
            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))
        ) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().equals(selectedRequest.trim())) {
                    deleted = true;
                    continue;
                }
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException ex) {
            outputArea.setText("Error processing file: " + ex.getMessage());
            return;
        }

        try {
            if (inputFile.delete() && tempFile.renameTo(inputFile)) {
                outputArea.setText(deleted ? "Deleted request:\n" + selectedRequest : "Request not found.");
            } else {
                outputArea.setText("Error updating file.");
            }
        } catch (Exception ex) {
            outputArea.setText("Unexpected error: " + ex.getMessage());
        }
    });


    viewButton.addActionListener(e -> {
        StringBuilder result = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader("Request.txt"))) {
            String line;
            boolean found = false;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4 && parts[0].equalsIgnoreCase(studentName)) {
                    result.append("Current: ").append(parts[1])
                          .append(" → New: ").append(parts[2])
                          .append(" [Status: ").append(parts[3]).append("]\n");
                    found = true;
                }
            }
            outputArea.setText(found ? result.toString() : "No requests found.");
        } catch (IOException ex) {
            outputArea.setText("Error reading Request.txt: " + ex.getMessage());
        }
    });

    backButton.addActionListener(e -> {
        frame.dispose();
        showOptionsWindow(studentName, users.get(studentName)[1]);
    });

    frame.setVisible(true);
}
   
    private static void showProfileEditor(String username) {
        JFrame frame = new JFrame("Edit Profile");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 350);
        frame.setLayout(new GridLayout(6, 2, 10, 10));

        Map<String, String> profile = userProfiles.get(username);

        JTextField nameField = new JTextField(profile.get("Full Name"));
        JTextField emailField = new JTextField(profile.get("Email"));
        JTextField phoneField = new JTextField(profile.get("Phone"));
        JPasswordField passwordField = new JPasswordField(users.get(username)[0]);

        frame.add(new JLabel("Full Name:"));
        frame.add(nameField);
        frame.add(new JLabel("Email:"));
        frame.add(emailField);
        frame.add(new JLabel("Phone:"));
        frame.add(phoneField);
        frame.add(new JLabel("Password:"));
        frame.add(passwordField);

        JButton saveButton = new JButton("Save");
        JButton cancelButton = new JButton("Cancel");

        saveButton.addActionListener(e -> {
            profile.put("Full Name", nameField.getText().trim());
            profile.put("Email", emailField.getText().trim());
            profile.put("Phone", phoneField.getText().trim());
            users.put(username, new String[]{new String(passwordField.getPassword()), users.get(username)[1]});
            JOptionPane.showMessageDialog(null, "Profile updated.");
            frame.dispose();
            showOptionsWindow(username, users.get(username)[1]);
        });

        cancelButton.addActionListener(e -> {
            frame.dispose();
            showOptionsWindow(username, users.get(username)[1]);
        });

        frame.add(saveButton);
        frame.add(cancelButton);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
