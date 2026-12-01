package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class q5 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v9 f9676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ba f9677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f9678d;

    public q5(b5 b5Var, v9 v9Var, ba baVar) {
        this.f9678d = b5Var;
        this.f9676b = v9Var;
        this.f9677c = baVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        this.f9678d.f9305b.R();
        if (this.f9676b.t() == null) {
            this.f9678d.f9305b.D(this.f9676b, this.f9677c);
        } else {
            this.f9678d.f9305b.j(this.f9676b, this.f9677c);
        }
    }
}
