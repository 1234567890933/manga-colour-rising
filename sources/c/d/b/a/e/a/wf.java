package c.d.b.a.e.a;

import android.graphics.drawable.Drawable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class wf extends c.d.b.a.a.y.b.AbstractC0079b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l5 f8140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable f8141b;

    public wf(l5 l5Var) {
        this.f8140a = l5Var;
        Drawable drawable = null;
        try {
            c.d.b.a.c.a aVarA = l5Var.a();
            if (aVarA != null) {
                drawable = (Drawable) c.d.b.a.c.b.J1(aVarA);
            }
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
        }
        this.f8141b = drawable;
        try {
            this.f8140a.b();
        } catch (RemoteException e3) {
            b.v.c.p1("", e3);
        }
        try {
            this.f8140a.e();
        } catch (RemoteException e4) {
            b.v.c.p1("", e4);
        }
        try {
            this.f8140a.c();
        } catch (RemoteException e5) {
            b.v.c.p1("", e5);
        }
        try {
            this.f8140a.d();
        } catch (RemoteException e6) {
            b.v.c.p1("", e6);
        }
    }
}
