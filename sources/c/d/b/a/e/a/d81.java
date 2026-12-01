package c.d.b.a.e.a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class d81 implements o81<e81> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f4051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f4052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final tm f4053c;

    public d81(dt1 dt1Var, Context context, tm tmVar) {
        this.f4051a = dt1Var;
        this.f4052b = context;
        this.f4053c = tmVar;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<e81> zza() {
        return this.f4051a.d(new Callable(this) { // from class: c.d.b.a.e.a.c81

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final d81 f3851a;

            {
                this.f3851a = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                d81 d81Var = this.f3851a;
                boolean zC = c.d.b.a.b.l.b.a(d81Var.f4052b).c();
                c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
                boolean zE = c.d.b.a.a.v.b.g1.e(d81Var.f4052b);
                String str = d81Var.f4053c.f7519b;
                boolean zR = c.d.b.a.a.v.b.d.r();
                ApplicationInfo applicationInfo = d81Var.f4052b.getApplicationInfo();
                return new e81(zC, zE, str, zR, applicationInfo == null ? 0 : applicationInfo.targetSdkVersion, DynamiteModule.b(d81Var.f4052b, ModuleDescriptor.MODULE_ID), DynamiteModule.a(d81Var.f4052b, ModuleDescriptor.MODULE_ID));
            }
        });
    }
}
