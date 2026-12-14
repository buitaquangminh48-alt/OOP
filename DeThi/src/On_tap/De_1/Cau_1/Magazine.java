package On_tap.De_1.Cau_1;

public class Magazine extends Document {

    private int issueNumber;

    public Magazine(String id, String name, String publisher, int issueNumber) {
        super(id, name, publisher);
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }

    @Override
    public String toString() {
        return "Magazine [issueNumber=" + issueNumber + ", getIssueNumber()=" + getIssueNumber() + ", getId()="
                + getId() + ", getName()=" + getName() + ", getPublisher()=" + getPublisher() + "]";
    }
}
