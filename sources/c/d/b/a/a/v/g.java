package c.d.b.a.a.v;

import android.content.Context;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f3156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f3157b = 0;

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void a(android.content.Context r7, c.d.b.a.e.a.tm r8, boolean r9, c.d.b.a.e.a.wl r10, java.lang.String r11, java.lang.String r12, java.lang.Runnable r13) {
        /*
            r6 = this;
            c.d.b.a.a.v.u r0 = c.d.b.a.a.v.u.B
            c.d.b.a.b.k.b r1 = r0.j
            long r1 = r1.c()
            long r3 = r6.f3157b
            long r1 = r1 - r3
            r3 = 5000(0x1388, double:2.4703E-320)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L17
            java.lang.String r7 = "Not retrying to fetch app settings"
            b.v.c.t1(r7)
            return
        L17:
            c.d.b.a.b.k.b r1 = r0.j
            long r1 = r1.c()
            r6.f3157b = r1
            if (r10 != 0) goto L22
            goto L44
        L22:
            long r1 = r10.f
            c.d.b.a.b.k.b r3 = r0.j
            long r3 = r3.a()
            c.d.b.a.e.a.o2<java.lang.Long> r5 = c.d.b.a.e.a.w2.Y1
            long r3 = r3 - r1
            c.d.b.a.e.a.ct2 r1 = c.d.b.a.e.a.ct2.j
            c.d.b.a.e.a.u2 r1 = r1.f
            java.lang.Object r1 = r1.a(r5)
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 > 0) goto L44
            boolean r10 = r10.h
            if (r10 == 0) goto L44
            return
        L44:
            if (r7 != 0) goto L4c
            java.lang.String r7 = "Context not provided to fetch application settings"
            b.v.c.t1(r7)
            return
        L4c:
            boolean r10 = android.text.TextUtils.isEmpty(r11)
            if (r10 == 0) goto L5f
            boolean r10 = android.text.TextUtils.isEmpty(r12)
            if (r10 != 0) goto L59
            goto L5f
        L59:
            java.lang.String r7 = "App settings could not be fetched. Required parameters missing"
            b.v.c.t1(r7)
            return
        L5f:
            android.content.Context r10 = r7.getApplicationContext()
            if (r10 != 0) goto L66
            r10 = r7
        L66:
            r6.f3156a = r10
            c.d.b.a.e.a.rb r0 = r0.p
            c.d.b.a.e.a.zb r8 = r0.b(r10, r8)
            c.d.b.a.e.a.vb<org.json.JSONObject> r10 = c.d.b.a.e.a.wb.f8120b
            c.d.b.a.e.a.ec r0 = new c.d.b.a.e.a.ec
            c.d.b.a.e.a.nb r8 = r8.f8726a
            java.lang.String r1 = "google.afma.config.fetchAppSettings"
            r0.<init>(r8, r1, r10, r10)
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lbe
            r8.<init>()     // Catch: java.lang.Exception -> Lbe
            boolean r10 = android.text.TextUtils.isEmpty(r11)     // Catch: java.lang.Exception -> Lbe
            if (r10 != 0) goto L8a
            java.lang.String r10 = "app_id"
            r8.put(r10, r11)     // Catch: java.lang.Exception -> Lbe
            goto L95
        L8a:
            boolean r10 = android.text.TextUtils.isEmpty(r12)     // Catch: java.lang.Exception -> Lbe
            if (r10 != 0) goto L95
            java.lang.String r10 = "ad_unit_id"
            r8.put(r10, r12)     // Catch: java.lang.Exception -> Lbe
        L95:
            java.lang.String r10 = "is_init"
            r8.put(r10, r9)     // Catch: java.lang.Exception -> Lbe
            java.lang.String r9 = "pn"
            java.lang.String r7 = r7.getPackageName()     // Catch: java.lang.Exception -> Lbe
            r8.put(r9, r7)     // Catch: java.lang.Exception -> Lbe
            c.d.b.a.e.a.ct1 r7 = r0.b(r8)     // Catch: java.lang.Exception -> Lbe
            c.d.b.a.e.a.is1 r8 = c.d.b.a.a.v.f.f3155a     // Catch: java.lang.Exception -> Lbe
            c.d.b.a.e.a.dt1 r9 = c.d.b.a.e.a.zm.f     // Catch: java.lang.Exception -> Lbe
            c.d.b.a.e.a.ct1 r8 = c.d.b.a.e.a.hu0.s(r7, r8, r9)     // Catch: java.lang.Exception -> Lbe
            if (r13 == 0) goto Lb8
            c.d.b.a.e.a.dn r7 = (c.d.b.a.e.a.dn) r7     // Catch: java.lang.Exception -> Lbe
            c.d.b.a.e.a.jt1<T> r7 = r7.f4147b     // Catch: java.lang.Exception -> Lbe
            r7.d(r13, r9)     // Catch: java.lang.Exception -> Lbe
        Lb8:
            java.lang.String r7 = "ConfigLoader.maybeFetchNewAppSettings"
            b.v.c.v0(r8, r7)     // Catch: java.lang.Exception -> Lbe
            return
        Lbe:
            r7 = move-exception
            java.lang.String r8 = "Error requesting application settings"
            b.v.c.p1(r8, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.a.v.g.a(android.content.Context, c.d.b.a.e.a.tm, boolean, c.d.b.a.e.a.wl, java.lang.String, java.lang.String, java.lang.Runnable):void");
    }
}
