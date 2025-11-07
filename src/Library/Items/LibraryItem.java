package Library.Items;

import Library.Visitors.*;

public interface LibraryItem {
    void accept(LibraryVisitor visitor);
    String title();
}
