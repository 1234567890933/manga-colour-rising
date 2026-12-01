package c.d.b.a.e.a;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class u71 implements o81<v71> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f7635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f7636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k11 f7637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f7638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final mg1 f7639e;
    public final f11 f;
    public final String g;

    public u71(dt1 dt1Var, ScheduledExecutorService scheduledExecutorService, String str, k11 k11Var, Context context, mg1 mg1Var, f11 f11Var) {
        this.f7635a = dt1Var;
        this.f7636b = scheduledExecutorService;
        this.g = str;
        this.f7637c = k11Var;
        this.f7638d = context;
        this.f7639e = mg1Var;
        this.f = f11Var;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<v71> zza() {
        return hu0.n(new hs1(this) { // from class: c.d.b.a.e.a.q71

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final u71 f6825a;

            {
                this.f6825a = this;
            }

            /* JADX WARN: Code duplicated, block: B:22:0x006e  */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Map] */
            /* JADX WARN: Type inference failed for: r1v2, types: [java.util.Map] */
            /* JADX WARN: Type inference failed for: r1v6, types: [java.util.HashMap] */
            @Override // c.d.b.a.e.a.hs1
            public final ct1 zza() {
                ?? EmptyMap;
                Map<String, List<m11>> map;
                final u71 u71Var = this.f6825a;
                k11 k11Var = u71Var.f7637c;
                String str = u71Var.g;
                String str2 = u71Var.f7639e.f;
                Objects.requireNonNull(k11Var);
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (map = k11Var.f5522b.get(str)) == null) {
                    EmptyMap = Collections.emptyMap();
                } else {
                    List<m11> list = map.get(str2);
                    if (list == null) {
                        list = map.get(b.v.c.r0(k11Var.f5524d, str2, str));
                    }
                    if (list == null) {
                        EmptyMap = Collections.emptyMap();
                    } else {
                        EmptyMap = new HashMap();
                        for (m11 m11Var : list) {
                            String str3 = m11Var.f5960a;
                            if (!EmptyMap.containsKey(str3)) {
                                EmptyMap.put(str3, new ArrayList());
                            }
                            ((List) EmptyMap.get(str3)).add(m11Var.f5961b);
                        }
                    }
                }
                final ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : EmptyMap.entrySet()) {
                    final String str4 = (String) entry.getKey();
                    final List list2 = (List) entry.getValue();
                    Bundle bundle = u71Var.f7639e.f6045d.n;
                    final Bundle bundle2 = bundle != null ? bundle.getBundle(str4) : null;
                    arrayList.add(hu0.p((qs1) hu0.r(qs1.x(hu0.n(new hs1(u71Var, str4, list2, bundle2) { // from class: c.d.b.a.e.a.r71

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final u71 f7022a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final String f7023b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final List f7024c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final Bundle f7025d;

                        {
                            this.f7022a = u71Var;
                            this.f7023b = str4;
                            this.f7024c = list2;
                            this.f7025d = bundle2;
                        }

                        @Override // c.d.b.a.e.a.hs1
                        public final ct1 zza() {
                            u71 u71Var2 = this.f7022a;
                            String str5 = this.f7023b;
                            List list3 = this.f7024c;
                            Bundle bundle3 = this.f7025d;
                            Objects.requireNonNull(u71Var2);
                            dn dnVar = new dn();
                            f11 f11Var = u71Var2.f;
                            Objects.requireNonNull(f11Var);
                            try {
                                f11Var.f4455a.put(str5, f11Var.f4456b.b(str5));
                            } catch (RemoteException e2) {
                                b.v.c.p1("Couldn't create RTB adapter : ", e2);
                            }
                            ue ueVarA = u71Var2.f.a(str5);
                            Objects.requireNonNull(ueVarA);
                            ueVarA.C2(new c.d.b.a.c.b(u71Var2.f7638d), u71Var2.g, bundle3, (Bundle) list3.get(0), u71Var2.f7639e.f6046e, new n11(str5, ueVarA, dnVar));
                            return dnVar;
                        }
                    }, u71Var.f7635a)), ((Long) ct2.j.f.a(w2.R0)).longValue(), TimeUnit.MILLISECONDS, u71Var.f7636b), Throwable.class, new tp1(str4) { // from class: c.d.b.a.e.a.s71

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final String f7224a;

                        {
                            this.f7224a = str4;
                        }

                        @Override // c.d.b.a.e.a.tp1
                        public final Object a(Object obj) {
                            String strValueOf = String.valueOf(this.f7224a);
                            b.v.c.n1(strValueOf.length() != 0 ? "Error calling adapter: ".concat(strValueOf) : new String("Error calling adapter: "));
                            return null;
                        }
                    }, u71Var.f7635a));
                }
                return hu0.v(arrayList).a(new Callable(arrayList) { // from class: c.d.b.a.e.a.t71

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final List f7422a;

                    {
                        this.f7422a = arrayList;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        List<ct1> list3 = this.f7422a;
                        JSONArray jSONArray = new JSONArray();
                        for (ct1 ct1Var : list3) {
                            if (((JSONObject) ct1Var.get()) != null) {
                                jSONArray.put(ct1Var.get());
                            }
                        }
                        if (jSONArray.length() == 0) {
                            return null;
                        }
                        return new v71(jSONArray.toString());
                    }
                }, u71Var.f7635a);
            }
        }, this.f7635a);
    }
}
