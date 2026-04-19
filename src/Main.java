import java.io.*;

public class Main {

    public static void main(String[] args) {

        int positive = 0;
        int negative = 0;
        int neutral = 0;
        int total = 0;

        try {
            BufferedReader br = new BufferedReader(
                    new FileReader("./data/dataset.csv"));

            String line;

            // Skip header
            br.readLine();

            while ((line = br.readLine()) != null) {

                // ✅ FIXED CSV SPLIT (IMPORTANT)
                String[] parts = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");

                if (parts.length > 9) {

                    try {
                        int score = Integer.parseInt(parts[6]);

                        if (score >= 4) {
                            positive++;
                        } else if (score == 3) {
                            neutral++;
                        } else {
                            negative++;
                        }

                        total++;

                    } catch (Exception e) {
                        // skip bad rows
                    }
                }
            }

            br.close();

            // Calculate percentages
            double posPercent = (positive * 100.0) / total;
            double neuPercent = (neutral * 100.0) / total;
            double negPercent = (negative * 100.0) / total;

            // Print results
            System.out.println("\nTotal Reviews: " + total);

            System.out.printf("Positive Reviews: %d (%.2f%%)%n", positive, posPercent);
            System.out.printf("Neutral Reviews: %d (%.2f%%)%n", neutral, neuPercent);
            System.out.printf("Negative Reviews: %d (%.2f%%)%n", negative, negPercent);

            // Save to file
            BufferedWriter writer = new BufferedWriter(
                    new FileWriter("./output/result.txt"));

            writer.write("Total Reviews: " + total + "\n");
            writer.write("Positive: " + positive + " (" + posPercent + "%)\n");
            writer.write("Neutral: " + neutral + " (" + neuPercent + "%)\n");
            writer.write("Negative: " + negative + " (" + negPercent + "%)\n");

            writer.close();

            System.out.println("\nResults saved to output/result.txt");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}