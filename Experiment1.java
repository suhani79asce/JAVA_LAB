package LabInternals;

class book{
    String title;
    String author;
    double price;

    book(){
        title = "Java Basics";
        author = "Unknown";
        price = 300;

    }
    book(String title, String author, double price) {
        this.title = title;
        this.author = "Not Assigned";
        this.price = price;

    }

    book(String title, double price){
        this.title = title;
        this.price = price;

    }


    void display(){
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("-------------------");

    }

    static void main() {
        book b1 = new book();
        book b2 = new book("Pyhton", "Guido", 300);
        book b3 = new book("Javascript", 450);

        b1.display();
        b2.display();
        b3.display();
    }
}
public class Experiment1 {
}
