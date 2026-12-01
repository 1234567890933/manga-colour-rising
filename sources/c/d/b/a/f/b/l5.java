package c.d.b.a.f.b;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class l5 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f9561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ba f9562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f9563d;

    public l5(b5 b5Var, p pVar, ba baVar) {
        this.f9563d = b5Var;
        this.f9561b = pVar;
        this.f9562c = baVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        o oVar;
        b5 b5Var = this.f9563d;
        p pVar = this.f9561b;
        Objects.requireNonNull(b5Var);
        boolean z = false;
        if ("_cmp".equals(pVar.f9649b) && (oVar = pVar.f9650c) != null && oVar.f9632b.size() != 0) {
            String string = pVar.f9650c.f9632b.getString("_cis");
            if ("referrer broadcast".equals(string) || "referrer API".equals(string)) {
                z = true;
            }
        }
        if (z) {
            b5Var.f9305b.l().l.b("Event has been filtered ", pVar.toString());
            pVar = new p("_cmpx", pVar.f9650c, pVar.f9651d, pVar.f9652e);
        }
        this.f9563d.f9305b.R();
        this.f9563d.f9305b.g(pVar, this.f9562c);
    }
}
