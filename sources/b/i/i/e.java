package b.i.i;

/* JADX INFO: loaded from: classes.dex */
public class e<T> extends d<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1498c;

    public e(int i) {
        super(i);
        this.f1498c = new Object();
    }

    @Override // b.i.i.d, b.i.i.c
    public boolean a(T t) {
        boolean zA;
        synchronized (this.f1498c) {
            zA = super.a(t);
        }
        return zA;
    }

    @Override // b.i.i.d, b.i.i.c
    public T b() {
        T t;
        synchronized (this.f1498c) {
            t = (T) super.b();
        }
        return t;
    }
}
