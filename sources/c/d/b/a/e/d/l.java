package c.d.b.a.e.d;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class l extends g.a {
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Bundle h;
    public final /* synthetic */ g i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(g gVar, String str, String str2, Bundle bundle) {
        super(true);
        this.i = gVar;
        this.f = str;
        this.g = str2;
        this.h = bundle;
    }

    @Override // c.d.b.a.e.d.g.a
    public final void a() {
        this.i.h.clearConditionalUserProperty(this.f, this.g, this.h);
    }
}
