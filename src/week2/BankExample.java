package week2;

import java.sql.SQLOutput;

class Bank{
    int amount;
    void deposit(int a){
        this.amount=a;
    }
    void Withdraw(int a){
        if(a<=amount){
            amount=amount-a;
            System.out.println("withdraw successfull");
        }else{
            System.out.println("insufficient balance");
        }
    }
    void Checkbalance(){
        System.out.println(amount);
    }

}

public class BankExample {
    public static void main(String[] args) {
        Bank obj = new Bank();
        obj.deposit(1000);
        obj.Checkbalance();
        obj.Withdraw(300);
        obj.Checkbalance();
    }
}
