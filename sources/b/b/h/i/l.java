package b.b.h.i;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f903e;
    public View f;
    public boolean h;
    public m.a i;
    public k j;
    public PopupWindow.OnDismissListener k;
    public int g = 8388611;
    public final PopupWindow.OnDismissListener l = new a();

    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            l.this.c();
        }
    }

    public l(Context context, g gVar, View view, boolean z, int i, int i2) {
        this.f899a = context;
        this.f900b = gVar;
        this.f = view;
        this.f901c = z;
        this.f902d = i;
        this.f903e = i2;
    }

    public k a() {
        if (this.j == null) {
            Display defaultDisplay = ((WindowManager) this.f899a.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            k dVar = Math.min(point.x, point.y) >= this.f899a.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width) ? new d(this.f899a, this.f, this.f902d, this.f903e, this.f901c) : new q(this.f899a, this.f900b, this.f, this.f902d, this.f903e, this.f901c);
            dVar.d(this.f900b);
            dVar.l(this.l);
            dVar.h(this.f);
            dVar.h0(this.i);
            dVar.i(this.h);
            dVar.j(this.g);
            this.j = dVar;
        }
        return this.j;
    }

    public boolean b() {
        k kVar = this.j;
        return kVar != null && kVar.c();
    }

    public void c() {
        this.j = null;
        PopupWindow.OnDismissListener onDismissListener = this.k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void d(m.a aVar) {
        this.i = aVar;
        k kVar = this.j;
        if (kVar != null) {
            kVar.h0(aVar);
        }
    }

    public final void e(int i, int i2, boolean z, boolean z2) {
        k kVarA = a();
        kVarA.m(z2);
        if (z) {
            int i3 = this.g;
            View view = this.f;
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i -= this.f.getWidth();
            }
            kVarA.k(i);
            kVarA.n(i2);
            int i4 = (int) ((this.f899a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            kVarA.f898b = new Rect(i - i4, i2 - i4, i + i4, i2 + i4);
        }
        kVarA.a();
    }

    public boolean f() {
        if (b()) {
            return true;
        }
        if (this.f == null) {
            return false;
        }
        e(0, 0, false, false);
        return true;
    }
}
