class Student
{
    int id;
    String name;
    static String college = "MRECW";

    Student(int i, String n)
    {
        id = i;
        name = n;
    }

    void display()
    {
        System.out.println(id + " " + name + " " + college);
    }
    public static void main(String args[])
    {
        Student s1 = new Student(101,"Ravi");
        Student s2 = new Student(102,"Priya");
	s1.college ="JNTUH";

        s1.display();
        s2.display();
    }
}
