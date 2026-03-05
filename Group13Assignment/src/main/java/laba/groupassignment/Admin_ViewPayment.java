/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laba.groupassignment;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
/**
 *
 * @author Admin
 */
public class Admin_ViewPayment extends Frame{
    
    private String LoginUsername;
    private boolean match = false;
    
    public Admin_ViewPayment(String LoginUsername) {
        this.LoginUsername = LoginUsername;
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(screenSize.width, screenSize.height);
        setTitle("ADVANCED TUITION CENTRE");
        setLayout(new GridLayout(5,1,10,10));
        
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
            dispose(); 
            }
        });
        
        Label label = new Label("VIEW PAYMENT",Label.CENTER);
        label.setFont(new Font("Dialog",Font.BOLD,25));
        Button all = new Button ("VIEW ALL");
        Label or = new Label("-----OR-----",Label.CENTER);
        Label level = new Label("Enter level: ",Label.CENTER);
        Label subject = new Label("Enter subject",Label.CENTER);
        Choice inputlevel = new Choice();
        inputlevel.add("--Please Select--");
        inputlevel.add("FORM 1");
        inputlevel.add("FORM 2");
        inputlevel.add("FORM 3");
        inputlevel.add("FORM 4");
        inputlevel.add("FORM 5");
        Choice inputsubject = new Choice();
        inputsubject.add("--Please Select--");
        inputsubject.add("MATHEMATIC");
        inputsubject.add("SAINS");
        inputsubject.add("BAHASA MELAYU");
        inputsubject.add("ENGLISH");
        inputsubject.add("PHYSICS");
        Button submit = new Button("SUBMIT");
        Button back = new Button ("BACK");
        
        Panel p1 = new Panel(new GridLayout(1,1));
        p1.add(label);
        add(p1);
        
        Panel p2 = new Panel(new GridLayout(1,1));
        p2.add(all);
        add(p2);
        
        Panel p3 = new Panel(new GridLayout(1,1));
        p3.add(or);
        add(p3);
        
        Panel p4 = new Panel(new GridLayout(1,4));
        p4.add(level);
        p4.add(inputlevel);
        p4.add(subject);
        p4.add(inputsubject);
        add(p4);
        
        Panel p5 = new Panel(new GridLayout(1,2));
        p5.add(back);
        p5.add(submit);
        add(p5);
        
        all.addActionListener(e -> {
            try (BufferedReader reader = new BufferedReader(new FileReader("payment.txt"))) {
                String line;
                StringBuilder resultText = new StringBuilder();

                while ((line = reader.readLine()) != null) {
                    String[] paymentInfo = line.split(",");
                    if (paymentInfo.length < 11)
                        continue;
                    resultText.append(line).append("\n");
                }

                Dialog result = new Dialog(this, "ADVANCED TUITION CENTRE", false);
                result.setSize(1000,800);
                result.setLayout(new BorderLayout());
                
                result.addWindowListener(new WindowAdapter() {
                    public void windowClosing(WindowEvent e) {
                    result.dispose(); 
                    }
                });

                Button back1 = new Button("Back");
                back1.addActionListener(eab -> result.dispose());

                TextArea output = new TextArea(resultText.toString());
                output.setEditable(false);

                result.add(output, BorderLayout.CENTER);
                result.add(back1, BorderLayout.SOUTH);
                result.setVisible(true);

            } 
            catch (IOException ex) {
                fileNotfound(); 
            }
        });

        submit.addActionListener(e -> {
            try (BufferedReader a = new BufferedReader(new FileReader("Payment.txt"))) {
                String line;
                StringBuilder resultText = new StringBuilder();
                String titleline = a.readLine();
                match = false;
                                      
                while ((line = a.readLine()) != null) {
                    String[] paymentInfo = line.split(",");
                    if (paymentInfo.length < 11)
                        continue;
                    String filelevel = paymentInfo[7].trim();
                    String filesubject1 = paymentInfo[1].trim();
                    String filesubject2 = paymentInfo[3].trim();
                    String filesubject3 = paymentInfo[5].trim();
                    
                    if (inputlevel.getSelectedItem().equalsIgnoreCase(filelevel) || inputsubject.getSelectedItem().equalsIgnoreCase(filesubject1) || inputsubject.getSelectedItem().equalsIgnoreCase(filesubject2) || inputsubject.getSelectedItem().equalsIgnoreCase(filesubject3)) {
                        resultText.append(line).append("\n");
                        match = true;
                    }
                }

                if (match == true) {
                    Dialog result = new Dialog(this, "ADVANCED TUITION CENTRE", false);
                    result.setSize(1000,800);
                    result.setLayout(new BorderLayout());

                    Button back1 = new Button("Back");
                    back1.addActionListener(eab -> result.dispose());
                    
                    result.addWindowListener(new WindowAdapter() {
                        public void windowClosing(WindowEvent e) {
                        result.dispose(); 
                        }
                    });

                    TextArea output = new TextArea(titleline + "\n" + resultText.toString());
                    output.setEditable(false);

                    result.add(output, BorderLayout.CENTER);
                    result.add(back1, BorderLayout.SOUTH);
                    result.setVisible(true);
                } 
                
                else {
                    Dialog notFound = new Dialog(this, "No Match", false);
                    notFound.setSize(300, 150);
                    notFound.setLocation(180, 180);
                    notFound.setLayout(new BorderLayout());

                    notFound.addWindowListener(new WindowAdapter() {
                        public void windowClosing(WindowEvent e) {
                        notFound.dispose(); 
                        }
                    });
                    
                    Label msg = new Label("No matching payment record found.", Label.CENTER);
                    Button close = new Button("Close");
                    close.addActionListener(eab -> notFound.dispose());

                    notFound.add(msg, BorderLayout.CENTER);
                    notFound.add(close, BorderLayout.SOUTH);
                    notFound.setVisible(true);
                }

            } 
            catch (IOException ex) {
                fileNotfound(); 
            }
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
