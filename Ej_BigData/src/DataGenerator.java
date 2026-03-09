import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Random;

public class DataGenerator {
    private static final int BATCH_SIZE = 1000;

    public static void generateFakeData(int totalRecords) {
        Random rand = new Random();
        String sql = "INSERT INTO transactions (user_id, amount, created_at) VALUES (?, ?, NOW())";

        try (Connection conn = DBManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            conn.setAutoCommit(false);

            for (int i = 1; i <= totalRecords; i++) {
                int userId = rand.nextInt(1000) + 1;
                double amount = 10 + (5000 - 10) * rand.nextDouble();

                ps.setInt(1, userId);
                ps.setDouble(2, amount);
                ps.addBatch();

                if (i % BATCH_SIZE == 0) {
                    ps.executeBatch();
                    conn.commit();
                    System.out.println(i + " registros insertados...");
                }
            }
            ps.executeBatch();
            conn.commit();
            System.out.println("¡Inserción completada!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
