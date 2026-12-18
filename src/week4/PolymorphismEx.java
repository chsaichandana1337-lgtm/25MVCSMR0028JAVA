package week4;

class Mat {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class PolymorphismEx {
    public static void main(String[] args) {
        Mat obj = new Mat();
        System.out.println(obj.add(10, 15));
        System.out.println(obj.add(10, 20, 30));
    }
}

/*
Polymorphism - 2types

CompileTime Polymorphism (method overloading)
Runtime Polymorphism (method overriding)

---------------------------------------------
CompileTime Polymorphism (method overloading)
------------------------------------------------

same class
method name should be same
return type should be same
no of paramaters should be different


------------------------------------------------------
Runtime Polymorphism (method overriding)
-----------------------------------------------------

multiple class
method name should be same
return type should be same
no of paramaters should be same


 */
