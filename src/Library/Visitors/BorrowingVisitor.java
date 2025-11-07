package Library.Visitors;

import Library.Items.*;

public final class BorrowingVisitor implements LibraryVisitor {

    @Override
    public void visit(Book book) {
        if (book.referenceOnly()) {
            System.out.println("Book: " + book.title());
            System.out.println(" Borrowing not allowed!!!!");
        } else {
            System.out.println("Book: " + book.title());
            System.out.println(" You can borrow. Borrow period is 14 days.");
        }
        System.out.println();
    }

    @Override
    public void visit(Magazine magazine) {
        System.out.println("Magazine: " + magazine.title());
        if (magazine.latestIssueOnly()) {
            System.out.println(" You can read magazine only in reading room!!!!!!");
        } else {
            System.out.println(" You can borrow. Borrow period is 7 days.");
        }
        System.out.println();
    }

    @Override
    public void visit(Newspaper newspaper) {
        System.out.println("Newspaper: " + newspaper.title());
        System.out.println(" You can read newspapers only in reading room!!!!!");
        System.out.println();
    }
}
