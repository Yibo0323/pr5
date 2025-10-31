import java.util.ArrayDeque;
import java.util.Deque;

public class MyStringBuilderUndo {
    private final StringBuilder sb = new StringBuilder();
    private final Deque<Runnable> undoStack = new ArrayDeque<>();

    public MyStringBuilderUndo append(String s) {
        sb.append(s);
        int len = s.length();
        undoStack.push(() -> sb.delete(sb.length() - len, sb.length()));
        return this;
    }

    public MyStringBuilderUndo insert(int offset, String s) {
        sb.insert(offset, s);
        int len = s.length();
        undoStack.push(() -> sb.delete(offset, offset + len));
        return this;
    }

    public MyStringBuilderUndo delete(int start, int end) {
        String removed = sb.substring(start, end);
        sb.delete(start, end);
        undoStack.push(() -> sb.insert(start, removed));
        return this;
    }

    public MyStringBuilderUndo replace(int start, int end, String s) {
        String prev = sb.substring(start, end);
        sb.replace(start, end, s);
        int sLen = s.length();
        undoStack.push(() -> { sb.delete(start, start + sLen); sb.insert(start, prev); });
        return this;
    }

    public void undo() {
        if (!undoStack.isEmpty()) undoStack.pop().run();
    }

    @Override public String toString() { return sb.toString(); }
}
