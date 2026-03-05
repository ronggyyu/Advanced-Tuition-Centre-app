/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laba.groupassignment;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 *
 * @author Admin
 */
public class AdminMenu extends Frame{
    
    private String LoginUsername;
    
    public AdminMenu(String LoginUsername){
        this.LoginUsername = LoginUsername;
        
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(screenSize.width, screenSize.height);
        setTitle("ADVANCED TUITION CENTRE");
        setLayout(new GridLayout(3,1,10,10));
        
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
            dispose(); 
            }
        });
        
        Panel p1 = new Panel (new GridLayout(2,1));
        Label welcome = new Label("WELCOME! " + LoginUsername,Label.CENTER);
        welcome.setFont(new Font("Dialog", Font.BOLD, 25));
        Label menu = new Label("ADMIN MENU",Label.CENTER);
        menu.setFont(new Font("Dialog", Font.BOLD, 25));
        p1.add(menu);
        p1.add(welcome);
        add(p1);
        
        Panel p3 = new Panel (new GridLayout(1,3,10,10));
        Button tutor = new Button("MANAGE TUTOR");
        p3.add(tutor);
        Button receptionist = new Button("MANAGE RECEPTIONIST");
        p3.add(receptionist);
        Button payment = new Button("VIEW PAYMENT");
        p3.add(payment);
        add(p3);
        
        Panel p2 = new Panel (new GridLayout(1,2,10,10));
        Button update = new Button("UPDATE OWN PROFILE");
        p2.add(update);
        Button exit = new Button("EXIT");
        p2.add(exit);
        add(p2);
        
        
        tutor.addActionListener(e ->{
            new Admin_ManageTutor(LoginUsername);
            dispose();
        });
        receptionist.addActionListener(e ->{
            new Admin_ManageReceptionist(LoginUsername);
            dispose();
        });
        payment.addActionListener(e ->{
            new Admin_ViewPayment(LoginUsername);
            dispose();
        });
        update.addActionListener(e ->{
            new Admin_UpdateOwnProfile(LoginUsername);
            dispose();
        });
        exit.addActionListener(e ->{
            new GroupAssignment();
            dispose();
        });
        setVisible(true);
    }
}

