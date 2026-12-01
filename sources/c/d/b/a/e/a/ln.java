package c.d.b.a.e.a;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class ln {
    public static final void a(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        mn mnVar = new mn(view, onGlobalLayoutListener);
        ViewTreeObserver viewTreeObserverA = mnVar.a();
        if (viewTreeObserverA != null) {
            viewTreeObserverA.addOnGlobalLayoutListener(mnVar);
        }
    }

    public static final void b(View view, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener) {
        nn nnVar = new nn(view, onScrollChangedListener);
        ViewTreeObserver viewTreeObserverA = nnVar.a();
        if (viewTreeObserverA != null) {
            viewTreeObserverA.addOnScrollChangedListener(nnVar);
        }
    }
}
