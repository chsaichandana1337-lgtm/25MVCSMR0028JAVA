package labprograms;

class book {
    //instance variables
    int bookId;
    String bookName;
    String author;
    double price;

    //1. Default constructor
    book() {
        bookId =101;
        bookName="unknown";
        author="unknown";
        price=0.0;
    }

    //2.parametrical constructor (4 parameters)

    book(int bookId,String bookName,String author,double price) {
        this.bookId=bookId;
        this.bookName=bookName;
        this.author=author;
        this.price=price;
    }
    //3. overloaded constructor (2 parameters)
    book(int bookId,String bookName) {
        this.bookId=bookId;
        this.bookName=bookName;
        this.author="Not Assigned";
        this.price=0.0;
    }

    //4. overloaded constructor (3 parameters)

    book(int bookId,String bookName,String author) {
        this.bookId=bookId;
        this.bookName=bookName;
        this.author=author;
        this.price=0.0;
    }

    //display method
    void display (){
        System.out.println("Book ID  :" + bookId);
        System.out.println("Book Name :" + bookName);
        System.out.println("Author :" + author);
        System.out.println("Price :" +price);
        System.out.println("-------------------");

    }

}

public class BookDriver {
    public static void main(String[] args) {
        book b1=new book();
        book b2=new book(11 , "python" , "david" , 8087);
        book b3=new book(102,"java programming","chandana");
        book b4=new book(103,"effective java","nimisha");

        //Display all objects

        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }
}
