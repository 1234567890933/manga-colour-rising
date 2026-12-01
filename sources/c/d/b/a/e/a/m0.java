package c.d.b.a.e.a;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0 f5948b;

    public m0(l0 l0Var) {
        String strC;
        this.f5948b = l0Var;
        try {
            strC = l0Var.c();
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
            strC = null;
        }
        this.f5947a = strC;
    }

    public final String toString() {
        return this.f5947a;
    }
}
