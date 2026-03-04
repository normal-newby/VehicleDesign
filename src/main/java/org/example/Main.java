package org.example;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main extends JFrame {
    private static CardLayout cardLayout;
    private  static Container container;

    private Menu menu;
    private AddCustomer addCustomer;
    private AddVehicle addVehicle;
    private AddTest addTest;
    private SearchCustomer searchCustomer;
    private RemoveVehicle removeVehicle;

    public Main(){
        container = getContentPane();
        cardLayout = new CardLayout();
        container.setLayout(cardLayout);

        menu = new Menu();
        addCustomer = new AddCustomer();
        addVehicle = new AddVehicle();
        addTest = new AddTest();
        searchCustomer = new SearchCustomer();
        removeVehicle = new RemoveVehicle();

        container.add("Menu", menu);
        container.add("Add Customer", addCustomer);
        container.add("Add Vehicle", addVehicle);
        container.add("Add Test", addTest);
        container.add("Search Customer", searchCustomer);
        container.add("Remove Vehicle", removeVehicle);
    }

    public static void main(String[] args) throws IOException {
        Main main = new Main();

        main.setVisible(true);
        main.setSize(500, 500);
        main.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static Container getContainer(){
        return container;
    }

    public static CardLayout getCardLayout(){
        return cardLayout;
    }

}
