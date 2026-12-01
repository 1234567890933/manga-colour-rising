package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class jc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final nb f5363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ct1<ob> f5364b;

    public jc(nb nbVar) {
        this.f5363a = nbVar;
    }

    public final void a() {
        if (this.f5364b == null) {
            final dn dnVar = new dn();
            this.f5364b = dnVar;
            this.f5363a.b(null).a(new hn(dnVar) { // from class: c.d.b.a.e.a.fc

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final dn f4524a;

                {
                    this.f4524a = dnVar;
                }

                @Override // c.d.b.a.e.a.hn
                public final void a(Object obj) {
                    this.f4524a.a((ob) obj);
                }
            }, new fn(dnVar) { // from class: c.d.b.a.e.a.gc

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final dn f4738a;

                {
                    this.f4738a = dnVar;
                }

                @Override // c.d.b.a.e.a.fn
                public final void zza() {
                    this.f4738a.b(new qb("Cannot get Javascript Engine"));
                }
            });
        }
    }
}
