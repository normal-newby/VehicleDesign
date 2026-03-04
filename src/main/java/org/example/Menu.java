package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class Menu extends JPanel implements ActionListener {
    private static JLabel instructions;
    private static JComboBox selection;
    private static JButton selectButton;
    String[] actions = {
            "Add Customer",
            "Add Vehicle to Customer",
            "Add Test to a vehicle",
            "Search Customer",
            "Remove Vehicle"
    };
    public Menu(){
        setLayout(null);

        instructions = new JLabel("Please select an action to continue");
        instructions.setBounds(100, 100, 300, 50);
        add(instructions);

        selection = new JComboBox(actions);
        selection.setBounds(100, 200, 200, 30);
        add(selection);

        selectButton = new JButton("Select!");
        selectButton.setBounds(320, 200, 100, 30);
        selectButton.addActionListener(this);
        add(selectButton);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == selectButton){
            preformAction(selection.getSelectedItem().toString());
        }
    }

    private void preformAction(String action){
        CardLayout cardLayout = Main.getCardLayout();
        Container container = Main.getContainer();
        switch (action){
            case "Add Customer":
                cardLayout.show(container, "Add Customer");
                container.getComponent(1).requestFocusInWindow();
                break;
            case "Add Vehicle to Customer":
                cardLayout.show(container, "Add Vehicle");
                container.getComponent(2).requestFocusInWindow();
                break;
            case "Add Test to a vehicle":
                cardLayout.show(container, "Add Test");
                container.getComponent(3).requestFocusInWindow();
                break;
            case "Search Customer":
                cardLayout.show(container, "Search Customer");
                container.getComponent(4).requestFocusInWindow();
                break;
            case "Remove Vehicle":
                cardLayout.show(container, "Remove Vehicle");
                container.getComponent(5).requestFocusInWindow();
                break;
        }
    }
}
