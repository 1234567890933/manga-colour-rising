package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class g8 implements f8<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kp0 f4723a;

    public g8(kp0 kp0Var) {
        b.v.c.h(kp0Var, "The Inspector Manager must not be null");
        this.f4723a = kp0Var;
    }

    @Override // c.d.b.a.e.a.f8
    public final void a(Object obj, Map<String, String> map) {
        if (map == null || !map.containsKey("extras")) {
            return;
        }
        long j = Long.MAX_VALUE;
        if (map.containsKey("expires")) {
            try {
                j = Long.parseLong(map.get("expires"));
            } catch (NumberFormatException unused) {
            }
        }
        kp0 kp0Var = this.f4723a;
        String str = map.get("extras");
        synchronized (kp0Var) {
            kp0Var.h = str;
            kp0Var.i = j;
            kp0Var.j();
        }
    }
}
