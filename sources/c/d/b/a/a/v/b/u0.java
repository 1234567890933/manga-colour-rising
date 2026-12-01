package c.d.b.a.a.v.b;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import c.d.b.a.e.a.am;
import c.d.b.a.e.a.ih;
import c.d.b.a.e.a.n4;
import c.d.b.a.e.a.op1;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends op1 {
    public u0(Looper looper) {
        super(looper);
    }

    @Override // c.d.b.a.e.a.op1
    public final void a(Message message) {
        try {
            super.a(message);
        } catch (Throwable th) {
            g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
            Context context = c.d.b.a.a.v.u.B.g.f3527e;
            if (context != null) {
                try {
                    if (n4.f6188b.d().booleanValue()) {
                        c.d.b.a.b.k.c.a(context, th);
                    }
                } catch (IllegalStateException unused) {
                }
            }
            throw th;
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            super.handleMessage(message);
        } catch (Exception e2) {
            am amVar = c.d.b.a.a.v.u.B.g;
            ih.c(amVar.f3527e, amVar.f).a(e2, "AdMobHandler.handleMessage");
        }
    }
}
