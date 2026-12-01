package c.d.b.a.b.i;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class y extends l {
    public final /* synthetic */ b g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(b bVar, int i) {
        super(bVar, i, null);
        this.g = bVar;
    }

    @Override // c.d.b.a.b.i.l
    public final boolean d() {
        ((b.d) this.g.i).a(c.d.b.a.b.b.f);
        return true;
    }

    @Override // c.d.b.a.b.i.l
    public final void e(c.d.b.a.b.b bVar) {
        Objects.requireNonNull(this.g);
        ((b.d) this.g.i).a(bVar);
        Objects.requireNonNull(this.g);
        System.currentTimeMillis();
    }
}
