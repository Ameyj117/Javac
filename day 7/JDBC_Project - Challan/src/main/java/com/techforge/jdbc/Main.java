package com.techforge.jdbc;
import java.sql.*;
import java.util.Scanner;

public class Main {

    static final String URL =
        "jdbc:mysql://localhost:3306/vehicals_db";

    static final String USER = "root";
    static final String PASSWORD = "1234567";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                URL, USER, PASSWORD);

            System.out.println("Database Connected Successfully!");

            while (true) {

                System.out.println("\n===== CAR CHALLAN MANAGEMENT =====");
                System.out.println("1. Display All Records");
                System.out.println("2. Insert New Record");
                System.out.println("3. Update Record");
                System.out.println("4. Delete Record");
                System.out.println("5. Exit");

                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1: {
     String sql = "SELECT * FROM Car_challan_details";

    Statement st = con.createStatement();
    ResultSet rs = st.executeQuery(sql);

    System.out.println("\n================ CAR CHALLAN DETAILS ================\n");

    System.out.printf("%-10s %-15s %-15s %-10s %-20s %-12s %-12s %-20s %-15s%n",
        "Vehicle ID", "Brand", "Chassis No", "Challans",
        "Category", "Category Amt", "Total Amt",
        "Owner Name", "Owner Number");

    System.out.println("-------------------------------------------------------------------------------------------------------------------------------");

    while (rs.next()) {
        System.out.printf("%-10d %-15s %-15s %-10d %-20s %-12.2f %-12.2f %-20s %-15s%n",
            rs.getInt("Vehicle_id"),
            rs.getString("Brand"),
            rs.getString("Chaise_number"),
            rs.getInt("Total_no_of_challans"),
            rs.getString("Challan_category"),
            rs.getDouble("Challan_category_amount"),
            rs.getDouble("Total_amount"),
            rs.getString("Vehicle_Owner_Name"),
            rs.getString("Vehicle_Owner_Number"));
    }

    rs.close();
    st.close();
    break;
}
                    
                    case 2: {// Insert New Record
                        sc.nextLine();

                        System.out.print("Enter Brand: ");
                        String brand = sc.nextLine();

                        System.out.print("Enter Vehicle ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Chassis Number: ");
                        String chassis = sc.nextLine();

                        System.out.print("Enter Total Challans: ");
                        int total = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Challan Category: ");
                        String category = sc.nextLine();

                        System.out.print("Enter Category Amount: ");
                        double amount = sc.nextDouble();

                        System.out.print("Enter Total Amount: ");
                        double totalAmount = sc.nextDouble();
                        sc.nextLine();

                        System.out.print("Enter Owner Name: ");
                        String owner = sc.nextLine();

                        System.out.print("Enter Owner Number: ");
                        String number = sc.nextLine();

                        String sql =
                            "INSERT INTO Car_challan_details VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

                        PreparedStatement ps =
                            con.prepareStatement(sql);

                        ps.setString(1, brand);
                        ps.setInt(2, id);
                        ps.setString(3, chassis);
                        ps.setInt(4, total);
                        ps.setString(5, category);
                        ps.setDouble(6, amount);
                        ps.setDouble(7, totalAmount);
                        ps.setString(8, owner);
                        ps.setString(9, number);

                        ps.executeUpdate();

                        System.out.println("Record Inserted Successfully!");
                        ps.close();
                        break;
                    }

               
                    case 3: {
                        System.out.print("Enter Vehicle ID to update: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Brand: ");
                        String brand = sc.nextLine();

                        System.out.print("Enter New Owner Name: ");
                        String owner = sc.nextLine();

                        System.out.print("Enter New Total Amount: ");
                        double amount = sc.nextDouble();

                        String sql =
                            "UPDATE Car_challan_details SET Brand=?, Vehicle_Owner_Name=?, Total_amount=? WHERE Vehicle_id=?";

                        PreparedStatement ps =
                            con.prepareStatement(sql);

                        ps.setString(1, brand);
                        ps.setString(2, owner);
                        ps.setDouble(3, amount);
                        ps.setInt(4, id);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Record Updated Successfully!");
                        } else {
                            System.out.println("Vehicle ID Not Found!");
                        }

                        ps.close();
                        break;
                    }

                    case 4: {
                        System.out.print("Enter Vehicle ID to delete: ");
                        int id = sc.nextInt();

                        String sql =
                            "DELETE FROM Car_challan_details WHERE Vehicle_id=?";

                        PreparedStatement ps =
                            con.prepareStatement(sql);

                        ps.setInt(1, id);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Record Deleted Successfully!");
                        } else {
                            System.out.println("Vehicle ID Not Found!");
                        }

                        ps.close();
                        break;
                    }

                    
                    case 5: {
                        System.out.println("Exiting Program...");
                        con.close();
                        sc.close();
                        return;
                    }

                    default:
                        System.out.println("Invalid Choice!");
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
