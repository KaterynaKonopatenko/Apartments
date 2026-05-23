package org.example;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.util.List;

public abstract class AbstractDAO<T> {
    protected Connection connection;

    public AbstractDAO() {
        InputStream is = getClass().getClassLoader().getResourceAsStream("db.properties");
        Properties prop = new Properties();
        try{
            prop.load(is);
        }catch(Exception e){
            throw new RuntimeException(e);
        }
        try {
            connection = DriverManager.getConnection(prop.getProperty("db.url"), prop.getProperty("db.user"), prop.getProperty("db.password"));
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
    public abstract void add(T t) throws SQLException;
    public abstract List<T> getAll() throws SQLException;
}
