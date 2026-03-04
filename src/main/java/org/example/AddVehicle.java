package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class AddVehicle extends JPanel implements ActionListener {
    private JButton backButton, submitButton;
    private JLabel phoneNumberLabel, VINLabel, makeLabel, modelLabel, yearLabel, colourLabel, licensePlateLabel, instructions, informationDisplay;
    private JTextField phoneNumber, VIN, make, model, year, colour, licensePlate;

    public AddVehicle(){
        setLayout(new FlowLayout());

        instructions = new JLabel("Please fill out all vehcile information");
        add(instructions);

        //set all j labels and text fields
        phoneNumberLabel = new JLabel("Phone number");
        phoneNumber = new JTextField();
        phoneNumber.setColumns(20);

        VINLabel = new JLabel("Vehicle Identification Number");
        VIN = new JTextField();
        VIN.setColumns(20);

        makeLabel = new JLabel("Make");
        make = new JTextField();
        make.setColumns(15);

        modelLabel = new JLabel("Model");
        model = new JTextField();
        model.setColumns(15);

        yearLabel = new JLabel("Year");
        year = new JTextField();
        year.setColumns(4);

        colourLabel = new JLabel("Colour");
        colour = new JTextField();
        colour.setColumns(15);

        licensePlateLabel = new JLabel("License plate");
        licensePlate = new JTextField();
        licensePlate.setColumns(7);


        add(phoneNumberLabel);
        add(phoneNumber);

        add(VINLabel);
        add(VIN);

        add(makeLabel);
        add(make);

        add(modelLabel);
        add(model);

        add(yearLabel);
        add(year);

        add(colourLabel);
        add(colour);

        add(licensePlateLabel);
        add(licensePlate);

        //buttons
        backButton = new JButton("Back to main menu");
        backButton.addActionListener(this);
        add(backButton);

        submitButton = new JButton("submit!");
        submitButton.addActionListener(this);
        add(submitButton);

        //info
        informationDisplay = new JLabel();
        add(informationDisplay);


    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backButton){
            Main.getCardLayout().show(Main.getContainer(), "Menu");
            Main.getContainer().getComponent(0).requestFocusInWindow();
        } else if (e.getSource() == submitButton){
            try {
                if (addVehicle()){
                    informationDisplay.setText("Success! Please go back to main menu");
                }
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }
    }

    private boolean addVehicle() throws IOException {
        String phoneNumberData = phoneNumber.getText();
        String VINData = VIN.getText();
        String makeData = make.getText();
        String modelData = model.getText();
        String yearData = year.getText();
        String colourData = colour.getText();
        String licensePlateData = licensePlate.getText();

        Customer.addVehicle(new Vehicle(
                VINData,
                makeData,
                modelData,
                yearData,
                colourData,
                licensePlateData
        ), phoneNumberData);
        return true;
    }

    private static boolean checkVIN(String VIN){
        int total = 0;
        for (int i = 0; i < 17; i++){
            if (i == 8) continue;
            char cur = VIN.charAt(i);
            int num;
            if (Character.isDigit(cur)){
                num = cur - '0';
                if (i <= 6) total += num*(8-i);
                else if (i == 7) total += num*10;
                else total += num*(18-i);
            } else {
                num = cur - 'A' + 1;
                if (num >= 10 && num <= 18){
                    num++;
                    num %= 10;
                }
                else if (num > 18) {
                    num += 3;
                    num%=10;
                }
                if (i <= 6) total += num*(8-i);
                else if (i == 7) total += num*10;
                else total += num*(18-i);
            }
        }
        System.out.println(total);
        total %= 11;
        System.out.println(total);
        if (total >= 0 && total <= 9){
            if ((char)(total+48) == VIN.charAt(8)) return true;
        } else if (VIN.charAt(8) == 'X') return true;
        return false;
    }
}
