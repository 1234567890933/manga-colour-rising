package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class k10 implements us1<x00> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ us1 f5519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l10 f5520b;

    public k10(l10 l10Var, us1 us1Var) {
        this.f5520b = l10Var;
        this.f5519a = us1Var;
    }

    @Override // c.d.b.a.e.a.us1
    public final void a(Throwable th) {
        zm.f8795e.execute(new Runnable(this.f5520b) { // from class: c.d.b.a.e.a.i10

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final l10 f5109b;

            {
                this.f5109b = l10Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f5109b.f5761d = false;
            }
        });
        this.f5519a.a(th);
    }

    @Override // c.d.b.a.e.a.us1
    public final /* bridge */ /* synthetic */ void b(x00 x00Var) {
        zm.f8795e.execute(new Runnable(this.f5520b) { // from class: c.d.b.a.e.a.i10

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final l10 f5109b;

            {
                this.f5109b = l10Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f5109b.f5761d = false;
            }
        });
        this.f5519a.b(x00Var);
    }
}
