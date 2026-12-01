package c.d.b.a.e.a;

import android.content.Context;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class l91 implements o81<m91> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f5790a;

    public l91(Context context, String str, dt1 dt1Var) {
        this.f5790a = dt1Var;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<m91> zza() {
        return this.f5790a.d(new Callable(this) { // from class: c.d.b.a.e.a.k91
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new m91(new JSONObject());
            }
        });
    }
}
