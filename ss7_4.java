public class ss7_4 {
    public static class ClassRoom {
        private static double classFund = 0;
        private String studentName;
        public ClassRoom(String studentName) {
            this.studentName = studentName;
        }
        public void contribute(double amount) {
            if(amount > 0) {
                classFund += amount;
                System.out.println(studentName + " đã đóng góp: " + amount);
            } else System.out.println("Số tiền đóng góp không hợp lệ!");
        }
        public static void displayClassFund() {
            System.out.println("Quỹ lớp hiện tại: " + classFund);
        }
    }
    public static void main(String[] args) {
        ClassRoom student1 = new ClassRoom("Nguyễn Văn A");
        student1.contribute(10000);

        ClassRoom student2 = new ClassRoom("Nguyễn Thị B");
        student2.contribute(15000);

        ClassRoom.displayClassFund();
    }
}
