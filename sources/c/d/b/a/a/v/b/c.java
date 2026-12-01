package c.d.b.a.a.v.b;

import android.annotation.TargetApi;
import android.app.Activity;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.w2;
import java.util.Locale;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
@TargetApi(28)
public final class c extends o1 {
    public static final void s(boolean z, Activity activity) {
        Window window = activity.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        int i = attributes.layoutInDisplayCutoutMode;
        int i2 = true != z ? 2 : 1;
        if (i2 != i) {
            attributes.layoutInDisplayCutoutMode = i2;
            window.setAttributes(attributes);
        }
    }

    @Override // c.d.b.a.a.v.b.d
    public final void q(final Activity activity) {
        if (((Boolean) ct2.j.f.a(w2.H0)).booleanValue() && ((y0) c.d.b.a.a.v.u.B.g.e()).j() == null && !activity.isInMultiWindowMode()) {
            s(true, activity);
            activity.getWindow().getDecorView().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener(this, activity) { // from class: c.d.b.a.a.v.b.b

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final Activity f3047a;

                {
                    this.f3047a = activity;
                }

                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    v0 v0VarE;
                    Activity activity2 = this.f3047a;
                    c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
                    if (((y0) uVar.g.e()).j() == null) {
                        DisplayCutout displayCutout = windowInsets.getDisplayCutout();
                        String strConcat = "";
                        if (displayCutout != null) {
                            v0VarE = uVar.g.e();
                            for (Rect rect : displayCutout.getBoundingRects()) {
                                String str = String.format(Locale.US, "%d,%d,%d,%d", Integer.valueOf(rect.left), Integer.valueOf(rect.top), Integer.valueOf(rect.right), Integer.valueOf(rect.bottom));
                                if (!TextUtils.isEmpty(strConcat)) {
                                    strConcat = String.valueOf(strConcat).concat("|");
                                }
                                String strValueOf = String.valueOf(strConcat);
                                String strValueOf2 = String.valueOf(str);
                                strConcat = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
                            }
                        } else {
                            v0VarE = uVar.g.e();
                        }
                        ((y0) v0VarE).m(strConcat);
                    }
                    c.s(false, activity2);
                    return view.onApplyWindowInsets(windowInsets);
                }
            });
        }
    }
}
