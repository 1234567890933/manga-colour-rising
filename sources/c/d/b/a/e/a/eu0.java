package c.d.b.a.e.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class eu0 implements us1<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f4418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ fu0 f4419b;

    public eu0(fu0 fu0Var, boolean z) {
        this.f4419b = fu0Var;
        this.f4418a = z;
    }

    @Override // c.d.b.a.e.a.us1
    public final void a(Throwable th) {
        b.v.c.n1("Failed to get signals bundle");
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // c.d.b.a.e.a.us1
    public final void b(android.os.Bundle r10) {
        /*
            Method dump skipped, instruction units count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.eu0.b(java.lang.Object):void");
    }
}
