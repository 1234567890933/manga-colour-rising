package c.d.b.a.e.a;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class fk {
    public static fk j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.d.b.a.b.k.b f4574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Context> f4575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<c.d.b.a.a.v.b.v0> f4576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<yk> f4577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w92<zj> f4578e;
    public final w92<c.d.b.a.b.k.b> f;
    public final w92<bk> g;
    public final w92<dk> h;
    public final w92<cl> i;

    public fk(Context context, c.d.b.a.b.k.b bVar, c.d.b.a.a.v.b.v0 v0Var, yk ykVar) {
        this.f4574a = bVar;
        Objects.requireNonNull(context, "instance cannot be null");
        r92 r92Var = new r92(context);
        this.f4575b = r92Var;
        Objects.requireNonNull(v0Var, "instance cannot be null");
        r92 r92Var2 = new r92(v0Var);
        this.f4576c = r92Var2;
        Objects.requireNonNull(ykVar, "instance cannot be null");
        r92 r92Var3 = new r92(ykVar);
        this.f4577d = r92Var3;
        w92<zj> akVar = new ak(r92Var, r92Var2, r92Var3);
        Object obj = p92.f6633c;
        this.f4578e = akVar instanceof p92 ? akVar : new p92(akVar);
        Objects.requireNonNull(bVar, "instance cannot be null");
        r92 r92Var4 = new r92(bVar);
        this.f = r92Var4;
        w92<bk> ckVar = new ck(r92Var4, r92Var2, r92Var3);
        ckVar = ckVar instanceof p92 ? ckVar : new p92(ckVar);
        this.g = ckVar;
        ek ekVar = new ek(r92Var4, ckVar);
        this.h = ekVar;
        w92<cl> dlVar = new dl(r92Var, ekVar);
        this.i = dlVar instanceof p92 ? dlVar : new p92(dlVar);
    }

    public static synchronized fk b(Context context) {
        try {
            fk fkVar = j;
            if (fkVar != null) {
                return fkVar;
            }
            Context applicationContext = context.getApplicationContext();
            w2.a(applicationContext);
            c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
            c.d.b.a.a.v.b.y0 y0Var = (c.d.b.a.a.v.b.y0) uVar.g.e();
            y0Var.c(applicationContext);
            Objects.requireNonNull(applicationContext);
            c.d.b.a.b.k.b bVar = uVar.j;
            Objects.requireNonNull(bVar);
            yk ykVar = uVar.x;
            wh1.T0(applicationContext, Context.class);
            wh1.T0(bVar, c.d.b.a.b.k.b.class);
            wh1.T0(y0Var, c.d.b.a.a.v.b.v0.class);
            wh1.T0(ykVar, yk.class);
            fk fkVar2 = new fk(applicationContext, bVar, y0Var, ykVar);
            j = fkVar2;
            zj zjVarA = fkVar2.f4578e.a();
            zjVarA.f8769b.registerOnSharedPreferenceChangeListener(zjVarA);
            zjVarA.onSharedPreferenceChanged(zjVarA.f8769b, "IABTCF_PurposeConsents");
            j.a().f4123b.b();
            final cl clVarA = j.i.a();
            o2<Boolean> o2Var = w2.i0;
            ct2 ct2Var = ct2.j;
            if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                final HashMap map = new HashMap();
                try {
                    JSONObject jSONObject = new JSONObject((String) ct2Var.f.a(w2.j0));
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        HashSet hashSet = new HashSet();
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                String strOptString = jSONArrayOptJSONArray.optString(i);
                                if (strOptString != null) {
                                    hashSet.add(strOptString);
                                }
                            }
                            map.put(next, hashSet);
                        }
                    }
                    Iterator it = map.keySet().iterator();
                    while (it.hasNext()) {
                        clVarA.a((String) it.next());
                    }
                    bl blVar = new bl(clVarA, map) { // from class: c.d.b.a.e.a.zk

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final cl f8775a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final Map f8776b;

                        {
                            this.f8775a = clVarA;
                            this.f8776b = map;
                        }

                        @Override // c.d.b.a.e.a.bl
                        public final void a(SharedPreferences sharedPreferences, String str, String str2) {
                            cl clVar = this.f8775a;
                            Map map2 = this.f8776b;
                            Objects.requireNonNull(clVar);
                            if (map2.containsKey(str) && ((Set) map2.get(str)).contains(str2)) {
                                dk dkVar = clVar.f3919d;
                                dkVar.f4123b.a(-1, dkVar.f4122a.a());
                            }
                        }
                    };
                    synchronized (clVarA) {
                        clVarA.f3917b.add(blVar);
                    }
                } catch (JSONException e2) {
                    b.v.c.k1("Failed to parse listening list", e2);
                }
            }
            return j;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final dk a() {
        return new dk(this.f4574a, this.g.a());
    }
}
