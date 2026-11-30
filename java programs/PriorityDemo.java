class MyThread extends Thread
{
    MyThread(String name)
    {
	super(name);
    }

    public void run()
    {
        for(int i = 1; i <= 3; i++)
        {
            System.out.println(getName() + " : " + i);
        }
    }
}

class PriorityDemo
{
    public static void main(String args[])
    {
        MyThread t1 = new MyThread("First");
        MyThread t2 = new MyThread("Second");

        t1.setPriority(2);
        t2.setPriority(10);

        System.out.println("t1 Priority = " + t1.getPriority());
        System.out.println("t2 Priority = " + t2.getPriority());

        t1.start();
        t2.start();
    }
}