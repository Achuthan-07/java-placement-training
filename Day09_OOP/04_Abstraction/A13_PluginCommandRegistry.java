import java.util.ArrayDeque;
import java.util.Deque;

public class A13_PluginCommandRegistry {
    interface Command {
        void execute();

        void undo();
    }

    static class TextBuffer {
        final StringBuilder text = new StringBuilder();
    }

    static class AppendCommand implements Command {
        private final TextBuffer buffer;
        private final String chunk;

        AppendCommand(TextBuffer buffer, String chunk) {
            this.buffer = buffer;
            this.chunk = chunk;
        }

        @Override
        public void execute() {
            buffer.text.append(chunk);
        }

        @Override
        public void undo() {
            int start = buffer.text.length() - chunk.length();
            buffer.text.delete(start, buffer.text.length());
        }
    }

    static class CommandManager {
        private final Deque<Command> history = new ArrayDeque<>();

        void run(Command cmd) {
            cmd.execute();
            history.push(cmd);
        }

        void undoLast() {
            if (!history.isEmpty()) {
                history.pop().undo();
            }
        }
    }

    public static void main(String[] args) {
        TextBuffer buf = new TextBuffer();
        CommandManager mgr = new CommandManager();

        mgr.run(new AppendCommand(buf, "Hello "));
        mgr.run(new AppendCommand(buf, "Java!"));
        System.out.println("After edits: " + buf.text);
        mgr.undoLast();
        System.out.println("After undo: " + buf.text);
    }
}
