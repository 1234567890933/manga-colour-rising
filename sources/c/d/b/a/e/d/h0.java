package c.d.b.a.e.d;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends g.a {
    public final /* synthetic */ Activity f;
    public final /* synthetic */ ec g;
    public final /* synthetic */ g.b h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(g.b bVar, Activity activity, ec ecVar) {
        super(true);
        this.h = bVar;
        this.f = activity;
        this.g = ecVar;
    }

    @Override // c.d.b.a.e.d.g.a
    public final void a() {
        g.this.h.onActivitySaveInstanceState(new c.d.b.a.c.b(this.f), this.g, this.f8966c);
    }
}
