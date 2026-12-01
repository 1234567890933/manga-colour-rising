package c.d.b.a.e.a;

import android.view.MotionEvent;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class xo1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yo1 f8408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final xa2 f8409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final pn1 f8410d;

    public xo1(Object obj, yo1 yo1Var, xa2 xa2Var, pn1 pn1Var) {
        this.f8407a = obj;
        this.f8408b = yo1Var;
        this.f8409c = xa2Var;
        this.f8410d = pn1Var;
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static java.lang.String e(byte[] r4) {
        /*
            if (r4 != 0) goto L4
            r4 = 0
            return r4
        L4:
            c.d.b.a.e.a.li1 r0 = c.d.b.a.e.a.kj1.v()
            c.d.b.a.e.a.a81 r1 = c.d.b.a.e.a.a81.DG
            boolean r2 = r0.f7627d
            r3 = 0
            if (r2 == 0) goto L14
            r0.g()
            r0.f7627d = r3
        L14:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r2 = r0.f7626c
            c.d.b.a.e.a.kj1 r2 = (c.d.b.a.e.a.kj1) r2
            c.d.b.a.e.a.kj1.z(r2, r1)
            int r1 = r4.length
            c.d.b.a.e.a.x32 r4 = c.d.b.a.e.a.x32.B(r4, r3, r1)
            r0.l(r4)
            c.d.b.a.e.a.x42 r4 = r0.i()
            c.d.b.a.e.a.kj1 r4 = (c.d.b.a.e.a.kj1) r4
            byte[] r4 = r4.E()
            r0 = 11
            java.lang.String r4 = android.util.Base64.encodeToString(r4, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.xo1.e(byte[]):java.lang.String");
    }

    public final synchronized void a(String str, MotionEvent motionEvent) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap map = new HashMap();
            map.put("aid", null);
            map.put("evt", motionEvent);
            this.f8407a.getClass().getDeclaredMethod("he", Map.class).invoke(this.f8407a, map);
            this.f8410d.b(3003, System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Exception e2) {
            throw new hp1(2005, e2);
        }
    }

    public final synchronized boolean b() {
        try {
        } catch (Exception e2) {
            throw new hp1(2001, e2);
        }
        return ((Boolean) this.f8407a.getClass().getDeclaredMethod("init", new Class[0]).invoke(this.f8407a, new Object[0])).booleanValue();
    }

    public final synchronized void c() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f8407a.getClass().getDeclaredMethod("close", new Class[0]).invoke(this.f8407a, new Object[0]);
            this.f8410d.b(3001, System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Exception e2) {
            throw new hp1(2003, e2);
        }
    }

    public final synchronized int d() {
        try {
        } catch (Exception e2) {
            throw new hp1(2006, e2);
        }
        return ((Integer) this.f8407a.getClass().getDeclaredMethod("lcs", new Class[0]).invoke(this.f8407a, new Object[0])).intValue();
    }

    public final synchronized byte[] f(Map<String, String> map, Map<String, Object> map2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
        } catch (Exception e2) {
            this.f8410d.c(2007, System.currentTimeMillis() - jCurrentTimeMillis, e2);
            return null;
        }
        return (byte[]) this.f8407a.getClass().getDeclaredMethod("xss", Map.class, Map.class).invoke(this.f8407a, null, map2);
    }
}
