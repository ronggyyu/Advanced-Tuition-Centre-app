/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laba.groupassignment;

/**
 *
 * @author Admin
 */
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class ReceptionistMenu extends Frame{
    
    private String LoginUsername;
    
    public ReceptionistMenu(String LoginUsername){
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
        Label welcome = new Label("WELCOME RECEPTIONIST, " + LoginUsername ,Label.CENTER);
        welcome.setFont(new Font("Dialog",Font.BOLD,25));
        Label menu = new Label("RECEPTIONIST MENU",Label.CENTER);
        menu.setFont(new Font("Dialog", Font.BOLD, 25));
        p1.add(menu);
        p1.add(welcome);
        add(p1);
        
        Panel p2 = new Panel (new GridLayout(1,3,10,10));
        Button registerStudent = new Button("REGISTER STUDENT");
        p2.add(registerStudent);
        Button updateSubject = new Button("UPDATE STUDENT SUBJECT ENROLMENT");
        p2.add(updateSubject);
        Button acceptPayment = new Button("ACCEPT STUDENT PAYMENT");
        p2.add(acceptPayment);
        add(p2);
        
        Panel p3 = new Panel(new GridLayout(1,3,10,10));
        Button deleteCompleted = new Button("DELETE STUDENT COMPLETED");
        p3.add(deleteCompleted);
        Button update = new Button("UPDATE OWN PROFILE");
        p3.add(update);
        Button exit = new Button("EXIT");
        p3.add(exit);
        add(p3);
        
        
        registerStudent.addActionListener(e ->{
            new Receptionist_RegisterStudent(LoginUsername);
            dispose();
        });
        updateSubject.addActionListener(e ->{
            new Receptionist_UpdateSubjectEnrolment(LoginUsername);
            dispose();
        });
        acceptPayment.addActionListener(e ->{
            new Receptionist_AcceptPayment(LoginUsername);
            dispose();
        });
        deleteCompleted.addActionListener(e ->{
            new Receptionist_DeleteCompletedStudent(LoginUsername);
        });
        update.addActionListener(e ->{
            new Receptionist_UpdateOwnProfile(LoginUsername);
            dispose();
        });
        exit.addActionListener(e ->{
            new GroupAssignment();
            dispose();
        });
        setVisible(true);
    }
}

