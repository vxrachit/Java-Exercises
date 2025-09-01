class Book {
    String title;
    String author;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }


}

public class ArrayOfObject {
    public static void main(String[] args) {

        //int a vs Integer a --> Wrapper class not allocate memory only in stack but no reference but primitive not allocated in memory
       // Book b; // non premetive no value is stored whenever it is referred it is reffered to book type
//        b = new Book();
//        b.title = "Java Programming";
//        b.author = "John Doe";

        Book[] books = new Book[3];
        // above command is only a reference which store reference of objects of books class
        books[0]  = new Book("Python","A");
        books[1]  = new Book("Java","B");
        books[2]  = new Book("C","C");





//        System.out.println(b.title+" "+b.author);
        // System.out.println(b2.title+" "+b2.author);

        for(Book b : books){
            System.out.println(b.title+" "+b.author);
        }
    }
}