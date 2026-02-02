public class ss7_1 {
    public static class Student {
        private String studentId, name;
        public static int totalStudent = 0;
        public Student(String studentId, String name) {
            this.studentId = studentId;
            this.name = name;
            totalStudent++;
        }
        public static void displayTotalStudent() {
            System.out.println("Tổng số sinh viên: " + totalStudent);
        }
    }
    public static void main(String[] args) {
        Student s1 = new Student("SV001", "Nguyen Van A");
        Student s2 = new Student("SV002", "Tran Thi B");
        Student.displayTotalStudent();
    }
}