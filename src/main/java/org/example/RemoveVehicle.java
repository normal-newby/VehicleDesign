package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

public class RemoveVehicle extends JPanel implements ActionListener {
    private JButton backButton, submitButton;
    private JLabel instructions, information, phoneNumberLabel, VINLabel;
    private JTextField phoneNumber, VIN;

    public RemoveVehicle(){
        setLayout(new FlowLayout());

        instructions = new JLabel("Remove a vehicle from a customer");
        add(instructions);

        //set all j labels and text fields

        phoneNumberLabel = new JLabel("Enter customer phone number");
        phoneNumber = new JTextField();
        phoneNumber.setColumns(10);
        add(phoneNumberLabel);
        add(phoneNumber);

        VINLabel = new JLabel("Enter vehicle identification number");
        VIN = new JTextField();
        VIN.setColumns(20);
        add(VINLabel);
        add(VIN);

        //buttons
        backButton = new JButton("Back to main menu");
        backButton.addActionListener(this);
        add(backButton);

        submitButton = new JButton("submit!");
        submitButton.addActionListener(this);
        add(submitButton);

        //info
        information = new JLabel();
        add(information);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backButton){
            Main.getCardLayout().show(Main.getContainer(), "Menu");
            Main.getContainer().getComponent(0).requestFocusInWindow();
        } else if (e.getSource() == submitButton){
            try {
                if (!remove()){
                    information.setText("No matching number and VIN found");
                }
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }
    }

    private boolean remove() throws IOException {
        String number = phoneNumber.getText();
        String VINData = VIN.getText();

        if (Customer.removeVehicle(number, VINData)){
            information.setText("Removed!");
            return true;
        }
        return false;
    }
}
