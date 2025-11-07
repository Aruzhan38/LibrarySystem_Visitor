package Library.Items;

import Library.Visitors.LibraryVisitor;

public class Magazine implements LibraryItem {
    private final String title;
    private final int issueNum;
    private final boolean latestIssueOnly;

    public Magazine(String title, int issueNum, boolean latestIssueOnly ) {
        this.title = title;
        this.issueNum = issueNum;
        this.latestIssueOnly = latestIssueOnly;
    }

    @Override
    public String title() { return title;}
    public int issueNum() { return issueNum;}
    public boolean latestIssueOnly() { return latestIssueOnly; }

    @Override
    public void accept(LibraryVisitor visitor) {
        visitor.visit(this);
    }
}
