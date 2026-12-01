package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3523a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.b.a.a.v.b.y0 f3524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final em f3525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f3527e;
    public tm f;
    public z2 g;
    public Boolean h;
    public final AtomicInteger i;
    public final zl j;
    public final Object k;
    public ct1<ArrayList<String>> l;

    public am() {
        c.d.b.a.a.v.b.y0 y0Var = new c.d.b.a.a.v.b.y0();
        this.f3524b = y0Var;
        this.f3525c = new em(ct2.j.f3978c, y0Var);
        this.f3526d = false;
        this.g = null;
        this.h = null;
        this.i = new AtomicInteger(0);
        this.j = new zl(null);
        this.k = new Object();
    }

    public final z2 a() {
        z2 z2Var;
        synchronized (this.f3523a) {
            z2Var = this.g;
        }
        return z2Var;
    }

    @TargetApi(23)
    public final void b(Context context, tm tmVar) {
        z2 z2Var;
        synchronized (this.f3523a) {
            if (!this.f3526d) {
                this.f3527e = context.getApplicationContext();
                this.f = tmVar;
                c.d.b.a.a.v.u.B.f.b(this.f3525c);
                this.f3524b.c(this.f3527e);
                ih.c(this.f3527e, this.f);
                if (b4.f3629c.d().booleanValue()) {
                    z2Var = new z2();
                } else {
                    b.v.c.w0("CsiReporterFactory: CSI is not enabled. No CSI reporter created.");
                    z2Var = null;
                }
                this.g = z2Var;
                if (z2Var != null) {
                    b.v.c.v0(new yl(this).b(), "AppState.registerCsiReporter");
                }
                this.f3526d = true;
                f();
            }
        }
        c.d.b.a.a.v.u.B.f3184c.B(context, tmVar.f7519b);
    }

    public final Resources c() {
        if (this.f.f7522e) {
            return this.f3527e.getResources();
        }
        try {
            try {
                DynamiteModule.d(this.f3527e, DynamiteModule.f10652b, ModuleDescriptor.MODULE_ID).f10656a.getResources();
                return null;
            } catch (Exception e2) {
                throw new rm(e2);
            }
        } catch (rm e3) {
            b.v.c.w1("Cannot load resource from dynamite apk or local jar", e3);
            return null;
        }
    }

    public final void d(Throwable th, String str) {
        ih.c(this.f3527e, this.f).b(th, str, n4.g.d().floatValue());
    }

    public final c.d.b.a.a.v.b.v0 e() {
        c.d.b.a.a.v.b.y0 y0Var;
        synchronized (this.f3523a) {
            y0Var = this.f3524b;
        }
        return y0Var;
    }

    public final ct1<ArrayList<String>> f() {
        if (this.f3527e != null) {
            if (!((Boolean) ct2.j.f.a(w2.u1)).booleanValue()) {
                synchronized (this.k) {
                    ct1<ArrayList<String>> ct1Var = this.l;
                    if (ct1Var != null) {
                        return ct1Var;
                    }
                    ct1<ArrayList<String>> ct1VarD = zm.f8791a.d(new Callable(this) { // from class: c.d.b.a.e.a.xl

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final am f8392a;

                        {
                            this.f8392a = this;
                        }

                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Context contextA = li.a(this.f8392a.f3527e);
                            ArrayList arrayList = new ArrayList();
                            try {
                                PackageInfo packageInfoB = c.d.b.a.b.l.b.a(contextA).b(contextA.getApplicationInfo().packageName, 4096);
                                if (packageInfoB.requestedPermissions != null && packageInfoB.requestedPermissionsFlags != null) {
                                    int i = 0;
                                    while (true) {
                                        String[] strArr = packageInfoB.requestedPermissions;
                                        if (i >= strArr.length) {
                                            break;
                                        }
                                        if ((packageInfoB.requestedPermissionsFlags[i] & 2) != 0) {
                                            arrayList.add(strArr[i]);
                                        }
                                        i++;
                                    }
                                }
                            } catch (PackageManager.NameNotFoundException unused) {
                            }
                            return arrayList;
                        }
                    });
                    this.l = ct1VarD;
                    return ct1VarD;
                }
            }
        }
        return hu0.a(new ArrayList());
    }
}
