public class ScoreAnalyzerTest {

    public String classifyResult(int[] scores) {
        if (scores == null || scores.length == 0) {
            return "Poor";
        }

        int sum = 0;
        int count = 0;

        for (int score : scores) {
            if (score >= 0 && score <= 100) {
                sum += score;
                count++;
            }
        }

        if (count == 0) {
            return "Poor";
        }

        double rataRata = (double) sum / count;

        if (rataRata >= 85) {
            return "Excellent";
        } else if (rataRata >= 70) {
            return "Good";
        } else if (rataRata >= 50) {
            return "Fair";
        } else {
            return "Poor";
        }
    }

    // Main method untuk menjalankan post test secara manual 
    public static void main(String[] args) {
        ScoreAnalyzerTest analyzer = new ScoreAnalyzerTest();

        System.out.println("=== Post Test ScoreAnalyzer ===");

        //Excellent
        int[] test1 = {92, 88, 96, 100, 85};
        System.out.println("Test 1 (Excellent): " + analyzer.classifyResult(test1));

        //Good
        int[] test2 = {70, 75, 80, 60, 78, 82};
        System.out.println("Test 2 (Good): " + analyzer.classifyResult(test2));

        //Fair
        int[] test3 = {50, 55, 60};
        System.out.println("Test 3 (Fair): " + analyzer.classifyResult(test3));

        //Poor dengan score yg tidak valid
        int[] test4 = {-5, 40, 45, 200, 30};
        System.out.println("Test 4 (Poor with invalid): " + analyzer.classifyResult(test4));

        int[] test5 = {65, 72, 58, 60, 70, 66, 68};
        System.out.println("Test 5 (Fair, mixed size): " + analyzer.classifyResult(test5));

        int[] test6 = {}; 
        System.out.println("Test 6 (Empty array): " + analyzer.classifyResult(test6));

        int[] test7 = null; 
        System.out.println("Test 7 (Null array): " + analyzer.classifyResult(test7));

        int[] test8 = {110, -10}; // Tidak valid
        System.out.println("Test 8 (No valid scores): " + analyzer.classifyResult(test8));

        System.out.println("=== Post Test Selesai ===");
    }
}
