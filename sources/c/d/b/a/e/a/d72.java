package c.d.b.a.e.a;

import android.os.ConditionVariable;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class d72 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConditionVariable f4046c = new ConditionVariable();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile co2 f4047d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile Random f4048e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final eb2 f4049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Boolean f4050b;

    public d72(eb2 eb2Var) {
        this.f4049a = eb2Var;
        eb2Var.f4296b.execute(new d62(this));
    }

    public static Random b() {
        if (f4048e == null) {
            synchronized (d72.class) {
                if (f4048e == null) {
                    f4048e = new Random();
                }
            }
        }
        return f4048e;
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void a(int r5, int r6, long r7, java.lang.String r9, java.lang.Exception r10) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.d72.a(int, int, long, java.lang.String, java.lang.Exception):void");
    }
}
