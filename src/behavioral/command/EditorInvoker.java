package behavioral.command;

import java.util.Stack;

/**
 * Invoker - Quản lý lịch sử command, hỗ trợ undo/redo
 */
public class EditorInvoker {

    private final Stack<Command> undoStack = new Stack<>();
    private final Stack<Command> redoStack = new Stack<>();

    /** Thực thi command và lưu vào lịch sử */
    public void executeCommand(Command command) {
        command.execute();
        undoStack.push(command);
        redoStack.clear(); // Xóa redo stack khi có thao tác mới
    }

    /** Undo thao tác gần nhất */
    public void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("  [Invoker] Không có gì để undo!");
            return;
        }
        Command command = undoStack.pop();
        System.out.println("  [Invoker] Undo: " + command.getDescription());
        command.undo();
        redoStack.push(command);
    }

    /** Redo thao tác đã undo */
    public void redo() {
        if (redoStack.isEmpty()) {
            System.out.println("  [Invoker] Không có gì để redo!");
            return;
        }
        Command command = redoStack.pop();
        System.out.println("  [Invoker] Redo: " + command.getDescription());
        command.execute();
        undoStack.push(command);
    }
}
