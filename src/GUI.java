import javax.swing.*;
import java.awt.*;
import java.io.*;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartFrame;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

public class GUI {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Sentiment Analysis");
            frame.setSize(500, 300);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JButton button = new JButton("Run Analysis + Show Chart");

            button.addActionListener(e -> runAnalysisAndShowChart());

            frame.setLayout(new BorderLayout());
            frame.add(button, BorderLayout.CENTER);

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    public static void runAnalysisAndShowChart() {

        int positive = 0;
        int neutral = 0;
        int negative = 0;
        int total = 0;

        try {
            BufferedReader br = new BufferedReader(
                    new FileReader("./data/dataset.csv"));

            String line;
            br.readLine(); // skip header

            while ((line = br.readLine()) != null) {

                String[] parts = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");

                if (parts.length > 9) {
                    try {
                        int score = Integer.parseInt(parts[6]);

                        if (score >= 4) positive++;
                        else if (score == 3) neutral++;
                        else negative++;

                        total++;

                    } catch (Exception e) {}
                }
            }

            br.close();

            // 📊 CALCULATE %
            double posPercent = (positive * 100.0) / total;
            double neuPercent = (neutral * 100.0) / total;
            double negPercent = (negative * 100.0) / total;

            // 🟢 SHOW TEXT OUTPUT (POPUP)
            String resultText =
                    "Total Reviews: " + total + "\n\n" +
                    "Positive: " + positive + " (" + String.format("%.2f", posPercent) + "%)\n" +
                    "Neutral: " + neutral + " (" + String.format("%.2f", neuPercent) + "%)\n" +
                    "Negative: " + negative + " (" + String.format("%.2f", negPercent) + "%)";

            JOptionPane.showMessageDialog(null, resultText, "Analysis Result", JOptionPane.INFORMATION_MESSAGE);

            // 📊 CREATE CHART
            DefaultCategoryDataset dataset = new DefaultCategoryDataset();
            dataset.setValue(positive, "Reviews", "Positive");
            dataset.setValue(neutral, "Reviews", "Neutral");
            dataset.setValue(negative, "Reviews", "Negative");

            JFreeChart chart = ChartFactory.createBarChart(
                    "Sentiment Analysis",
                    "Type",
                    "Number of Reviews",
                    dataset
            );

            ChartFrame chartFrame = new ChartFrame("Sentiment Chart", chart);
            chartFrame.setSize(600, 400);
            chartFrame.setLocationRelativeTo(null);
            chartFrame.setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}