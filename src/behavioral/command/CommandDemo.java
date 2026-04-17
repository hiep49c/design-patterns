package behavioral.command;

/**
 * DEMO - Minh họa Command Pattern
 *
 * Chạy class này để thấy:
 * 1. Mỗi thao tác được đóng gói thành Command
 * 2. Undo từng bước quay lại trạng thái trước
 * 3. Redo khôi phục thao tác đã undo
 */
public class CommandDemo {

    public static void main(String[] args) {
        System.out.println("=== COMMAND PATTERN DEMO ===");
        System.out.println("Ví dụ: Text Editor với Undo/Redo\n");

        TextEditor editor = new TextEditor();
        EditorInvoker invoker = new EditorInvoker();

        // Thao tác 1: Chèn "Hello"
        System.out.println("--- Thao tác 1: Chèn 'Hello' ---");
        invoker.executeCommand(new InsertCommand(editor, 0, "Hello"));
        System.out.println("  Nội dung: \"" + editor.getContent() + "\"\n");

        // Thao tác 2: Chèn " World"
        System.out.println("--- Thao tác 2: Chèn ' World' ---");
        invoker.executeCommand(new InsertCommand(editor, 5, " World"));
        System.out.println("  Nội dung: \"" + editor.getContent() + "\"\n");

        // Thao tác 3: Chèn "!" ở cuối
        System.out.println("--- Thao tác 3: Chèn '!' ---");
        invoker.executeCommand(new InsertCommand(editor, 11, "!"));
        System.out.println("  Nội dung: \"" + editor.getContent() + "\"\n");

        // Undo lần 1: bỏ "!"
        System.out.println("--- Undo lần 1 ---");
        invoker.undo();
        System.out.println("  Nội dung: \"" + editor.getContent() + "\"\n");

        // Undo lần 2: bỏ " World"
        System.out.println("--- Undo lần 2 ---");
        invoker.undo();
        System.out.println("  Nội dung: \"" + editor.getContent() + "\"\n");

        // Redo: khôi phục " World"
        System.out.println("--- Redo ---");
        invoker.redo();
        System.out.println("  Nội dung: \"" + editor.getContent() + "\"\n");
    }
}
