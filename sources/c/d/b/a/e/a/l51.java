package c.d.b.a.e.a;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class l51 implements o81<m51> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f5771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final al0 f5772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mg1 f5774d;

    public l51(dt1 dt1Var, al0 al0Var, mg1 mg1Var, String str) {
        this.f5771a = dt1Var;
        this.f5772b = al0Var;
        this.f5774d = mg1Var;
        this.f5773c = str;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<m51> zza() {
        return this.f5771a.d(new Callable(this) { // from class: c.d.b.a.e.a.k51

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final l51 f5559a;

            {
                this.f5559a = this;
            }

            /* JADX WARN: Code duplicated, block: B:21:0x0052  */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                JSONObject jSONObject;
                l51 l51Var = this.f5559a;
                al0 al0Var = l51Var.f5772b;
                String str = l51Var.f5774d.f;
                String str2 = l51Var.f5773c;
                Objects.requireNonNull(al0Var);
                o2<Boolean> o2Var = w2.V1;
                ct2 ct2Var = ct2.j;
                if (!((Boolean) ct2Var.f.a(o2Var)).booleanValue() || str == null || str2 == null) {
                    jSONObject = null;
                } else {
                    if (!al0Var.f3518d) {
                        al0Var.a();
                    }
                    Map<String, JSONObject> map = al0Var.f3515a.get(str2);
                    if (map != null) {
                        jSONObject = map.get(str);
                        if (jSONObject == null) {
                            String strR0 = b.v.c.r0(al0Var.f3519e, str, str2);
                            if (strR0 == null) {
                                jSONObject = null;
                            } else {
                                jSONObject = map.get(strR0);
                            }
                        }
                    } else {
                        jSONObject = null;
                    }
                }
                al0 al0Var2 = l51Var.f5772b;
                Objects.requireNonNull(al0Var2);
                return new m51(jSONObject, ((Boolean) ct2Var.f.a(w2.W1)).booleanValue() ? al0Var2.f3516b : null);
            }
        });
    }
}
