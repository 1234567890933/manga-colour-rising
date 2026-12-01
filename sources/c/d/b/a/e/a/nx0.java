package c.d.b.a.e.a;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class nx0 implements lc0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wf1 f6364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ue f6365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i50 f6367d = null;

    public nx0(wf1 wf1Var, ue ueVar, boolean z) {
        this.f6364a = wf1Var;
        this.f6365b = ueVar;
        this.f6366c = z;
    }

    @Override // c.d.b.a.e.a.lc0
    public final void a(boolean z, Context context) throws kc0 {
        try {
            if (!(this.f6366c ? this.f6365b.B2(new c.d.b.a.c.b(context)) : this.f6365b.P0(new c.d.b.a.c.b(context)))) {
                throw new kc0();
            }
            if (this.f6367d == null) {
                return;
            }
            if (((Boolean) ct2.j.f.a(w2.U0)).booleanValue() || this.f6364a.S != 2) {
                return;
            }
            this.f6367d.zza();
        } catch (Throwable th) {
            throw new kc0(th);
        }
    }
}
