package ThreadPriority;

public class PriorityThread {
    static void main(String[] args) {
        Thread t1 = new Thread(()->{
            System.out.println("Custom Thread is Running");
        });
        t1.start();
        t1.setPriority(10);
        System.out.println(t1.getPriority());
    }

}
