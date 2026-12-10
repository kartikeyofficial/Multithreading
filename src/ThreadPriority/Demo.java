package ThreadPriority;

public class Demo {
    public static boolean flag = false;

    static void main(String[] args) {
        Thread t1 = new Thread(()->{
            try {
                Thread.sleep(1000);
            }
            catch (Exception e){}

                flag = true;

        });
        Thread t2 = new Thread(()->{
            while (!flag){
                System.out.println("Thread-2 is Running");
            }
            System.out.println("Thread-2 Stop");
        });

        t1.start();
        t2.start();
    }
}
