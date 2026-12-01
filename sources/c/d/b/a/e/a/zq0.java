package c.d.b.a.e.a;

import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public final class zq0 implements us1<hg1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ar0 f8823a;

    public zq0(ar0 ar0Var) {
        this.f8823a = ar0Var;
    }

    @Override // c.d.b.a.e.a.us1
    public final void a(Throwable th) {
        if (((Boolean) ct2.j.f.a(w2.I3)).booleanValue()) {
            Matcher matcher = ar0.f.matcher(th.getMessage());
            if (matcher.matches()) {
                String strGroup = matcher.group(1);
                yt0 yt0Var = this.f8823a.f3566e;
                int i = Integer.parseInt(strGroup);
                synchronized (yt0Var.f8635e) {
                    yt0Var.f8631a = i;
                }
            }
        }
    }

    @Override // c.d.b.a.e.a.us1
    public final void b(hg1 hg1Var) {
        hg1 hg1Var2 = hg1Var;
        if (((Boolean) ct2.j.f.a(w2.I3)).booleanValue()) {
            yt0 yt0Var = this.f8823a.f3566e;
            int i = hg1Var2.f4989b.f4770b.f8749e;
            synchronized (yt0Var.f8635e) {
                yt0Var.f8631a = i;
            }
            yt0 yt0Var2 = this.f8823a.f3566e;
            long j = hg1Var2.f4989b.f4770b.f;
            synchronized (yt0Var2.f) {
                yt0Var2.f8632b = j;
            }
        }
    }
}
