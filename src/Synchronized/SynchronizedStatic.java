package Synchronized;

public class SynchronizedStatic {
    static void main(String[] args) {
        Thread t1 = new Thread(()->{
            Counter.increment();
        });
        Thread t2 = new Thread(()->{
            Counter.increment();
        });
        t1.start();
        t2.start();
    }

}
