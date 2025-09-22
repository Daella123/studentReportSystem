package org.example;

import java.io.*;


public class Main {
    public static void main(String[] args) {
        String fileName = "students.txt";

        try  {
            BufferedReader inputReader = new BufferedReader(new InputStreamReader(System.in));

            System.out.print("Enter student name: ");
            String name = inputReader.readLine();

            System.out.print("Enter roll number: ");
            String rollNo = inputReader.readLine();

            System.out.print("Enter marks: ");
            String marksInput = inputReader.readLine();

            int marks;
            try {
                marks = Integer.parseInt(marksInput); // validate marks
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Marks must be a number.");
                return;
            }


            try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
                writer.write("Name: " + name + ", Roll No: " + rollNo + ", Marks: " + marks);
                writer.newLine();
                System.out.println("Student details saved successfully!");
            }


            System.out.println("\n--- Student Report ---");
            try (BufferedReader fileReader = new BufferedReader(new FileReader(fileName))) {
                String line;
                while ((line = fileReader.readLine()) != null) {
                    System.out.println(line);
                }
            }

        } catch (IOException e) {
            System.out.println("An error occurred while handling the file: " + e.getMessage());
        }

    }
}