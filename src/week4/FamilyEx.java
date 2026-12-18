package week4;

class Ammamma{
    void chubby(){
        System.out.println("so cute");
    }

}

class Amma extends Ammamma{

}

class son extends Amma{

    void engineer(){
        System.out.println("i am an engineer");
    }

}

public class FamilyEx {
    public static void main(String[] args) {

//        son obj = new son();
//        obj.chubby();
//        obj.engineer();
        Ammamma obj=new Ammamma();
        obj.chubby();

    }
}
