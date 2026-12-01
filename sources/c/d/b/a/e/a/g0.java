package c.d.b.a.e.a;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class g0 extends uc2 implements IInterface {
    public g0() {
        super("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str;
        String strH;
        Runnable runnable;
        s9 q9Var = null;
        p0 n0Var = null;
        switch (i) {
            case 1:
                pv pvVar = (pv) this;
                synchronized (pvVar) {
                    if (pvVar.k) {
                        b.v.c.t1("Mobile ads is initialized already.");
                    } else {
                        w2.a(pvVar.f6763b);
                        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
                        uVar.g.b(pvVar.f6763b, pvVar.f6764c);
                        uVar.i.a(pvVar.f6763b);
                        pvVar.k = true;
                        pvVar.g.a();
                        final k11 k11Var = pvVar.f;
                        Objects.requireNonNull(k11Var);
                        ((c.d.b.a.a.v.b.y0) uVar.g.e()).f3144c.add(new Runnable(k11Var) { // from class: c.d.b.a.e.a.h11

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final k11 f4907b;

                            {
                                this.f4907b = k11Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                final k11 k11Var2 = this.f4907b;
                                k11Var2.f5523c.execute(new Runnable(k11Var2) { // from class: c.d.b.a.e.a.j11

                                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                                    public final k11 f5303b;

                                    {
                                        this.f5303b = k11Var2;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f5303b.b();
                                    }
                                });
                            }
                        });
                        k11Var.f5523c.execute(new Runnable(k11Var) { // from class: c.d.b.a.e.a.i11

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final k11 f5110b;

                            {
                                this.f5110b = k11Var;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f5110b.b();
                            }
                        });
                        if (((Boolean) ct2.j.f.a(w2.V1)).booleanValue()) {
                            final al0 al0Var = pvVar.i;
                            Objects.requireNonNull(al0Var);
                            ((c.d.b.a.a.v.b.y0) uVar.g.e()).f3144c.add(new Runnable(al0Var) { // from class: c.d.b.a.e.a.wk0

                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                public final al0 f8173b;

                                {
                                    this.f8173b = al0Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    final al0 al0Var2 = this.f8173b;
                                    al0Var2.f3517c.execute(new Runnable(al0Var2) { // from class: c.d.b.a.e.a.zk0

                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                        public final al0 f8777b;

                                        {
                                            this.f8777b = al0Var2;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f8777b.a();
                                        }
                                    });
                                }
                            });
                            al0Var.f3517c.execute(new Runnable(al0Var) { // from class: c.d.b.a.e.a.yk0

                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                public final al0 f8574b;

                                {
                                    this.f8574b = al0Var;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f8574b.a();
                                }
                            });
                        }
                        pvVar.j.a();
                    }
                }
                parcel2.writeNoException();
                return true;
            case 2:
                float f = parcel.readFloat();
                synchronized (((pv) this)) {
                    c.d.b.a.a.v.b.e eVar = c.d.b.a.a.v.u.B.h;
                    synchronized (eVar) {
                        eVar.f3056b = f;
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                String string = parcel.readString();
                pv pvVar2 = (pv) this;
                synchronized (pvVar2) {
                    w2.a(pvVar2.f6763b);
                    if (!TextUtils.isEmpty(string)) {
                        if (((Boolean) ct2.j.f.a(w2.U1)).booleanValue()) {
                            c.d.b.a.a.v.u.B.k.a(pvVar2.f6763b, pvVar2.f6764c, true, null, string, null, null);
                        }
                    }
                    break;
                }
                parcel2.writeNoException();
                return true;
            case 4:
                ClassLoader classLoader = vc2.f7895a;
                ((pv) this).F0(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 5:
                c.d.b.a.c.a aVarH0 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                String string2 = parcel.readString();
                pv pvVar3 = (pv) this;
                if (aVarH0 != null) {
                    Context context = (Context) c.d.b.a.c.b.J1(aVarH0);
                    if (context == null) {
                        str = "Context is null. Failed to open debug menu.";
                    } else {
                        c.d.b.a.a.v.b.l lVar = new c.d.b.a.a.v.b.l(context);
                        lVar.f3084c = string2;
                        lVar.f3085d = pvVar3.f6764c.f7519b;
                        lVar.b();
                    }
                    parcel2.writeNoException();
                    return true;
                }
                str = "Wrapped context is null. Failed to open debug menu.";
                b.v.c.n1(str);
                parcel2.writeNoException();
                return true;
            case 6:
                String string3 = parcel.readString();
                c.d.b.a.c.a aVarH1 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                final pv pvVar4 = (pv) this;
                w2.a(pvVar4.f6763b);
                o2<Boolean> o2Var = w2.X1;
                ct2 ct2Var = ct2.j;
                if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                    c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
                    strH = c.d.b.a.a.v.b.g1.H(pvVar4.f6763b);
                } else {
                    strH = "";
                }
                String str2 = true != TextUtils.isEmpty(strH) ? strH : string3;
                if (!TextUtils.isEmpty(str2)) {
                    boolean zBooleanValue = ((Boolean) ct2Var.f.a(w2.U1)).booleanValue();
                    o2<Boolean> o2Var2 = w2.w0;
                    boolean zBooleanValue2 = zBooleanValue | ((Boolean) ct2Var.f.a(o2Var2)).booleanValue();
                    if (((Boolean) ct2Var.f.a(o2Var2)).booleanValue()) {
                        final Runnable runnable2 = (Runnable) c.d.b.a.c.b.J1(aVarH1);
                        runnable = new Runnable(pvVar4, runnable2) { // from class: c.d.b.a.e.a.nv

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final pv f6355b;

                            /* JADX INFO: renamed from: c, reason: collision with root package name */
                            public final Runnable f6356c;

                            {
                                this.f6355b = pvVar4;
                                this.f6356c = runnable2;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                final pv pvVar5 = this.f6355b;
                                final Runnable runnable3 = this.f6356c;
                                zm.f8795e.execute(new Runnable(pvVar5, runnable3) { // from class: c.d.b.a.e.a.ov

                                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                                    public final pv f6554b;

                                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                                    public final Runnable f6555c;

                                    {
                                        this.f6554b = pvVar5;
                                        this.f6555c = runnable3;
                                    }

                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        pv pvVar6 = this.f6554b;
                                        Runnable runnable4 = this.f6555c;
                                        Objects.requireNonNull(pvVar6);
                                        b.v.c.e("Adapters must be initialized on the main thread.");
                                        Map<String, sc> map = ((c.d.b.a.a.v.b.y0) c.d.b.a.a.v.u.B.g.e()).p().f8181c;
                                        if (map.isEmpty()) {
                                            return;
                                        }
                                        if (runnable4 != null) {
                                            try {
                                                runnable4.run();
                                            } catch (Throwable th) {
                                                b.v.c.w1("Could not initialize rewarded ads.", th);
                                                return;
                                            }
                                        }
                                        if (pvVar6.f6765d.f7720b.get() != null) {
                                            HashMap map2 = new HashMap();
                                            Iterator<sc> it = map.values().iterator();
                                            while (it.hasNext()) {
                                                for (rc rcVar : it.next().f7244a) {
                                                    String str3 = rcVar.g;
                                                    for (String str4 : rcVar.f7054a) {
                                                        if (!map2.containsKey(str4)) {
                                                            map2.put(str4, new ArrayList());
                                                        }
                                                        if (str3 != null) {
                                                            ((Collection) map2.get(str4)).add(str3);
                                                        }
                                                    }
                                                }
                                            }
                                            JSONObject jSONObject = new JSONObject();
                                            for (Map.Entry entry : map2.entrySet()) {
                                                String str5 = (String) entry.getKey();
                                                try {
                                                    kv0<zg1, ListenerT> kv0VarA = pvVar6.f6766e.a(str5, jSONObject);
                                                    if (kv0VarA != 0) {
                                                        zg1 zg1Var = (zg1) kv0VarA.f5730b;
                                                        if (!zg1Var.a()) {
                                                            try {
                                                                if (zg1Var.f8751a.P()) {
                                                                    try {
                                                                        zg1Var.f8751a.R0(new c.d.b.a.c.b(pvVar6.f6763b), (fx0) kv0VarA.f5731c, (List) entry.getValue());
                                                                        String strValueOf = String.valueOf(str5);
                                                                        b.v.c.h1(strValueOf.length() != 0 ? "Initialized rewarded video mediation adapter ".concat(strValueOf) : new String("Initialized rewarded video mediation adapter "));
                                                                    } catch (Throwable th2) {
                                                                        throw new qg1(th2);
                                                                    }
                                                                }
                                                            } catch (Throwable th3) {
                                                                throw new qg1(th3);
                                                            }
                                                        }
                                                    }
                                                } catch (qg1 e2) {
                                                    StringBuilder sb = new StringBuilder(String.valueOf(str5).length() + 56);
                                                    sb.append("Failed to initialize rewarded video mediation adapter \"");
                                                    sb.append(str5);
                                                    sb.append("\"");
                                                    b.v.c.w1(sb.toString(), e2);
                                                }
                                            }
                                        }
                                    }
                                });
                            }
                        };
                        zBooleanValue2 = true;
                    } else {
                        runnable = null;
                    }
                    if (zBooleanValue2) {
                        c.d.b.a.a.v.u.B.k.a(pvVar4.f6763b, pvVar4.f6764c, true, null, str2, null, runnable);
                    }
                }
                parcel2.writeNoException();
                return true;
            case 7:
                float fJ = ((pv) this).j();
                parcel2.writeNoException();
                parcel2.writeFloat(fJ);
                return true;
            case 8:
                boolean zD3 = ((pv) this).D3();
                parcel2.writeNoException();
                ClassLoader classLoader2 = vc2.f7895a;
                parcel2.writeInt(zD3 ? 1 : 0);
                return true;
            case 9:
                String str3 = ((pv) this).f6764c.f7519b;
                parcel2.writeNoException();
                parcel2.writeString(str3);
                return true;
            case 10:
                ((pv) this).f.a(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 11:
                ((pv) this).f6765d.f7720b.compareAndSet(null, wc.D3(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 12:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.initialization.IInitializationCallback");
                    q9Var = iInterfaceQueryLocalInterface instanceof s9 ? (s9) iInterfaceQueryLocalInterface : new q9(strongBinder);
                }
                uo0 uo0Var = ((pv) this).g;
                uo0Var.f7759e.f4147b.d(new io0(uo0Var, q9Var), uo0Var.j);
                parcel2.writeNoException();
                return true;
            case 13:
                List<m9> listB = ((pv) this).g.b();
                parcel2.writeNoException();
                parcel2.writeTypedList(listB);
                return true;
            case 14:
                ((pv) this).E3((y1) vc2.a(parcel, y1.CREATOR));
                parcel2.writeNoException();
                return true;
            case 15:
                ((pv) this).g.p = false;
                parcel2.writeNoException();
                return true;
            case 16:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnAdInspectorClosedListener");
                    n0Var = iInterfaceQueryLocalInterface2 instanceof p0 ? (p0) iInterfaceQueryLocalInterface2 : new n0(strongBinder2);
                }
                ((pv) this).j.c(n0Var);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
