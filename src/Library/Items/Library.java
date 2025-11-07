package Library.Items;

import Library.Visitors.LibraryVisitor;
import java.util.List;
import java.util.ArrayList;

public class Library {
    private final List<LibraryItem> items = new ArrayList<>();

    public void add(LibraryItem item) {
        items.add(item);
    }

    public List<LibraryItem> items() {
        return List.copyOf(items);
    }

    public void acceptAll(LibraryVisitor visitor) {
        for (LibraryItem i : items) i.accept(visitor);
    }
}
