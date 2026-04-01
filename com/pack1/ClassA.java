package com.pack1;
public class ClassA
{
    void meth1()
    {
        System.out.println("Meth()called");
        System.out.println(10+90);
        System.out.println("Hi" + 10+90);
        
    }
    public static void main(String[]args)
    {
        ClassA aobj1 =new ClassA();
        ClassA aobj2 =new ClassA();
        aobj1.meth1();
        System.out.println("aobj1 : "+aobj1.hashCode());
        System.out.println("aobj2 : "+aobj2.hashCode()+"\n");
        System.out.println(aobj1.equals(aobj2));
        System.out.println(aobj2.equals(aobj1));
        System.out.println(aobj2.equals(aobj1));
        System.out.println(aobj2.equals(aobj2)+"\n");
        System.out.println(aobj1.equals(new ClassA()));
        System.out.println(new ClassA().equals(new ClassA())+"\n");
        System.out.println("get Class() :"+aobj1.getClass());
        System.out.println("get Class() :"+aobj2.getClass());
        System.out.println("get Class() :"+new ClassA().getClass()+"\n");
        System.out.println("aobj1 toString() :"+aobj1.toString());
        System.out.println("aobj2 toString() :"+aobj2.toString()); 

    }
}
