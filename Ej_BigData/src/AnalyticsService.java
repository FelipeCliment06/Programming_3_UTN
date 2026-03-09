import java.io.FileWriter;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AnalyticsService {

    public static void runAnalytics() {
        String query = """
            SELECT user_id, COUNT(*) AS transacciones, 
                   SUM(amount) AS total_gastado,
                   AVG(amount) AS promedio
            FROM transactions
            GROUP BY user_id
            ORDER BY total_gastado DESC
            LIMIT 10
            """;

        try (Connection conn = DBManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery();
             PrintWriter csvWriter = new PrintWriter(new FileWriter("analytics_output.csv"))) {

            // Encabezados CSV
            csvWriter.println("user_id,transacciones,total_gastado,promedio");

            System.out.println("Top 10 usuarios por gasto:");
            while (rs.next()) {
                int userId = rs.getInt("user_id");
                int count = rs.getInt("transacciones");
                double total = rs.getDouble("total_gastado");
                double avg = rs.getDouble("promedio");

                System.out.printf("User %d: %d transacciones | $%.2f total | $%.2f promedio%n",
                        userId, count, total, avg);

                // Escribir en CSV
                csvWriter.printf("%d,%d,%.2f,%.2f%n", userId, count, total, avg);
            }

            System.out.println("📁 Resultados exportados a analytics_output.csv");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

