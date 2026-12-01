package c.d.b.a.e.a;

import android.content.ComponentName;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class x92 extends b.d.a.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<q3> f8328a;

    public x92(q3 q3Var, byte[] bArr) {
        this.f8328a = new WeakReference<>(q3Var);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        q3 q3Var = this.f8328a.get();
        if (q3Var != null) {
            q3Var.f6802b = null;
            q3Var.f6801a = null;
        }
    }
}
