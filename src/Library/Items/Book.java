package Library.Items;

import Library.Visitors.LibraryVisitor;

public class Book implements LibraryItem{
    private final String title;
    private final String author;
    private final int pages;
    private final boolean referenceOnly;

    public Book(String title, String author, int pages, boolean referenceOnly ) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.referenceOnly = referenceOnly;
    }

    @Override
    public String title() { return title;}
    public String author() { return author;}
    public int pages() { return pages;}
    public boolean referenceOnly() { return referenceOnly; }

    @Override
    public void accept(LibraryVisitor visitor) {
        visitor.visit(this);
    }
}
