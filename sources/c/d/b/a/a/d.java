package c.d.b.a.a;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.RecentlyNonNull;
import c.d.b.a.e.a.gs2;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gs2 f2961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f2962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.d.b.a.e.a.m f2963c;

    public d(Context context, c.d.b.a.e.a.m mVar, gs2 gs2Var) {
        this.f2962b = context;
        this.f2963c = mVar;
        this.f2961a = gs2Var;
    }

    public void a(@RecentlyNonNull e eVar) {
        try {
            this.f2963c.T(this.f2961a.a(this.f2962b, eVar.f2964a));
        } catch (RemoteException e2) {
            b.v.c.p1("Failed to load ad.", e2);
        }
    }
}
