package org.example;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Vehicle {
    private static final String csvPath = "D:\\Projects\\VehicleDesign\\csvFiles\\vehicles.csv";
    private static final String columnDefinition = "VIN,Make,Model,Year,Colour,Licence Plate";

    private String VIN; //vehicle identification number
    private String make;
    private String model;
    private String year;
    private String colour;
    private String licensePlate;

    public Vehicle(String VIN, String make, String model, String year, String colour, String licensePlate){
        this.VIN = VIN;
        this.make = make;
        this.model = model;
        this.year = year;
        this.colour = colour;
        this.licensePlate = licensePlate;
    }

    public String getVIN(){
        return VIN;
    }

    private String toCSV(){ //converts to CSV notation
        return VIN + "," + make + "," + model + "," + year + "," + colour + "," + licensePlate;
    }

    public static List<Vehicle> readVehicle() throws IOException {
        List<Vehicle> vehicles = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(csvPath));
        br.readLine(); //Omit top line of column definition
        String line;

        while ((line = br.readLine()) != null){ //read the file
            String[] parts = line.split(",");

            vehicles.add( //add each customer to list
                    new Vehicle(parts[0],
                            parts[1],
                            parts[2],
                            parts[3],
                            parts[4],
                            parts[5]
                    )
            );
        }
        br.close();

        return vehicles;
    }

    public static void writeVehicles(List<Vehicle> vehicles) throws IOException{
        BufferedWriter bw = new BufferedWriter(new FileWriter(csvPath));

        bw.write(columnDefinition); //write the top column in CSV
        bw.newLine();

        for (Vehicle v : vehicles){
            bw.write(v.toCSV());
            bw.newLine();
        }
        bw.close();
    }

    public static void addVehicle(Vehicle vehicle) throws IOException {
        List<Vehicle> vehicles = readVehicle(); //reads all vehicles

        vehicles.add(vehicle);

        writeVehicles(vehicles);
    }
}
