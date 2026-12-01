package c.d.b.a.e.a;

import android.content.Context;
import android.os.Handler;
import android.view.WindowManager;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ll1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5883a;

    public final void a(Context context) {
        wh1.T(context, "Application Context cannot be null");
        if (this.f5883a) {
            return;
        }
        this.f5883a = true;
        im1 im1VarA = im1.a();
        Objects.requireNonNull(im1VarA);
        im1VarA.f5229b = new zl1(new Handler(), context, new xl1(), im1VarA);
        dm1.f.f4141a = context.getApplicationContext();
        WindowManager windowManager = tm1.f7525a;
        tm1.f7527c = context.getResources().getDisplayMetrics().density;
        tm1.f7525a = (WindowManager) context.getSystemService("window");
        fm1.f4593b.f4594a = context.getApplicationContext();
    }
}
