package c.d.b.a.e.a;

import android.os.Build;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ta1 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Callable f7442a = new ta1();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        HashMap map = new HashMap();
        o2<String> o2Var = w2.C;
        ct2 ct2Var = ct2.j;
        String str = (String) ct2Var.f.a(o2Var);
        if (str != null && !str.isEmpty()) {
            if (Build.VERSION.SDK_INT >= ((Integer) ct2Var.f.a(w2.D)).intValue()) {
                for (String str2 : str.split(",", -1)) {
                    map.put(str2, c.d.b.a.a.v.b.r0.a(str2));
                }
            }
        }
        return new va1(map);
    }
}
