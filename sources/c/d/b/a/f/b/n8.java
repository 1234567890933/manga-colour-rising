package c.d.b.a.f.b;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class n8 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k3 f9625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m8 f9626c;

    public n8(m8 m8Var, k3 k3Var) {
        this.f9626c = m8Var;
        this.f9625b = k3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f9626c) {
            this.f9626c.f9599a = false;
            if (!this.f9626c.f9601c.B()) {
                this.f9626c.f9601c.l().m.a("Connected to remote service");
                s7 s7Var = this.f9626c.f9601c;
                k3 k3Var = this.f9625b;
                s7Var.b();
                Objects.requireNonNull(k3Var, "null reference");
                s7Var.f9721d = k3Var;
                s7Var.F();
                s7Var.H();
            }
        }
    }
}
