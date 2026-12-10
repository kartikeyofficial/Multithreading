package ThreadPriority;

public class RaceCondition {
    static void main(String[] args) throws InterruptedException {

        Counter c1 = new Counter();
        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 10000; i++) {
                c1.increament();
            }
        });
        Thread t2 = new Thread(() -> {
            for (int i = 1; i <= 10000; i++) {
                c1.increament();
            }
        });
        t1.start();
        t2.start();

        t1.join();
        t1.join();
        System.out.println(c1.count);
    }

}
