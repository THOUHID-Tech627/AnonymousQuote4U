package board;

public class Comment {
    private final String targetStudent;
    private final String anonymousId;
    private final String text;

    public Comment(String targetStudent, String anonymousId, String text) {
        this.targetStudent = targetStudent;
        this.anonymousId = anonymousId;
        this.text = text;
    }

    public String getTargetStudent() {
        return targetStudent;
    }

    public String getAnonymousId() {
        return anonymousId;
    }

    public String getText() {
        return text;
    }

    public String toString() {
    	return  getTargetStudent() + " ar jonno kichu kotah: " + getText();
    }
}