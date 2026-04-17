package behavioral.command;

/**
 * Receiver - Text Editor thực sự thực hiện các thao tác
 */
public class TextEditor {

    private final StringBuilder content = new StringBuilder();

    public void insertText(int position, String text) {
        content.insert(position, text);
        System.out.println("  [Editor] Chèn '" + text + "' tại vị trí " + position);
    }

    public void deleteText(int position, int length) {
        String deleted = content.substring(position, position + length);
        content.delete(position, position + length);
        System.out.println("  [Editor] Xóa '" + deleted + "' tại vị trí " + position);
    }

    public String getContent() {
        return content.toString();
    }

    public int getLength() {
        return content.length();
    }
}
