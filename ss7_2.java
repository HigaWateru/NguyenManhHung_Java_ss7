public class ss7_2 {
    public static class Student {
        String name;
        Student(String name) {
            this.name = name;
        }        
    }
    public static void main(String[] args) {
        int a = 10;
        int b = a; // sao chép giá trị
        b = 20;
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        Student s1 = new Student("An");
        Student s2 = s1; // sao chép địa chỉ
        s2.name = "Binh";
        System.out.println("s1 = " + s1.name);
        System.out.println("s2 = " + s2.name);
    }
}

// Biến nguyên thủy sao chép giá trị,
// biến tham chiếu sao chép địa chỉ nên nhiều biến có thể cùng trỏ tới một object trong Heap.