import java.util.*;

public class RecommendationEngine {
    public double calculateSimilarity(double[] features1, double[] features2, double[] weights){

        if (features1.length != features2.length
                || features1.length != weights.length) {
            throw new IllegalArgumentException("Arrays must be the same length");
        }
        if (features1.length == 0) {
            throw new IllegalArgumentException("Arrays must not be empty");
        }

        double f1=0, f2=0;
        double dotProduct=0;
        double norm1=0;
        double norm2=0;
        for (int i=0; i<features1.length; i++) {
            f1=features1[i]*weights[i];
            f2=features2[i]*weights[i];
            dotProduct+=f1*f2;
            norm1+=f1*f1;
            norm2+=f2*f2;
        }
        if (norm1 == 0 || norm2 == 0) {
            return 0.0;
        }
        return dotProduct/(Math.sqrt(norm1)*Math.sqrt(norm2));
    }

    public List<Movie> getRecommendations(List<Movie> movies, double[] targetFeatures, double[] weights, int numRecommendations) {
        Map<Movie, Double> scores = new HashMap<>();

        for (Movie movie : movies) {
            double score = calculateSimilarity(movie.getFeatures(), targetFeatures, weights);
            scores.put(movie, score);
        }

        List<Movie> sorted = new ArrayList<>(movies);
        sorted.sort((m1, m2) -> Double.compare(scores.get(m2), scores.get(m1)));

        return sorted.subList(0, Math.min(numRecommendations, sorted.size()));
    }
}
