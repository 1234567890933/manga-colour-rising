package c.d.b.a.e.a;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class io0 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final uo0 f5239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s9 f5240c;

    public io0(uo0 uo0Var, s9 s9Var) {
        this.f5239b = uo0Var;
        this.f5240c = s9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        uo0 uo0Var = this.f5239b;
        try {
            this.f5240c.R1(uo0Var.b());
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
        }
    }
}
