package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

public class AddCustomer extends JPanel implements ActionListener {
    private JButton backButton, submitButton;
    private JLabel instructions, phoneNumberLabel, firstNameLabel, lastNameLabel, addressLabel, cityLabel, provinceLabel, postalCodeLabel, informationDisplay;
    private JTextField phoneNumber, firstName, lastName, address, city, province, postalCode;
    public AddCustomer(){
        setLayout(new FlowLayout());

        instructions = new JLabel("Please fill out all customer information");
        add(instructions);

        //set all j labels and text fields
        phoneNumberLabel = new JLabel("Phone number");
        phoneNumber = new JTextField();
        phoneNumber.setColumns(20);

        firstNameLabel = new JLabel("First name");
        firstName = new JTextField();
        firstName.setColumns(15);

        lastNameLabel = new JLabel("Last name");
        lastName = new JTextField();
        lastName.setColumns(15);

        addressLabel = new JLabel("Address");
        address = new JTextField();
        address.setColumns(25);

        cityLabel = new JLabel("City");
        city = new JTextField();
        city.setColumns(15);

        provinceLabel = new JLabel("Province");
        province = new JTextField();
        province.setColumns(20);

        postalCodeLabel = new JLabel("Postal code");
        postalCode = new JTextField();
        postalCode.setColumns(6);


        add(phoneNumberLabel);
        add(phoneNumber);

        add(firstNameLabel);
        add(firstName);

        add(lastNameLabel);
        add(lastName);

        add(addressLabel);
        add(address);

        add(cityLabel);
        add(city);

        add(provinceLabel);
        add(province);

        add(postalCodeLabel);
        add(postalCode);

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
                if (addCustomer()){
                    informationDisplay.setText("Success! Please go back to main menu");
                }
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }
    }

    private boolean addCustomer() throws IOException {
        String phoneNumberData = phoneNumber.getText();
        String firstNameData = firstName.getText();
        String lastNameData = lastName.getText();
        String addressData = address.getText();
        String cityData = city.getText();
        String provinceData = province.getText();
        String postalCodeData = postalCode.getText();

        Customer.addCustomer(new Customer(phoneNumberData,
                firstNameData,
                lastNameData,
                addressData,
                cityData,
                provinceData,
                postalCodeData
                )
        );
        return true;
    }
}
