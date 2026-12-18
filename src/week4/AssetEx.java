package week4;

class raju{

    int asset(){
        return 500000;
    }

}

class sai extends raju{
    int asset(){
        return 600000;
    }
}
public class AssetEx {
    public static void main(String[] args) {

        raju obj = new raju();
        System.out.println(obj.asset());

        sai obj1 = new sai();
        System.out.println(obj1.asset());

    }
}
