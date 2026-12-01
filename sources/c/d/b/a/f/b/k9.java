package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class k9 extends u5 implements v5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m9 f9542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9543c;

    public k9(m9 m9Var) {
        super(m9Var.j);
        this.f9542b = m9Var;
        m9Var.o++;
    }

    public s9 h() {
        return this.f9542b.N();
    }

    public final void i() {
        if (!this.f9543c) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void j() {
        if (this.f9543c) {
            throw new IllegalStateException("Can't initialize twice");
        }
        p();
        this.f9542b.p++;
        this.f9543c = true;
    }

    public abstract boolean p();

    public g q() {
        return this.f9542b.K();
    }

    public r4 r() {
        return this.f9542b.H();
    }
}
