package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class j5 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ba f9504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b5 f9505c;

    public j5(b5 b5Var, ba baVar) {
        this.f9505c = b5Var;
        this.f9504b = baVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        this.f9505c.f9305b.R();
        this.f9505c.f9305b.p(this.f9504b);
    }
}
