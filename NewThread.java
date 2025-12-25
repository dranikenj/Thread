
public class NewThread implements Runnable {

    private final Thread thread;

    public NewThread(String name) {
        thread = new Thread(this, name);
        thread.start();
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " запущен");
        for (int i = 5; i > 0; i--) {
            System.out.println(Thread.currentThread().getName() + ": " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Поток прерван");
            }
        }
        System.out.println(Thread.currentThread().getName() + " завершён");
    }
}
