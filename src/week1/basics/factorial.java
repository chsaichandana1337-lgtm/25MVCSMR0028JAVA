package week1.basics;

public class factorial {
    public static void main(String[] args) {
        int num=3;
        int res=1;
        for (int i=num; i>=1; i--){
            res=res*i;
        }
        System.out.println(res);
    }
}

