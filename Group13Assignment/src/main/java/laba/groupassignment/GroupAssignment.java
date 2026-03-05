/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package laba.groupassignment;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

/**
 *
 * @author Admin
 */
public class GroupAssignment extends Frame{
    
    private int attempts = 0;
    private Timer timer = new Timer();
    private boolean isLocked = false;
    private boolean isLoginSuccessful = false;

    public static void main(String[] args) {
        GroupAssignment GroupAssignment = new GroupAssignment();
    }
    
    public GroupAssignment(){
        setSize(500,250);
        setLocation(500,200);
        setTitle("ADVANCED TUITION CENTRE");
        setLayout(new GridLayout(5,1,10,10));
        
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
            dispose(); 
            }
        });

        Panel p1 = new Panel(new GridLayout(1,1));
        Label title = new Label("ADVANCED TUITION CENTRE",Label.CENTER);
        title.setFont(new Font("Dialog", Font.BOLD, 25));
        p1.add(title);
        add(p1);

        Panel p2 = new Panel(new GridLayout(1,2));
        Label user = new Label("Enter your name: ", Label.CENTER);
        user.setFont(new Font("Dialog", Font.PLAIN, 15));
        TextField inputusername = new TextField(20);
        p2.add(user);
        p2.add(inputusername);
        add(p2);
        
        Panel p3 = new Panel(new GridLayout(1,2));
        Label pass = new Label("Enter your password: ", Label.CENTER);
        pass.setFont(new Font("Dialog", Font.PLAIN, 15));
        TextField inputpassword = new TextField(20);
        p3.add(pass);
        p3.add(inputpassword);
        add(p3);
        
        Panel p4 = new Panel(new GridLayout(1,1));
        Label message = new Label("",Label.CENTER);
        p4.add(message);
        add(p4);

        Panel p5 = new Panel(new FlowLayout());
        Button login = new Button("Login");
        p5.add(login);
        add(p5);
        
        login.addActionListener(e ->{
            if (isLocked){
                message.setText("System is locked. Please wait 3 minute.");
            }
            else{
                try (BufferedReader a = new BufferedReader(new FileReader("Userpassword.txt"))){
                    String LoginUsername = inputusername.getText();
                    String LoginPassword = inputpassword.getText();
                    isLoginSuccessful = false;

                    String line;
                    while ((line= a.readLine()) != null){
                        String[] passwordInfo = line.split(",");
                        if (passwordInfo.length >= 6){
                            String fileUsername = passwordInfo[0];
                            String filePassword = passwordInfo[1];
                            String fileRole = passwordInfo[2];
                            if (LoginUsername.equals(fileUsername) && LoginPassword.equals(filePassword)){
                                isLoginSuccessful = true;
                                switch (fileRole) {
                                    case "Admin":
                                        message.setText("Successfully login. Welcome Admin " + LoginUsername + ".");
                                        new AdminMenu(LoginUsername);
                                        dispose();
                                        return;
                                    case "Tutor":
                                        message.setText("Successfully login. Welcome Tutor " + LoginUsername + ".");
                                        new tutor();
                                        dispose();
                                        return;
                                    case "Receptionist":
                                        message.setText("Successfully login. Welcome Receptionist " + LoginUsername + ".");
                                        new ReceptionistMenu(LoginUsername);
                                        dispose();
                                        return;
                                    case "Student":
                                        message.setText("Successfully login. Welcome Student " + LoginUsername + ".");
                                        new Finalassm(LoginUsername);
                                        dispose();
                                        return;
                                    default:
                                        return;
                                }
                            }

                        }
                    }
                    if (isLoginSuccessful == false){
                        message.setText("Login failed. Invalid username or password");
                        attempts ++;
                        if (attempts >= 3) {
                            message.setText("Too many failed attempts. Locked for 3 minutes.");
                            isLocked = true;

                            timer.schedule(new TimerTask(){
                                public void run(){
                                    attempts = 0;
                                    System.out.println("System unlocked. You may try again");
                                    isLocked = false;
                                }
                            },180_000);
                        }
                    }
                }
                catch (IOException ex){
                    fileNotfound();
                }
            }
        });
        setVisible(true);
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
