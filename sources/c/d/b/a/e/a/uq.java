package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class uq extends qq {
    public uq(so soVar) {
        super(soVar);
    }

    @Override // c.d.b.a.e.a.qq
    public final boolean i(String str) {
        String strB = im.b(str);
        so soVar = this.f6933d.get();
        if (soVar != null && strB != null) {
            soVar.u(strB, this);
        }
        b.v.c.t1("VideoStreamNoopCache is doing nothing.");
        p(str, strB, "noop", "Noop cache is a noop.");
        return false;
    }

    @Override // c.d.b.a.e.a.qq
    public final void o() {
    }
}
