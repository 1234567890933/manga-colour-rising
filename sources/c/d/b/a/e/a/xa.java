package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class xa implements f8<ob> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ mb f8329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ha f8330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ nb f8331c;

    public xa(nb nbVar, mb mbVar, ha haVar) {
        this.f8331c = nbVar;
        this.f8329a = mbVar;
        this.f8330b = haVar;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // c.d.b.a.e.a.f8
    public final void a(ob obVar, Map map) {
        synchronized (this.f8331c.f6222a) {
            if (this.f8329a.c() != -1 && this.f8329a.c() != 1) {
                this.f8331c.g = 0;
                ha haVar = this.f8330b;
                haVar.M0("/log", e8.h);
                haVar.M0("/result", e8.p);
                this.f8329a.f5678a.a((T) this.f8330b);
                this.f8331c.f = this.f8329a;
                b.v.c.w0("Successfully loaded JS Engine.");
            }
        }
    }
}
