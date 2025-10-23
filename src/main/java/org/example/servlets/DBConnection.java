package org.example.servlets;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;


public class DBConnection {
    public static Connection getConnection(){
        Connection connection = null;
        try (InputStream inputStream = DBConnection.class.getClassLoader().getResourceAsStream("db.properties")){
            if (inputStream == null) {
                throw new RuntimeException("Файл db.properties не найден");
            }
            Properties properties = new Properties();
            properties.load(inputStream);

            String url = properties.getProperty("db.url");
            String user = properties.getProperty("db.user");
            String password = properties.getProperty("db.password");

            connection = DriverManager.getConnection(url, user, password);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return connection;
    }
}
