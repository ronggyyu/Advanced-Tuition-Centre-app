package laba.groupassignment;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Admin
 */
public class Receptionist_UpdateOwnProfile extends Frame {

    private String LoginUsername;
    private boolean isLoginSuccessful = false;
    private boolean nameExists = false;
    
    public Receptionist_UpdateOwnProfile(String LoginUsername) {
        this.LoginUsername = LoginUsername;
        
        setTitle("ADVANCED TUITION CENTRE");
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(screenSize.width, screenSize.height);
        setLayout(new GridLayout(7, 1, 10, 10));
        
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
        
        Panel p1 = new Panel(new GridLayout(1,1));
        Label title = new Label("Your Profile", Label.CENTER);
        title.setFont(new Font("Dialog", Font.BOLD, 25));
        p1.add(title);
        add(p1);
        
        Label profileUsername = new Label("",Label.CENTER);
        profileUsername.setFont(new Font("Dialog", Font.PLAIN, 20));
        Label profileRole = new Label("",Label.CENTER);
        profileRole.setFont(new Font("Dialog", Font.PLAIN, 20));
        Label profileRealname = new Label("",Label.CENTER);
        profileRealname.setFont(new Font("Dialog", Font.PLAIN, 20));
        Label profileEmail = new Label("",Label.CENTER);
        profileEmail.setFont(new Font("Dialog", Font.PLAIN, 20));
        Label profilePhone = new Label("",Label.CENTER);
        profilePhone.setFont(new Font("Dialog", Font.PLAIN, 20));
        
        try (BufferedReader reader = new BufferedReader(new FileReader("Userpassword.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] info = line.split(",");
                if (info.length == 6 && info[0].equals(LoginUsername)) {
                    profileUsername.setText(info[0]);
                    profileRole.setText(info[2]);
                    profileRealname.setText(info[3]);    
                    profileEmail.setText(info[4]);  
                    profilePhone.setText(info[5]);    
                    break;
                }
            }
        } 
        catch (IOException e) {
            fileNotfound();
        }

        Panel p2 = new Panel(new GridLayout(1,2));
        Label label1 = new Label("Username: ",Label.CENTER);
        label1.setFont(new Font("Dialog", Font.PLAIN, 20));
        p2.add(label1);
        p2.add(profileUsername);
        add(p2);
        
        Panel p6 = new Panel(new GridLayout(1,2));
        Label label5 = new Label("Role: ",Label.CENTER);
        label5.setFont(new Font("Dialog", Font.PLAIN, 20));
        p6.add(label5);
        p6.add(profileRole);
        add(p6);
        
        Panel p3 = new Panel(new GridLayout(1,2));
        Label label2 = new Label("Real Name: ",Label.CENTER);
        label2.setFont(new Font("Dialog", Font.PLAIN, 20));
        p3.add(label2);
        p3.add(profileRealname);
        add(p3);
        
        Panel p4 = new Panel(new GridLayout(1,2));
        Label label3 = new Label("Email: ",Label.CENTER);
        label3.setFont(new Font("Dialog", Font.PLAIN, 20));
        p4.add(label3);
        p4.add(profileEmail);
        add(p4);
        
        Panel p5 = new Panel(new GridLayout(1,2));
        Label label4 = new Label("Phone: ",Label.CENTER);
        label4.setFont(new Font("Dialog", Font.PLAIN, 20));
        p5.add(label4);
        p5.add(profilePhone);
        add(p5);

        Button updateButton = new Button("UPDATE OWN PROFILE");
        Button backButton = new Button("BACK");

        Panel btnPanel = new Panel(new GridLayout(1,2,10,10));
        btnPanel.add(backButton);
        btnPanel.add(updateButton);
        add(btnPanel);

        updateButton.addActionListener(e -> showUpdateDialog());

        backButton.addActionListener(e -> {
            new ReceptionistMenu(LoginUsername);
            dispose();
        });

        setVisible(true);
        

    }

    private void showUpdateDialog() {
        Dialog UpdateOwnProfile = new Dialog(this,"ADVANCES TUITION CENTRE",true);
        UpdateOwnProfile.setSize(1000,800);
        UpdateOwnProfile.setLayout(new GridLayout(7,1,10,10));

        UpdateOwnProfile.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                UpdateOwnProfile.dispose();
            }
        });
        
        Panel p7 = new Panel (new GridLayout(1,1));
        p7.add(new Label("UPDATE OWN PROFILE",Label.CENTER));
        UpdateOwnProfile.add(p7);
        Label message = new Label("",Label.CENTER);
        TextField username = new TextField(20);
        TextField password = new TextField(20);

        Choice oldinfo = new Choice();
        oldinfo.add("username");
        oldinfo.add("realname");
        oldinfo.add("email");
        oldinfo.add("phonenumber");
        oldinfo.add("password");

        TextField newinfo = new TextField(20);
        Button submit = new Button("UPDATE");
        Button back = new Button("BACK");
        
        Panel p1 = new Panel(new GridLayout(1,2));
        p1.add(new Label("Username:",Label.CENTER));
        p1.add(username);
        UpdateOwnProfile.add(p1);

        Panel p2 = new Panel(new GridLayout(1,2));
        p2.add(new Label("Password:",Label.CENTER));
        p2.add(password);
        UpdateOwnProfile.add(p2);

        Panel p3 = new Panel(new GridLayout(1,2));
        p3.add(new Label("Field to Update:",Label.CENTER));
        p3.add(oldinfo);
        UpdateOwnProfile.add(p3);

        Panel p4 = new Panel(new GridLayout(1,2));
        p4.add(new Label("New Information:",Label.CENTER));
        p4.add(newinfo);
        UpdateOwnProfile.add(p4);

        Panel p6 = new Panel(new GridLayout(1,1));
        p6.add(message);
        UpdateOwnProfile.add(p6);
        
        Panel p5 = new Panel(new GridLayout(1,2));
        p5.add(back);
        p5.add(submit);
        UpdateOwnProfile.add(p5);

        submit.addActionListener((ActionEvent e) -> {
            try {
                String inputUsername = username.getText();
                String inputPassword = password.getText();
                String selectedField = oldinfo.getSelectedItem();
                String newInfoText = newinfo.getText();
                
                if (inputUsername.isEmpty() || inputPassword.isEmpty() || selectedField.isEmpty() || newInfoText.isEmpty()) {
                    message.setText("Please fill in all field.");
                    return;
                }
                
                if(!inputUsername.equals(LoginUsername)){
                    message.setText("Please Enter The Correct username");
                    return;
                }
                
                isLoginSuccessful = false;
                List<String> temp = new ArrayList<>();
                
                try (BufferedReader a = new BufferedReader(new FileReader("Userpassword.txt"))) {
                    String line;
                    while ((line = a.readLine()) != null) {
                        String[] passwordInfo = line.split(",");
                        if (passwordInfo.length == 6) {
                            String fileUsername = passwordInfo[0];
                            String filePassword = passwordInfo[1];
                            String filerole = passwordInfo[2];
                            
                            if (inputUsername.equals(fileUsername) && inputPassword.equals(filePassword) && filerole.equals("Receptionist") ) {
                                isLoginSuccessful = true;
                                nameExists = false;
                                
                                if (!selectedField.equals("password")) {
                                    try (BufferedReader checkReader = new BufferedReader(new FileReader("Userpassword.txt"))) {
                                        String checkLine;
                                        while ((checkLine = checkReader.readLine()) != null) {
                                            String[] checkInfo = checkLine.split(",");
                                            if (checkInfo.length == 6) {
                                                switch (selectedField) {
                                                    case "username":
                                                        if (checkInfo[0].equals(newInfoText)) 
                                                            nameExists = true;
                                                        break;
                                                    case "realname":
                                                        if (checkInfo[3].equals(newInfoText)) 
                                                            nameExists = true;
                                                        break;
                                                    case "email":
                                                        if (checkInfo[4].equals(newInfoText)) 
                                                            nameExists = true;
                                                        break;
                                                    case "phonenumber":
                                                        if (checkInfo[5].equals(newInfoText)) 
                                                            nameExists = true;
                                                        break;
                                                }
                                                if (nameExists) break;
                                            }
                                        }
                                    }
                                }
                                
                                if (nameExists) {
                                    message.setText("This info is already used.");
                                    return;
                                }
                                
                                switch (selectedField) {
                                    case "username": 
                                        passwordInfo[0] = newInfoText; 
                                        LoginUsername = newInfoText;
                                        break;
                                    case "password": 
                                        passwordInfo[1] = newInfoText; 
                                        break;
                                    case "realname": 
                                        passwordInfo[3] = newInfoText; 
                                        break;
                                    case "email": 
                                        passwordInfo[4] = newInfoText; 
                                        break;
                                    case "phonenumber": 
                                        passwordInfo[5] = newInfoText; 
                                        break;
                                    default:
                                        message.setText("Invalid field.");
                                        return;
                                }
                                
                                String updatedline = String.join(",", passwordInfo);
                                temp.add(updatedline);
                            } 
                            else {
                                temp.add(line);
                            }
                        }
                    }
                }
                
                if (!isLoginSuccessful) {
                    message.setText("Login failed.");
                    return;
                }
                
                try (BufferedWriter writer = new BufferedWriter(new FileWriter("Userpassword.txt"))) {
                    for (String templines : temp) {
                        writer.write(templines + "\n");
                    }
                }
                
                Dialog successful = new Dialog (this,"",true);
                successful.setSize(300,150);
                successful.setLayout(new GridLayout(2,1));
                successful.setTitle("ADVANCED TUITION CENTRE");

                Label s = new Label("successfully updated!",Label.CENTER);
                Button b = new Button ("Back");
                successful.add(s);
                successful.add(b);
                b.addActionListener(ea ->{
                    successful.dispose();
                    Receptionist_UpdateOwnProfile.this.dispose();
                    new Receptionist_UpdateOwnProfile(LoginUsername);
                });

                successful.setVisible(true);
            }
            catch (IOException ex) {
                fileNotfound();
            }
        });

        back.addActionListener(e ->{
            UpdateOwnProfile.dispose();
        });
        
        UpdateOwnProfile.setVisible(true);
    }
    
    public void fileNotfound(){
        Dialog unsuccessful = new Dialog (this,"",true);
        unsuccessful.setSize(300,150);
        unsuccessful.setLocation(100,100);
        unsuccessful.setLayout(new GridLayout(2,1));
        unsuccessful.setTitle("ADVANCED TUITION CENTRE");
                        
        Label s = new Label("File not found",Label.CENTER);
        Button b = new Button ("Back");
        unsuccessful.add(s);
        unsuccessful.add(b);
        b.addActionListener(e ->{
        unsuccessful.dispose();
        });
        unsuccessful.setVisible(true);
    }
}

