package c.d.b.a.e.a;

import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
public final class jj0 implements t8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y50 f5420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wi f5421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5423e;

    public jj0(y50 y50Var, wf1 wf1Var) {
        this.f5420b = y50Var;
        this.f5421c = wf1Var.l;
        this.f5422d = wf1Var.j;
        this.f5423e = wf1Var.k;
    }

    @Override // c.d.b.a.e.a.t8
    public final void b() {
        this.f5420b.K0(x50.f8306a);
    }

    @Override // c.d.b.a.e.a.t8
    @ParametersAreNonnullByDefault
    public final void r0(wi wiVar) {
        int i;
        String str;
        wi wiVar2 = this.f5421c;
        if (wiVar2 != null) {
            wiVar = wiVar2;
        }
        if (wiVar != null) {
            str = wiVar.f8161b;
            i = wiVar.f8162c;
        } else {
            i = 1;
            str = "";
        }
        final ki kiVar = new ki(str, i);
        y50 y50Var = this.f5420b;
        final String str2 = this.f5422d;
        final String str3 = this.f5423e;
        y50Var.K0(new p80(kiVar, str2, str3) { // from class: c.d.b.a.e.a.v50

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final mi f7861a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f7862b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f7863c;

            {
                this.f7861a = kiVar;
                this.f7862b = str2;
                this.f7863c = str3;
            }

            @Override // c.d.b.a.e.a.p80
            public final void a(Object obj) {
                ((r40) obj).y(this.f7861a, this.f7862b, this.f7863c);
            }
        });
    }

    @Override // c.d.b.a.e.a.t8
    public final void zza() {
        this.f5420b.K0(u50.f7628a);
    }
}
