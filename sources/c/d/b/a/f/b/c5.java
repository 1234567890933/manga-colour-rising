package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class c5 extends b2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9334b;

    public c5(w4 w4Var) {
        super(w4Var);
        this.f9757a.E++;
    }

    public final void t() {
        if (!this.f9334b) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void u() {
        if (this.f9334b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (v()) {
            return;
        }
        this.f9757a.F.incrementAndGet();
        this.f9334b = true;
    }

    public abstract boolean v();
}
