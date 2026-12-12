package Synchronized;

public class SysnchronizedMethod {
    static void main(String[] args) {
        Test test = new Test();
        Thread t1 = new Thread(() -> {
            test.deposit();
        });
        Thread t2 = new Thread(()->{
            test.withdraw();
        });
        t1.start();
        t2.start();
//        asdfghjkl
    }
}
