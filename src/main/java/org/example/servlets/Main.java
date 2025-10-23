package org.example.servlets;

import java.sql.Connection;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try (Connection connection = DBConnection.getConnection()) {
            ManufacturerDAO manufacturerDAO = new ManufacturerDAO(connection);
            WatchDAO watchDAO = new WatchDAO(connection);

            System.out.println("\n Все производители ");
            manufacturerDAO.findAll().forEach(System.out::println);

            System.out.println("\n Все часы ");
            watchDAO.findAll().forEach(System.out::println);

            System.out.println("\n Марки кварцевых часов ");
            List<String> quartzBrands = watchDAO.findBrandsByType("Кварцевые");
            quartzBrands.forEach(System.out::println);

            System.out.println("\n Механические часы до 1000$ ");
            watchDAO.findMechanicalWatchesUnderPrice(1000).forEach(System.out::println);


            System.out.println("\n Марки часов из Японии ");
            manufacturerDAO.findBrandsByCountry("Япония").forEach(System.out::println);

            System.out.println("\n Производители, сумма часов < 5000 ");
            manufacturerDAO.findManufacturersByTotalSum(5000).forEach(System.out::println);

            Manufacturer manufacturer = new Manufacturer();
            manufacturer.setId(3);
            Watch newWatch = new Watch(1,"Casio", "Механические", 100,2,manufacturer);
            watchDAO.create(newWatch);


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}