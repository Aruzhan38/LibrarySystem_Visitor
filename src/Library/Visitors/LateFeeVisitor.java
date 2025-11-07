package Library.Visitors;

import Library.Items.*;

public final class LateFeeVisitor implements LibraryVisitor {

    private final int lateDays;

    public LateFeeVisitor(int lateDays) {
        if (lateDays < 0) {
            throw new IllegalArgumentException("Days late cannot be negative");
        }
        this.lateDays = lateDays;
    }

    @Override
    public void visit(Book book) {
        int fee;
        if (book.referenceOnly()) { fee = 0;
        } else { fee = lateDays * 30; }
        System.out.println("Book: " + book.title());
        System.out.println("  Late fee: " + fee + "₸");
        System.out.println();
    }

    @Override
    public void visit(Magazine magazine) {
        int fee;
        if (magazine.latestIssueOnly()) { fee = 0;
        } else { fee = lateDays * 30; }

        System.out.println("Magazine: " + magazine.title());
        System.out.println("  Late fee: " + fee + "₸");
        System.out.println();
    }

    @Override
    public void visit(Newspaper newspaper) {
        System.out.println("Newspaper: " + newspaper.title());
        System.out.println("  Late fee: 0₸ (not borrowable)");
        System.out.println();
    }
}

