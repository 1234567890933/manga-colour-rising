package c.d.b.a.e.a;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class u41 implements o81 {
    public static final Object g = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i20 f7622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final gh1 f7623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final mg1 f7624e;
    public final c.d.b.a.a.v.b.v0 f = c.d.b.a.a.v.u.B.g.e();

    public u41(String str, String str2, i20 i20Var, gh1 gh1Var, mg1 mg1Var) {
        this.f7620a = str;
        this.f7621b = str2;
        this.f7622c = i20Var;
        this.f7623d = gh1Var;
        this.f7624e = mg1Var;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1 zza() {
        final Bundle bundle = new Bundle();
        if (((Boolean) ct2.j.f.a(w2.h3)).booleanValue()) {
            this.f7622c.a(this.f7624e.f6045d);
            bundle.putAll(this.f7623d.a());
        }
        return hu0.a(new n81(this, bundle) { // from class: c.d.b.a.e.a.t41

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final u41 f7408a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Bundle f7409b;

            {
                this.f7408a = this;
                this.f7409b = bundle;
            }

            @Override // c.d.b.a.e.a.n81
            public final void c(Object obj) {
                u41 u41Var = this.f7408a;
                Bundle bundle2 = this.f7409b;
                Bundle bundle3 = (Bundle) obj;
                Objects.requireNonNull(u41Var);
                o2<Boolean> o2Var = w2.h3;
                ct2 ct2Var = ct2.j;
                if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                    bundle3.putBundle("quality_signals", bundle2);
                } else {
                    if (((Boolean) ct2Var.f.a(w2.g3)).booleanValue()) {
                        synchronized (u41.g) {
                            u41Var.f7622c.a(u41Var.f7624e.f6045d);
                            bundle3.putBundle("quality_signals", u41Var.f7623d.a());
                        }
                    } else {
                        u41Var.f7622c.a(u41Var.f7624e.f6045d);
                        bundle3.putBundle("quality_signals", u41Var.f7623d.a());
                    }
                }
                bundle3.putString("seq_num", u41Var.f7620a);
                bundle3.putString("session_id", u41Var.f.C() ? "" : u41Var.f7621b);
            }
        });
    }
}
