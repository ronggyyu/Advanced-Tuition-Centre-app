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
import java.time.LocalDate;

public class Receptionist_RegisterStudent extends Frame{
    
    private String LoginUsername;
    private boolean duplicate = false;
    
    public Receptionist_RegisterStudent(String LoginUsername){
        this.LoginUsername = LoginUsername;
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(screenSize.width, 800);
        setTitle("ADVANCED TUITION CENTRE");
        setLayout(new GridLayout(9,1,10,10));
        
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose(); 
            }
        });
        
        TextField inputstudentID = new TextField(20);
        TextField inputpassword = new TextField(20);
        TextField inputrealname = new TextField(20);
        TextField inputemail = new TextField(20);
        TextField inputphonenumber = new TextField(20);
        Choice inputsubject1 = new Choice();
        inputsubject1.add("--Please Select--");
        inputsubject1.add("MATHEMATIC");
        inputsubject1.add("SAINS");
        inputsubject1.add("BAHASA MELAYU");
        inputsubject1.add("ENGLISH");
        inputsubject1.add("PHYSICS");
        Choice inputsubject2 = new Choice();
        inputsubject2.add("--Please Select--");
        inputsubject2.add("MATHEMATIC");
        inputsubject2.add("SAINS");
        inputsubject2.add("BAHASA MELAYU");
        inputsubject2.add("ENGLISH");
        inputsubject2.add("PHYSICS");
        Choice inputsubject3 = new Choice();
        inputsubject3.add("--Please Select--");
        inputsubject3.add("MATHEMATIC");
        inputsubject3.add("SAINS");
        inputsubject3.add("BAHASA MELAYU");
        inputsubject3.add("ENGLISH");
        inputsubject3.add("PHYSICS");
        TextField inputIC = new TextField(20);
        TextField inputaddress = new TextField(20);
        Choice inputlevel = new Choice();
        inputlevel.add("--Please Select--");
        inputlevel.add("FORM 1");
        inputlevel.add("FORM 2");
        inputlevel.add("FORM 3");
        inputlevel.add("FORM 4");
        inputlevel.add("FORM 5");
        TextField inputsubject3amount = new TextField(20);
        TextField inputsubject2amount = new TextField(20);
        TextField inputsubject1amount = new TextField(20);
        TextField inputparentname = new TextField(20);
        TextField inputparentnumber = new TextField(20);
        
        Label title = new Label("Register student",Label.CENTER);
        title.setFont(new Font("Dialog",Font.BOLD,30));
        add(title);       
        
        Panel p1 = new Panel(new GridLayout(1,1));
        p1.add(new Label("Enter new student ID: ",Label.CENTER));
        p1.add(inputstudentID);
        add(p1);
        
        Panel p8 = new Panel(new GridLayout(1,1));
        p8.add(new Label("Enter new password: ",Label.CENTER));
        p8.add(inputpassword);
        add(p8);
        
        Panel p9 = new Panel(new GridLayout(1,1));
        p9.add(new Label("Enter student real name: ",Label.CENTER));
        p9.add(inputrealname);
        add(p9);
        
        Panel p10 = new Panel(new GridLayout(1,1));
        p10.add(new Label("Enter student email: ",Label.CENTER));
        p10.add(inputemail);
        add(p10);
        
        Panel p11 = new Panel(new GridLayout(1,1));
        p11.add(new Label("Enter student phone number: ",Label.CENTER));
        p11.add(inputphonenumber);
        add(p11);
        
        Panel p12 = new Panel(new GridLayout(1,1));
        p12.add(new Label("Enter student IC: ",Label.CENTER));
        p12.add(inputIC);
        add(p12);
        
        Panel p3 = new Panel(new GridLayout(1,1));
        Label message = new Label((""),Label.CENTER);
        p3.add(message);
        add(p3);
        
        Panel p2 = new Panel(new GridLayout(1,2));
        Button submit = (new Button("SUBMIT"));
        Button back  = (new Button("BACK"));
        p2.add(back);
        p2.add(submit);
        add(p2);

        submit.addActionListener(e  ->{
            try(BufferedReader reader = new BufferedReader(new FileReader("Userpassword.txt"))){
                String studentID = inputstudentID.getText();
                String studentrealname = inputrealname.getText();
                String studentemail = inputemail.getText();
                String studentphonenumber = inputphonenumber.getText();
                String studentpassword  = inputpassword.getText();
                duplicate = false; 
                
                if (studentID.isEmpty() || studentrealname.isEmpty() || studentemail.isEmpty() || studentphonenumber.isEmpty() || studentpassword.isEmpty()) {
                    message.setText("Please fill in all field.");
                    return;
                }
               
                String line;
                while ((line= reader.readLine()) != null){
                    String[] passwordInfo = line.split(",");
                    if (passwordInfo.length < 6) {
                        System.out.println("Skipping invalid line: " + line);
                        continue;
                    }
                            
                    if (studentID.equals(passwordInfo[0])){
                        duplicate = true;  
                        message.setText("ID is already used. please create another.");
                        return;
                    }
                            
                    else if (studentrealname.equals(passwordInfo[3])){
                        duplicate = true;
                        message.setText("This name is register already. Please use another.");  
                        return;
                    }
                            
                    else if (studentemail.equals(passwordInfo[4])){
                        duplicate = true;
                        message.setText("This email is register already. Please use another."); 
                        return;
                    }
                            
                    else if (studentphonenumber.equals(passwordInfo[5])){
                        duplicate = true;
                        message.setText("This phone number is register already.Please use another.");  
                        return;
                    }
                }
                
             
            } 
            catch (IOException ex){
               fileNotfound();
            }
           
            try(BufferedReader reader = new BufferedReader(new FileReader("Student.txt"))){
                String studentIC = inputIC.getText();
                
                if (studentIC.isEmpty()) {
                    message.setText("Please fill in all field.");
                    return;
                }
                duplicate = false;
                String line;
                while ((line= reader.readLine()) != null){
                    String[] passwordInfo = line.split(",");
                    if (passwordInfo.length < 11) {
                        System.out.println("Skipping invalid line: " + line);
                        continue;
                    }
                            
                    if (studentIC.equals(passwordInfo[1])){
                        duplicate = true;
                        message.setText("IC is already used. please create another.");    
                        return;
                    }            
                }     
            } 
            catch (IOException ex){
                fileNotfound();
            }
           
            if (duplicate == false){
                Dialog register2 = new Dialog(this,"ADVANCED TUITION CENTRE",true);
                register2.setSize(1000,800);
                register2.setLayout(new GridLayout(5,1,10,10));

                Panel p4 = new Panel(new GridLayout(4,2,10,10));
                p4.add(new Label("Enter student's parent name: ",Label.CENTER));
                p4.add(inputparentname);
                p4.add(new Label("Enter student parent phone number: ",Label.CENTER));
                p4.add(inputparentnumber);
                p4.add(new Label("Enter student address(taman only): ",Label.CENTER));
                p4.add(inputaddress);
                p4.add(new Label("Enter student subject1: ",Label.CENTER));
                p4.add(inputsubject1);
                register2.add(p4);
                 
                Panel p5 = new Panel (new GridLayout(4,2,10,10));
                p5.add(new Label("Enter student subject1 amount: ",Label.CENTER));
                p5.add(inputsubject1amount);
                p5.add(new Label("Enter student subject2: ",Label.CENTER));
                p5.add(inputsubject2);
                p5.add(new Label("Enter student subject2 amount: ",Label.CENTER));
                p5.add(inputsubject2amount);
                register2.add(p5);
                
                
                Panel p6 = new Panel (new GridLayout(3,2,10,10));
                p6.add(new Label("Enter student subject3: ",Label.CENTER));
                p6.add(inputsubject3);
                p6.add(new Label("Enter student subject3 amount: ",Label.CENTER));
                p6.add(inputsubject3amount);
                p6.add(new Label("Enter student level: ",Label.CENTER));
                p6.add(inputlevel);
                register2.add(p6);
                
                Panel p7 = new Panel(new GridLayout(1,1));
                Label message2 = new Label((""),Label.CENTER);
                p7.add(message2);
                register2.add(p7);
                 
                Panel p13 = new Panel(new FlowLayout());
                Button register = (new Button("REGISTER"));
                p13.add(register);
                register2.add(p13);
                
                register2.addWindowListener(new WindowAdapter() {
                    public void windowClosing(WindowEvent e) {
                    register2.dispose();
                }
                });
                
                register.addActionListener(eb  ->{
                    LocalDate now = LocalDate.now();
                    int currentMonth = now.getMonthValue();
                    int currentYear = now.getYear();
                    int currentDate = now.getDayOfMonth();
                    String studentrealname = inputrealname.getText();
                    String studentemail = inputemail.getText();
                    String studentphonenumber = inputphonenumber.getText();
                    String studentpassword  = inputpassword.getText();
                    String studentID = inputstudentID.getText();
                    String parentname = inputparentname.getText();
                    String parentnumber = inputparentnumber.getText();
                    String address = inputaddress.getText();
                    String subject1 = inputsubject1.getSelectedItem();
                    String subject2 = inputsubject2.getSelectedItem();
                    String subject3 = inputsubject3.getSelectedItem();
                    String level = inputlevel.getSelectedItem();
                    String studentIC = inputIC.getText();
                    String subject1amount  = inputsubject1amount.getText();
                    String subject2amount  = inputsubject2amount.getText();
                    String subject3amount  = inputsubject3amount.getText();
                    
                    if (subject1.equals("--Please Select--") || subject2.equals("--Please Select--") || subject3.equals("--Please Select--") || level.equals("--Please Select--")){
                        message2.setText("Please fill in all field.");
                        return;
                    }
                    
                    if (parentname.isEmpty() || parentnumber.isEmpty() || address.isEmpty() || subject1.isEmpty() || subject2.isEmpty() || subject3.isEmpty() || level.isEmpty() || subject1amount.isEmpty() || subject2amount.isEmpty() || subject3amount.isEmpty()) {
                        message2.setText("Please fill in all field.");
                        return;
                    }
                    
                    double intamountsubject1;
                    double intamountsubject2;
                    double intamountsubject3;
                    double totalamount;
                    try {
                        intamountsubject1 = Double.parseDouble(subject1amount);
                        intamountsubject2 = Double.parseDouble(subject2amount);
                        intamountsubject3 = Double.parseDouble(subject3amount);
                        totalamount = intamountsubject1 + intamountsubject2 + intamountsubject3;
                    } 
                    catch (NumberFormatException ex) {
                        message.setText("Invalid payment amount.");
                        return;
                    }
                    
                    if(duplicate == false){
                        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Userpassword.txt",true))) {
                            writer.write(studentID + "," + studentpassword + ",Student" + "," + studentrealname + "," + studentemail + "," + studentphonenumber + "\n");
                        }

                        catch (IOException ex){
                            fileNotfound();
                        }
                        
                        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Payment.txt",true))) {
                            writer.write(studentID + "," + subject1 + "," + subject1amount + "," + subject2 + "," + subject2amount + "," + subject3 + "," + subject3amount + "," + level + "," + currentMonth + "," + totalamount + "," + "0" + "\n");
                        }

                        catch (IOException ex){
                            fileNotfound();
                        }
                
                        try (BufferedWriter writer2 = new BufferedWriter (new FileWriter ("Student.txt",true))){
                            writer2.write(studentID + "," + studentIC + "," + parentname + "," + parentnumber + "," + address + "," + subject1 + "," + subject2 + "," + subject3 + "," + level + "," + currentYear + "/" + currentMonth + "/" + currentDate + "," + " in progress\n");
                                
                            Dialog successful = new Dialog (this,"",true);
                            successful.setSize(300,150);
                            successful.setLayout(new GridLayout(2,1));
                            successful.setTitle("ADVANCED TUITION CENTRE");

                            Label s = new Label(studentID + " successfully added!",Label.CENTER);
                            Button b = new Button ("Back");
                            successful.add(s);
                            successful.add(b);
                            b.addActionListener(ea ->{
                                successful.dispose();
                                register2.dispose();
                                dispose();
                                new ReceptionistMenu(LoginUsername);
                            });                       
                            successful.setVisible(true);
                        }
                        catch (IOException ex){
                            fileNotfound();
                        } 
                    }
                    
                });
                register2.setVisible(true);
            }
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

