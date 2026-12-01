package c.d.b.a.e.a;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public abstract class qq {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f6931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakReference<so> f6933d;

    public qq(so soVar) {
        Context context = soVar.getContext();
        this.f6931b = context;
        this.f6932c = c.d.b.a.a.v.u.B.f3184c.B(context, soVar.o().f7519b);
        this.f6933d = new WeakReference<>(soVar);
    }

    public static /* synthetic */ void q(qq qqVar, Map map) {
        so soVar = qqVar.f6933d.get();
        if (soVar != null) {
            soVar.c("onPrecacheEvent", map);
        }
    }

    public void g() {
    }

    public abstract boolean i(String str);

    public boolean j(String str, String[] strArr) {
        return i(str);
    }

    public void k(int i) {
    }

    public void l(int i) {
    }

    public void m(int i) {
    }

    public void n(int i) {
    }

    public abstract void o();

    public final void p(String str, String str2, String str3, String str4) {
        im.f5220b.post(new pq(this, str, str2, str3, str4));
    }
}
