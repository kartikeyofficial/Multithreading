package Thread;

public class Demo {
    static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();
        RunnableInterface r1 = new RunnableInterface();
        Thread t2 = new Thread(()->{
            System.out.println("name of My thread is: "+Thread.currentThread().getName());
        });
        t2.start();

    }
}
