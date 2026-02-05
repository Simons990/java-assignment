
public class GradeProcessor {

    public boolean validateScore(double score) {
        if (score >= 0 && score <= 100) {
            return true;
        } else {
            return false;
        }
    }

    public char calculateLetterGrade(double score) {
        if (score >= 90) {
            return 'A';
        } else if (score >= 80) {
            return 'B';
        } else if (score >= 70) {
            return 'C';
        } else if (score >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }

    public void displayPerformanceMessage(char grade) {
        if (grade == 'A') {
            System.out.println("Excellent work!");
        } else if (grade == 'B') {
            System.out.println("Good job!");
        } else if (grade == 'C') {
            System.out.println("Satisfactory performance");
        } else if (grade == 'D') {
            System.out.println("Needs improvement");
        } else if (grade == 'F') {
            System.out.println("Failing grade");
        }
    }

    public void executeGradeReport(double score) {
        boolean isValid = validateScore(score);

        if (isValid == false) {
            System.out.println("Invalid Score");
            return;
        }

        char letterGrade = calculateLetterGrade(score);
        displayPerformanceMessage(letterGrade);
    }

    // Question Two
    public double calculateClassAverage(double score1, double score2) {
        return (score1 + score2) / 2;
    }

    public double calculateClassAverage(double score1, double score2, double score3) {
        return (score1 + score2 + score3) / 3;
    }

    public double calculateClassAverage(double[] scores) {
        double sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum = sum + scores[i];
        }
        return sum / scores.length;
    }

    public static void main(String[] args) {
        GradeProcessor processor = new GradeProcessor();

        processor.executeGradeReport(85);
        processor.executeGradeReport(150);


        System.out.println("Two scores: " + processor.calculateClassAverage(80, 90));
        System.out.println("Three scores: " + processor.calculateClassAverage(75, 85, 95));

        double[] myScores = {70, 80, 90};
        System.out.println("Array: " + processor.calculateClassAverage(myScores));
    }

}
