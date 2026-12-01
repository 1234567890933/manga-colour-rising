package c.d.b.a.e.a;

import android.content.Context;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class em0 implements q92<Set<la0<ck1>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<String> f4363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Context> f4364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<Map<vj1, gm0>> f4365c;

    public em0(w92<String> w92Var, w92<Context> w92Var2, w92<Executor> w92Var3, w92<Map<vj1, gm0>> w92Var4) {
        this.f4363a = w92Var;
        this.f4364b = w92Var2;
        this.f4365c = w92Var4;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        Set setEmptySet;
        final String str = ((qa1) this.f4363a).f6838a.f6219a.i;
        Objects.requireNonNull(str, "Cannot return null from a non-@Nullable @Provides method");
        Context contextB = ((gt) this.f4364b).b();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        Map mapA = ((t92) this.f4365c).a();
        if (((Boolean) ct2.j.f.a(w2.I2)).booleanValue()) {
            yn2 yn2Var = new yn2(new co2(contextB));
            yn2Var.b(new xn2(str) { // from class: c.d.b.a.e.a.fm0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final String f4592a;

                {
                    this.f4592a = str;
                }

                /*  JADX ERROR: Type inference failed with stack overflow
                    jadx.core.utils.exceptions.JadxOverflowException
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
                    */
                @Override // c.d.b.a.e.a.xn2
                public final void a(c.d.b.a.e.a.lp2 r3) {
                    /*
                        r2 = this;
                        java.lang.String r0 = r2.f4592a
                        boolean r1 = r3.f7627d
                        if (r1 == 0) goto Lc
                        r3.g()
                        r1 = 0
                        r3.f7627d = r1
                    Lc:
                        MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r3 = r3.f7626c
                        c.d.b.a.e.a.np2 r3 = (c.d.b.a.e.a.np2) r3
                        c.d.b.a.e.a.np2.A(r3, r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.fm0.a(c.d.b.a.e.a.lp2):void");
                }
            });
            setEmptySet = Collections.singleton(new la0(new hm0(yn2Var, mapA), dt1Var));
        } else {
            setEmptySet = Collections.emptySet();
        }
        Objects.requireNonNull(setEmptySet, "Cannot return null from a non-@Nullable @Provides method");
        return setEmptySet;
    }
}
