package c.d.b.a.e.a;

import android.os.Bundle;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class r41 implements o81<n81<Bundle>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f7009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final am f7010b;

    public r41(Executor executor, am amVar) {
        this.f7009a = executor;
        this.f7010b = amVar;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<n81<Bundle>> zza() {
        return ((Boolean) ct2.j.f.a(w2.u1)).booleanValue() ? hu0.a(null) : hu0.t(this.f7010b.f(), p41.f6605a, this.f7009a);
    }
}
