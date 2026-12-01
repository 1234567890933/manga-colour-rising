package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class t5 extends u5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9732b;

    public t5(w4 w4Var) {
        super(w4Var);
        this.f9757a.E++;
    }

    public void h() {
    }

    public final boolean i() {
        return this.f9732b;
    }

    public final void j() {
        if (!i()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void p() {
        if (this.f9732b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (r()) {
            return;
        }
        this.f9757a.F.incrementAndGet();
        this.f9732b = true;
    }

    public final void q() {
        if (this.f9732b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        h();
        this.f9757a.F.incrementAndGet();
        this.f9732b = true;
    }

    public abstract boolean r();
}
