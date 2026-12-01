package c.d.b.a.e.a;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class hg0 implements se0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final md f4983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i50 f4984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p40 f4985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f4986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final wf1 f4987e;
    public final tm f;
    public final mg1 g;
    public boolean h = false;
    public boolean i = false;
    public boolean j = true;
    public final id k;
    public final jd l;

    public hg0(id idVar, jd jdVar, md mdVar, i50 i50Var, p40 p40Var, Context context, wf1 wf1Var, tm tmVar, mg1 mg1Var) {
        this.k = idVar;
        this.l = jdVar;
        this.f4983a = mdVar;
        this.f4984b = i50Var;
        this.f4985c = p40Var;
        this.f4986d = context;
        this.f4987e = wf1Var;
        this.f = tmVar;
        this.g = mg1Var;
    }

    public static final HashMap<String, View> v(Map<String, WeakReference<View>> map) {
        HashMap<String, View> map2 = new HashMap<>();
        if (map == null) {
            return map2;
        }
        synchronized (map) {
            for (Map.Entry<String, WeakReference<View>> entry : map.entrySet()) {
                View view = entry.getValue().get();
                if (view != null) {
                    map2.put(entry.getKey(), view);
                }
            }
        }
        return map2;
    }

    @Override // c.d.b.a.e.a.se0
    public final void A() {
    }

    @Override // c.d.b.a.e.a.se0
    public final void a(View view, MotionEvent motionEvent, View view2) {
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00ce A[Catch: JSONException -> 0x0046, RemoteException -> 0x0158, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0046, blocks: (B:47:0x00b2, B:48:0x00c8, B:50:0x00ce), top: B:72:0x00b2 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00c8 A[SYNTHETIC] */
    @Override // c.d.b.a.e.a.se0
    public final void b(View view, Map<String, WeakReference<View>> map, Map<String, WeakReference<View>> map2, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        Object obj;
        ClassLoader classLoader;
        Iterator it;
        c.d.b.a.c.a aVarL;
        try {
            c.d.b.a.c.b bVar = new c.d.b.a.c.b(view);
            JSONObject jSONObject = this.f4987e.e0;
            boolean z = true;
            if (((Boolean) ct2.j.f.a(w2.V0)).booleanValue() && jSONObject.length() != 0) {
                Map<String, WeakReference<View>> map3 = map == null ? new HashMap<>() : map;
                Map<String, WeakReference<View>> map4 = map2 == null ? new HashMap<>() : map2;
                HashMap map5 = new HashMap();
                map5.putAll(map3);
                map5.putAll(map4);
                Iterator<String> itKeys = jSONObject.keys();
                loop0: while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                    if (jSONArrayOptJSONArray != null) {
                        WeakReference weakReference = (WeakReference) map5.get(next);
                        if (weakReference != null && (obj = weakReference.get()) != null) {
                            Class<?> cls = obj.getClass();
                            if (((Boolean) ct2.j.f.a(w2.W0)).booleanValue() && next.equals("3010")) {
                                md mdVar = this.f4983a;
                                Object objJ1 = null;
                                if (mdVar != null) {
                                    try {
                                        aVarL = mdVar.l();
                                    } catch (RemoteException | IllegalArgumentException unused) {
                                    }
                                } else {
                                    id idVar = this.k;
                                    if (idVar != null) {
                                        aVarL = idVar.R2();
                                    } else {
                                        jd jdVar = this.l;
                                        aVarL = jdVar != null ? jdVar.q() : null;
                                    }
                                }
                                if (aVarL != null) {
                                    objJ1 = c.d.b.a.c.b.J1(aVarL);
                                }
                                if (objJ1 != null) {
                                    cls = objJ1.getClass();
                                    ArrayList arrayList = new ArrayList();
                                    c.d.b.a.a.v.b.h0.a(jSONArrayOptJSONArray, arrayList);
                                    c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
                                    classLoader = this.f4986d.getClassLoader();
                                    it = arrayList.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (Class.forName((String) it.next(), false, classLoader).isAssignableFrom(cls)) {
                                            }
                                        }
                                    }
                                }
                            } else {
                                try {
                                    ArrayList arrayList2 = new ArrayList();
                                    c.d.b.a.a.v.b.h0.a(jSONArrayOptJSONArray, arrayList2);
                                    c.d.b.a.a.v.b.g1 g1Var2 = c.d.b.a.a.v.u.B.f3184c;
                                    classLoader = this.f4986d.getClassLoader();
                                    it = arrayList2.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (Class.forName((String) it.next(), false, classLoader).isAssignableFrom(cls)) {
                                            }
                                        }
                                    }
                                } catch (JSONException unused2) {
                                    continue;
                                }
                            }
                        }
                        z = false;
                        break;
                    }
                }
            }
            this.j = z;
            HashMap<String, View> mapV = v(map);
            HashMap<String, View> mapV2 = v(map2);
            md mdVar2 = this.f4983a;
            if (mdVar2 != null) {
                mdVar2.l1(bVar, new c.d.b.a.c.b(mapV), new c.d.b.a.c.b(mapV2));
                return;
            }
            id idVar2 = this.k;
            if (idVar2 != null) {
                c.d.b.a.c.b bVar2 = new c.d.b.a.c.b(mapV);
                c.d.b.a.c.b bVar3 = new c.d.b.a.c.b(mapV2);
                Parcel parcelX = idVar2.X();
                vc2.d(parcelX, bVar);
                vc2.d(parcelX, bVar2);
                vc2.d(parcelX, bVar3);
                idVar2.J1(22, parcelX);
                id idVar3 = this.k;
                Parcel parcelX2 = idVar3.X();
                vc2.d(parcelX2, bVar);
                idVar3.J1(12, parcelX2);
                return;
            }
            jd jdVar2 = this.l;
            if (jdVar2 != null) {
                c.d.b.a.c.b bVar4 = new c.d.b.a.c.b(mapV);
                c.d.b.a.c.b bVar5 = new c.d.b.a.c.b(mapV2);
                Parcel parcelX3 = jdVar2.X();
                vc2.d(parcelX3, bVar);
                vc2.d(parcelX3, bVar4);
                vc2.d(parcelX3, bVar5);
                jdVar2.J1(22, parcelX3);
                jd jdVar3 = this.l;
                Parcel parcelX4 = jdVar3.X();
                vc2.d(parcelX4, bVar);
                jdVar3.J1(10, parcelX4);
            }
        } catch (RemoteException e2) {
            b.v.c.w1("Failed to call trackView", e2);
        }
    }

    @Override // c.d.b.a.e.a.se0
    public final void c(View view, Map<String, WeakReference<View>> map) {
        try {
            c.d.b.a.c.b bVar = new c.d.b.a.c.b(view);
            md mdVar = this.f4983a;
            if (mdVar != null) {
                mdVar.o2(bVar);
                return;
            }
            id idVar = this.k;
            if (idVar != null) {
                Parcel parcelX = idVar.X();
                vc2.d(parcelX, bVar);
                idVar.J1(16, parcelX);
            } else {
                jd jdVar = this.l;
                if (jdVar != null) {
                    Parcel parcelX2 = jdVar.X();
                    vc2.d(parcelX2, bVar);
                    jdVar.J1(14, parcelX2);
                }
            }
        } catch (RemoteException e2) {
            b.v.c.w1("Failed to call untrackView", e2);
        }
    }

    @Override // c.d.b.a.e.a.se0
    public final void d(View view, View view2, Map<String, WeakReference<View>> map, Map<String, WeakReference<View>> map2, boolean z) {
        if (this.i && this.f4987e.G) {
            return;
        }
        u(view);
    }

    @Override // c.d.b.a.e.a.se0
    public final JSONObject e(View view, Map<String, WeakReference<View>> map, Map<String, WeakReference<View>> map2) {
        return null;
    }

    @Override // c.d.b.a.e.a.se0
    public final boolean f() {
        return this.f4987e.G;
    }

    @Override // c.d.b.a.e.a.se0
    public final void g() {
        this.i = true;
    }

    @Override // c.d.b.a.e.a.se0
    public final void h(j0 j0Var) {
        b.v.c.t1("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // c.d.b.a.e.a.se0
    public final void i(View view, Map<String, WeakReference<View>> map, Map<String, WeakReference<View>> map2) {
        try {
            if (!this.h) {
                this.h = c.d.b.a.a.v.u.B.m.a(this.f4986d, this.f.f7519b, this.f4987e.B.toString(), this.g.f);
            }
            if (this.j) {
                md mdVar = this.f4983a;
                if (mdVar != null && !mdVar.o()) {
                    this.f4983a.y();
                    this.f4984b.zza();
                    return;
                }
                id idVar = this.k;
                boolean z = true;
                if (idVar != null) {
                    Parcel parcelH0 = idVar.h0(13, idVar.X());
                    ClassLoader classLoader = vc2.f7895a;
                    boolean z2 = parcelH0.readInt() != 0;
                    parcelH0.recycle();
                    if (!z2) {
                        id idVar2 = this.k;
                        idVar2.J1(10, idVar2.X());
                        this.f4984b.zza();
                        return;
                    }
                }
                jd jdVar = this.l;
                if (jdVar != null) {
                    Parcel parcelH1 = jdVar.h0(11, jdVar.X());
                    ClassLoader classLoader2 = vc2.f7895a;
                    if (parcelH1.readInt() == 0) {
                        z = false;
                    }
                    parcelH1.recycle();
                    if (z) {
                        return;
                    }
                    jd jdVar2 = this.l;
                    jdVar2.J1(8, jdVar2.X());
                    this.f4984b.zza();
                }
            }
        } catch (RemoteException e2) {
            b.v.c.w1("Failed to call recordImpression", e2);
        }
    }

    @Override // c.d.b.a.e.a.se0
    public final void i0(String str) {
    }

    @Override // c.d.b.a.e.a.se0
    public final void j(View view) {
    }

    @Override // c.d.b.a.e.a.se0
    public final void k(Bundle bundle) {
    }

    @Override // c.d.b.a.e.a.se0
    public final boolean l(Bundle bundle) {
        return false;
    }

    @Override // c.d.b.a.e.a.se0
    public final void m() {
    }

    @Override // c.d.b.a.e.a.se0
    public final void n() {
    }

    @Override // c.d.b.a.e.a.se0
    public final void o(w6 w6Var) {
    }

    @Override // c.d.b.a.e.a.se0
    public final void p(Bundle bundle) {
    }

    @Override // c.d.b.a.e.a.se0
    public final void q() {
    }

    @Override // c.d.b.a.e.a.se0
    public final void r() {
        throw null;
    }

    @Override // c.d.b.a.e.a.se0
    public final void s(View view, Map<String, WeakReference<View>> map, Map<String, WeakReference<View>> map2, boolean z) {
        String str;
        if (!this.i) {
            str = "Custom click reporting for 3p ads failed. enableCustomClickGesture is not set.";
        } else {
            if (this.f4987e.G) {
                u(view);
                return;
            }
            str = "Custom click reporting for 3p ads failed. Ad unit id not in allow list.";
        }
        b.v.c.t1(str);
    }

    @Override // c.d.b.a.e.a.se0
    public final void t(l0 l0Var) {
        b.v.c.t1("Mute This Ad is not supported for 3rd party ads");
    }

    public final void u(View view) {
        p80 p80Var = o40.f6409a;
        try {
            md mdVar = this.f4983a;
            if (mdVar != null && !mdVar.q()) {
                this.f4983a.R(new c.d.b.a.c.b(view));
                this.f4985c.K0(p80Var);
                return;
            }
            id idVar = this.k;
            boolean z = true;
            if (idVar != null) {
                Parcel parcelH0 = idVar.h0(14, idVar.X());
                ClassLoader classLoader = vc2.f7895a;
                boolean z2 = parcelH0.readInt() != 0;
                parcelH0.recycle();
                if (!z2) {
                    id idVar2 = this.k;
                    c.d.b.a.c.b bVar = new c.d.b.a.c.b(view);
                    Parcel parcelX = idVar2.X();
                    vc2.d(parcelX, bVar);
                    idVar2.J1(11, parcelX);
                    this.f4985c.K0(p80Var);
                    return;
                }
            }
            jd jdVar = this.l;
            if (jdVar != null) {
                Parcel parcelH1 = jdVar.h0(12, jdVar.X());
                ClassLoader classLoader2 = vc2.f7895a;
                if (parcelH1.readInt() == 0) {
                    z = false;
                }
                parcelH1.recycle();
                if (z) {
                    return;
                }
                jd jdVar2 = this.l;
                c.d.b.a.c.b bVar2 = new c.d.b.a.c.b(view);
                Parcel parcelX2 = jdVar2.X();
                vc2.d(parcelX2, bVar2);
                jdVar2.J1(9, parcelX2);
                this.f4985c.K0(p80Var);
            }
        } catch (RemoteException e2) {
            b.v.c.w1("Failed to call handleClick", e2);
        }
    }
}
