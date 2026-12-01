package c.d.b.a.e.a;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ro0 implements us1<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ uo0 f7145a;

    public ro0(uo0 uo0Var) {
        this.f7145a = uo0Var;
    }

    @Override // c.d.b.a.e.a.us1
    public final void a(Throwable th) {
        synchronized (this) {
            uo0 uo0Var = this.f7145a;
            uo0Var.f7757c = true;
            uo0Var.n.put("com.google.android.gms.ads.MobileAds", new m9("com.google.android.gms.ads.MobileAds", false, (int) (c.d.b.a.a.v.u.B.j.c() - this.f7145a.f7758d), "Internal Error."));
            this.f7145a.f7759e.b(new Exception());
        }
    }

    @Override // c.d.b.a.e.a.us1
    public final void b(@Nullable String str) {
        final String str2 = str;
        synchronized (this) {
            uo0 uo0Var = this.f7145a;
            uo0Var.f7757c = true;
            uo0Var.n.put("com.google.android.gms.ads.MobileAds", new m9("com.google.android.gms.ads.MobileAds", true, (int) (c.d.b.a.a.v.u.B.j.c() - this.f7145a.f7758d), ""));
            this.f7145a.i.execute(new Runnable(this, str2) { // from class: c.d.b.a.e.a.qo0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final ro0 f6924b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final String f6925c;

                {
                    this.f6924b = this;
                    this.f6925c = str2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    JSONObject jSONObject;
                    ro0 ro0Var = this.f6924b;
                    String str3 = this.f6925c;
                    uo0 uo0Var2 = ro0Var.f7145a;
                    try {
                        ArrayList arrayList = new ArrayList();
                        JSONObject jSONObject2 = new JSONObject(str3).getJSONObject("initializer_settings").getJSONObject("config");
                        Iterator<String> itKeys = jSONObject2.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            Object obj = new Object();
                            dn dnVar = new dn();
                            ct1 ct1VarR = hu0.r(dnVar, ((Long) ct2.j.f.a(w2.b1)).longValue(), TimeUnit.SECONDS, uo0Var2.k);
                            uo0Var2.l.a(next);
                            uo0Var2.o.K0(new q90(next));
                            long jC = c.d.b.a.a.v.u.B.j.c();
                            ct1VarR.d(new Runnable(uo0Var2, obj, dnVar, next, jC) { // from class: c.d.b.a.e.a.mo0

                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                public final uo0 f6099b;

                                /* JADX INFO: renamed from: c, reason: collision with root package name */
                                public final Object f6100c;

                                /* JADX INFO: renamed from: d, reason: collision with root package name */
                                public final dn f6101d;

                                /* JADX INFO: renamed from: e, reason: collision with root package name */
                                public final String f6102e;
                                public final long f;

                                {
                                    this.f6099b = uo0Var2;
                                    this.f6100c = obj;
                                    this.f6101d = dnVar;
                                    this.f6102e = next;
                                    this.f = jC;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    uo0 uo0Var3 = this.f6099b;
                                    Object obj2 = this.f6100c;
                                    dn dnVar2 = this.f6101d;
                                    String str4 = this.f6102e;
                                    long j = this.f;
                                    Objects.requireNonNull(uo0Var3);
                                    synchronized (obj2) {
                                        if (!dnVar2.isDone()) {
                                            uo0Var3.n.put(str4, new m9(str4, false, (int) (c.d.b.a.a.v.u.B.j.c() - j), "Timeout."));
                                            uo0Var3.l.c(str4, "timeout");
                                            uo0Var3.o.K0(new s90(str4, "timeout"));
                                            dnVar2.a(Boolean.FALSE);
                                        }
                                    }
                                }
                            }, uo0Var2.i);
                            arrayList.add(ct1VarR);
                            so0 so0Var = new so0(uo0Var2, obj, next, jC, dnVar);
                            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(next);
                            ArrayList arrayList2 = new ArrayList();
                            if (jSONObjectOptJSONObject != null) {
                                try {
                                    JSONArray jSONArray = jSONObjectOptJSONObject.getJSONArray("data");
                                    int i = 0;
                                    while (i < jSONArray.length()) {
                                        JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                                        String strOptString = jSONObject3.optString("format", "");
                                        JSONObject jSONObjectOptJSONObject2 = jSONObject3.optJSONObject("data");
                                        Bundle bundle = new Bundle();
                                        if (jSONObjectOptJSONObject2 != null) {
                                            Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                                            while (itKeys2.hasNext()) {
                                                String next2 = itKeys2.next();
                                                jSONObject = jSONObject2;
                                                try {
                                                    bundle.putString(next2, jSONObjectOptJSONObject2.optString(next2, ""));
                                                    jSONObject2 = jSONObject;
                                                } catch (JSONException unused) {
                                                }
                                            }
                                        }
                                        JSONObject jSONObject4 = jSONObject2;
                                        arrayList2.add(new t9(strOptString, bundle));
                                        i++;
                                        jSONObject2 = jSONObject4;
                                    }
                                } catch (JSONException unused2) {
                                }
                                jSONObject = jSONObject2;
                            } else {
                                jSONObject = jSONObject2;
                            }
                            uo0Var2.e(next, false, "", 0);
                            try {
                                try {
                                    uo0Var2.j.execute(new Runnable(uo0Var2, uo0Var2.h.a(next, new JSONObject()), so0Var, arrayList2, next) { // from class: c.d.b.a.e.a.oo0

                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                        public final uo0 f6520b;

                                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                                        public final zg1 f6521c;

                                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                                        public final p9 f6522d;

                                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                                        public final List f6523e;
                                        public final String f;

                                        {
                                            this.f6520b = uo0Var2;
                                            this.f6521c = zg1Var;
                                            this.f6522d = so0Var;
                                            this.f6523e = arrayList2;
                                            this.f = next;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            uo0 uo0Var3 = this.f6520b;
                                            zg1 zg1Var = this.f6521c;
                                            p9 p9Var = this.f6522d;
                                            List<t9> list = this.f6523e;
                                            String str4 = this.f;
                                            Objects.requireNonNull(uo0Var3);
                                            try {
                                                Context context = uo0Var3.g.get();
                                                if (context == null) {
                                                    context = uo0Var3.f;
                                                }
                                                Objects.requireNonNull(zg1Var);
                                                try {
                                                    try {
                                                        zg1Var.f8751a.G0(new c.d.b.a.c.b(context), p9Var, list);
                                                    } catch (RemoteException e2) {
                                                        b.v.c.p1("", e2);
                                                    }
                                                } catch (Throwable th) {
                                                    throw new qg1(th);
                                                }
                                            } catch (qg1 unused3) {
                                                StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 74);
                                                sb.append("Failed to initialize adapter. ");
                                                sb.append(str4);
                                                sb.append(" does not implement the initialize() method.");
                                                p9Var.E(sb.toString());
                                            }
                                        }
                                    });
                                } catch (qg1 unused3) {
                                    so0Var.E("Failed to create Adapter.");
                                }
                            } catch (RemoteException e2) {
                                b.v.c.p1("", e2);
                            }
                            jSONObject2 = jSONObject;
                        }
                        fq1<Object> fq1Var = kq1.f5701c;
                        new ms1(kq1.s(arrayList), false, uo0Var2.i, new Callable(uo0Var2) { // from class: c.d.b.a.e.a.no0

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            public final uo0 f6312a;

                            {
                                this.f6312a = uo0Var2;
                            }

                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                this.f6312a.f7759e.a(Boolean.TRUE);
                                return null;
                            }
                        });
                    } catch (JSONException e3) {
                        b.v.c.O0("Malformed CLD response", e3);
                    }
                }
            });
        }
    }
}
