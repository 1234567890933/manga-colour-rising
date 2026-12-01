package c.d.b.a.a.v.b;

import android.content.Context;
import c.d.b.a.e.a.pm;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class t0 extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f3123b;

    public t0(Context context) {
        this.f3123b = context;
    }

    @Override // c.d.b.a.a.v.b.z
    public final void a() {
        boolean zD;
        try {
            zD = c.d.b.a.a.u.a.d(this.f3123b);
        } catch (c.d.b.a.b.e | IOException | IllegalStateException e2) {
            b.v.c.p1("Fail to get isAdIdFakeForDebugLogging", e2);
            zD = false;
        }
        synchronized (pm.f6701b) {
            pm.f6702c = true;
            pm.f6703d = zD;
        }
        StringBuilder sb = new StringBuilder(43);
        sb.append("Update ad debug logging enablement as ");
        sb.append(zD);
        b.v.c.t1(sb.toString());
    }
}
