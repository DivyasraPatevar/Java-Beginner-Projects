class GarbageCollectionDemo 
{
public static void main(String[] args) 
{

        GarbageCollectionDemo obj1 = new GarbageCollectionDemo();
        GarbageCollectionDemo obj2 = new GarbageCollectionDemo();

        obj1 = null;          // obj1 is eligible for GC
        obj2 = null;          // obj2 is eligible for GC

        System.gc();          // Request JVM to run Garbage Collector

        System.out.println("End of main method");
    }
  
}