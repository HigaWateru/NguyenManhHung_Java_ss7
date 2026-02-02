public class ss7_5 {
    public static class Config {
        public static final double MAX_SCORE = 10;
        public static final double MIN_SCORE = 0;        
    }
    public static void main(String[] args) {
        double score = 10.5;
        if(score >= Config.MIN_SCORE && score <= Config.MAX_SCORE) System.out.println("Điểm hợp lệ!");
        else System.out.println("Điểm không hợp lệ!");
    }
}
