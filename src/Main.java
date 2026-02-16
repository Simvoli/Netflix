import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Movie> movies = new ArrayList<>();
        String[] featureNames = null;
        double[] weights = null;

        try (BufferedReader br = new BufferedReader(new FileReader("movies.csv"))) {
            String headerLine = br.readLine();
            String[] headers = headerLine.split(",");
            featureNames = Arrays.copyOfRange(headers, 1, headers.length);

            String weightLine = br.readLine();
            String[] weightParts = weightLine.split(",");
            weights = new double[featureNames.length];
            for (int i = 0; i < weights.length; i++) {
                weights[i] = Double.parseDouble(weightParts[i + 1].trim());
            }

            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                String title = parts[0].trim();
                double[] features = new double[featureNames.length];
                for (int i = 0; i < features.length; i++) {
                    features[i] = Double.parseDouble(parts[i + 1].trim());
                }
                movies.add(new Movie(title, features));
            }
        } catch (IOException e) {
            System.out.println("Error reading CSV: " + e.getMessage());
            return;
        }

        RecommendationEngine engine = new RecommendationEngine();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Movie Recommendation System ===");
            System.out.println("1. Match by movie from database");
            System.out.println("2. Match by preferences");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();

            if (choice == 1) {
                for (int i = 0; i < movies.size(); i++) {
                    System.out.println(i + ". " + movies.get(i).getTitle());
                }
                System.out.print("Choose movie index: ");
                int index = scanner.nextInt();

                Movie selected = movies.get(index);
                List<Movie> others = new ArrayList<>(movies);
                others.remove(selected);

                List<Movie> recommendations = engine.getRecommendations(
                        others, selected.getFeatures(), weights, 3);

                System.out.println("\nMovies similar to \"" + selected.getTitle() + "\":");
                for (Movie m : recommendations) {
                    System.out.println("- " + m.getTitle());
                }

            } else if (choice == 2) {
                double[] userFeatures = new double[featureNames.length];
                for (int i = 0; i < featureNames.length; i++) {
                    System.out.print("Rate " + featureNames[i] + " (0-5): ");
                    double rating = scanner.nextDouble();
                    userFeatures[i] = rating / 5.0;
                }

                List<Movie> recommendations = engine.getRecommendations(
                        movies, userFeatures, weights, 3);

                System.out.println("\nRecommended movies for you:");
                for (Movie m : recommendations) {
                    System.out.println("- " + m.getTitle());
                }

            } else if (choice == 3) {
                System.out.println("Goodbye!");
                break;
            }
        }
        scanner.close();
    }
}