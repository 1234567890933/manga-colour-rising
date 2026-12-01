package c.d.b.a.e.a;

import android.content.Context;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ej0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.b.a.a.v.c f4337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f4338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final xm0 f4339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final mk1 f4340e;
    public final Executor f;
    public final ga2 g;
    public final tm h;
    public final uu0 j;
    public final el1 k;
    public ct1<ir> l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zi0 f4336a = new zi0();
    public final s8 i = new s8();

    public ej0(cj0 cj0Var) {
        this.f4338c = cj0Var.f3903c;
        this.f = cj0Var.g;
        this.g = cj0Var.h;
        this.h = cj0Var.i;
        this.f4337b = cj0Var.f3901a;
        this.j = cj0Var.f;
        this.k = cj0Var.j;
        this.f4339d = cj0Var.f3904d;
        this.f4340e = cj0Var.f3905e;
    }

    public final synchronized ct1<JSONObject> a(final String str, final JSONObject jSONObject) {
        ct1<ir> ct1Var = this.l;
        if (ct1Var == null) {
            return hu0.a(null);
        }
        return hu0.s(ct1Var, new is1(this, str, jSONObject) { // from class: c.d.b.a.e.a.si0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ej0 f7293a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f7294b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final JSONObject f7295c;

            {
                this.f7293a = this;
                this.f7294b = str;
                this.f7295c = jSONObject;
            }

            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) {
                ej0 ej0Var = this.f7293a;
                String str2 = this.f7294b;
                JSONObject jSONObject2 = this.f7295c;
                ir irVar = (ir) obj;
                s8 s8Var = ej0Var.i;
                Objects.requireNonNull(s8Var);
                dn dnVar = new dn();
                c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
                String string = UUID.randomUUID().toString();
                s8Var.b(string, new q8(dnVar));
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("id", string);
                    jSONObject3.put("args", jSONObject2);
                    irVar.t(str2, jSONObject3);
                } catch (Exception e2) {
                    dnVar.b(e2);
                }
                return dnVar;
            }
        }, this.f);
    }

    public final synchronized void b(String str, f8<Object> f8Var) {
        ct1<ir> ct1Var = this.l;
        if (ct1Var == null) {
            return;
        }
        ui0 ui0Var = new ui0(str, f8Var);
        ct1Var.d(new vs1(ct1Var, ui0Var), this.f);
    }

    public final synchronized void c(String str, f8<Object> f8Var) {
        ct1<ir> ct1Var = this.l;
        if (ct1Var == null) {
            return;
        }
        vi0 vi0Var = new vi0(str, f8Var);
        ct1Var.d(new vs1(ct1Var, vi0Var), this.f);
    }

    public final synchronized void d(String str, Map<String, ?> map) {
        ct1<ir> ct1Var = this.l;
        if (ct1Var == null) {
            return;
        }
        wi0 wi0Var = new wi0(map);
        ct1Var.d(new vs1(ct1Var, wi0Var), this.f);
    }
}
