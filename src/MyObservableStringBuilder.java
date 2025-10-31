import java.util.ArrayList;
import java.util.List;

public class MyObservableStringBuilder {
    private final StringBuilder sb = new StringBuilder();
    private final List<SBObserver> observers = new ArrayList<>();

    public void addObserver(SBObserver o) { observers.add(o); }
    public void removeObserver(SBObserver o) { observers.remove(o); }

    private void notifyAllObservers() {
        String v = sb.toString();
        for (SBObserver o : observers) o.onChange(v);
    }

    public MyObservableStringBuilder append(String s) { sb.append(s); notifyAllObservers(); return this; }
    public MyObservableStringBuilder insert(int off, String s) { sb.insert(off, s); notifyAllObservers(); return this; }
    public MyObservableStringBuilder delete(int start, int end) { sb.delete(start, end); notifyAllObservers(); return this; }
    public MyObservableStringBuilder replace(int s, int e, String str) { sb.replace(s, e, str); notifyAllObservers(); return this; }

    @Override public String toString() { return sb.toString(); }
}
