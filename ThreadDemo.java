

public class ThreadDemo {
    public static void main(String[] args) {
        System.out.println("Главный поток запущен");

        for (int i = 1; i <= 10; i++) {
            new NewThread("Поток-" + i);
        }

        System.out.println("Главный поток завершён");
    }
}
