package week5;
class VarshiniDad{

    void laddu(){
        System.out.println("VarshiniDad won");
    }
}
class Varshini extends VarshiniDad{

    void laddu(){
        System.out.println("Varshini won");
    }
    void jumka(){
        System.out.println("jumkaaa");
    }
}

public class RunTimePolymorphismEx {
    public static void main(String[] args) {
//        VarshiniDad obj1= new VarshiniDad();
        Varshini obj2=new Varshini();

        VarshiniDad obj= new Varshini();
        obj.laddu();
        obj2.jumka();



    }
}


 /*
        VarshiniDad obj= new Varshini();
        reference actual object
 */
