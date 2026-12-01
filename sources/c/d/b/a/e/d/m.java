package c.d.b.a.e.d;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public final class m extends g.a {
    public final /* synthetic */ Activity f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ g i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(g gVar, Activity activity, String str, String str2) {
        super(true);
        this.i = gVar;
        this.f = activity;
        this.g = str;
        this.h = str2;
    }

    @Override // c.d.b.a.e.d.g.a
    public final void a() {
        this.i.h.setCurrentScreen(new c.d.b.a.c.b(this.f), this.g, this.h, this.f8965b);
    }
}
