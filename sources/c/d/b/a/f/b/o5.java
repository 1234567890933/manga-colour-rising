package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class o5 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f9639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f9641d;

    public o5(b5 b5Var, p pVar, String str) {
        this.f9641d = b5Var;
        this.f9639b = pVar;
        this.f9640c = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        this.f9641d.f9305b.R();
        this.f9641d.f9305b.h(this.f9639b, this.f9640c);
    }
}
