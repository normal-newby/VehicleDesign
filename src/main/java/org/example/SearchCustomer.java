package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

public class SearchCustomer extends JPanel implements ActionListener {
    private JButton backButton, submitButton;
    private JLabel instructions, information, customerInfo;
    private JTextField phoneNumber;

    public SearchCustomer(){
        setLayout(new FlowLayout());

        instructions = new JLabel("Please enter a customer phone number, without hypens");
        add(instructions);

        //set all j labels and text fields

        phoneNumber = new JTextField();
        phoneNumber.setColumns(10);
        add(phoneNumber);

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

        customerInfo = new JLabel();
        add(customerInfo);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backButton){
            Main.getCardLayout().show(Main.getContainer(), "Menu");
            Main.getContainer().getComponent(0).requestFocusInWindow();
        } else if (e.getSource() == submitButton){
            try {
                if (!search()){
                    information.setText("No customer found.");
                }
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }
    }

    private boolean search() throws IOException {
        String number = phoneNumber.getText();

        Customer customer = Customer.searchCustomer(number);
        if (customer != null){
            information.setText("Customer found!");
            customerInfo.setText("INFO: " + customer.toCSV());
            return true;
        }
        return false;
    }
}
