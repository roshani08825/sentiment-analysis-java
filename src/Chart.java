import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartFrame;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

public class Chart {

    public static void main(String[] args) {

        // 👉 You can update these values later dynamically
        int positive = 441181;
        int neutral = 42434;
        int negative = 84526;

        // Create dataset
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        dataset.setValue(positive, "Reviews", "Positive");
        dataset.setValue(neutral, "Reviews", "Neutral");
        dataset.setValue(negative, "Reviews", "Negative");

        // Create chart
        JFreeChart chart = ChartFactory.createBarChart(
                "Sentiment Analysis",
                "Type",
                "Number of Reviews",
                dataset
        );

        // Display chart
        ChartFrame frame = new ChartFrame("Sentiment Chart", chart);
        frame.setSize(600, 400);
        frame.setVisible(true);
    }
}
