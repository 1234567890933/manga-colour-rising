package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class dc implements r8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hb f4076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dn f4077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ec f4078c;

    public dc(ec ecVar, hb hbVar, dn dnVar) {
        this.f4078c = ecVar;
        this.f4076a = hbVar;
        this.f4077b = dnVar;
    }

    @Override // c.d.b.a.e.a.r8
    public final void t(String str) {
        try {
            if (str == null) {
                this.f4077b.b(new qb());
            } else {
                this.f4077b.b(new qb(str));
            }
        } catch (IllegalStateException unused) {
        } finally {
            this.f4076a.d();
        }
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // c.d.b.a.e.a.r8
    public final void u(org.json.JSONObject r3) {
        /*
            r2 = this;
            c.d.b.a.e.a.dn r0 = r2.f4077b     // Catch: java.lang.IllegalStateException -> Ld org.json.JSONException -> L13 java.lang.Throwable -> L15
            c.d.b.a.e.a.ec r1 = r2.f4078c     // Catch: java.lang.IllegalStateException -> Ld org.json.JSONException -> L13 java.lang.Throwable -> L15
            c.d.b.a.e.a.sb<O> r1 = r1.f4300a     // Catch: java.lang.IllegalStateException -> Ld org.json.JSONException -> L13 java.lang.Throwable -> L15
            java.lang.Object r3 = r1.u(r3)     // Catch: java.lang.IllegalStateException -> Ld org.json.JSONException -> L13 java.lang.Throwable -> L15
            r0.a(r3)     // Catch: java.lang.IllegalStateException -> Ld org.json.JSONException -> L13 java.lang.Throwable -> L15
        Ld:
            c.d.b.a.e.a.hb r3 = r2.f4076a
            r3.d()
            return
        L13:
            r3 = move-exception
            goto L17
        L15:
            r3 = move-exception
            goto L1d
        L17:
            c.d.b.a.e.a.dn r0 = r2.f4077b     // Catch: java.lang.Throwable -> L15
            r0.b(r3)     // Catch: java.lang.Throwable -> L15
            goto Ld
        L1d:
            c.d.b.a.e.a.hb r0 = r2.f4076a
            r0.d()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.dc.u(org.json.JSONObject):void");
    }
}
