package Library;

import Library.Items.*;
import Library.Visitors.*;

public class Main {
    public static void main(String[] args) {

        Book book = new Book("Abay Zholy", "Mukhtar Auezov", 300, true);
        Book book1 = new Book("Atomic Habbits", "James Clear", 298, false);
        Magazine magazine = new Magazine("Vogue", 1000, false);
        Magazine magazine1 = new Magazine("Aikap", 56, true);
        Newspaper newspaper = new Newspaper("Kazakhstan", "2025-11-06");

        Library lib = new Library();
        lib.add(book);
        lib.add(book1);
        lib.add(magazine);
        lib.add(magazine1);
        lib.add(newspaper);

        System.out.println("Information about Library Items");
        lib.acceptAll(new InformationVisitor());

        System.out.println("\n Possibility to borrow");
        lib.acceptAll(new BorrowingVisitor());

        System.out.println("\n Late days - 3");
        lib.acceptAll(new LateFeeVisitor(3));
    }
}
