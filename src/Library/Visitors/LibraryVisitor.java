package Library.Visitors;

import Library.Items.*;

public interface LibraryVisitor {
    void visit(Magazine magazine);
    void visit(Book book);
    void visit(Newspaper newspaper);
}
