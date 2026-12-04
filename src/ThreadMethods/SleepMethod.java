package ThreadMethods;

public class SleepMethod {
    static void main(String[] args)throws InterruptedException {
        System.out.println("Main Thread Starts");
        Thread t1 = new Thread(()->{
           try {
               Thread.sleep(4000);

           } catch (Exception ec){}
               System.out.println("Thread-0 Starts");

        });
        t1.start();

        t1.join(2000); // let the t1 thread first complete its execution
        System.out.println("Main Thread Starts");
    }
}
