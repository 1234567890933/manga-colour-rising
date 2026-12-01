package c.d.b.a.a.v.b;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.res.Configuration;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.im;
import c.d.b.a.e.a.o2;
import c.d.b.a.e.a.w2;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(24)
public class n1 extends m1 {
    @Override // c.d.b.a.a.v.b.d
    public final boolean o(Activity activity, Configuration configuration) {
        o2<Boolean> o2Var = w2.E2;
        ct2 ct2Var = ct2.j;
        if (!((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            return false;
        }
        if (((Boolean) ct2Var.f.a(w2.G2)).booleanValue()) {
            return activity.isInMultiWindowMode();
        }
        int iD = im.d(activity.getResources().getDisplayMetrics(), configuration.screenHeightDp);
        int iD2 = im.d(activity.getResources().getDisplayMetrics(), configuration.screenWidthDp);
        WindowManager windowManager = (WindowManager) activity.getApplicationContext().getSystemService("window");
        g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        DisplayMetrics displayMetricsK = g1.K(windowManager);
        int i = displayMetricsK.heightPixels;
        int i2 = displayMetricsK.widthPixels;
        int identifier = activity.getResources().getIdentifier("status_bar_height", "dimen", "android");
        int dimensionPixelSize = identifier > 0 ? activity.getResources().getDimensionPixelSize(identifier) : 0;
        int iIntValue = ((Integer) ct2Var.f.a(w2.C2)).intValue() * ((int) Math.round(((double) activity.getResources().getDisplayMetrics().density) + 0.5d));
        if (Math.abs(i - (iD + dimensionPixelSize)) <= iIntValue) {
            return !(Math.abs(i2 - iD2) <= iIntValue);
        }
        return true;
    }
}
