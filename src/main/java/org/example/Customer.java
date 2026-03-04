package org.example;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Customer {
    private static final String csvPath = "D:\\Projects\\VehicleDesign\\csvFiles\\customers.csv";
    private static final String columnDefinition = "Phonenum,First,Last,Address,City,Province,Postal Code,VIN,,";

    private String id; //customer phone number
    private String firstName;
    private String lastName;
    private String address;
    private String city;
    private String province;
    private String postalCode;
    private List<String> vehicleVINs;

    public Customer(String id, String firstName, String lastName, String address, String city, String province,
                    String postalCode, List<String> vehicles){
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.city = city;
        this.province = province;
        this.postalCode = postalCode;
        this.vehicleVINs = vehicles;
    }

    public Customer(String id, String firstName, String lastName, String address, String city, String province,
                    String postalCode){
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.city = city;
        this.province = province;
        this.postalCode = postalCode;
    }

    public String toCSV(){ //converts to CSV notation
        String VINs = "";
        if (vehicleVINs != null) {
            for (String VIN : vehicleVINs) { //concat all VINs
                VINs += "," + VIN;
            }
        }
        return id + "," + firstName + "," + lastName + "," + address + "," + city + "," + province + "," + postalCode + VINs;
    }

    public static List<Customer> readCustomer() throws IOException {
        List<Customer> customers = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(csvPath));
        br.readLine(); //Omit top line of column definition
        String line;

        while ((line = br.readLine()) != null){ //read the file
            String[] parts = line.split(",");
            List<String> VINs = new ArrayList<>();

            for (int i = 7; i < parts.length; i++){ //get all vins from after the 7th comma
                VINs.add(parts[i]);
            }

            customers.add( //add each customer to list
                    new Customer(parts[0],
                            parts[1],
                            parts[2],
                            parts[3],
                            parts[4],
                            parts[5],
                            parts[6],
                            VINs
                    )
            );
        }
        br.close();

        return customers;
    }

    public static void writeCustomers(List<Customer> customers) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(csvPath));

        bw.write(columnDefinition); //write the top column in CSV
        bw.newLine();

        for (Customer c : customers){
            bw.write(c.toCSV());
            bw.newLine();
        }
        bw.close();
    }

    public static void addCustomer(Customer customer) throws IOException {
        List<Customer> customers = readCustomer(); //reads all

        customers.add(customer);

        writeCustomers(customers);
    }

    public static void addVehicle(Vehicle vehicle, String customerId) throws IOException {
        customerId = normalizeId(customerId);

        Vehicle.addVehicle(vehicle);
        List<Customer> customers = readCustomer();

        for (Customer c : customers){
            if (c.id.equals(customerId)){ //check if equal to id, then adds
                c.vehicleVINs.add(vehicle.getVIN());
            }
        }

        writeCustomers(customers);
    }

    public static Customer searchCustomer(String number) throws IOException {
        number = normalizeId(number);
        List<Customer> customers = readCustomer();

        for (Customer c : customers){
            if (c.id.equals(number)){
                return c;
            }
        }

        return null;
    }

    public static boolean removeVehicle(String number, String VIN) throws IOException {
        number = normalizeId(number);
        List<Customer> customers = readCustomer();

        for (Customer c : customers){
            if (c.id.equals(number) && c.vehicleVINs.contains(VIN)){
                System.out.println(c.vehicleVINs.get(0));
                c.vehicleVINs.remove(VIN);
                writeCustomers(customers);
                return true;
            }
        }
        return false;
    }

    public static String normalizeId(String id){ //trims and remove hyphens
        id.replace("-", "");
        id.trim();
        return id;
    }
}
