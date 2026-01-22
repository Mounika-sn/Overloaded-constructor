class Test
{
Test()
{
this(10);
System.out.println("no-arg");
}
Test (int i)
{
this(10.5);
System.out.println("int-arg");
}
Test(double d)
{
System.out.println("double-arg");
}
public static void main(String [] args)
{
Test t1=new Test();
Test t2=new Test(10);
Test t3=new Test(10.5);
Test t4=new Test(10l);
}
}


