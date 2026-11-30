class GCDemo 
{
public static void main(String[] args) 
{

        GCDemo obj1 = new GCDemo();
        GCDemo obj2 = new GCDemo();

        obj1 = null;          // obj1 is eligible for GC
        obj2 = null;          // obj2 is eligible for GC

        System.gc();          // Request JVM to run Garbage Collector

        System.out.println("End of main method");
    }
  
}