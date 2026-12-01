package c.d.b.a.e.a;

import java.util.ArrayList;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class k1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("InternalMobileAds.class")
    public static k1 f5517b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c.d.b.a.a.o f5518a = new c.d.b.a.a.o(-1, -1, null, new ArrayList());

    public k1() {
        new ArrayList();
    }

    public static k1 a() {
        k1 k1Var;
        synchronized (k1.class) {
            if (f5517b == null) {
                f5517b = new k1();
            }
            k1Var = f5517b;
        }
        return k1Var;
    }
}
