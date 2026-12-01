package c.d.b.a.e.a;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class h92 extends k92 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Logger f4944a;

    public h92(String str) {
        this.f4944a = Logger.getLogger(str);
    }

    @Override // c.d.b.a.e.a.k92
    public final void a(String str) {
        this.f4944a.logp(Level.FINE, "com.googlecode.mp4parser.util.JuliLogger", "logDebug", str);
    }
}
