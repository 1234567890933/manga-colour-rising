package c.d.b.a.e.d;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class h4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile h4 f8990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile h4 f8991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h4 f8992d = new h4(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<a, u4.f<?, ?>> f8993a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f8994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f8995b;

        public a(Object obj, int i) {
            this.f8994a = obj;
            this.f8995b = i;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f8994a == aVar.f8994a && this.f8995b == aVar.f8995b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f8994a) * 65535) + this.f8995b;
        }
    }

    public h4() {
        this.f8993a = new HashMap();
    }

    public h4(boolean z) {
        this.f8993a = Collections.emptyMap();
    }

    public static h4 a() {
        h4 h4Var = f8990b;
        if (h4Var == null) {
            synchronized (h4.class) {
                h4Var = f8990b;
                if (h4Var == null) {
                    h4Var = f8992d;
                    f8990b = h4Var;
                }
            }
        }
        return h4Var;
    }
}
