public class GradeCalculator {

    
    public String getLetterGrade(double percentage) {
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("Percentage must be between 0 and 100");
        }

        if (percentage >= 90) return "A";
        if (percentage >= 80) return "B";
        if (percentage >= 70) return "C";
        if (percentage >= 60) return "D";
        return "F";
    }

    
    public boolean isPassing(double percentage) {
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("Percentage must be between 0 and 100");
        }
        return percentage >= 60;
    }

    
    public double calculateAverage(double[] grades) {
        if (grades == null || grades.length == 0) {
            throw new IllegalArgumentException("Grades array cannot be empty");
        }

        double sum = 0;
        for (double g : grades) {
            sum += g;
        }
        return sum / grades.length;
    }
}
