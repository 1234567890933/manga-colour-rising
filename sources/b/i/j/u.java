package b.i.j;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class u implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a0 f1580a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f1581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f1582c;

    public u(View view, k kVar) {
        this.f1581b = view;
        this.f1582c = kVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        a0 a0VarJ = a0.j(windowInsets, view);
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            View view2 = this.f1581b;
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view2.getTag(R.id.tag_window_insets_animation_callback);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view2, windowInsets);
            }
            if (a0VarJ.equals(this.f1580a)) {
                return this.f1582c.a(view, a0VarJ).h();
            }
        }
        this.f1580a = a0VarJ;
        a0 a0VarA = this.f1582c.a(view, a0VarJ);
        if (i >= 30) {
            return a0VarA.h();
        }
        AtomicInteger atomicInteger = p.f1567a;
        view.requestApplyInsets();
        return a0VarA.h();
    }
}
