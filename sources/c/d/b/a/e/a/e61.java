package c.d.b.a.e.a;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.view.ViewGroup;
import android.view.Window;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class e61 implements o81<f61> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt1 f4254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewGroup f4255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f4256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set<String> f4257d;

    public e61(dt1 dt1Var, ViewGroup viewGroup, Context context, Set<String> set) {
        this.f4254a = dt1Var;
        this.f4257d = set;
        this.f4255b = viewGroup;
        this.f4256c = context;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<f61> zza() {
        return this.f4254a.d(new Callable(this) { // from class: c.d.b.a.e.a.d61

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final e61 f4042a;

            {
                this.f4042a = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                e61 e61Var = this.f4042a;
                Objects.requireNonNull(e61Var);
                o2<Boolean> o2Var = w2.u3;
                ct2 ct2Var = ct2.j;
                if (((Boolean) ct2Var.f.a(o2Var)).booleanValue() && e61Var.f4255b != null && e61Var.f4257d.contains("banner")) {
                    return new f61(Boolean.valueOf(e61Var.f4255b.isHardwareAccelerated()));
                }
                boolean zBooleanValue = ((Boolean) ct2Var.f.a(w2.v3)).booleanValue();
                Boolean boolValueOf = null;
                if (zBooleanValue && e61Var.f4257d.contains("native")) {
                    Context context = e61Var.f4256c;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        Window window = activity.getWindow();
                        if (window == null || (window.getAttributes().flags & 16777216) == 0) {
                            try {
                                boolValueOf = Boolean.valueOf((activity.getPackageManager().getActivityInfo(activity.getComponentName(), 0).flags & 512) != 0);
                            } catch (PackageManager.NameNotFoundException unused) {
                            }
                        } else {
                            boolValueOf = Boolean.TRUE;
                        }
                        return new f61(boolValueOf);
                    }
                }
                return new f61(null);
            }
        });
    }
}
