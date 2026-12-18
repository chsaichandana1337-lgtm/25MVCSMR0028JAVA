package week5;
class Sherni{
    void EatingGame(){
        System.out.println("Sherni won");
    }
}
class SherniBidda extends Sherni{
    void EatingGame(){
        System.out.println("SherniBidda won");
    }
}

class SherniChinnaBidda extends SherniBidda{
    void EatingGame(){
        System.out.println("SherniChinnaBidda won");
    }

    void LudoGame(){
        System.out.println("SherniChinnaBidda won ludo game");
    }
}
public class TigerFamilyEx {
    public static void main(String[] args) {
        Sherni obj=new SherniChinnaBidda();
        obj.EatingGame();

    }
}
