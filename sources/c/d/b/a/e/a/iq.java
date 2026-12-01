package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class iq extends c.d.b.a.a.v.b.z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final so f5248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qq f5249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f5251e;

    public iq(so soVar, qq qqVar, String str, String[] strArr) {
        this.f5248b = soVar;
        this.f5249c = qqVar;
        this.f5250d = str;
        this.f5251e = strArr;
        c.d.b.a.a.v.u.B.z.f5463b.add(this);
    }

    @Override // c.d.b.a.a.v.b.z
    public final void a() {
        try {
            this.f5249c.j(this.f5250d, this.f5251e);
        } finally {
            c.d.b.a.a.v.b.g1.i.post(new gq(this));
        }
    }
}
