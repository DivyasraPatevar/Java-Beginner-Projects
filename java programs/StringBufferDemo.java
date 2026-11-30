class StringBufferDemo
{
    public static void main(String args[])
    {
        StringBuffer sb = new StringBuffer("Java");

        sb.append(" Programming");
        System.out.println("Append : " + sb);

        sb.insert(5,"is ");
        System.out.println("Insert : " + sb);

        sb.replace(8,19,"Powerful");
        System.out.println("Replace : " + sb);

        sb.delete(5,8);
        System.out.println("Delete : " + sb);

        sb.setCharAt(2,'w');
        System.out.println("SetCharAt : " + sb);

        System.out.println("Capacity : " + sb.capacity());
    }
}