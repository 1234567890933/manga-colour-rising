package c.d.b.a.e.a;

import android.content.Context;
import android.util.JsonWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
public final class tn0 implements j70, tr2, r40, k50, l50, e60, u40, zc2, ck1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<Object> f7529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in0 f7530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f7531d;

    public tn0(in0 in0Var, ct ctVar) {
        this.f7530c = in0Var;
        this.f7529b = Collections.singletonList(ctVar);
    }

    public final void A(Class<?> cls, String str, Object... objArr) {
        in0 in0Var = this.f7530c;
        List<Object> list = this.f7529b;
        String simpleName = cls.getSimpleName();
        String strConcat = simpleName.length() != 0 ? "Event-".concat(simpleName) : new String("Event-");
        Objects.requireNonNull(in0Var);
        if (i4.f5120a.d().booleanValue()) {
            long jA = in0Var.f5234a.a();
            StringWriter stringWriter = new StringWriter();
            JsonWriter jsonWriter = new JsonWriter(stringWriter);
            try {
                jsonWriter.beginObject();
                jsonWriter.name("timestamp").value(jA);
                jsonWriter.name("source").value(strConcat);
                jsonWriter.name("event").value(str);
                jsonWriter.name("components").beginArray();
                Iterator<Object> it = list.iterator();
                while (it.hasNext()) {
                    jsonWriter.value(it.next().toString());
                }
                jsonWriter.endArray();
                jsonWriter.name("params").beginArray();
                int length = objArr.length;
                for (int i = 0; i < length; i++) {
                    Object obj = objArr[i];
                    jsonWriter.value(obj != null ? obj.toString() : null);
                }
                jsonWriter.endArray();
                jsonWriter.endObject();
                jsonWriter.flush();
                jsonWriter.close();
            } catch (IOException e2) {
                b.v.c.p1("unable to log", e2);
            }
            String strValueOf = String.valueOf(stringWriter.toString());
            b.v.c.s1(strValueOf.length() != 0 ? "AD-DBG ".concat(strValueOf) : new String("AD-DBG "));
        }
    }

    @Override // c.d.b.a.e.a.u40
    public final void Q(xr2 xr2Var) {
        A(u40.class, "onAdFailedToLoad", Integer.valueOf(xr2Var.f8422b), xr2Var.f8423c, xr2Var.f8424d);
    }

    @Override // c.d.b.a.e.a.j70
    public final void R(hg1 hg1Var) {
    }

    @Override // c.d.b.a.e.a.ck1
    public final void a(vj1 vj1Var, String str) {
        A(uj1.class, "onTaskSucceeded", str);
    }

    @Override // c.d.b.a.e.a.r40
    public final void b() {
        A(r40.class, "onAdOpened", new Object[0]);
    }

    @Override // c.d.b.a.e.a.r40
    public final void c() {
        A(r40.class, "onAdLeftApplication", new Object[0]);
    }

    @Override // c.d.b.a.e.a.zc2
    public final void d(String str, String str2) {
        A(zc2.class, "onAppEvent", str, str2);
    }

    @Override // c.d.b.a.e.a.r40
    public final void e() {
        A(r40.class, "onAdClosed", new Object[0]);
    }

    @Override // c.d.b.a.e.a.r40
    public final void f() {
        A(r40.class, "onRewardedVideoCompleted", new Object[0]);
    }

    @Override // c.d.b.a.e.a.r40
    public final void g() {
        A(r40.class, "onRewardedVideoStarted", new Object[0]);
    }

    @Override // c.d.b.a.e.a.k50
    public final void i() {
        A(k50.class, "onAdImpression", new Object[0]);
    }

    @Override // c.d.b.a.e.a.l50
    public final void k(Context context) {
        A(l50.class, "onResume", context);
    }

    @Override // c.d.b.a.e.a.e60
    public final void m() {
        long jC = c.d.b.a.a.v.u.B.j.c();
        long j = this.f7531d;
        StringBuilder sb = new StringBuilder(41);
        sb.append("Ad Request Latency : ");
        sb.append(jC - j);
        b.v.c.w0(sb.toString());
        A(e60.class, "onAdLoaded", new Object[0]);
    }

    @Override // c.d.b.a.e.a.l50
    public final void n(Context context) {
        A(l50.class, "onDestroy", context);
    }

    @Override // c.d.b.a.e.a.ck1
    public final void p(vj1 vj1Var, String str) {
        A(uj1.class, "onTaskCreated", str);
    }

    @Override // c.d.b.a.e.a.l50
    public final void s(Context context) {
        A(l50.class, "onPause", context);
    }

    @Override // c.d.b.a.e.a.ck1
    public final void t(vj1 vj1Var, String str) {
        A(uj1.class, "onTaskStarted", str);
    }

    @Override // c.d.b.a.e.a.ck1
    public final void v(vj1 vj1Var, String str, Throwable th) {
        A(uj1.class, "onTaskFailed", str, th.getClass().getSimpleName());
    }

    @Override // c.d.b.a.e.a.r40
    @ParametersAreNonnullByDefault
    public final void y(mi miVar, String str, String str2) {
        A(r40.class, "onRewarded", miVar, str, str2);
    }

    @Override // c.d.b.a.e.a.tr2
    public final void z() {
        A(tr2.class, "onAdClicked", new Object[0]);
    }

    @Override // c.d.b.a.e.a.j70
    public final void z0(xh xhVar) {
        this.f7531d = c.d.b.a.a.v.u.B.j.c();
        A(j70.class, "onAdRequest", new Object[0]);
    }
}
