package Thread;

public class Demo {
    static void main(String[] args) {
        MyThread t1 = new MyThread();
        System.out.println("name of Thread is: "+Thread.currentThread().getName());
        t1.start();
        RunnableInterface r1 = new RunnableInterface();
        Thread t2 = new Thread(()->{
            System.out.println("name of My first thread is: "+Thread.currentThread().getName());
            System.out.println("Id of My First thread is: "+Thread.currentThread().getId());
        });
        Thread t3 = new Thread(()->{
            System.out.println("name of My second thread is: "+Thread.currentThread().getName());
            System.out.println("Id of Second Thread is: "+Thread.currentThread().getId());
        });
        t2.start();
        t3.start();

    }
}
