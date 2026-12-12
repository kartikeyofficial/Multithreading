package ThreadPriority;

public class Counter {
   int count = 0;
   public synchronized void increament(){
       count++;
   }

}
