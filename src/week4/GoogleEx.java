package week4;

class GoogleAccount{
    int id;
    String password;

    public int getId() {
        return id;
    }

    public GoogleAccount(String password, int id) {
        this.password = password;
        this.id = id;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

public class GoogleEx {
    public static void main(String[] args) {

        GoogleAccount obj=new GoogleAccount("1234",101);

        obj.setPassword("1111");
        System.out.println(obj.password);

    }
}