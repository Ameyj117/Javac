package com.techforge.jdbc;
import java.sql.*;
import java.util.Scanner;

public class CarChallan {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/vehicals_db";
        String user = "root";
        String password = "1234567";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Database Connected Successfully!");

            while (true) {

                System.out.println("\n===== CAR CHALLAN MANAGEMENT =====");
                System.out.println("1. Display Records");
                System.out.println("2. Insert Record");
                System.out.println("3. Update Record");
                System.out.println("4. Delete Record");
                System.out.println("5. Statistics and Reports");
                System.out.println("6. Exit");

                System.out.print("Enter Your Choice: ");
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    // 1. DISPLAY RECORDS
                    case 1: {

                        String sql = "SELECT * FROM Car_challan_details";

                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery(sql);

                        System.out.println("\n================ CAR CHALLAN DETAILS ================");

                        System.out.printf("%-10s %-15s %-15s %-10s %-20s %-15s %-15s %-20s %-15s%n",
                            "Vehicle ID", "Brand", "Chassis No", "Challans",
                            "Category", "Category Amt", "Total Amt",
                            "Owner Name", "Owner Number");

                        System.out.println("----------------------------------------------------------------------------------------------------------------");

                        while (rs.next()) {

                            System.out.printf("%-10d %-15s %-15s %-10d %-20s %-15.2f %-15.2f %-20s %-15s%n",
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


                    // 2. INSERT RECORD
                    case 2: {

                        System.out.print("Enter Brand: ");
                        String brand = sc.nextLine();

                        System.out.print("Enter Vehicle ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Chassis Number: ");
                        String chassis = sc.nextLine();

                        System.out.print("Enter Total Challans: ");
                        int challans = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Challan Category: ");
                        String category = sc.nextLine();

                        System.out.print("Enter Category Amount: ");
                        double categoryAmount = Double.parseDouble(sc.nextLine());

                        System.out.print("Enter Total Amount: ");
                        double totalAmount = Double.parseDouble(sc.nextLine());

                        System.out.print("Enter Owner Name: ");
                        String owner = sc.nextLine();

                        System.out.print("Enter Owner Number: ");
                        String number = sc.nextLine();

                        String sql = "INSERT INTO Car_challan_details VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

                        PreparedStatement ps = con.prepareStatement(sql);

                        ps.setString(1, brand);
                        ps.setInt(2, id);
                        ps.setString(3, chassis);
                        ps.setInt(4, challans);
                        ps.setString(5, category);
                        ps.setDouble(6, categoryAmount);
                        ps.setDouble(7, totalAmount);
                        ps.setString(8, owner);
                        ps.setString(9, number);

                        ps.executeUpdate();

                        System.out.println("Record Inserted Successfully!");

                        ps.close();
                        break;
                    }


                    // 3. UPDATE RECORD
                    case 3: {

                        System.out.print("Enter Vehicle ID to Update: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter New Brand: ");
                        String brand = sc.nextLine();

                        System.out.print("Enter New Chassis Number: ");
                        String chassis = sc.nextLine();

                        System.out.print("Enter New Total Challans: ");
                        int challans = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter New Challan Category: ");
                        String category = sc.nextLine();

                        System.out.print("Enter New Category Amount: ");
                        double categoryAmount = Double.parseDouble(sc.nextLine());

                        System.out.print("Enter New Total Amount: ");
                        double totalAmount = Double.parseDouble(sc.nextLine());

                        System.out.print("Enter New Owner Name: ");
                        String owner = sc.nextLine();

                        System.out.print("Enter New Owner Number: ");
                        String number = sc.nextLine();

                        String sql = "UPDATE Car_challan_details SET Brand=?, Chaise_number=?, Total_no_of_challans=?, Challan_category=?, Challan_category_amount=?, Total_amount=?, Vehicle_Owner_Name=?, Vehicle_Owner_Number=? WHERE Vehicle_id=?";

                        PreparedStatement ps = con.prepareStatement(sql);

                        ps.setString(1, brand);
                        ps.setString(2, chassis);
                        ps.setInt(3, challans);
                        ps.setString(4, category);
                        ps.setDouble(5, categoryAmount);
                        ps.setDouble(6, totalAmount);
                        ps.setString(7, owner);
                        ps.setString(8, number);
                        ps.setInt(9, id);

                        int rows = ps.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Record Updated Successfully!");
                        } else {
                            System.out.println("Vehicle ID Not Found!");
                        }

                        ps.close();
                        break;
                    }


                    // 4. DELETE RECORD
                    case 4: {

                        System.out.print("Enter Vehicle ID to Delete: ");
                        int id = Integer.parseInt(sc.nextLine());

                        String sql = "DELETE FROM Car_challan_details WHERE Vehicle_id=?";

                        PreparedStatement ps = con.prepareStatement(sql);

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


                    // 5. STATISTICS AND REPORTS
                    case 5: {

                        System.out.println("\n========== CHALLAN STATISTICS ==========");

                        // Total Records
                        String sql1 = "SELECT COUNT(*) AS total FROM Car_challan_details";

                        Statement st1 = con.createStatement();
                        ResultSet rs1 = st1.executeQuery(sql1);

                        if (rs1.next()) {
                            System.out.println("Total Vehicle Records: " + rs1.getInt("total"));
                        }

                        rs1.close();
                        st1.close();


                        // Total Challans Based on Chassis Number
                        String sql2 = "SELECT Chaise_number, SUM(Total_no_of_challans) AS total FROM Car_challan_details GROUP BY Chaise_number";

                        Statement st2 = con.createStatement();
                        ResultSet rs2 = st2.executeQuery(sql2);

                        System.out.println("\nTotal Challans Based on Chassis Number:");

                        while (rs2.next()) {
                            System.out.println(rs2.getString("Chaise_number") + " : " + rs2.getInt("total"));
                        }

                        rs2.close();
                        st2.close();


                        // Average Total Amount
                        String sql3 = "SELECT AVG(Total_amount) AS average FROM Car_challan_details";

                        Statement st3 = con.createStatement();
                        ResultSet rs3 = st3.executeQuery(sql3);

                        if (rs3.next()) {
                            System.out.printf("\nAverage Total Amount: %.2f%n", rs3.getDouble("average"));
                        }

                        rs3.close();
                        st3.close();


                        // Total Category Amount
                        String sql4 = "SELECT SUM(Challan_category_amount) AS total FROM Car_challan_details";

                        Statement st4 = con.createStatement();
                        ResultSet rs4 = st4.executeQuery(sql4);

                        if (rs4.next()) {
                            System.out.printf("Total Category Amount: %.2f%n", rs4.getDouble("total"));
                        }

                        rs4.close();
                        st4.close();


                        // Unique Challan Categories
                        String sql5 = "SELECT DISTINCT Challan_category FROM Car_challan_details";

                        Statement st5 = con.createStatement();
                        ResultSet rs5 = st5.executeQuery(sql5);

                        System.out.println("\nUnique Challan Categories:");

                        while (rs5.next()) {
                            System.out.println(rs5.getString("Challan_category"));
                        }

                        rs5.close();
                        st5.close();

                        break;
                    }


                    // 6. EXIT
                    case 6: {

                        System.out.println("Exiting Car Challan Management System...");

                        con.close();
                        sc.close();
                        return;
                    }


                    default:
                        System.out.println("Invalid Choice! Try Again.");
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
