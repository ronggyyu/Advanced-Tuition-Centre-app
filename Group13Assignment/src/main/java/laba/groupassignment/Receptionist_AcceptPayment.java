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
import java.util.ArrayList;
import java.util.List;

public class Receptionist_AcceptPayment extends Frame{
    
    private String LoginUsername;
    private boolean found = false;
    
    public Receptionist_AcceptPayment(String LoginUsername){
        this.LoginUsername = LoginUsername;
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(screenSize.width, screenSize.height);
        setTitle("ADVANCED TUITION CENTRE");
        setLayout(new GridLayout(4,1,10,10));

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
        
        TextField inputID = new TextField(20);
        Button search = new Button("SEARCH");
        Button back = new Button("BACK");
        Label message = new Label("", Label.CENTER);
    
        Panel p1 = new Panel(new GridLayout(1,1));
        Label title = new Label("Student Payment Portal",Label.CENTER);
        title.setFont(new Font("Dialog", Font.BOLD, 25));
        p1.add(title);
        add(p1);

        Panel p2 = new Panel(new GridLayout(1,1));
        p2.add(new Label("Enter Student ID: ",Label.CENTER));
        p2.add(inputID);
        add(p2);
        
        add(message);
        
        Panel p3 = new Panel(new GridLayout(1,1));
        p3.add(back);
        p3.add(search);
        add(p3);
        
        try(BufferedReader reader = new BufferedReader (new FileReader("Payment.txt"))){
            List<String> temp = new ArrayList<>();
            String titleLine = reader.readLine(); 
            temp.add(titleLine);
            
            String line;
            while ((line = reader.readLine())!= null){
                String[] checkline = line.split(",");
                if (checkline.length < 11) {
                    System.out.println("Skipping invalid line: " + line);
                    continue;
                }
            
            
            LocalDate now = LocalDate.now();
            int currentMonth = now.getMonthValue();
            String fileusername = checkline[0];
            String filesubject1 = checkline[1];
            String filesubject1amount = checkline[2];
            String filesubject2 = checkline[3];
            String filesubject2amount = checkline[4];
            String filesubject3 = checkline[5];
            String filesubject3amount = checkline[6];
            String filelevel = checkline[7];
            String filemonthpaid = checkline[8];
            String fileamountpermonth = checkline[9];
            String fileunpaid = checkline[10];
            
            double month,amount,unpaid;
            try {
                month = Double.parseDouble(filemonthpaid);
                amount = Double.parseDouble(fileamountpermonth);
                unpaid = Double.parseDouble(fileunpaid);
            } 
            catch (NumberFormatException ex) {
                System.out.println("Invalid payment amount." + line);
                continue;
            }
            
            while (month < currentMonth){
                month +=1;
                unpaid += amount;
            }
            String updatedline = fileusername + "," + filesubject1 + "," + filesubject1amount + "," + filesubject2 + "," + filesubject2amount + "," + filesubject3 + "," + filesubject3amount + "," + filelevel + "," + month + "," + fileamountpermonth + "," + unpaid;
            temp.add(updatedline);
            }
            
            try(BufferedWriter writer = new BufferedWriter (new FileWriter("Payment.txt"))){
                for (String updated : temp){
                    writer.write(updated);
                    writer.newLine();
                }
            }
        }
        
        catch (IOException ex) {
            fileNotfound(); 
        }

        search.addActionListener(e ->{
            String studentID = inputID.getText();
            
            if (studentID.isEmpty()) {
                message.setText("Please fill in all fields.");
                return;
            }
            
            try(BufferedReader reader = new BufferedReader (new FileReader("Payment.txt"))){   
                found = false;
                List<String> temp = new ArrayList<>();
                String line;
                while ((line = reader.readLine())!= null){
                    String[] checkline = line.split(",");
                    if (checkline.length < 11) {
                        System.out.println("Skipping invalid line: " + line);
                        continue;
                    }
                    LocalDate now = LocalDate.now();
                    String fileusername = checkline[0];
                    String filesubject1 = checkline[1];
                    String filesubject1amount = checkline[2];
                    String filesubject2 = checkline[3];
                    String filesubject2amount = checkline[4];
                    String filesubject3 = checkline[5];
                    String filesubject3amount = checkline[6];
                    String filelevel = checkline[7];
                    String filemonthpaid = checkline[8];
                    String fileamountpermonth = checkline[9];
                    String fileunpaid = checkline[10];
                    
                    if (studentID.equals(fileusername)){
                        found = true;
                        Dialog payment = new Dialog(this, "ADVANCED TUITION CENTRE", false);
                        payment.setSize(1000, 800);
                        payment.setLayout(new GridLayout(3,1,10,10));   
                        
                        payment.addWindowListener(new WindowAdapter() {
                            public void windowClosing(WindowEvent e) {
                                payment.dispose();
                            }
                        });
                        
                        TextField amount = new TextField(5);                        
                        Button pay = new Button("PAY");     
                        TextArea output = new TextArea(String.join("\n", line));
                        output.setEditable(false);
                        
                        Panel p4 = new Panel(new GridLayout(1,1));
                        p4.add(output);
                        payment.add(p4);
                        
                        Panel p5 =  new Panel(new GridLayout(1,1));
                        p5.add(new Label("Pay amount(eg:123): ",Label.CENTER));
                        p5.add(amount);
                        payment.add(p5);
                        
                        Panel p6 = new Panel (new FlowLayout());
                        p6.add(pay);
                        payment.add(p6);
                        payment.setVisible(true); 
                        
                        pay.addActionListener(eab -> {
                            String inputamount = amount.getText().trim();                            
                            
                            if (inputamount.isEmpty()) {
                                message.setText("Please fill in all fields.");
                                return;
                            }
                            
                            double payAmount;
                            double unpaid;
                            try {
                                payAmount = Double.parseDouble(inputamount);
                                unpaid = Double.parseDouble(fileunpaid);
                            } 
                            catch (NumberFormatException ex) {
                                message.setText("Invalid payment amount.");
                                return;
                            }
                            double newUnpaid = unpaid - payAmount;
                            
                            String updatedline = fileusername + "," + filesubject1 + "," + filesubject1amount + "," + filesubject2 + "," + filesubject2amount + "," + filesubject3 + "," + filesubject3amount + "," + filelevel + "," + filemonthpaid + "," + fileamountpermonth + "," + newUnpaid;
                            temp.add(updatedline);
                            
                            try(BufferedWriter writer = new BufferedWriter (new FileWriter("Payment.txt"))){
                                for (String updated : temp){
                                    writer.write(updated);
                                    writer.newLine();
                                }
                            }
                            catch (IOException ex) {
                                 fileNotfound(); 
                            }                    
                            
                            String receiptText = "===== ADVANCED TUITION CENTRE =====\n" +
                     "Receipt for Payment\n\n" +
                     "Student ID   : " + fileusername + "\n" +
                     "Subject      : " + filesubject1 + filesubject2 + filesubject3 + "\n" +
                     "Level        : " + filelevel + "\n" + 
                     "Amount Paid (RM) : " + payAmount + "\n" +
                     "Paid Month   : " + filemonthpaid + "\n" + 
                     "Date         : " + now + "\n" +
                     "Remaining Due(RM): " + newUnpaid + "\n\n" +
                     "Thank you!\n" +
                     "===================================";

                            
                            Dialog receipt = new Dialog(this, "Payment Receipt", true);
                            receipt.setSize(1000,800);
                            receipt.setLayout(new BorderLayout());
                            
                            receipt.addWindowListener(new WindowAdapter() {
                                public void windowClosing(WindowEvent e) {
                                    receipt.dispose();
                                    payment.dispose();
                                }
                            });

                            TextArea receiptArea = new TextArea(receiptText);
                            receiptArea.setEditable(false);
                            receipt.add(receiptArea, BorderLayout.CENTER);

                            Panel buttons = new Panel(new FlowLayout());
                            Button save = new Button("Save to File");
                            Button close = new Button("Close");
                            buttons.add(save);
                            buttons.add(close);
                            receipt.add(buttons, BorderLayout.SOUTH);

                            save.addActionListener(ev -> {
                                String filename = "receipt_" + fileusername + ".txt";
                                try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
                                    writer.write(receiptText);
                                    message.setText("Receipt saved as: " + filename);
                                } 
                                catch (IOException ex2) {
                                    message.setText("Failed to save receipt.");
                                }
                            });

                            close.addActionListener(ev -> {
                                receipt.dispose();
                                payment.dispose();
                            });                       

                            receipt.setVisible(true);
                        });                        
                    }
                    else{
                        temp.add(line);
                    }
                }
                if(!found){
                    message.setText("user not found.");
                }
            }
            catch (IOException ex) {
                fileNotfound(); 
            }
        });
        
        back.addActionListener(e ->{
           dispose();
           new ReceptionistMenu(LoginUsername);
        });
        
        setVisible(true);
    }   
    
    public void fileNotfound(){
        Dialog unsuccessful = new Dialog (this,"",true);
        unsuccessful.setSize(250,150);
        unsuccessful.setLocation(100,100);
        unsuccessful.setLayout(new GridLayout(2,1));
        unsuccessful.setTitle("ADVANCED TUITION CENTRE");
                        
        Label s = new Label("File not found");
        Button b = new Button ("Back");
        unsuccessful.add(s);
        unsuccessful.add(b);
        b.addActionListener(e ->{
        unsuccessful.dispose();
        });
        unsuccessful.setVisible(true);
    }
}
