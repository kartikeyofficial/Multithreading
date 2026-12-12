package Synchronized;

public class Test {
    Object lock1 = new Object();
    Object lock2 = new Object();
    public synchronized void show(){
        System.out.println(Thread.currentThread().getName()+" Inside Show");
        try {
            Thread.sleep(2000);
        }catch (Exception ex){}
        System.out.println(Thread.currentThread().getName()+" Outside Show");
    }
    public void deposit(){
        synchronized (lock1) {
            System.out.println(Thread.currentThread().getName() + " Deposit Lock");
            try {
                Thread.sleep(2000);
            } catch (Exception e) {

            }
        }
    }
    public void withdraw(){
        synchronized (lock2) {
            System.out.println(Thread.currentThread().getName() + " Withdraw Logic");
            try {
                Thread.sleep(2000);

            } catch (Exception ex) {
            }
        }
    }
}
