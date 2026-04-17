public class TextEditor {
    private String content = "";

    public void write(String text) {
        content += text;
    }

    public TextMemento save() {
        return new TextMemento(content);
    }

    public void restore(TextMemento memento) {
        content = memento.getContent();
    }

    public String getContent() {
        return content;
    }
}