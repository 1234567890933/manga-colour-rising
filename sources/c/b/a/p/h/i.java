package c.b.a.p.h;

import android.content.Context;
import android.graphics.Point;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class i<T extends View, Z> extends c.b.a.p.h.a<Z> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f2856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f2857c;

    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static Integer f2858d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f2859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<g> f2860b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ViewTreeObserverOnPreDrawListenerC0073a f2861c;

        /* JADX INFO: renamed from: c.b.a.p.h.i$a$a, reason: collision with other inner class name */
        public static final class ViewTreeObserverOnPreDrawListenerC0073a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final WeakReference<a> f2862b;

            public ViewTreeObserverOnPreDrawListenerC0073a(a aVar) {
                this.f2862b = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.f2862b.get();
                if (aVar == null || aVar.f2860b.isEmpty()) {
                    return true;
                }
                int iD = aVar.d();
                int iC = aVar.c();
                if (!aVar.e(iD, iC)) {
                    return true;
                }
                Iterator it = new ArrayList(aVar.f2860b).iterator();
                while (it.hasNext()) {
                    ((g) it.next()).e(iD, iC);
                }
                aVar.a();
                return true;
            }
        }

        public a(View view) {
            this.f2859a = view;
        }

        public void a() {
            ViewTreeObserver viewTreeObserver = this.f2859a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f2861c);
            }
            this.f2861c = null;
            this.f2860b.clear();
        }

        public final int b(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.f2859a.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            Context context = this.f2859a.getContext();
            if (f2858d == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                Objects.requireNonNull(windowManager, "Argument must not be null");
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f2858d = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f2858d.intValue();
        }

        public final int c() {
            int paddingBottom = this.f2859a.getPaddingBottom() + this.f2859a.getPaddingTop();
            ViewGroup.LayoutParams layoutParams = this.f2859a.getLayoutParams();
            return b(this.f2859a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingBottom);
        }

        public final int d() {
            int paddingRight = this.f2859a.getPaddingRight() + this.f2859a.getPaddingLeft();
            ViewGroup.LayoutParams layoutParams = this.f2859a.getLayoutParams();
            return b(this.f2859a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        }

        public final boolean e(int i, int i2) {
            if (i > 0 || i == Integer.MIN_VALUE) {
                return i2 > 0 || i2 == Integer.MIN_VALUE;
            }
            return false;
        }
    }

    public i(T t) {
        Objects.requireNonNull(t, "Argument must not be null");
        this.f2856b = t;
        this.f2857c = new a(t);
    }

    @Override // c.b.a.p.h.h
    public void a(g gVar) {
        this.f2857c.f2860b.remove(gVar);
    }

    @Override // c.b.a.p.h.h
    public c.b.a.p.b f() {
        Object tag = this.f2856b.getTag(R.id.glide_custom_view_target_tag);
        if (tag == null) {
            return null;
        }
        if (tag instanceof c.b.a.p.b) {
            return (c.b.a.p.b) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // c.b.a.p.h.h
    public void h(g gVar) throws Throwable {
        a aVar = this.f2857c;
        int iD = aVar.d();
        int iC = aVar.c();
        if (aVar.e(iD, iC)) {
            ((c.b.a.p.g) gVar).e(iD, iC);
            return;
        }
        if (!aVar.f2860b.contains(gVar)) {
            aVar.f2860b.add(gVar);
        }
        if (aVar.f2861c == null) {
            ViewTreeObserver viewTreeObserver = aVar.f2859a.getViewTreeObserver();
            a.ViewTreeObserverOnPreDrawListenerC0073a viewTreeObserverOnPreDrawListenerC0073a = new a.ViewTreeObserverOnPreDrawListenerC0073a(aVar);
            aVar.f2861c = viewTreeObserverOnPreDrawListenerC0073a;
            viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0073a);
        }
    }

    @Override // c.b.a.p.h.h
    public void j(c.b.a.p.b bVar) {
        this.f2856b.setTag(R.id.glide_custom_view_target_tag, bVar);
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("Target for: ");
        sbJ.append(this.f2856b);
        return sbJ.toString();
    }
}
