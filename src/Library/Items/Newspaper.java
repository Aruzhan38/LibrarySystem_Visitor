package Library.Items;

import Library.Visitors.LibraryVisitor;

public class Newspaper implements LibraryItem {
    private final String title;
    private final String date;

    public Newspaper(String title, String date ) {
        this.title = title;
        this.date = date;
    }

    @Override
    public String title() {
        return title;}
    public String date() {
        return date;}

    @Override
    public void accept(LibraryVisitor visitor) {
        visitor.visit(this);
    }
}
