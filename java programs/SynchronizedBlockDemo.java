class Table
{
    void printTable(int n)
    {
        System.out.println(Thread.currentThread().getName()
            + " - Before synchronization");

        synchronized(this)
        {
            for(int i = 1; i <= 5; i++)
            {
                System.out.println(Thread.currentThread().getName()
                    + " : " + (n * i));

                try
                {
                    Thread.sleep(500);
                }
                catch(Exception e)
                {
                    System.out.println(e);
                }
            }
        }

        System.out.println(Thread.currentThread().getName()
            + " - After synchronization");
    }
}

class MyThread extends Thread
{
    Table t;
    int n;

    MyThread(Table t, int n, String name)
    {
        this.t = t;
        this.n = n;
        setName(name);
    }

    public void run()
    {
        t.printTable(n);
    }
}

class SynchronizedBlockDemo
{
    public static void main(String args[])
    {
        Table obj = new Table();

        MyThread t1 = new MyThread(obj, 5, "Thread 1");
        MyThread t2 = new MyThread(obj, 10, "Thread 2");

        t1.start();
        t2.start();
    }
}