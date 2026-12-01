package c.d.b.a.f.b;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class w8 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m9 f9808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f9809c;

    public w8(m9 m9Var, Runnable runnable) {
        this.f9808b = m9Var;
        this.f9809c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9808b.R();
        m9 m9Var = this.f9808b;
        Runnable runnable = this.f9809c;
        m9Var.U();
        if (m9Var.n == null) {
            m9Var.n = new ArrayList();
        }
        m9Var.n.add(runnable);
        this.f9808b.Q();
    }
}
