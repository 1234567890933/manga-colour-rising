package c.d.b.a.e.a;

import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d8 implements f8<ir> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.f8
    public final void a(ir irVar, Map map) {
        ir irVar2 = irVar;
        WindowManager windowManager = (WindowManager) irVar2.getContext().getSystemService("window");
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        DisplayMetrics displayMetricsK = c.d.b.a.a.v.b.g1.K(windowManager);
        int i = displayMetricsK.widthPixels;
        int i2 = displayMetricsK.heightPixels;
        int[] iArr = new int[2];
        HashMap map2 = new HashMap();
        ((View) irVar2).getLocationInWindow(iArr);
        map2.put("xInPixels", Integer.valueOf(iArr[0]));
        map2.put("yInPixels", Integer.valueOf(iArr[1]));
        map2.put("windowWidthInPixels", Integer.valueOf(i));
        map2.put("windowHeightInPixels", Integer.valueOf(i2));
        irVar2.c("locationReady", map2);
        b.v.c.t1("GET LOCATION COMPILED");
    }
}
