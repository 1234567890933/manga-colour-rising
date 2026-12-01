package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class d5 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ na f9356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ba f9357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f9358d;

    public d5(b5 b5Var, na naVar, ba baVar) {
        this.f9358d = b5Var;
        this.f9356b = naVar;
        this.f9357c = baVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        this.f9358d.f9305b.R();
        if (this.f9356b.f9630d.t() == null) {
            this.f9358d.f9305b.F(this.f9356b, this.f9357c);
        } else {
            this.f9358d.f9305b.q(this.f9356b, this.f9357c);
        }
    }
}
