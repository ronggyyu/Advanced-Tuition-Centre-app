/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package laba.groupassignment;

/**
 *
 * @author champion
 */

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class tutor extends JFrame {

    public tutor() {
        showTutorOptions();
    }

    private void showTutorOptions() {
        new TutorMenuWindow();
    }

    class TutorMenuWindow extends JFrame {
        public TutorMenuWindow() {
            setTitle("Tutor Menu");
            setSize(400, 350);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(DISPOSE_ON_CLOSE);
            setLayout(new BorderLayout(10, 10));

            JLabel welcomeLabel = new JLabel("Welcome, Tutor!", SwingConstants.CENTER);
            welcomeLabel.setFont(new Font("Arial", Font.BOLD, 20));
            add(welcomeLabel, BorderLayout.NORTH);

            JPanel buttonPanel = new JPanel(new GridLayout(5, 1, 10, 10));
            buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

            Font btnFont = new Font("Segoe UI", Font.PLAIN, 16);

            JButton classInfoBtn = new JButton("  View Class Info");
            JButton manageClassBtn = new JButton("  Manage Classes");
            JButton enrolledBtn = new JButton("  Enrolled Students");
            JButton editProfileBtn = new JButton(" Edit Profile");
            JButton exitBtn = new JButton("  Exit");

            classInfoBtn.setFont(btnFont);
            manageClassBtn.setFont(btnFont);
            enrolledBtn.setFont(btnFont);
            editProfileBtn.setFont(btnFont);
            exitBtn.setFont(btnFont);

            classInfoBtn.addActionListener(e -> {
                dispose();
                new ClassInfoWindow();
            });

            manageClassBtn.addActionListener(e -> {
                dispose();
                new ClassManageWindow();
            });

            enrolledBtn.addActionListener(e -> {
                dispose();
                new StudentsEnrolledWindow();
            });

            editProfileBtn.addActionListener(e -> {
                dispose();
                new EditProfileWindow();
            });

            exitBtn.addActionListener(e -> {
                dispose();
                new GroupAssignment();
            });

            buttonPanel.add(classInfoBtn);
            buttonPanel.add(manageClassBtn);
            buttonPanel.add(enrolledBtn);
            buttonPanel.add(editProfileBtn);
            buttonPanel.add(exitBtn);

            add(buttonPanel, BorderLayout.CENTER);
            setVisible(true);
        }
    }

    class ClassInfoWindow extends JFrame {
        private JTextField subjectField, chargesField, scheduleField;
        private JTextArea outputArea;

        public ClassInfoWindow() {
            setTitle("View Class Info");
            setSize(450, 400);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setLocationRelativeTo(null);
            setLayout(new BorderLayout(10, 10));

            JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
            inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

            inputPanel.add(new JLabel("Subject:"));
            subjectField = new JTextField();
            inputPanel.add(subjectField);

            inputPanel.add(new JLabel("Charges:"));
            chargesField = new JTextField();
            inputPanel.add(chargesField);

            inputPanel.add(new JLabel("Schedule:"));
            scheduleField = new JTextField();
            inputPanel.add(scheduleField);

            add(inputPanel, BorderLayout.NORTH);

            JButton addButton = new JButton("Add Class");
            addButton.addActionListener(e -> addClassInfo());

            outputArea = new JTextArea(10, 30);
            outputArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(outputArea);

            JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
            centerPanel.setBorder(BorderFactory.createTitledBorder("Class Info"));
            centerPanel.add(scrollPane, BorderLayout.CENTER);

            add(centerPanel, BorderLayout.CENTER);

            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
            buttonPanel.add(addButton);

            JButton backButton = new JButton("Back to Menu");
            backButton.addActionListener(e -> {
                dispose();
                showTutorOptions();
            });
            buttonPanel.add(backButton);

            add(buttonPanel, BorderLayout.SOUTH);

            setVisible(true);
        }

        private void addClassInfo() {
            String subject = subjectField.getText().trim();
            String charges = chargesField.getText().trim();
            String schedule = scheduleField.getText().trim();

            if (subject.isEmpty() || charges.isEmpty() || schedule.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields!", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String recordID = "s" + (int)(Math.random() * 90000 + 10000);
            String record = recordID + "," + schedule + "," + charges + "," + subject;

            try (BufferedWriter writer = new BufferedWriter(new FileWriter("Information.txt", true))) {
                writer.write(record);
                writer.newLine();
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "File write error: " + e.getMessage(),
                        "File Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String classInfo = String.format("ID: %s\nSubject: %s\nCharges: %s\nSchedule: %s\n\n",
                    recordID, subject, charges, schedule);
            outputArea.append(classInfo);

            subjectField.setText("");
            chargesField.setText("");
            scheduleField.setText("");
        }
    }

    class ClassManageWindow extends JFrame {
        private JTextField subjectField, chargesField, scheduleField;
        private DefaultListModel<String> classListModel;
        private JList<String> classList;
        private ArrayList<ClassData> classData;

        public ClassManageWindow() {
            setTitle("Manage Classes");
            setSize(500, 400);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(DISPOSE_ON_CLOSE);
            setLayout(new BorderLayout());

            classData = new ArrayList<>();
            classListModel = new DefaultListModel<>();
            classList = new JList<>(classListModel);

            JPanel inputPanel = new JPanel(new GridLayout(4, 2));
            subjectField = new JTextField();
            chargesField = new JTextField();
            scheduleField = new JTextField();

            inputPanel.add(new JLabel("Subject:"));
            inputPanel.add(subjectField);
            inputPanel.add(new JLabel("Charges:"));
            inputPanel.add(chargesField);
            inputPanel.add(new JLabel("Schedule:"));
            inputPanel.add(scheduleField);

            JButton addButton = new JButton("Add");
            JButton updateButton = new JButton("Update");
            JButton deleteButton = new JButton("Delete");
            JButton backButton = new JButton("Back");

            JPanel buttonPanel = new JPanel();
            buttonPanel.add(addButton);
            buttonPanel.add(updateButton);
            buttonPanel.add(deleteButton);
            buttonPanel.add(backButton);

            add(inputPanel, BorderLayout.NORTH);
            add(new JScrollPane(classList), BorderLayout.CENTER);
            add(buttonPanel, BorderLayout.SOUTH);

            addButton.addActionListener(e -> addClass());
            updateButton.addActionListener(e -> updateClass());
            deleteButton.addActionListener(e -> deleteClass());
            backButton.addActionListener(e -> {
                dispose();
                showTutorOptions();
            });

            classList.addListSelectionListener(e -> loadSelectedClass());

            setVisible(true);
        }

        private void addClass() {
            String subject = subjectField.getText();
            String charges = chargesField.getText();
            String schedule = scheduleField.getText();

            if (subject.isEmpty() || charges.isEmpty() || schedule.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.");
                return;
            }

            ClassData classInfo = new ClassData(subject, charges, schedule);
            classData.add(classInfo);
            classListModel.addElement(classInfo.toString());
            clearFields();
        }

        private void updateClass() {
            int index = classList.getSelectedIndex();
            if (index == -1) {
                JOptionPane.showMessageDialog(this, "Please select a class to update.");
                return;
            }

            ClassData updated = new ClassData(subjectField.getText(), chargesField.getText(), scheduleField.getText());
            classData.set(index, updated);
            classListModel.set(index, updated.toString());
            clearFields();
        }

        private void deleteClass() {
            int index = classList.getSelectedIndex();
            if (index == -1) {
                JOptionPane.showMessageDialog(this, "Please select a class to delete.");
                return;
            }

            classData.remove(index);
            classListModel.remove(index);
            clearFields();
        }

        private void loadSelectedClass() {
            int index = classList.getSelectedIndex();
            if (index >= 0) {
                ClassData selected = classData.get(index);
                subjectField.setText(selected.subject);
                chargesField.setText(selected.charges);
                scheduleField.setText(selected.schedule);
            }
        }

        private void clearFields() {
            subjectField.setText("");
            chargesField.setText("");
            scheduleField.setText("");
            classList.clearSelection();
        }

        class ClassData {
            String subject, charges, schedule;

            public ClassData(String subject, String charges, String schedule) {
                this.subject = subject;
                this.charges = charges;
                this.schedule = schedule;
            }

            public String toString() {
                return subject + " | " + charges + " | " + schedule;
            }
        }
    }

    public class StudentsEnrolledWindow extends JFrame {
        public StudentsEnrolledWindow() {
            setTitle("Enrolled Students");
            setSize(1000, 400);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(DISPOSE_ON_CLOSE);
            setLayout(new BorderLayout());

            java.util.List<String[]> rowDataList = new ArrayList<>();
            String[] columnNames = null;

            try (BufferedReader br = new BufferedReader(new FileReader("Student.txt"))) {
                String line;
                boolean isFirstLine = true;

                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",", -1);
                    if (isFirstLine) {
                        columnNames = parts;
                        isFirstLine = false;
                    } else {
                        if (columnNames != null && parts.length == columnNames.length) {
                            rowDataList.add(parts);
                        } else {
                            System.err.println("Skipped invalid line: " + line);
                        }
                    }
                }
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Failed to read Student.txt: " + e.getMessage());
                return;
            }

            if (columnNames == null) {
                JOptionPane.showMessageDialog(this, "Student.txt is empty or missing headers.");
                return;
            }

            String[][] tableData = rowDataList.toArray(new String[0][]);
            JTable table = new JTable(tableData, columnNames);
            table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
            table.setRowHeight(25);
            table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
            table.setFont(new Font("Arial", Font.PLAIN, 12));

            for (int i = 0; i < columnNames.length; i++) {
                table.getColumnModel().getColumn(i).setPreferredWidth(120);
            }

            JScrollPane scrollPane = new JScrollPane(table);
            add(scrollPane, BorderLayout.CENTER);

            JButton backButton = new JButton("Back to Menu");
            backButton.addActionListener(e -> {
                dispose();
                showTutorOptions();
            });
            JPanel bottomPanel = new JPanel();
            bottomPanel.add(backButton);
            add(bottomPanel, BorderLayout.SOUTH);

            setVisible(true);
        }
    }

    class EditProfileWindow extends JFrame {
        private JTextField usernameField;
        private JPasswordField passwordField;
        private JButton saveButton;

        public EditProfileWindow() {
            setTitle("Edit Profile");
            setSize(350, 220);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(DISPOSE_ON_CLOSE);
            setLayout(new GridLayout(5, 2, 10, 10));

            Font font = new Font("Arial", Font.PLAIN, 14);

            add(new JLabel("New Username:")).setFont(font);
            usernameField = new JTextField("tutor");
            usernameField.setFont(font);
            add(usernameField);

            add(new JLabel("New Password:")).setFont(font);
            passwordField = new JPasswordField("1234");
            passwordField.setFont(font);
            add(passwordField);

            saveButton = new JButton("Save");
            saveButton.setFont(font);
            saveButton.addActionListener(e -> {
                JOptionPane.showMessageDialog(this, "Profile updated!");
                dispose();
                showTutorOptions();
            });

            JButton backButton = new JButton("Back");
            backButton.setFont(font);
            backButton.addActionListener(e -> {
                dispose();
                showTutorOptions();
            });

            add(saveButton);
            add(backButton);

            setVisible(true);
        }
    }
}