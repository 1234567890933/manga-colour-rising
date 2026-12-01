package c.d.b.a.e.a;

import android.os.Bundle;
import c.d.b.a.e.a.a60;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class i01<AdT, AdapterT, ListenerT extends a60> implements hv0<AdT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jv0<AdapterT, ListenerT> f5102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final pv0<AdT, AdapterT, ListenerT> f5103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bk1 f5104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dt1 f5105d;

    public i01(bk1 bk1Var, dt1 dt1Var, jv0<AdapterT, ListenerT> jv0Var, pv0<AdT, AdapterT, ListenerT> pv0Var) {
        this.f5104c = bk1Var;
        this.f5105d = dt1Var;
        this.f5103b = pv0Var;
        this.f5102a = jv0Var;
    }

    public static final String c(String str, int i) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 31);
        sb.append("Error from: ");
        sb.append(str);
        sb.append(", code: ");
        sb.append(i);
        return sb.toString();
    }

    @Override // c.d.b.a.e.a.hv0
    public final boolean a(hg1 hg1Var, wf1 wf1Var) {
        return !wf1Var.s.isEmpty();
    }

    @Override // c.d.b.a.e.a.hv0
    public final ct1<AdT> b(final hg1 hg1Var, final wf1 wf1Var) {
        final kv0<AdapterT, ListenerT> kv0VarA;
        Iterator<String> it = wf1Var.s.iterator();
        while (true) {
            if (!it.hasNext()) {
                kv0VarA = null;
                break;
            }
            try {
                kv0VarA = this.f5102a.a(it.next(), wf1Var.u);
                break;
            } catch (qg1 unused) {
            }
        }
        if (kv0VarA == null) {
            return new xs1(new jy0());
        }
        dn dnVar = new dn();
        kv0VarA.f5731c.P1(new h01(this, kv0VarA, dnVar));
        if (wf1Var.H) {
            Bundle bundle = hg1Var.f4988a.f4324a.f6045d.n;
            Bundle bundle2 = bundle.getBundle(AdMobAdapter.class.getName());
            if (bundle2 == null) {
                bundle2 = new Bundle();
                bundle.putBundle(AdMobAdapter.class.getName(), bundle2);
            }
            bundle2.putBoolean("render_test_ad_label", true);
        }
        bk1 bk1Var = this.f5104c;
        sj1 sj1VarC1 = wh1.c1(new hj1(this, hg1Var, wf1Var, kv0VarA) { // from class: c.d.b.a.e.a.f01

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final i01 f4446a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final hg1 f4447b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final wf1 f4448c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final kv0 f4449d;

            {
                this.f4446a = this;
                this.f4447b = hg1Var;
                this.f4448c = wf1Var;
                this.f4449d = kv0VarA;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // c.d.b.a.e.a.hj1
            public final void zza() {
                i01 i01Var = this.f4446a;
                i01Var.f5103b.a(this.f4447b, this.f4448c, (kv0<AdapterT, ListenerT>) this.f4449d);
            }
        }, this.f5105d, vj1.ADAPTER_LOAD_AD_SYN, bk1Var);
        sj1 sj1VarC = sj1VarC1.f.a(vj1.ADAPTER_LOAD_AD_ACK, sj1VarC1.f()).c(dnVar);
        sj1 sj1VarA = sj1VarC.f.a(vj1.ADAPTER_WRAP_ADAPTER, sj1VarC.f());
        return sj1VarA.b(new nj1(new gj1(this, hg1Var, wf1Var, kv0VarA) { // from class: c.d.b.a.e.a.g01

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final i01 f4672a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final hg1 f4673b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final wf1 f4674c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final kv0 f4675d;

            {
                this.f4672a = this;
                this.f4673b = hg1Var;
                this.f4674c = wf1Var;
                this.f4675d = kv0VarA;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // c.d.b.a.e.a.gj1
            public final Object a(Object obj) {
                i01 i01Var = this.f4672a;
                return i01Var.f5103b.b(this.f4673b, this.f4674c, (kv0<AdapterT, ListenerT>) this.f4675d);
            }
        }), sj1VarA.f.f7504a).f();
    }
}
