package org.example;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Test {
    private static final String csvPath = "D:\\Projects\\VehicleDesign\\csvFiles\\tests.csv";
    private static final String columnDefinition = "Service ID,Date,VIN,Odometer,Inspector Name,Test,Results";

    private String order;
    private String date;
    private String VIN;
    private int odometer; //km on vehicle
    private String inspector;
    private String testName;
    private String result;

    public Test(String order, String date, String VIN, int odometer, String inspector, String testName, String result){
        this.order = order;
        this.date = date;
        this.VIN = VIN;
        this.odometer = odometer;
        this.inspector = inspector;
        this.testName = testName;
        this.result = result;
    }

    //normally used if don't know order number
    public Test(String VIN, int odometer, String inspector, String testName, String result) throws IOException {
        this.date = LocalDateTime.now().toString();
        this.VIN = VIN;
        this.odometer = odometer;
        this.inspector = inspector;
        this.testName = testName;
        this.result = result;

        //update order based on last order;
        List<Test> tests = readTest();
        Test lastTest = tests.get(tests.size()-1);
        String orderNumber = lastTest.order;
        int newNumber = convertOrderToInt(orderNumber);
        newNumber++;
        this.order = convertOrderToString(newNumber);
    }

    private String toCSV(){ //converts to CSV notation
        return order + "," + date + "," + VIN + "," + odometer + "," + inspector + "," + testName + "," + result;
    }

    public static List<Test> readTest() throws IOException {
        List<Test> tests = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(csvPath));
        br.readLine(); //Omit top line of column definition
        String line;

        while ((line = br.readLine()) != null){ //read the file
            String[] parts = line.split(",");

            tests.add( //add each customer to list
                    new Test(parts[0],
                            parts[1],
                            parts[2],
                            Integer.parseInt(parts[3]),
                            parts[4],
                            parts[5],
                            parts[6]
                    )
            );
        }
        br.close();

        return tests;
    }

    public static void writeTests(List<Test> tests) throws IOException{
        BufferedWriter bw = new BufferedWriter(new FileWriter(csvPath));

        bw.write(columnDefinition); //write the top column in CSV
        bw.newLine();

        for (Test t : tests){
            bw.write(t.toCSV());
            bw.newLine();
        }
        bw.close();
    }

    public static void addTest(Test test) throws IOException {
        List<Test> tests = readTest();

        tests.add(test);

        writeTests(tests);
    }

    private static String convertOrderToString(int order){ //converts integer order to stringed order
        String orderString = "" + order;
        String finalOrder = "";
        int prefixZeroes = 4 - orderString.length();

        //add prefix zeroes
        for (int i = 0; i < prefixZeroes; i++){
            finalOrder += "0";
        }
        finalOrder += orderString;
        return finalOrder;
    }

    private static int convertOrderToInt(String order){
        String orderInt = "";
        boolean atPrefixZeroes = true;
        for (int i = 0; i < order.length(); i++){
            if (order.charAt(i) == '0' && atPrefixZeroes) continue;
            else {
                atPrefixZeroes = false;
                orderInt += order.charAt(i);
            }
        }
        if (orderInt.equals("")) return 0;
        return Integer.parseInt(orderInt.toString());
    }
}
