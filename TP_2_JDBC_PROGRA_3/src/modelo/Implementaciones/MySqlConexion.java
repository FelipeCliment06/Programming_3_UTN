package modelo.Implementaciones;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.chrono.IsoChronology;
import java.util.PrimitiveIterator;
import java.util.Stack;

public class MySqlConexion {

    private static final String URL_BASE="jdbc:mysql://localhost:3306/";
    private static final String DB_NAME="alumnossql";
    private static final String URL_DB= URL_BASE+DB_NAME;
    private static final String USER="root";
    private static final String PASS="feli280606";

    private static MySqlConexion instancia;
    private Connection conn;

    public MySqlConexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection tempCon= DriverManager.getConnection(URL_BASE,USER,PASS);
            Statement stmt= tempCon.createStatement();
            stmt.execute("CREATE DATABASE IF NOT EXISTS "+ DB_NAME);
            stmt.close();
            tempCon.close();

            conn=DriverManager.getConnection(URL_DB,USER,PASS);
            System.out.println("✅ Conectado a la base: " + DB_NAME);

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("❌ Error conectando a la base: " + e.getMessage());
        }

    }

    public static MySqlConexion getInstance(){
        if(instancia==null){
            instancia=new MySqlConexion();
        }
        return instancia;
    }

    public Connection getConnection(){
        if (conn == null) {
            throw new IllegalStateException("❌ Conexión no disponible. Verifique MySqlConexion.");
        }
        return conn;
    }

}
