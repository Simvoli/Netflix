import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RecommendationEngineTest {

    private final RecommendationEngine engine = new RecommendationEngine();

    @Test
    void testIdenticalVectors() {
        double[] v = {1.0, 2.0, 3.0};
        double[] weights = {1.0, 1.0, 1.0};

        double similarity = engine.calculateSimilarity(v, v, weights);

        assertEquals(1.0, similarity, 1e-9);
    }

    @Test
    void testOrthogonalVectors() {
        double[] v1 = {1.0, 0.0};
        double[] v2 = {0.0, 1.0};
        double[] weights = {1.0, 1.0};

        double similarity = engine.calculateSimilarity(v1, v2, weights);

        assertEquals(0.0, similarity, 1e-9);
    }

    @Test
    void testWeightedSimilarity() {
        double[] v1 = {1.0, 1.0};
        double[] v2 = {1.0, 0.0};

        double[] equalWeights = {0.5, 0.5};
        double similarityEqual = engine.calculateSimilarity(v1, v2, equalWeights);
        assertEquals(0.7071, similarityEqual, 0.01);

        double[] skewedWeights = {10.0, 0.1};
        double similaritySkewed = engine.calculateSimilarity(v1, v2, skewedWeights);

        assertTrue(similaritySkewed > similarityEqual,
                "High weight on matching feature should produce higher similarity");
    }

    @Test
    void testLengthMismatch() {
        double[] v1 = {1.0, 2.0, 3.0};
        double[] v2 = {1.0, 2.0};
        double[] weights = {1.0, 1.0, 1.0};

        assertThrows(IllegalArgumentException.class,
                () -> engine.calculateSimilarity(v1, v2, weights));
    }
}
