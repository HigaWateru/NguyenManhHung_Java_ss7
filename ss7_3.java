public class ss7_3 {
    public static class ScoreUtils {
        public static boolean checkPass(double score) {
            return score >= 5;
        }
        public static double calAvg(double[] scores) {
            double sum = 0;
            for(double score : scores) sum += score;
            return sum / scores.length;
        }
    }
    public static void main(String[] args) {
        double[] scores = {6.5, 8.0, 4.5};
        System.out.println("Danh sách điểm: " + java.util.Arrays.toString(scores));
        System.out.println(">> Kết quả xử lý: ");
        System.out.printf("- Điểm trung cả lớp: %.2f%n", ScoreUtils.calAvg(scores));
        for(double score : scores) System.out.println("- Điểm " + score + ": " + (ScoreUtils.checkPass(score) ? "Đạt" : "Trượt"));
    }
}
