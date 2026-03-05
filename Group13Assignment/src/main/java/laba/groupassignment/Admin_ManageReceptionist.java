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
public class Admin_ManageReceptionist extends Frame{
    
    private String LoginUsername;
    private boolean duplicate = false;
    private boolean found = false;
    
    public Admin_ManageReceptionist(String LoginUsername) {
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
        Label label =  new Label ("MANAGE RECEPTIONIST",Label.CENTER);
        label.setFont(new Font("Dialog",Font.BOLD,25));
        Button register = new Button("REGISTER RECEPTIONIST");
        Button delete = new Button ("DELETE RECEPTIONIST");
        Button back = new Button ("BACK");
        p1.add(label);
        p1.add(register);
        p1.add(delete);
        p1.add(back);
        add(p1);
        
        register.addActionListener(e ->{
            Dialog registerDialog = new Dialog (this,"ADVANCED TUITION CENTRE",true);
            registerDialog.setSize(1000,800);
            registerDialog.setTitle("ADVANCED TUITION CENTRE");
            registerDialog.setLayout(new GridLayout(7,2,10,10));
            
            registerDialog.addWindowListener(new WindowAdapter() {
                public void windowClosing(WindowEvent e) {
                registerDialog.dispose();
                }
            });
            
            Panel p2 = new Panel(new GridLayout(1,1));
            p2.add(new Label("Enter new receptionist ID: ",Label.CENTER));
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
            Label message = (new Label("",Label.CENTER));
            p7.add(message);
            registerDialog.add(p7);
            
            Panel p8 = new Panel(new FlowLayout());
            Button submit = new Button("SUBMIT"); 
            p8.add(submit);
            registerDialog.add(p8);          
            
            submit.addActionListener(evt ->{
            try {
                String receptionistID = inputusername.getText();
                String receptionistpassword = inputpassword.getText();
                String receptionistrealname = inputrealname.getText();
                String receptionistemail = inputemail.getText();
                String receptionistphonenumber = inputphonenumber.getText();
                duplicate = false;
                
                BufferedReader a = new BufferedReader(new FileReader("Userpassword.txt"));
                    String line;
                    while ((line= a.readLine()) != null){
                        String[] passwordInfo = line.split(",");
                            if (passwordInfo.length < 6) {
                               System.out.println("Skipping invalid line: " + line);
                               continue;
                            }
                            
                            if (receptionistID.isEmpty() || receptionistpassword.isEmpty() || receptionistrealname.isEmpty() || receptionistemail.isEmpty() || receptionistphonenumber.isEmpty()) {
                                message.setText("Please fill in all field.");
                                return;
                            }
                            
                            if (receptionistID.equals(passwordInfo[0])){
                                duplicate = true;
                                message.setText("ID is already used. please create another.");
                                return;
                            }
                            
                            else if (receptionistrealname.equals(passwordInfo[3])){
                                duplicate  = true;
                                message.setText("This name is register already. Please use another.");
                                return;                            
                            }
                            
                            else if (receptionistemail.equals(passwordInfo[4])){
                                duplicate = true;
                                message.setText("This email is register already. Please use another.");
                                return;
                            }
                            
                            else if (receptionistphonenumber.equals(passwordInfo[5])){
                                duplicate = true;
                                message.setText("This phone number is register already.Please use another.");
                                return;
                            }
                    }
                    
                    if (duplicate == false){
                        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Userpassword.txt",true))) {
                            writer.write(receptionistID + "," + receptionistpassword + ",Receptionist" + "," + receptionistrealname + "," + receptionistemail + "," + receptionistphonenumber + "\n");
                        }
         
                        Dialog successful = new Dialog (this,"",true);
                        successful.setSize(300,150);
                        successful.setLocation(100,100);
                        successful.setLayout(new GridLayout(2,1));
                        successful.setTitle("ADVANCED TUITION CENTRE");
                        
                        Label s = new Label(receptionistID + " successfully added!",Label.CENTER);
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
            deleteDialog.setTitle("ADVANCED TUITION CENTRE");
            deleteDialog.setLayout(new GridLayout(4,2,10,10));
            
            deleteDialog.addWindowListener(new WindowAdapter() {
                public void windowClosing(WindowEvent e) {
                deleteDialog.dispose();
                }
            });
            
            Panel p9  = new Panel(new GridLayout(1,1));
            p9.add(new Label("Enter receptionist ID want to delete: ",Label.CENTER));
            TextField inputusername = new TextField(25);
            p9.add(inputusername);
            deleteDialog.add(p9);

            Panel p10 = new Panel(new GridLayout(1,1));
            p10.add(new Label("Enter password: ",Label.CENTER));
            TextField inputpassword = new TextField(25);
            p10.add(inputpassword);
            deleteDialog.add(p10);
            
            Panel p11 = new Panel(new GridLayout(1,1));
            Label message = new Label("",Label.CENTER);
            p11.add(message);
            deleteDialog.add(p11);
            
            Panel p12 = new Panel(new FlowLayout());
            Button submit = new Button("SUBMIT"); 
            p12.add(submit);
            deleteDialog.add(p12);
            
            submit.addActionListener(evt ->{
                String deleteuser = inputusername.getText();
                String deletepassword = inputpassword.getText();
                List<String> temp = new ArrayList<>();
                found = false;
            
                try (BufferedReader reader = new BufferedReader(new FileReader("Userpassword.txt"))){
                    String line;
                    while ((line = reader.readLine()) != null){
                        String[] passwordInfo = line.split(",");
                        if (passwordInfo.length < 6) {
                            System.out.println("Skipping invalid line: " + line);
                            continue;
                        }
                        if (deleteuser.isEmpty() || deletepassword.isEmpty()) {
                            message.setText("Please fill in all field.");
                            return;
                        }
                        if (passwordInfo.length >= 3 && passwordInfo[0].equals(deleteuser) && passwordInfo[1].equals(deletepassword) && passwordInfo[2].equals("Receptionist")){
                            found = true;
                            continue;
                        }    
                        temp.add(line);   
                        }
                    
                }
                catch (IOException ex){
                    fileNotfound();
                }
                 
                    try(BufferedWriter writer = new BufferedWriter(new FileWriter("Userpassword.txt",false))){          
                        for (String line : temp){
                            writer.write(line + "\n");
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
                        message.setText("username/ID not found or password incorrect or role is not receptionist.");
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
        b.addActionListener(e ->{
        unsuccessful.dispose();
        });
        unsuccessful.setVisible(true);
    }
}

