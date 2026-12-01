package c.d.d.g;

/* JADX INFO: loaded from: classes.dex */
public class t<T> implements c.d.d.j.a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f10395c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f10396a = f10395c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile c.d.d.j.a<T> f10397b;

    public t(c.d.d.j.a<T> aVar) {
        this.f10397b = aVar;
    }

    @Override // c.d.d.j.a
    public T get() {
        T t = (T) this.f10396a;
        Object obj = f10395c;
        if (t == obj) {
            synchronized (this) {
                t = (T) this.f10396a;
                if (t == obj) {
                    t = this.f10397b.get();
                    this.f10396a = t;
                    this.f10397b = null;
                }
            }
        }
        return t;
    }
}
