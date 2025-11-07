package Library.Visitors;

import Library.Items.*;

public class InformationVisitor implements LibraryVisitor {
    @Override
    public void visit(Book book) {
        System.out.println("Book: " + book.title());
        System.out.println("  Author: " + book.author());
        System.out.println("  Pages: " + book.pages());
        if (book.referenceOnly()) {
            System.out.println(" Book cannot be borrowed only reference!!!!!!!!!!");
        }
        System.out.println();
    }

    @Override
    public void visit(Magazine magazine) {
        System.out.println("Magazine: " + magazine.title());
        System.out.println("  Issue number: " + magazine.issueNum());
        if (magazine.latestIssueOnly()) {
            System.out.println(" You can read this magazine(latest issue) in reading room.");
        }
        System.out.println();
    }

    @Override
    public void visit(Newspaper newspaper) {
        System.out.println("Newspaper: " + newspaper.title());
        System.out.println("  Date: " + newspaper.date());
        System.out.println();
    }
}
