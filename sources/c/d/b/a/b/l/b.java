package c.d.b.a.b.l;

import android.content.Context;
import androidx.annotation.RecentlyNonNull;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static b f3356b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f3357a = null;

    @RecentlyNonNull
    public static a a(@RecentlyNonNull Context context) {
        a aVar;
        b bVar = f3356b;
        synchronized (bVar) {
            if (bVar.f3357a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                bVar.f3357a = new a(context);
            }
            aVar = bVar.f3357a;
        }
        return aVar;
    }
}
