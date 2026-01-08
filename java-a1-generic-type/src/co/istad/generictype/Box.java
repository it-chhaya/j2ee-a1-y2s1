package co.istad.generictype;

public class Box<T, S> {
    private T content;
    private S secondaryContent;

    public T getContent() {
        return content;
    }

    public void setContent(T content) {
        this.content = content;
    }

    public S getSecondaryContent() {
        return secondaryContent;
    }

    public void setSecondaryContent(S secondaryContent) {
        this.secondaryContent = secondaryContent;
    }
}
