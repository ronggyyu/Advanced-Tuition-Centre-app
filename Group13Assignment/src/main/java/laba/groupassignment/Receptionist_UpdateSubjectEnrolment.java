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
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Receptionist_UpdateSubjectEnrolment extends Frame{
    
    private boolean found = false;
    private String LoginUsername;
    private String request = "no request found";
    
    public Receptionist_UpdateSubjectEnrolment(String LoginUsername){
        this.LoginUsername = LoginUsername;
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(screenSize.width, screenSize.height);
        setTitle("ADVANCED TUITION CENTRE");
        setLayout(new GridLayout(10,1,10,10));
        
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
        
        
        try (BufferedReader reader = new BufferedReader (new FileReader("Request.txt"))){
            String line;
            reader.readLine();
            while ((line = reader.readLine())!= null){
                String[] checkline = line.split(",");
                if (checkline.length < 4) {
                    System.out.println("Skipping invalid line: " + line);
                    continue;
                }
                
                if (checkline[3].trim().equalsIgnoreCase("pending")){
                    this.request = line.trim(); 
                    break;
                }
            }
        }
        catch (IOException ex) {
            fileNotfound(); 
        }
        
        Label title = new Label("UPDATE SUBJECT ENROLMENT",Label.CENTER);
        title.setFont(new Font("Dialog",Font.BOLD,25));
        
        TextArea output = new TextArea(request);
        output.setEditable(false);
                
        Button decline = new Button("decline");
        Button approve = new Button("approve");
        
        Label label = new Label("Select Subject to Update: ",Label.CENTER);
        Choice oldInfo = new Choice();
        oldInfo.add("--Please Select--");
        oldInfo.add("MATHEMATIC");
        oldInfo.add("SAINS");
        oldInfo.add("BAHASA MELAYU");
        oldInfo.add("ENGLISH");
        oldInfo.add("PHYSICS");

        TextField inputuser = new TextField(20);
        Label amountLabel = new Label("Enter New Amount(eg:120): ",Label.CENTER);
        Label message = new Label("",Label.CENTER);
        TextField inputAmount = new TextField(20);
        Choice inputSubject = new Choice();
        inputSubject.add("--Please Select--");
        inputSubject.add("MATHEMATIC");
        inputSubject.add("SAINS");
        inputSubject.add("BAHASA MELAYU");
        inputSubject.add("ENGLISH");
        inputSubject.add("PHYSICS");
        Button update = new Button("Update Subject");
        Button back = new Button("back");
        
        Panel p4 = new Panel(new GridLayout(1,1));
        p4.add(title);
        add(p4);
        
        Panel p8 = new Panel(new GridLayout(1,1));
        p8.add(output);
        add(p8);
        
        Panel p9 = new Panel(new GridLayout(1,2));
        p9.add(decline);
        p9.add(approve);
        add(p9);

        Panel p1 = new Panel(new GridLayout(1,1));
        p1.add(new Label("Enter student ID: ",Label.CENTER));
        p1.add(inputuser);
        add(p1);
        
        Panel p5 = new Panel(new GridLayout(1,1));
        p5.add(new Label("Enter old subject: ",Label.CENTER));
        p5.add(oldInfo);
        add(p5);
        
        Panel p6 = new Panel (new GridLayout(1,1));
        p6.add(label); 
        p6.add(inputSubject);
        add(p6);
        
        Panel p7 = new Panel(new GridLayout(1,1));
        p7.add(amountLabel); 
        p7.add(inputAmount);
        add(p7);
        
        Panel p3 = new Panel(new GridLayout(1, 1));
        p3.add(message);
        add(p3);
        
        Panel p2 = new Panel(new GridLayout(1,2));
        p2.add(back);
        p2.add(update);
        add(p2);
        
        approve.addActionListener(e ->{
            List<String> temp = new ArrayList<>();
            try(BufferedReader reader = new BufferedReader(new FileReader("Request.txt"))){ 
                String line; 
                reader.readLine(); 
                temp.add("StudentID,OldSubject,NewSubject,Status"); 

                boolean updated = false;
                while ((line = reader.readLine())!= null){
                    String[] checklist = line.split(",");
                    if (checklist.length < 4){
                        System.out.println("Skipping invalid line: " + line);
                        continue;
                    }    

                    if (!updated && line.trim().equals(request.trim())) { 
                        String[] parts = line.split(",");
                        parts[3] = "approve"; 
                        temp.add(String.join(",", parts)); 
                        updated = true;
                    } 
                    else {
                        temp.add(line); 
                    }
                } 
            }
            catch (IOException ex) {
                fileNotfound(); 
            }

            try(BufferedWriter writer = new BufferedWriter (new FileWriter("Request.txt"))){
                for (String updated : temp){
                    writer.write(updated);
                    writer.newLine();
                }
            }
            catch (IOException ex) {
                fileNotfound(); 
            }
        });
        
        decline.addActionListener(e ->{
            List<String> temp = new ArrayList<>();
            try(BufferedReader reader = new BufferedReader(new FileReader("Request.txt"))){ 
                String line; 
                reader.readLine(); 
                temp.add("StudentID,OldSubject,NewSubject,Status"); 

                boolean updated = false;
                while ((line = reader.readLine())!= null){
                    String[] checklist = line.split(",");
                    if (checklist.length < 4){
                        System.out.println("Skipping invalid line: " + line);
                        continue;
                    }    

                    if (!updated && line.trim().equals(request.trim())) { 
                        String[] parts = line.split(",");
                        parts[3] = "decline"; 
                        temp.add(String.join(",", parts)); 
                        updated = true;
                    } 
                    else {
                        temp.add(line); 
                    }
                } 
            }
            catch (IOException ex) {
                fileNotfound(); 
            }

            try(BufferedWriter writer = new BufferedWriter (new FileWriter("Request.txt"))){
                for (String updated : temp){
                    writer.write(updated);
                    writer.newLine();
                }
            }
            catch (IOException ex) {
                fileNotfound(); 
            }
        });
        
        update.addActionListener(e -> {
            String selectedSubject = oldInfo.getSelectedItem();
            String newAmount = inputAmount.getText().trim();
            String username = inputuser.getText();
            String newSubject = inputSubject.getSelectedItem();
            List<String> temp = new ArrayList<>();
            List<String> temp2 = new ArrayList<>();

            if (newAmount.isEmpty() || username.isEmpty() || selectedSubject.isBlank() || newSubject.isEmpty()) {
                message.setText("Please fill in all field.");
                return;
            }
            
            if (newSubject.equals("--Please Select--")){
                    message.setText("Please fill in all field.");
                    return;
            }

            try {
                Double.parseDouble(newAmount);
            } 
            catch (NumberFormatException ex) {
                message.setText("Invalid amount.");
                return;
            }
            
            try(BufferedReader reader = new BufferedReader(new FileReader("Student.txt"))){
                found = false;
                String line; 
                while ((line = reader.readLine())!= null){
                    String[] checklist = line.split(",");
                    if (checklist.length < 11){
                        System.out.println("Skipping invalid line: " + line);
                        continue;
                    }    
                    
                    String fileusername = checklist[0];
                    String filesubject1 = checklist[5];
                    String filesubject2 = checklist[6];
                    String filesubject3  = checklist[7];
                    
                    if (username.equals(fileusername)){
                        found = true;
                        if (selectedSubject.equals(filesubject1)) {
                            checklist[5] = newSubject;
                        } 
                        else if (selectedSubject.equals(filesubject2)) {
                            checklist[6] = newSubject;
                        }
                        else if (selectedSubject.equals(filesubject3)) {
                            checklist[7] = newSubject;
                        } 
                        else {
                            message.setText("Selected subject not found in user's current subjects.");
                        }
                        temp.add(String.join(",", checklist));
                    }
                    else{
                        temp.add(line);
                    }                    
                } 
            }
            catch (IOException ex) {
                fileNotfound(); 
            }
            try(BufferedWriter writer = new BufferedWriter (new FileWriter("Student.txt"))){
                for (String updated : temp){
                    writer.write(updated);
                    writer.newLine();
                }
            }
            catch (IOException ex) {
                fileNotfound(); 
            }
            
            try(BufferedReader reader = new BufferedReader(new FileReader("Payment.txt"))){
                found = false;
                String line; 
                while ((line = reader.readLine())!= null){
                    String[] checklist = line.split(",");
                    if (checklist.length < 11)
                        continue;
                    String fileusername = checklist[0];
                    String filesubject1amount = checklist[2];
                    String filesubject2amount = checklist[4];
                    String filesubject3amount = checklist[6];
                    String filesubject1 = checklist[1];
                    String filesubject2 = checklist[3];
                    String filesubject3  = checklist[5];

                    if (username.equals(fileusername)){
                        found = true;
                        if (selectedSubject.equals(filesubject1)) {
                            checklist[1] = newSubject;
                            checklist[2] = newAmount;

                            double amount1 = Double.parseDouble(newAmount);
                            double amount2 = Double.parseDouble(filesubject2amount);
                            double amount3 = Double.parseDouble(filesubject3amount);
                            checklist[9] = String.valueOf(amount1 + amount2 + amount3);

                        } 
                        else if (selectedSubject.equals(filesubject2)) {
                            checklist[3] = newSubject;
                            checklist[4] = newAmount;

                            double amount1 = Double.parseDouble(filesubject1amount);
                            double amount2 = Double.parseDouble(newAmount);
                            double amount3 = Double.parseDouble(filesubject3amount);
                            checklist[9] = String.valueOf(amount1 + amount2 + amount3);

                        } 
                        else if (selectedSubject.equals(filesubject3)) {
                            checklist[5] = newSubject;
                            checklist[6] = newAmount;

                            double amount1 = Double.parseDouble(filesubject1amount);
                            double amount2 = Double.parseDouble(filesubject2amount);
                            double amount3 = Double.parseDouble(newAmount);
                            checklist[9] = String.valueOf(amount1 + amount2 + amount3);

                        } 
                        else {
                            message.setText("Selected subject not found in payment record.");
                        }
                        temp2.add(String.join(",", checklist));
                    }
                    else{
                        temp2.add(line);
                    }                    
                }
            }
            
            catch (IOException ex) {
                fileNotfound(); 
            } 
            
            if (!found) {
                message.setText("User not found.");
            }
            
            try(BufferedWriter writer = new BufferedWriter (new FileWriter("Payment.txt"))){
                for (String updated : temp2){
                    writer.write(updated);
                    writer.newLine();
                }
            }
            catch (IOException ex) {
                fileNotfound(); 
            }

            message.setText(selectedSubject + " updated to " + newSubject + " RM " + newAmount);
        });
        
        back.addActionListener(e  ->{
           dispose();
           new ReceptionistMenu(LoginUsername);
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
