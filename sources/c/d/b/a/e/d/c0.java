package c.d.b.a.e.d;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends g.a {
    public final /* synthetic */ Long f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ Bundle i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ g l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(g gVar, Long l, String str, String str2, Bundle bundle, boolean z, boolean z2) {
        super(true);
        this.l = gVar;
        this.f = l;
        this.g = str;
        this.h = str2;
        this.i = bundle;
        this.j = z;
        this.k = z2;
    }

    @Override // c.d.b.a.e.d.g.a
    public final void a() {
        Long l = this.f;
        this.l.h.logEvent(this.g, this.h, this.i, this.j, this.k, l == null ? this.f8965b : l.longValue());
    }
}
