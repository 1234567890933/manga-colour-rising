package c.d.b.a.e.d;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends g.a {
    public final /* synthetic */ Activity f;
    public final /* synthetic */ g.b g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(g.b bVar, Activity activity) {
        super(true);
        this.g = bVar;
        this.f = activity;
    }

    @Override // c.d.b.a.e.d.g.a
    public final void a() {
        g.this.h.onActivityDestroyed(new c.d.b.a.c.b(this.f), this.f8966c);
    }
}
