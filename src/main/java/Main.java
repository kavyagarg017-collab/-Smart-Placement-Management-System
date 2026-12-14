import placement.util.DBConnection;

import java.sql.Connection;

public class Main {

    public static void main(String[] args) {

        try {
            Connection connection = DBConnection.getConnection();

            System.out.println("=================================");
            System.out.println("DATABASE CONNECTION SUCCESSFUL!");
            System.out.println("SmartPlacementDB Connected");
            System.out.println("=================================");

            connection.close();

        } catch (Exception e) {

            System.out.println("DATABASE CONNECTION FAILED!");
            e.printStackTrace();
        }
    }
}