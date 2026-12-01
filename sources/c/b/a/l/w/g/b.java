package c.b.a.l.w.g;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c.b.a.k.a.InterfaceC0054a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.b.a.l.u.c0.d f2768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.b.a.l.u.c0.b f2769b;

    public b(c.b.a.l.u.c0.d dVar, c.b.a.l.u.c0.b bVar) {
        this.f2768a = dVar;
        this.f2769b = bVar;
    }

    public byte[] a(int i) {
        c.b.a.l.u.c0.b bVar = this.f2769b;
        return bVar == null ? new byte[i] : (byte[]) bVar.e(i, byte[].class);
    }
}
