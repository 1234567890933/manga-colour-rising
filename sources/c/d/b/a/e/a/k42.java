package c.d.b.a.e.a;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class k42 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile k42 f5555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile k42 f5556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k42 f5557d = new k42(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<j42, w42<?, ?>> f5558a;

    public k42() {
        this.f5558a = new HashMap();
    }

    public k42(boolean z) {
        this.f5558a = Collections.emptyMap();
    }

    public static k42 a() {
        k42 k42Var = f5555b;
        if (k42Var == null) {
            synchronized (k42.class) {
                k42Var = f5555b;
                if (k42Var == null) {
                    k42Var = f5557d;
                    f5555b = k42Var;
                }
            }
        }
        return k42Var;
    }

    public static k42 b() {
        k42 k42Var = f5556c;
        if (k42Var != null) {
            return k42Var;
        }
        synchronized (k42.class) {
            k42 k42Var2 = f5556c;
            if (k42Var2 != null) {
                return k42Var2;
            }
            k42 k42VarB = s42.b(k42.class);
            f5556c = k42VarB;
            return k42VarB;
        }
    }
}
