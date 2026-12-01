package c.d.b.a.e.a;

import java.util.HashMap;
import java.util.Map;
import javax.annotation.concurrent.GuardedBy;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class jz0 implements jv0<zg1, fx0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("this")
    public final Map<String, kv0<zg1, fx0>> f5507a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final uk0 f5508b;

    public jz0(uk0 uk0Var) {
        this.f5508b = uk0Var;
    }

    @Override // c.d.b.a.e.a.jv0
    public final kv0<zg1, fx0> a(String str, JSONObject jSONObject) {
        kv0<zg1, fx0> kv0Var;
        synchronized (this) {
            kv0Var = this.f5507a.get(str);
            if (kv0Var == null) {
                kv0Var = new kv0<>(this.f5508b.a(str, jSONObject), new fx0(), str);
                this.f5507a.put(str, kv0Var);
            }
        }
        return kv0Var;
    }
}
