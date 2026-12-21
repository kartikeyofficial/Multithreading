package Synchronized;

public class Counter {
    static int count = 0;
    public static void increment(){
        synchronized (Counter.class) {
            try {
                Thread.sleep(2000);
            } catch (Exception ex) {
            }
            count++;
            System.out.println(count);
        }

    }
}
