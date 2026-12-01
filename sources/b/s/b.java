package b.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<T> extends j {
    public b(f fVar) {
        super(fVar);
    }

    public abstract void d(b.u.a.f.f fVar, T t);

    public final void e(T t) {
        b.u.a.f.f fVarA = a();
        try {
            d(fVarA, t);
            fVarA.f2116c.executeInsert();
            if (fVarA == this.f2060c) {
                this.f2058a.set(false);
            }
        } catch (Throwable th) {
            c(fVarA);
            throw th;
        }
    }
}
