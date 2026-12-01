package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.DeadObjectException;

/* JADX INFO: loaded from: classes.dex */
public final class j9 implements c.d.b.a.b.i.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dn f5341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l9 f5342b;

    public j9(l9 l9Var, dn dnVar) {
        this.f5342b = l9Var;
        this.f5341a = dnVar;
    }

    @Override // c.d.b.a.b.i.b.a
    public final void a(int i) {
        this.f5341a.b(new RuntimeException(c.a.a.a.a.o(34, "onConnectionSuspended: ", i)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.b.i.b.a
    public final void c(Bundle bundle) {
        try {
            this.f5341a.a((e9) this.f5342b.f5788a.f());
        } catch (DeadObjectException e2) {
            this.f5341a.b(e2);
        }
    }
}
