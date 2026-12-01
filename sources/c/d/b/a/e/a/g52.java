package c.d.b.a.e.a;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.view.MotionEvent;
import android.view.View;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class g52 implements b82 {
    public static g52 n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f4703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zo1 f4704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final gp1 f4705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ip1 f4706e;
    public final xa2 f;
    public final pn1 g;
    public final Executor h;
    public final nc2 i;
    public final l32 j;
    public volatile long k = 0;
    public final Object l = new Object();
    public volatile boolean m;

    public g52(Context context, pn1 pn1Var, zo1 zo1Var, gp1 gp1Var, ip1 ip1Var, xa2 xa2Var, Executor executor, mn1 mn1Var, nc2 nc2Var) {
        this.f4703b = context;
        this.g = pn1Var;
        this.f4704c = zo1Var;
        this.f4705d = gp1Var;
        this.f4706e = ip1Var;
        this.f = xa2Var;
        this.h = executor;
        this.i = nc2Var;
        this.j = new l32(mn1Var);
    }

    public static synchronized g52 h(String str, Context context, boolean z) {
        if (n == null) {
            Boolean bool = Boolean.TRUE;
            Objects.requireNonNull(str, "Null clientVersion");
            Boolean boolValueOf = Boolean.valueOf(z);
            String strConcat = boolValueOf == null ? "".concat(" shouldGetAdvertisingId") : "";
            if (bool == null) {
                strConcat = String.valueOf(strConcat).concat(" isGooglePlayServicesAvailable");
            }
            if (!strConcat.isEmpty()) {
                throw new IllegalStateException(strConcat.length() != 0 ? "Missing required properties:".concat(strConcat) : new String("Missing required properties:"));
            }
            rn1 rn1Var = new rn1(str, boolValueOf.booleanValue(), true);
            ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
            g52 g52VarL = l(context, pn1.a(context, executorServiceNewCachedThreadPool), rn1Var, executorServiceNewCachedThreadPool);
            n = g52VarL;
            g52VarL.i();
            n.j();
        }
        return n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0095, code lost:
    
        if (r4.v().w().equals(r5.w()) != false) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void k(g52 g52Var) {
        String str;
        String strW;
        boolean zA;
        long jCurrentTimeMillis = System.currentTimeMillis();
        yo1 yo1VarM = g52Var.m(1);
        if (yo1VarM != null) {
            String strV = yo1VarM.f8598a.v();
            strW = yo1VarM.f8598a.w();
            str = strV;
        } else {
            str = null;
            strW = null;
        }
        try {
            ep1 ep1VarR = wh1.r(g52Var.f4703b, 1, g52Var.i, str, strW, g52Var.g);
            byte[] bArr = ep1VarR.f4391c;
            if (bArr == null || bArr.length == 0) {
                g52Var.g.b(5009, System.currentTimeMillis() - jCurrentTimeMillis);
                return;
            }
            try {
                x32 x32Var = x32.f8300c;
                pc2 pc2VarY = pc2.y(x32.B(bArr, 0, bArr.length), k42.a());
                if (!pc2VarY.v().v().isEmpty() && !pc2VarY.v().w().isEmpty() && pc2VarY.x().H().length != 0) {
                    yo1 yo1VarM2 = g52Var.m(1);
                    if (yo1VarM2 != null) {
                        sc2 sc2Var = yo1VarM2.f8598a;
                        if (pc2VarY.v().v().equals(sc2Var.v())) {
                        }
                    }
                    l32 l32Var = g52Var.j;
                    int i = ep1VarR.f4392d;
                    if (!((Boolean) ct2.j.f.a(w2.i1)).booleanValue()) {
                        zA = g52Var.f4704c.a(pc2VarY, l32Var);
                    } else {
                        if (i != 3) {
                            if (i == 4) {
                                zA = g52Var.f4705d.a(pc2VarY, l32Var);
                            }
                            g52Var.g.b(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                            return;
                        }
                        zA = g52Var.f4705d.b(pc2VarY);
                    }
                    if (zA) {
                        yo1 yo1VarM3 = g52Var.m(1);
                        if (yo1VarM3 != null) {
                            g52Var.f4706e.a(yo1VarM3);
                            g52Var.k = System.currentTimeMillis() / 1000;
                            return;
                        }
                        return;
                    }
                    g52Var.g.b(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                    return;
                }
                g52Var.g.b(5010, System.currentTimeMillis() - jCurrentTimeMillis);
            } catch (NullPointerException unused) {
                g52Var.g.b(2030, System.currentTimeMillis() - jCurrentTimeMillis);
            }
        } catch (j52 e2) {
            g52Var.g.c(4002, System.currentTimeMillis() - jCurrentTimeMillis, e2);
        }
    }

    public static g52 l(Context context, pn1 pn1Var, qn1 qn1Var, Executor executor) {
        final co1 co1Var = new co1(context, executor, pn1Var, qn1Var, new zn1(), new ao1());
        if (qn1Var.b()) {
            co1Var.g = co1Var.a(new Callable(co1Var) { // from class: c.d.b.a.e.a.wn1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final co1 f8195a;

                {
                    this.f8195a = co1Var;
                }

                /*  JADX ERROR: Type inference failed with stack overflow
                    jadx.core.utils.exceptions.JadxOverflowException
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
                    */
                @Override // java.util.concurrent.Callable
                public final java.lang.Object call() {
                    /*
                        r8 = this;
                        c.d.b.a.e.a.co1 r0 = r8.f8195a
                        android.content.Context r2 = r0.f3948a
                        c.d.b.a.e.a.xl0 r0 = c.d.b.a.e.a.w01.r0()
                        c.d.b.a.a.u.a r7 = new c.d.b.a.a.u.a
                        r3 = 30000(0x7530, double:1.4822E-319)
                        r5 = 0
                        r6 = 0
                        r1 = r7
                        r1.<init>(r2, r3, r5, r6)
                        r1 = 1
                        r7.h(r1)
                        c.d.b.a.a.u.a$a r1 = r7.c()
                        java.lang.String r2 = r1.f3007a
                        if (r2 == 0) goto L46
                        java.lang.String r3 = "^[a-fA-F0-9]{8}-([a-fA-F0-9]{4}-){3}[a-fA-F0-9]{12}$"
                        boolean r3 = r2.matches(r3)
                        if (r3 == 0) goto L46
                        java.util.UUID r2 = java.util.UUID.fromString(r2)
                        r3 = 16
                        byte[] r3 = new byte[r3]
                        java.nio.ByteBuffer r4 = java.nio.ByteBuffer.wrap(r3)
                        long r5 = r2.getMostSignificantBits()
                        r4.putLong(r5)
                        long r5 = r2.getLeastSignificantBits()
                        r4.putLong(r5)
                        r2 = 11
                        java.lang.String r2 = android.util.Base64.encodeToString(r3, r2)
                    L46:
                        if (r2 == 0) goto L70
                        r0.m(r2)
                        boolean r1 = r1.f3008b
                        boolean r2 = r0.f7627d
                        r3 = 0
                        if (r2 == 0) goto L57
                        r0.g()
                        r0.f7627d = r3
                    L57:
                        MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r2 = r0.f7626c
                        c.d.b.a.e.a.w01 r2 = (c.d.b.a.e.a.w01) r2
                        c.d.b.a.e.a.w01.i0(r2, r1)
                        c.d.b.a.e.a.vr0 r1 = c.d.b.a.e.a.vr0.DEVICE_IDENTIFIER_ANDROID_AD_ID
                        boolean r2 = r0.f7627d
                        if (r2 == 0) goto L69
                        r0.g()
                        r0.f7627d = r3
                    L69:
                        MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r2 = r0.f7626c
                        c.d.b.a.e.a.w01 r2 = (c.d.b.a.e.a.w01) r2
                        c.d.b.a.e.a.w01.h0(r2, r1)
                    L70:
                        c.d.b.a.e.a.x42 r0 = r0.i()
                        c.d.b.a.e.a.w01 r0 = (c.d.b.a.e.a.w01) r0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.wn1.call():java.lang.Object");
                }
            });
        } else {
            w01 w01VarZza = co1Var.f3952e.zza();
            c.d.b.a.g.t tVar = new c.d.b.a.g.t();
            tVar.e(w01VarZza);
            co1Var.g = tVar;
        }
        co1Var.h = co1Var.a(new Callable(co1Var) { // from class: c.d.b.a.e.a.xn1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final co1 f8405a;

            {
                this.f8405a = co1Var;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() throws PackageManager.NameNotFoundException {
                Context context2 = this.f8405a.f3948a;
                return wh1.p(context2, context2.getPackageName(), Integer.toString(context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode));
            }
        });
        wa2 wa2Var = new wa2(context);
        xa2 xa2Var = new xa2(qn1Var, co1Var, new kb2(context, wa2Var), wa2Var);
        nc2 nc2VarQ0 = wh1.q0(context, pn1Var);
        mn1 mn1Var = new mn1();
        return new g52(context, pn1Var, new zo1(context, nc2VarQ0), new gp1(context, nc2VarQ0, new m22(pn1Var), ((Boolean) ct2.j.f.a(w2.k1)).booleanValue()), new ip1(context, xa2Var, pn1Var, mn1Var), xa2Var, executor, mn1Var, nc2VarQ0);
    }

    @Override // c.d.b.a.e.a.b82
    public final String a(Context context, String str, View view) {
        return b(context, str, view, null);
    }

    @Override // c.d.b.a.e.a.b82
    public final String b(Context context, String str, View view, Activity activity) {
        String strE;
        j();
        xo1 xo1VarB = this.f4706e.b();
        if (xo1VarB == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (xo1VarB) {
            xa2 xa2Var = xo1VarB.f8409c;
            Map<String, Object> mapB = xa2Var.b();
            ((HashMap) mapB).put("lts", Long.valueOf(xa2Var.f8334c.c()));
            HashMap map = (HashMap) mapB;
            map.put("f", "c");
            map.put("ctx", context);
            map.put("cs", str);
            map.put("aid", null);
            map.put("view", view);
            map.put("act", activity);
            strE = xo1.e(xo1VarB.f(null, mapB));
        }
        this.g.d(5000, System.currentTimeMillis() - jCurrentTimeMillis, strE);
        return strE;
    }

    @Override // c.d.b.a.e.a.b82
    public final String c(Context context) {
        String strE;
        j();
        xo1 xo1VarB = this.f4706e.b();
        if (xo1VarB == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (xo1VarB) {
            Map<String, Object> mapA = xo1VarB.f8409c.a();
            HashMap map = (HashMap) mapA;
            map.put("f", "q");
            map.put("ctx", context);
            map.put("aid", null);
            strE = xo1.e(xo1VarB.f(null, mapA));
        }
        this.g.d(5001, System.currentTimeMillis() - jCurrentTimeMillis, strE);
        return strE;
    }

    @Override // c.d.b.a.e.a.b82
    public final void d(int i, int i2, int i3) {
    }

    @Override // c.d.b.a.e.a.b82
    public final void e(View view) {
        this.f.f8334c.a(view);
    }

    @Override // c.d.b.a.e.a.b82
    public final String f(Context context, View view, Activity activity) {
        String strE;
        j();
        xo1 xo1VarB = this.f4706e.b();
        if (xo1VarB == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (xo1VarB) {
            Map<String, Object> mapB = xo1VarB.f8409c.b();
            HashMap map = (HashMap) mapB;
            map.put("f", "v");
            map.put("ctx", context);
            map.put("aid", null);
            map.put("view", view);
            map.put("act", null);
            strE = xo1.e(xo1VarB.f(null, mapB));
        }
        this.g.d(5002, System.currentTimeMillis() - jCurrentTimeMillis, strE);
        return strE;
    }

    @Override // c.d.b.a.e.a.b82
    public final void g(MotionEvent motionEvent) {
        xo1 xo1VarB = this.f4706e.b();
        if (xo1VarB != null) {
            try {
                xo1VarB.a(null, motionEvent);
            } catch (hp1 e2) {
                this.g.c(e2.f5055b, -1L, e2);
            }
        }
    }

    public final synchronized void i() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        yo1 yo1VarM = m(1);
        if (yo1VarM != null) {
            this.f4706e.a(yo1VarM);
        } else {
            this.g.b(4013, System.currentTimeMillis() - jCurrentTimeMillis);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0043 A[Catch: all -> 0x005c, TryCatch #1 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x001b, B:12:0x001d, B:13:0x0021, B:22:0x002e, B:27:0x0043, B:30:0x004c, B:34:0x0059, B:35:0x005a, B:14:0x0022, B:16:0x0026, B:17:0x0028, B:19:0x002a), top: B:42:0x0007, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x004c A[Catch: all -> 0x005c, TRY_LEAVE, TryCatch #1 {, blocks: (B:6:0x0007, B:8:0x000b, B:10:0x001b, B:12:0x001d, B:13:0x0021, B:22:0x002e, B:27:0x0043, B:30:0x004c, B:34:0x0059, B:35:0x005a, B:14:0x0022, B:16:0x0026, B:17:0x0028, B:19:0x002a), top: B:42:0x0007, inners: #0 }] */
    public final void j() {
        yo1 yo1Var;
        if (this.m) {
            return;
        }
        synchronized (this.l) {
            if (!this.m) {
                if ((System.currentTimeMillis() / 1000) - this.k < 3600) {
                    return;
                }
                ip1 ip1Var = this.f4706e;
                synchronized (ip1Var.f) {
                    xo1 xo1Var = ip1Var.f5247e;
                    yo1Var = xo1Var != null ? xo1Var.f8408b : null;
                }
                if (yo1Var != null) {
                    if (yo1Var.f8598a.x() - (System.currentTimeMillis() / 1000) < 3600) {
                        if (!wh1.c0(this.i)) {
                            this.h.execute(new i42(this));
                        }
                    }
                } else if (!wh1.c0(this.i)) {
                    this.h.execute(new i42(this));
                }
            }
        }
    }

    public final yo1 m(int i) {
        yo1 yo1Var = null;
        if (!wh1.c0(this.i)) {
            return null;
        }
        if (!((Boolean) ct2.j.f.a(w2.i1)).booleanValue()) {
            zo1 zo1Var = this.f4704c;
            sc2 sc2VarB = zo1Var.b(1);
            if (sc2VarB == null) {
                return null;
            }
            String strV = sc2VarB.v();
            File fileW = wh1.w(strV, "pcam.jar", zo1Var.c());
            if (!fileW.exists()) {
                fileW = wh1.w(strV, "pcam", zo1Var.c());
            }
            return new yo1(sc2VarB, fileW, wh1.w(strV, "pcbc", zo1Var.c()), wh1.w(strV, "pcopt", zo1Var.c()));
        }
        gp1 gp1Var = this.f4705d;
        Objects.requireNonNull(gp1Var);
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (gp1.f) {
            sc2 sc2VarH = gp1Var.h(1);
            if (sc2VarH == null) {
                gp1Var.g(4022, jCurrentTimeMillis);
            } else {
                File fileC = gp1Var.c(sc2VarH.v());
                File file = new File(fileC, "pcam.jar");
                if (!file.exists()) {
                    file = new File(fileC, "pcam");
                }
                File file2 = new File(fileC, "pcbc");
                File file3 = new File(fileC, "pcopt");
                gp1Var.g(5016, jCurrentTimeMillis);
                yo1Var = new yo1(sc2VarH, file, file2, file3);
            }
        }
        return yo1Var;
    }
}
