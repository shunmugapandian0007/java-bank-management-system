import java.sql.*;
import java.util.Scanner;

public class Bankoperations {

    static Scanner sc = new Scanner(System.in);

    static final String URL = "jdbc:mysql://localhost:3306/bankdb";
    static final String USER = "root";
    static final String PASS = "Shun82204$$$";

    // CREATE ACCOUNT
    public static void createAccount() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {

            System.out.print("Account Number: ");
            int accNo = sc.nextInt();
            sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Opening Balance: ");
            double balance = sc.nextDouble();

            PreparedStatement pst = con.prepareStatement(
    "INSERT INTO accounts(account_number, name, balance) VALUES (?, ?, ?)");

            pst.setInt(1, accNo);
            pst.setString(2, name);
            pst.setDouble(3, balance);

            pst.executeUpdate();
            System.out.println("Account Created Successfully");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // DEPOSIT
    public static void deposit() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {

            System.out.print("Account Number: ");
            int accNo = sc.nextInt();

            System.out.print("Deposit Amount: ");
            double amount = sc.nextDouble();

PreparedStatement pst = con.prepareStatement(
    "UPDATE accounts SET balance = balance + ? WHERE account_number = ?"
);

            pst.setDouble(1, amount);
            pst.setInt(2, accNo);

            int rows = pst.executeUpdate();
            if (rows > 0)
                System.out.println("Amount Deposited");
            else
                System.out.println(" Account Not Found");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // WITHDRAW
    public static void withdraw() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {

            System.out.print("Account Number: ");
            int accNo = sc.nextInt();

            System.out.print("Withdraw Amount: ");
            double amount = sc.nextDouble();

PreparedStatement pst1 = con.prepareStatement(
    "SELECT balance FROM accounts WHERE account_number = ?"
);

            pst1.setInt(1, accNo);
            ResultSet rs = pst1.executeQuery();

            if (rs.next()) {
                double balance = rs.getDouble("balance");

                if (amount <= balance) {
PreparedStatement pst2 = con.prepareStatement(
    "UPDATE accounts SET balance = balance - ? WHERE account_number = ?"
);

                    pst2.setDouble(1, amount);
                    pst2.setInt(2, accNo);
                    pst2.executeUpdate();

                    System.out.println(" Withdraw Successful");
                } else {
                    System.out.println(" Insufficient Balance");
                }
            } else {
                System.out.println("Account Not Found");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // CHECK BALANCE
    public static void checkBalance() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {

            System.out.print("Account Number: ");
            int accNo = sc.nextInt();

PreparedStatement pst = con.prepareStatement(
    "SELECT balance FROM accounts WHERE account_number = ?"
);

            pst.setInt(1, accNo);
            ResultSet rs = pst.executeQuery();

            if (rs.next())
                System.out.println(" Balance: " + rs.getDouble("balance"));
            else
                System.out.println(" Account Not Found");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
