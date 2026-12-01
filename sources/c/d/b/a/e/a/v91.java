package c.d.b.a.e.a;

import android.content.Context;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class v91 implements o81<w91> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f7875a;

    public v91(mn2 mn2Var, dt1 dt1Var, Context context) {
        this.f7875a = dt1Var;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<w91> zza() {
        return this.f7875a.d(new Callable(this) { // from class: c.d.b.a.e.a.u91
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new w91(new JSONObject());
            }
        });
    }
}
