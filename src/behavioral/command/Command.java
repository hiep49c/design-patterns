package behavioral.command;

/** Command Interface - Mọi command đều có execute và undo */
public interface Command {
    void execute();
    void undo();
    String getDescription();
}
