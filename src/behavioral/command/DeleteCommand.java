package behavioral.command;

/** Concrete Command - Xóa văn bản */
public class DeleteCommand implements Command {
    private final TextEditor editor;
    private final int position;
    private final int length;
    private String deletedText; // Lưu lại để undo

    public DeleteCommand(TextEditor editor, int position, int length) {
        this.editor = editor;
        this.position = position;
        this.length = length;
    }

    @Override
    public void execute() {
        // Lưu text trước khi xóa (để undo)
        deletedText = editor.getContent().substring(position, position + length);
        editor.deleteText(position, length);
    }

    /** Undo: chèn lại đoạn text đã xóa */
    @Override
    public void undo() {
        editor.insertText(position, deletedText);
    }

    @Override
    public String getDescription() {
        return "Xóa " + length + " ký tự";
    }
}
