
import java.sql.*;
import java.util.Scanner;

public class OnlineOrderManagement {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/shopping_db";
        String username = "root";
        String password = "MySQL@123";

        try (
            Connection con = DriverManager.getConnection(url, username, password);
            Scanner sc = new Scanner(System.in)
        ) {

            System.out.println("Database Connected Successfully!");

            while (true) {

                System.out.println("\n===== ONLINE ORDER MANAGEMENT =====");
                System.out.println("1. Insert New Order");
                System.out.println("2. Display All Orders");
                System.out.println("3. Search Order By ID");
                System.out.println("4. Display Customer Orders");
                System.out.println("5. Update Order Status");
                System.out.println("6. Display Pending Orders");
                System.out.println("7. Delete Cancelled Order");
                System.out.println("8. Exit");

                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Order ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Customer Name: ");
                        String customer = sc.nextLine();

                        System.out.print("Enter Product Name: ");
                        String product = sc.nextLine();

                        System.out.print("Enter Quantity: ");
                        int quantity = sc.nextInt();

                        System.out.print("Enter Total Amount: ");
                        double amount = sc.nextDouble();
                        sc.nextLine();

                        System.out.print("Enter Order Status: ");
                        String status = sc.nextLine();

                        String insert = "INSERT INTO orders VALUES (?, ?, ?, ?, ?, ?)";

                        PreparedStatement ps = con.prepareStatement(insert);

                        ps.setInt(1, id);
                        ps.setString(2, customer);
                        ps.setString(3, product);
                        ps.setInt(4, quantity);
                        ps.setDouble(5, amount);
                        ps.setString(6, status);

                        ps.executeUpdate();

                        System.out.println("Order Inserted Successfully!");
                        ps.close();
                        break;

                    case 2:
                        Statement st = con.createStatement();

                        ResultSet rs = st.executeQuery("SELECT * FROM orders");

                        while (rs.next()) {
                            System.out.println(
                                rs.getInt("order_id") + " | " +
                                rs.getString("customer_name") + " | " +
                                rs.getString("product_name") + " | " +
                                rs.getInt("quantity") + " | " +
                                rs.getDouble("total_amount") + " | " +
                                rs.getString("order_status")
                            );
                        }

                        rs.close();
                        st.close();
                        break;

                    case 3:
                        System.out.print("Enter Order ID: ");
                        int searchId = sc.nextInt();

                        PreparedStatement search = con.prepareStatement(
                            "SELECT * FROM orders WHERE order_id = ?"
                        );

                        search.setInt(1, searchId);

                        ResultSet result = search.executeQuery();

                        if (result.next()) {
                            System.out.println("Customer: " + result.getString("customer_name"));
                            System.out.println("Product: " + result.getString("product_name"));
                            System.out.println("Quantity: " + result.getInt("quantity"));
                            System.out.println("Amount: " + result.getDouble("total_amount"));
                            System.out.println("Status: " + result.getString("order_status"));
                        } else {
                            System.out.println("Order Not Found!");
                        }

                        result.close();
                        search.close();
                        break;

                    case 4:
                        sc.nextLine();
                        System.out.print("Enter Customer Name: ");
                        String name = sc.nextLine();

                        PreparedStatement customerSearch = con.prepareStatement(
                            "SELECT * FROM orders WHERE customer_name = ?"
                        );

                        customerSearch.setString(1, name);

                        ResultSet customerResult = customerSearch.executeQuery();

                        while (customerResult.next()) {
                            System.out.println(
                                customerResult.getInt("order_id") + " | " +
                                customerResult.getString("product_name") + " | " +
                                customerResult.getInt("quantity") + " | " +
                                customerResult.getDouble("total_amount") + " | " +
                                customerResult.getString("order_status")
                            );
                        }

                        customerResult.close();
                        customerSearch.close();
                        break;

                    case 5:
                        System.out.print("Enter Order ID: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Order Status: ");
                        String newStatus = sc.nextLine();

                        PreparedStatement update = con.prepareStatement(
                            "UPDATE orders SET order_status = ? WHERE order_id = ?"
                        );

                        update.setString(1, newStatus);
                        update.setInt(2, updateId);

                        int updated = update.executeUpdate();

                        if (updated > 0) {
                            System.out.println("Order Status Updated Successfully!");
                        } else {
                            System.out.println("Order Not Found!");
                        }

                        update.close();
                        break;

                    case 6:
                        Statement pending = con.createStatement();

                        ResultSet pendingResult = pending.executeQuery(
                            "SELECT * FROM orders WHERE order_status = 'Pending'"
                        );

                        while (pendingResult.next()) {
                            System.out.println(
                                pendingResult.getInt("order_id") + " | " +
                                pendingResult.getString("customer_name") + " | " +
                                pendingResult.getString("product_name") + " | " +
                                pendingResult.getDouble("total_amount")
                            );
                        }

                        pendingResult.close();
                        pending.close();
                        break;

                    case 7:
                        System.out.print("Enter Cancelled Order ID: ");
                        int deleteId = sc.nextInt();

                        PreparedStatement delete = con.prepareStatement(
                            "DELETE FROM orders WHERE order_id = ? AND order_status = 'Cancelled'"
                        );

                        delete.setInt(1, deleteId);

                        int deleted = delete.executeUpdate();

                        if (deleted > 0) {
                            System.out.println("Cancelled Order Deleted Successfully!");
                        } else {
                            System.out.println("Cancelled Order Not Found!");
                        }

                        delete.close();
                        break;

                    case 8:
                        System.out.println("Thank You!");
                        return;

                    default:
                        System.out.println("Invalid Choice!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
