package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class z extends g.a {
    public final /* synthetic */ String f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ g h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(g gVar, String str, Object obj) {
        super(false);
        this.h = gVar;
        this.f = str;
        this.g = obj;
    }

    @Override // c.d.b.a.e.d.g.a
    public final void a() {
        this.h.h.logHealthData(5, this.f, new c.d.b.a.c.b(this.g), new c.d.b.a.c.b(null), new c.d.b.a.c.b(null));
    }
}
