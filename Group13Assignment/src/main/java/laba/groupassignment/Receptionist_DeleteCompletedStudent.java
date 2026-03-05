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

public class Receptionist_DeleteCompletedStudent extends Frame {
    
    private String LoginUsername;
    private boolean found = false;
    private List<String> temp = new ArrayList<>();
    private List<String> temp2 = new ArrayList<>();
    private List<String> temp3 = new ArrayList<>();
    private List<String> temp4 = new ArrayList<>();
    private List<String> temp5 = new ArrayList<>();
    
    public Receptionist_DeleteCompletedStudent(String LoginUsername){
        this.LoginUsername = LoginUsername;
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(screenSize.width, 800);
        setTitle("ADVANCED TUITION CENTRE");
        setLayout(new GridLayout(8,1,10,10));
        
        Choice status = new Choice();
        status.add("completed");
        status.add("in progress");
        Label label = new Label("DELETE COMPLETED STUDENT",Label.CENTER);
        label.setFont(new Font("Dialog",Font.BOLD,25));
        Label username = new Label("Enter username",Label.CENTER);
        TextField inputusername = new TextField(20);
        Label and = new Label("------------------------------------------------------------------",Label.CENTER);
        Label choose = new Label("Choose status",Label.CENTER);
        Button update = new Button("Update");
        Button delete = new Button("Delete");
        Label message = new Label("");
        TextArea output = new TextArea(String.join("\n", temp2));
        output.setEditable(false);
        Button back = new Button("Back");
        
        Panel p1 =  new Panel (new GridLayout(1,1));
        p1.add(label);
        add(p1);
        
        Panel p2 =  new Panel (new GridLayout(1,2));
        p2.add(username);
        p2.add(inputusername);
        add(p2);
        
        Panel p3 = new Panel (new GridLayout(1,2));
        p3.add(choose);
        p3.add(status);
        add(p3);
        
        Panel p8 = new Panel (new GridLayout(1,1));
        p8.add(message);
        add(p8);
        
        Panel p4 = new Panel (new FlowLayout());
        p4.add(update);
        add(p4);
        
        Panel p7 = new Panel(new GridLayout(1,1));
        p7.add(and);
        add(p7);
        
        Panel p5 = new Panel (new GridLayout(1,1));
        p5.add(output);
        add(p5);
        
        Panel p6 = new Panel (new GridLayout(1,2));
        p6.add(back);
        p6.add(delete);
        add(p6);
        
        update.addActionListener(e ->{
            String studentID = inputusername.getText();
            String status1 = status.getSelectedItem();
            if (studentID.isEmpty()) {
                message.setText("Please fill in all field.");
                return;
            }
            
            try(BufferedReader reader = new BufferedReader(new FileReader("Student.txt"))){
                temp3.clear();
                found = false;
                String line;
                while ((line = reader.readLine())!= null){
                    String[] checkline = line.split(",");
                    if (checkline.length < 11) {
                        System.out.println("Skipping invalid line: " + line);
                        continue;
                    }
                    String fileusername = checkline[0];
                    
                    if(fileusername.equals(studentID)){
                        checkline[10] = status1;
                        temp3.add(String.join(",", checkline));  
                        found = true;
                    }
                    else{
                        temp3.add(line);
                    }  
                }
                if (found){
                    message.setText("Update successful");
                }
                else{
                    message.setText("User no found");
                }
            }
            catch (IOException ex) {
                fileNotfound();
            }
            try(BufferedWriter writer = new BufferedWriter (new FileWriter("Student.txt"))){
                for (String updated : temp3){
                    writer.write(updated);
                    writer.newLine();
                }
            }
            catch (IOException ex) {
                fileNotfound(); 
            }
        });
        
        delete.addActionListener(e -> {
            temp.clear();
            temp2.clear();
            temp4.clear();
            temp5.clear();
            found = false;
            output.setText("");

            List<String> completedStudentIDs = new ArrayList<>();

            try (BufferedReader reader = new BufferedReader(new FileReader("Student.txt"))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] checkline = line.split(",");
                    if (checkline.length < 11) {
                        System.out.println("Skipping invalid line: " + line);
                        continue;
                    }

                    if (!checkline[10].equalsIgnoreCase("completed")) {
                        temp.add(line);
                    } else {
                        temp2.add(line);
                        completedStudentIDs.add(checkline[0]);
                        found = true;
                    }
                }
            } catch (IOException ex) {
                fileNotfound();
            }

            try (BufferedWriter writer = new BufferedWriter(new FileWriter("Student.txt", false))) {
                for (String lines : temp) {
                    writer.write(lines);
                    writer.newLine();
                }
            } catch (IOException ex) {
                fileNotfound();
            }

            try (BufferedReader reader = new BufferedReader(new FileReader("Payment.txt"))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] checkline = line.split(",");
                    if (checkline.length < 11) {
                        System.out.println("Skipping invalid line: " + line);
                        continue;
                    }
                    if (!completedStudentIDs.contains(checkline[0])) {
                        temp4.add(line);
                    }
                }
            } catch (IOException ex) {
                fileNotfound();
            }

            try (BufferedWriter writer = new BufferedWriter(new FileWriter("Payment.txt", false))) {
                for (String lines : temp4) {
                    writer.write(lines);
                    writer.newLine();
                }
            } catch (IOException ex) {
                fileNotfound();
            }

            try (BufferedReader reader = new BufferedReader(new FileReader("Userpassword.txt"))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] checkline = line.split(",");
                    if (checkline.length < 6) {
                        System.out.println("Skipping invalid line: " + line);
                        continue;
                    }
                    if (!completedStudentIDs.contains(checkline[0])) {
                        temp5.add(line);
                    }
                }
            } catch (IOException ex) {
                fileNotfound();
            }

            try (BufferedWriter writer = new BufferedWriter(new FileWriter("Userpassword.txt", false))) {
                for (String lines : temp5) {
                    writer.write(lines);
                    writer.newLine();
                }
            } catch (IOException ex) {
                fileNotfound();
            }

            if (found) {
                output.setText("Deleted Completed Student:\n\n" + String.join("\n", temp2));
            } else {
                output.setText("No completed student found");
            }
        });
        
        back.addActionListener(eab -> {
            new ReceptionistMenu(LoginUsername);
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