package domain;

public class Pair<T, T1> {
    public T to;
    public T1 from;
    public T a;
    public T1 b;
    public Pair(T to, T1 from) {
        this.to = to;
        this.from = from;
        this.a = to;
        this.b = from;
    }

    public T getFirst() {
        return this.to;
    }
}
