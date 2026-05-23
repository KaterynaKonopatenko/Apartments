package org.example;

import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {
        ApartmenDAO apartmenDAO = new ApartmenDAO();

        apartmenDAO.add(new Apartment("Sanset Boulevard","Hollywood 6",180.0,7,900000));
        apartmenDAO.add(new Apartment("Lakeview Road","Minneapolis 8",48.0,2,20000));
        apartmenDAO.add(new Apartment("Willow Creek Drive","Denver 3", 50.0,4,10000));

        System.out.println("All apartments ");
        for (Apartment apartment : apartmenDAO.getAll()) {
            System.out.println(apartment);
        }

        System.out.println("Price from 50000 to 100000000 ");
        for (Apartment apartment : apartmenDAO.getByPrice(50000,1000000)) {
            System.out.println(apartment);
        }
        System.out.println("Areas large then 50");
        for (Apartment apartment : apartmenDAO.getByArea(50)) {
            System.out.println(apartment);
        }
    }
}
