package week3.Stringut;

public class StringEx {

    public static void main(String[] args) {
        String a="sai";
        String b= new String("sai");

        System.out.println(a == b);
        System.out.println(a.equals(b));


    }
}
/*
string is imutable , it creates new object
2 ways to create object

1) string literal
2) new keyword

== checks address reference
 */
