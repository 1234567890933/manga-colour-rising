package c.d.b.a.e.a;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class gp1 {
    public static final Object f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f4839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final oo1 f4841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4842e;

    public gp1(Context context, nc2 nc2Var, oo1 oo1Var, boolean z) {
        this.f4842e = false;
        this.f4838a = context;
        this.f4840c = Integer.toString(nc2Var.f6243b);
        this.f4839b = context.getSharedPreferences("pcvmspf", 0);
        this.f4841d = oo1Var;
        this.f4842e = z;
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static java.lang.String f(c.d.b.a.e.a.pc2 r5) {
        /*
            c.d.b.a.e.a.rc2 r0 = c.d.b.a.e.a.sc2.C()
            c.d.b.a.e.a.sc2 r1 = r5.v()
            java.lang.String r1 = r1.v()
            boolean r2 = r0.f7627d
            r3 = 0
            if (r2 == 0) goto L16
            r0.g()
            r0.f7627d = r3
        L16:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r2 = r0.f7626c
            c.d.b.a.e.a.sc2 r2 = (c.d.b.a.e.a.sc2) r2
            c.d.b.a.e.a.sc2.G(r2, r1)
            c.d.b.a.e.a.sc2 r1 = r5.v()
            java.lang.String r1 = r1.w()
            boolean r2 = r0.f7627d
            if (r2 == 0) goto L2e
            r0.g()
            r0.f7627d = r3
        L2e:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r2 = r0.f7626c
            c.d.b.a.e.a.sc2 r2 = (c.d.b.a.e.a.sc2) r2
            c.d.b.a.e.a.sc2.H(r2, r1)
            c.d.b.a.e.a.sc2 r1 = r5.v()
            long r1 = r1.y()
            boolean r4 = r0.f7627d
            if (r4 == 0) goto L46
            r0.g()
            r0.f7627d = r3
        L46:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r4 = r0.f7626c
            c.d.b.a.e.a.sc2 r4 = (c.d.b.a.e.a.sc2) r4
            c.d.b.a.e.a.sc2.J(r4, r1)
            c.d.b.a.e.a.sc2 r1 = r5.v()
            long r1 = r1.z()
            boolean r4 = r0.f7627d
            if (r4 == 0) goto L5e
            r0.g()
            r0.f7627d = r3
        L5e:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r4 = r0.f7626c
            c.d.b.a.e.a.sc2 r4 = (c.d.b.a.e.a.sc2) r4
            c.d.b.a.e.a.sc2.K(r4, r1)
            c.d.b.a.e.a.sc2 r5 = r5.v()
            long r1 = r5.x()
            boolean r5 = r0.f7627d
            if (r5 == 0) goto L76
            r0.g()
            r0.f7627d = r3
        L76:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r5 = r0.f7626c
            c.d.b.a.e.a.sc2 r5 = (c.d.b.a.e.a.sc2) r5
            c.d.b.a.e.a.sc2.I(r5, r1)
            c.d.b.a.e.a.x42 r5 = r0.i()
            c.d.b.a.e.a.sc2 r5 = (c.d.b.a.e.a.sc2) r5
            c.d.b.a.e.a.x32 r5 = r5.b()
            byte[] r5 = r5.H()
            java.lang.String r5 = c.d.b.a.b.k.e.a(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.gp1.f(c.d.b.a.e.a.pc2):java.lang.String");
    }

    public final boolean a(pc2 pc2Var, l32 l32Var) {
        boolean zA;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (f) {
            sc2 sc2VarH = h(1);
            String strV = pc2Var.v().v();
            if (sc2VarH != null && sc2VarH.v().equals(strV)) {
                g(4014, jCurrentTimeMillis);
                return false;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            File fileC = c(strV);
            if (fileC.exists()) {
                String str = true != fileC.isDirectory() ? "0" : "1";
                String str2 = true != fileC.isFile() ? "0" : "1";
                StringBuilder sb = new StringBuilder(str.length() + 5 + str2.length());
                sb.append("d:");
                sb.append(str);
                sb.append(",f:");
                sb.append(str2);
                String string = sb.toString();
                oo1 oo1Var = this.f4841d;
                if (oo1Var != null) {
                    oo1Var.a(4023, jCurrentTimeMillis2, string);
                }
                g(4015, jCurrentTimeMillis2);
            } else if (!fileC.mkdirs()) {
                String str3 = true != fileC.canWrite() ? "0" : "1";
                String strConcat = str3.length() != 0 ? "cw:".concat(str3) : new String("cw:");
                oo1 oo1Var2 = this.f4841d;
                if (oo1Var2 != null) {
                    oo1Var2.a(4024, jCurrentTimeMillis2, strConcat);
                }
                g(4015, jCurrentTimeMillis2);
                return false;
            }
            File fileC2 = c(strV);
            File file = new File(fileC2, "pcam.jar");
            File file2 = new File(fileC2, "pcbc");
            if (!wh1.z0(file, pc2Var.w().H())) {
                g(4016, jCurrentTimeMillis);
                return false;
            }
            if (!wh1.z0(file2, pc2Var.x().H())) {
                g(4017, jCurrentTimeMillis);
                return false;
            }
            if (l32Var != null) {
                try {
                    zA = l32Var.f5765a.a(file);
                } catch (GeneralSecurityException unused) {
                    zA = false;
                }
                if (!zA) {
                    g(4018, jCurrentTimeMillis);
                    wh1.q1(fileC2);
                    return false;
                }
            }
            String strF = f(pc2Var);
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            String string2 = this.f4839b.getString(e(), null);
            SharedPreferences.Editor editorEdit = this.f4839b.edit();
            editorEdit.putString(e(), strF);
            if (string2 != null) {
                editorEdit.putString(d(), string2);
            }
            if (!editorEdit.commit()) {
                g(4019, jCurrentTimeMillis3);
                return false;
            }
            HashSet hashSet = new HashSet();
            sc2 sc2VarH2 = h(1);
            if (sc2VarH2 != null) {
                hashSet.add(sc2VarH2.v());
            }
            sc2 sc2VarH3 = h(2);
            if (sc2VarH3 != null) {
                hashSet.add(sc2VarH3.v());
            }
            for (File file3 : new File(this.f4838a.getDir("pccache", 0), this.f4840c).listFiles()) {
                if (!hashSet.contains(file3.getName())) {
                    wh1.q1(file3);
                }
            }
            g(5014, jCurrentTimeMillis);
            return true;
        }
    }

    public final boolean b(pc2 pc2Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (f) {
            if (!wh1.z0(new File(c(pc2Var.v().v()), "pcbc"), pc2Var.x().H())) {
                g(4020, jCurrentTimeMillis);
                return false;
            }
            String strF = f(pc2Var);
            SharedPreferences.Editor editorEdit = this.f4839b.edit();
            editorEdit.putString(e(), strF);
            boolean zCommit = editorEdit.commit();
            if (zCommit) {
                g(5015, jCurrentTimeMillis);
            } else {
                g(4021, jCurrentTimeMillis);
            }
            return zCommit;
        }
    }

    public final File c(String str) {
        return new File(new File(this.f4838a.getDir("pccache", 0), this.f4840c), str);
    }

    public final String d() {
        String strValueOf = String.valueOf(this.f4840c);
        return strValueOf.length() != 0 ? "FBAMTD".concat(strValueOf) : new String("FBAMTD");
    }

    public final String e() {
        String strValueOf = String.valueOf(this.f4840c);
        return strValueOf.length() != 0 ? "LATMTD".concat(strValueOf) : new String("LATMTD");
    }

    public final void g(int i, long j) {
        oo1 oo1Var = this.f4841d;
        if (oo1Var != null) {
            oo1Var.b(i, j);
        }
    }

    public final sc2 h(int i) {
        SharedPreferences sharedPreferences;
        String strD;
        if (i == 1) {
            sharedPreferences = this.f4839b;
            strD = e();
        } else {
            sharedPreferences = this.f4839b;
            strD = d();
        }
        String string = sharedPreferences.getString(strD, null);
        if (string == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            byte[] bArrB = c.d.b.a.b.k.e.b(string);
            x32 x32Var = x32.f8300c;
            return sc2.B(x32.B(bArrB, 0, bArrB.length), this.f4842e ? k42.a() : k42.b());
        } catch (j52 unused) {
            return null;
        } catch (NullPointerException unused2) {
            g(2029, jCurrentTimeMillis);
            return null;
        }
    }
}
