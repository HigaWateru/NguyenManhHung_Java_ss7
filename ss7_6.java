import java.util.ArrayList;

public class ss7_6 {
    public static class User {
        public final int id;
        public String username, password;
        public User (int id, String username, String password) {
            this.id = id;
            this.username = username;
            this.password = password;
        }

        public String toString() {
            return "User(id=" + id + ", username='" + username + "', password='" + password + "')";
        }
    }
    public static class Usermanager {
        public static ArrayList<User> users = new ArrayList<>();
        public static void addUser(User user) {
            users.add(user);
        }

        public static boolean checkLogin(String username, String password) {
            for(User user : users) if (user.username.equals(username) && user.password.equals(password)) return true;
            return false;
        }
    }
    public static void main(String[] args) {
        User u1 = new User(1, "An", "123456");
        User u2 = new User(2, "Binh", "654321");
        User u3 = new User(3, "Cuong", "111222");

        Usermanager.addUser(u1);
        Usermanager.addUser(u2);
        Usermanager.addUser(u3);

        System.out.println("Danh sách user:");
        for(User user : Usermanager.users) System.out.println(user);

        System.out.println("Đăng nhập " + (Usermanager.checkLogin("An", "123456") ? "thành công" : "thất bại"));
        System.out.println("Đăng nhập " + (Usermanager.checkLogin("Binh", "000000") ? "thành công" : "thất bại"));
    }
}
