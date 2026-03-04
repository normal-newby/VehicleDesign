package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.time.LocalDate;


public class AddTest extends JPanel implements ActionListener {
    private JButton backButton, submitButton;
    private JLabel VINLabel, odometerLabel, inspectorLabel, testNameLabel, resultLabel, instructions, informationDisplay;
    private JTextField VIN, odometer, inspector;
    private JComboBox testName, result;

    private String[] tests = {
            "Brake Inspection", "Tire inspection", "Inspect brake light or headlight",
            "Check windshield wipers", "Check fluids", "Air filter", "Scan computer",
    }, results = {
            "Repair brakes", "Replace brake pads", "Rotate tires", "Balance tires",
            "Replace tires", "Replace brake light", "Replace windshield wipers", "Change oil", "Top up coolant",
            "Replace faulty sensor"
    };

    public AddTest(){
        setLayout(new FlowLayout());

        instructions = new JLabel("Please fill out all test information");
        add(instructions);

        //set all j labels and text fields

        VINLabel = new JLabel("Vehicle Identification Number");
        VIN = new JTextField();
        VIN.setColumns(20);

        odometerLabel = new JLabel("Total kilometers");
        odometer = new JTextField();
        odometer.setColumns(10);

        inspectorLabel = new JLabel("Inspector name");
        inspector = new JTextField();
        inspector.setColumns(20);

        testNameLabel = new JLabel("Name of test");
        testName = new JComboBox(tests);

        resultLabel = new JLabel("Postal code");
        result = new JComboBox(results);

        add(VINLabel);
        add(VIN);

        add(odometerLabel);
        add(odometer);

        add(inspectorLabel);
        add(inspector);

        add(testNameLabel);
        add(testName);

        add(resultLabel);
        add(result);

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
                if (addTest()){
                    informationDisplay.setText("Success! Please go back to main menu");
                }
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }
    }

    private boolean addTest() throws IOException {
        String VINData = VIN.getText();
        String odometerData = odometer.getText();
        String inspectorData = inspector.getText();
        String testNameData = testName.getSelectedItem().toString();
        String resultData = result.getSelectedItem().toString();

        Test.addTest(new Test(
                VINData,
                Integer.parseInt(odometerData),
                inspectorData,
                testNameData,
                resultData
        ));
        return true;
    }
}
