/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laba.groupassignment;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Admin
 */
public class Admin_ManageTutor extends Frame{
    
    private String LoginUsername;
    private boolean duplicate = false;
    private boolean found = false;
    
    public Admin_ManageTutor(String LoginUsername){
        this.LoginUsername = LoginUsername;
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(screenSize.width, screenSize.height);
        setTitle("ADVANCED TUITION CENTRE");
        
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
            dispose(); 
            }
        });
        
        Panel p1 = new Panel(new GridLayout(5,1,10,10));
        Label label =  new Label ("MANAGE TUTOR",Label.CENTER);
        label.setFont(new Font("Dialog",Font.BOLD,25));
        Button register = new Button("REGISTER TUTOR");
        Button delete = new Button ("DELETE TUTOR");
        Button back = new Button ("BACK");
        p1.add(label);
        p1.add(register);
        p1.add(delete);
        p1.add(back);
        add(p1);
        
        register.addActionListener(e ->{
            Dialog registerDialog = new Dialog (this,"ADVANCED TUITION CENTRE",true);
            registerDialog.setSize(1000,800);
            registerDialog.setLayout(new GridLayout(10,1,10,10));
            
            registerDialog.addWindowListener(new WindowAdapter() {
                public void windowClosing(WindowEvent e) {
                registerDialog.dispose();
                }
            });
            
            Panel p2 = new Panel(new GridLayout(1,1));
            p2.add(new Label("Enter new tutor ID: ",Label.CENTER));
            TextField inputusername = new TextField(25);
            p2.add(inputusername);
            registerDialog.add(p2);
            
            Panel p3 = new Panel(new GridLayout(1,1));
            p3.add(new Label("Enter new password: ",Label.CENTER));
            TextField inputpassword = new TextField(25);
            p3.add(inputpassword);
            registerDialog.add(p3);
            
            Panel p4 = new Panel(new GridLayout(1,1));
            p4.add(new Label("Enter real name: ",Label.CENTER));
            TextField inputrealname = new TextField(25);
            p4.add(inputrealname);
            registerDialog.add(p4);
            
            Panel p5 = new Panel(new GridLayout(1,1));
            p5.add(new Label("Enter email: ",Label.CENTER));
            TextField inputemail = new TextField(25);
            p5.add(inputemail);
            registerDialog.add(p5);
            
            Panel p6 = new Panel(new GridLayout(1,1));
            p6.add(new Label("Enter phone number: ",Label.CENTER));
            TextField inputphonenumber = new TextField(25);
            p6.add(inputphonenumber);
            registerDialog.add(p6);
            
            Panel p7 = new Panel(new GridLayout(1,1));
            p7.add(new Label("Enter subject: ",Label.CENTER));
            Choice inputsubject = new Choice();
            inputsubject.add("--Please Select--");
            inputsubject.add("MATHEMATIC");
            inputsubject.add("SAINS");
            inputsubject.add("BAHASA MELAYU");
            inputsubject.add("ENGLISH");
            inputsubject.add("PHYSICS");
            p7.add(inputsubject);
            registerDialog.add(p7);
            
            Panel p8 = new Panel(new GridLayout(1,1));
            p8.add(new Label("Enter level(Form1-5): ",Label.CENTER));
            Choice inputlevel = new Choice();
            inputlevel.add("--Please Select--");
            inputlevel.add("FORM 1");
            inputlevel.add("FORM 2");
            inputlevel.add("FORM 3");
            inputlevel.add("FORM 4");
            inputlevel.add("FORM 5");
            p8.add(inputlevel);
            registerDialog.add(p8);
            
            Panel p9 = new Panel(new GridLayout(1,1));
            Label message = new Label("",Label.CENTER);
            p9.add(message);
            registerDialog.add(p9);
            
            Panel p10 = new Panel(new FlowLayout());
            Button submit = new Button("SUBMIT"); 
            p10.add(submit);
            registerDialog.add(p10);
            
            submit.addActionListener(evt ->{
            try {
                String tutorID = inputusername.getText();
                String tutorpassword = inputpassword.getText();
                String tutorrealname = inputrealname.getText();
                String tutoremail = inputemail.getText();
                String tutorphonenumber = inputphonenumber.getText();
                String tutorsubject = inputsubject.getSelectedItem();
                String tutorlevel = inputlevel.getSelectedItem();
                duplicate = false;
                
                if (tutorID.isEmpty() || tutorpassword.isEmpty() || tutorrealname.isEmpty() || tutoremail.isEmpty() || tutorphonenumber.isEmpty()) {
                    message.setText("Please fill in all field.");
                    return;
                }
                if (tutorsubject.equals("--Please Select--") || tutorlevel.equals("--Please Select--")){
                    message.setText("Please fill in all field.");
                    return;
                }
                
                BufferedReader reader = new BufferedReader(new FileReader("Userpassword.txt"));
                    String line;
                    while ((line= reader.readLine()) != null){
                        String[] passwordInfo = line.split(",");
                            if (passwordInfo.length < 6) {
                               System.out.println("Skipping invalid line: " + line);
                               continue;
                            }
                            
                            if (tutorID.equals(passwordInfo[0])){
                                duplicate = true;    
                                message.setText("ID is already used. please create another.");
                                return;
                            }
                            
                            else if (tutorrealname.equals(passwordInfo[3])){
                                duplicate  = true;
                                message.setText("This name is register already. Please use another.");
                                return;
                            }
                            
                            else if (tutoremail.equals(passwordInfo[4])){
                                duplicate = true;
                                message.setText("This email is register already. Please use another.");
                                return;
                            }
                            
                            else if (tutorphonenumber.equals(passwordInfo[5])){
                                duplicate = true;
                                message.setText("This phone number is register already.Please use another.");
                                return;
                            }
                    }
                    
                    if (duplicate == false){
                        try (BufferedWriter writer2 = new BufferedWriter (new FileWriter ("Tutor.txt",true))){
                            writer2.write(tutorID + "," + tutorsubject + "," + tutorlevel);
                            writer2.newLine();
                        }
                        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Userpassword.txt",true))) {
                            writer.write(tutorID + "," + tutorpassword + ",Tutor" + "," + tutorrealname + "," + tutoremail + "," + tutorphonenumber);
                            writer.newLine();
                        }
         
                        Dialog successful = new Dialog (this,"",true);
                        successful.setSize(300,150);
                        successful.setLayout(new GridLayout(2,1));
                        successful.setTitle("ADVANCED TUITION CENTRE");
                        
                        successful.addWindowListener(new WindowAdapter() {
                            public void windowClosing(WindowEvent e) {
                            successful.dispose();
                            }
                        });
                        
                        Label s = new Label(tutorID + " successfully added!",Label.CENTER);
                        Button b = new Button ("Back");
                        successful.add(s);
                        successful.add(b);
                        b.addActionListener(ea ->{
                            successful.dispose();
                            registerDialog.dispose();
                        });
                        
                        successful.setVisible(true);
                    }
            }
            
            catch (IOException ex){
                fileNotfound();
            }
            });
            
            registerDialog.setVisible(true);
        });
        
        delete.addActionListener(e ->{
            Dialog deleteDialog = new Dialog (this,"ADVANCED TUITION CENTRE",true);
            deleteDialog.setSize(1000,800);
            deleteDialog.setLayout(new GridLayout(4,1,10,10));
            
            deleteDialog.addWindowListener(new WindowAdapter() {
                public void windowClosing(WindowEvent e) {
                deleteDialog.dispose();
                }
            });
            
            Panel p11 = new Panel(new GridLayout(1,1));
            p11.add(new Label("Enter tutor ID want to delete: ",Label.CENTER));
            TextField inputusername = new TextField(25);
            p11.add(inputusername);
            deleteDialog.add(p11);

            Panel p12 = new Panel(new GridLayout(1,1));
            p12.add(new Label("Enter password: ",Label.CENTER));
            TextField inputpassword = new TextField(25);
            p12.add(inputpassword);
            deleteDialog.add(p12);
            
            Panel p13 = new Panel(new GridLayout(1,1));
            Label message = new Label("",Label.CENTER);
            p13.add(message);
            deleteDialog.add(p13);
            
            Panel p14 = new Panel(new FlowLayout());
            Button submit = new Button("SUBMIT"); 
            p14.add(submit);
            deleteDialog.add(p14);
            
            submit.addActionListener(evt ->{
                String deleteuser = inputusername.getText();
                String deletepassword = inputpassword.getText();
                List<String> temp = new ArrayList<>();
                List<String> temp2 = new ArrayList<>();
                found = false;
            
                try (BufferedReader reader = new BufferedReader(new FileReader("Userpassword.txt"))){
                    String line;
                    while ((line = reader.readLine()) != null){
                        String[] passwordInfo = line.split(",");
                        if (deleteuser.isEmpty() || deletepassword.isEmpty() ) {
                            message.setText("Please fill in all field.");
                            return;
                        }
                        if (passwordInfo.length < 3) {
                               System.out.println("Skipping invalid line: " + line);
                               continue;
                        }
                        if (passwordInfo.length >= 3 && passwordInfo[0].equals(deleteuser) && passwordInfo[1].equals(deletepassword) && passwordInfo[2].equals("Tutor")){
                            found = true;
                            continue;
                        }    
                        temp.add(line);   
                        }
                    
                }
                catch (IOException ex){
                    fileNotfound();
                }
                
                try (BufferedReader reader2 = new BufferedReader(new FileReader("Tutor.txt"))){
                    String lines;
                    while ((lines = reader2.readLine()) != null){
                        String[] passwordInfo = lines.split(",");
                        if (passwordInfo.length < 3) {
                               System.out.println("Skipping invalid line: " + lines);
                               continue;
                        }
                        if (passwordInfo[0].equals(deleteuser)){
                            found = true;
                            continue;
                        }    
                        temp2.add(lines);   
                        }
                }
                catch (IOException ex){
                    fileNotfound();
                }
                    
                    try(BufferedWriter writer = new BufferedWriter(new FileWriter("Userpassword.txt",false))){          
                        for (String line : temp){
                            writer.write(line);
                            writer.newLine();
                        }
                    }
                    catch (IOException ex){
                        fileNotfound();
                    }
                    try(BufferedWriter writer2 = new BufferedWriter(new FileWriter("Tutor.txt",false))){          
                        for (String lines : temp2){
                            writer2.write(lines);
                            writer2.newLine();
                        }
                    }
                    catch (IOException ex){
                        fileNotfound();
                    }
                
                    if (found == true){
                        Dialog successful = new Dialog (this,"",true);
                        successful.setSize(300,150);
                        successful.setLayout(new GridLayout(2,1));
                        successful.setTitle("ADVANCED TUITION CENTRE");
                        
                        successful.addWindowListener(new WindowAdapter() {
                            public void windowClosing(WindowEvent e) {
                            successful.dispose();
                            }
                        });
                        
                        Label s = new Label(deleteuser + " successfully deleted!",Label.CENTER);
                        Button b = new Button ("Back");
                        successful.add(s);
                        successful.add(b);
                        b.addActionListener(ea ->{
                            successful.dispose();
                            deleteDialog.dispose();
                        });
                        
                        successful.setVisible(true);   
                    }
                    
                    else {
                        message.setText("username/ID not found or password incorrect or role is not tutor.");
                        return;
                    }    
                    
            });
            deleteDialog.setVisible(true);
        });
        
        back.addActionListener(e ->{
            new AdminMenu(LoginUsername);
            dispose();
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
        b.addActionListener(ea ->{
        unsuccessful.dispose();
        });
        unsuccessful.setVisible(true);
    }
}

