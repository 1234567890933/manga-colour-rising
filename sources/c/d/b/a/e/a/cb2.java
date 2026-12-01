package c.d.b.a.e.a;

import android.content.Context;
import android.content.pm.PackageInfo;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public final class cb2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ eb2 f3861c;

    public cb2(eb2 eb2Var, int i) {
        this.f3861c = eb2Var;
        this.f3860b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w01 w01VarP;
        eb2 eb2Var = this.f3861c;
        int i = this.f3860b;
        if (i > 0) {
            try {
                Thread.sleep(i * 1000);
            } catch (InterruptedException unused) {
            }
        }
        try {
            PackageInfo packageInfo = eb2Var.f4295a.getPackageManager().getPackageInfo(eb2Var.f4295a.getPackageName(), 0);
            Context context = eb2Var.f4295a;
            w01VarP = wh1.p(context, context.getPackageName(), Integer.toString(packageInfo.versionCode));
        } catch (Throwable unused2) {
            w01VarP = null;
        }
        this.f3861c.j = w01VarP;
        if (this.f3860b < 4) {
            if (w01VarP != null && w01VarP.W() && !w01VarP.k0().equals("0000000000000000000000000000000000000000000000000000000000000000") && w01VarP.o0() && w01VarP.p0().v() && w01VarP.p0().w() != -2) {
                return;
            }
            eb2 eb2Var2 = this.f3861c;
            int i2 = this.f3860b + 1;
            if (eb2Var2.n) {
                Future<?> futureSubmit = eb2Var2.f4296b.submit(new cb2(eb2Var2, i2));
                if (i2 == 0) {
                    eb2Var2.k = futureSubmit;
                }
            }
        }
    }
}
