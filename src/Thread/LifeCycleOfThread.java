package Thread;

public class LifeCycleOfThread {
    static void main(String[] args) {
        Thread mainThread = Thread.currentThread();
        Thread t1 = new Thread(() -> {
            System.out.println("Name of Current Thread is: " + Thread.currentThread().getName());
            System.out.println("Main Thread State: "+mainThread.getState());
        });
        System.out.println(t1.getState());
        t1.start();
        System.out.println(t1.getState());
        System.out.println(t1.getState());
        System.out.println(t1.getState());

        try {
            Thread.sleep(2000);
        } catch (Exception e) {
        }

        System.out.println(t1.getState());
    }
}
