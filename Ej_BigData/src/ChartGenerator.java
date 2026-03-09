import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.data.category.DefaultCategoryDataset;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.jfree.data.general.DefaultPieDataset;
import org.jfree.chart.plot.PiePlot;
import java.text.DecimalFormat;

public class ChartGenerator {

    public static void generateAllCharts() {
        generateTopUsersChart();
        generateMonthlySpendingChart();
        generateTransactionCountChart();
        generatePieChartTopUsers();

    }

    public static void generateTopUsersChart() {
        String query = """
            SELECT user_id, SUM(amount) AS total_gastado
            FROM transactions
            GROUP BY user_id
            ORDER BY total_gastado DESC
            LIMIT 10
            """;
        generateBarChart("Top 10 Usuarios por Gasto", "Usuario", "Total Gastado ($)", "top_users_chart.png", query, "user_id", "total_gastado");
    }

    public static void generateMonthlySpendingChart() {
        String query ="""
    SELECT DATE_FORMAT(created_at, '%Y-%m') AS mes, SUM(amount) AS total
    FROM transactions
    GROUP BY mes
    ORDER BY mes ASC
    """;
        generateBarChart("Gasto Mensual Total", "Mes", "Total Gastado ($)", "monthly_spending_chart.png", query, "mes", "total");
    }

    public static void generateTransactionCountChart() {
        String query = """
            SELECT user_id, COUNT(*) AS transacciones
            FROM transactions
            GROUP BY user_id
            ORDER BY transacciones DESC
            LIMIT 10
            """;
        generateBarChart("Top 10 Usuarios por Cantidad de Transacciones", "Usuario", "Transacciones", "top_transactions_chart.png", query, "user_id", "transacciones");
    }

    private static void generateBarChart(String title, String categoryAxis, String valueAxis,
                                         String fileName, String query, String categoryColumn, String valueColumn) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        try (Connection conn = DBManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String category = rs.getString(categoryColumn);
                double value = rs.getDouble(valueColumn);
                dataset.addValue(value, valueAxis, category);
            }

            JFreeChart barChart = ChartFactory.createBarChart(title, categoryAxis, valueAxis, dataset);

            // 📐 Eje Y sin notación científica
            CategoryPlot plot = (CategoryPlot) barChart.getPlot();
            NumberAxis rangeAxis = (NumberAxis) plot.getRangeAxis();
            rangeAxis.setNumberFormatOverride(java.text.NumberFormat.getNumberInstance());

            ChartUtils.saveChartAsPNG(new File(fileName), barChart, 800, 600);
            System.out.println("📊 Gráfico generado: " + fileName);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void generatePieChartTopUsers() {
        String query = """
        SELECT user_id, SUM(amount) AS total_gastado
        FROM transactions
        GROUP BY user_id
        ORDER BY total_gastado DESC
        LIMIT 10
        """;

        DefaultPieDataset<String> dataset = new DefaultPieDataset<>();

        try (Connection conn = DBManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String label = "User " + rs.getInt("user_id");
                double value = rs.getDouble("total_gastado");
                dataset.setValue(label, value);
            }

            JFreeChart pieChart = ChartFactory.createPieChart(
                    "Distribución de Gasto (Top 10 Usuarios)",
                    dataset,
                    true, true, false
            );

            PiePlot plot = (PiePlot) pieChart.getPlot();

            // ✅ Mostrar % en etiquetas
            plot.setSimpleLabels(true);
            plot.setLabelGenerator(new org.jfree.chart.labels.StandardPieSectionLabelGenerator(
                    "{0}: {1} ({2})", new DecimalFormat("#,###"), new DecimalFormat("0.00%")
            ));

            ChartUtils.saveChartAsPNG(new File("top_users_pie_chart.png"), pieChart, 800, 600);
            System.out.println("🥧 Gráfico de pastel generado: top_users_pie_chart.png");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }



}