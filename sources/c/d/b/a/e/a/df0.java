package c.d.b.a.e.a;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class df0 extends r5 implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, eg0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference<View> f4095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, WeakReference<View>> f4096c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<String, WeakReference<View>> f4097d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, WeakReference<View>> f4098e = new HashMap();

    @GuardedBy("this")
    public fe0 f;
    public hl2 g;

    public df0(View view, HashMap<String, View> map, HashMap<String, View> map2) {
        view.setOnTouchListener(this);
        view.setOnClickListener(this);
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        ln lnVar = uVar.A;
        ln.a(view, this);
        ln lnVar2 = uVar.A;
        ln.b(view, this);
        this.f4095b = new WeakReference<>(view);
        for (Map.Entry<String, View> entry : map.entrySet()) {
            String key = entry.getKey();
            View value = entry.getValue();
            if (value != null) {
                this.f4096c.put(key, new WeakReference<>(value));
                if (!"1098".equals(key) && !"3011".equals(key)) {
                    value.setOnTouchListener(this);
                    value.setClickable(true);
                    value.setOnClickListener(this);
                }
            }
        }
        this.f4098e.putAll(this.f4096c);
        for (Map.Entry<String, View> entry2 : map2.entrySet()) {
            View value2 = entry2.getValue();
            if (value2 != null) {
                this.f4097d.put(entry2.getKey(), new WeakReference<>(value2));
                value2.setOnTouchListener(this);
                value2.setClickable(false);
            }
        }
        this.f4098e.putAll(this.f4097d);
        this.g = new hl2(view.getContext(), view);
    }

    @Override // c.d.b.a.e.a.eg0
    public final synchronized void J1(String str, View view, boolean z) {
        this.f4098e.put(str, new WeakReference<>(view));
        if (!"1098".equals(str) && !"3011".equals(str)) {
            this.f4096c.put(str, new WeakReference<>(view));
            view.setClickable(true);
            view.setOnClickListener(this);
            view.setOnTouchListener(this);
        }
    }

    @Override // c.d.b.a.e.a.eg0
    public final View T1() {
        return this.f4095b.get();
    }

    @Override // c.d.b.a.e.a.eg0
    public final FrameLayout X() {
        return null;
    }

    @Override // c.d.b.a.e.a.eg0
    public final hl2 f() {
        return this.g;
    }

    @Override // c.d.b.a.e.a.eg0
    public final synchronized Map<String, WeakReference<View>> h() {
        return this.f4098e;
    }

    @Override // c.d.b.a.e.a.eg0
    public final synchronized Map<String, WeakReference<View>> j() {
        return this.f4096c;
    }

    @Override // c.d.b.a.e.a.eg0
    public final synchronized Map<String, WeakReference<View>> k() {
        return this.f4097d;
    }

    @Override // c.d.b.a.e.a.eg0
    public final synchronized JSONObject n() {
        return null;
    }

    @Override // android.view.View.OnClickListener
    public final synchronized void onClick(View view) {
        fe0 fe0Var = this.f;
        if (fe0Var != null) {
            fe0Var.l(view, T1(), h(), j(), true);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final synchronized void onGlobalLayout() {
        fe0 fe0Var = this.f;
        if (fe0Var != null) {
            fe0Var.m(T1(), h(), j(), fe0.n(T1()));
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final synchronized void onScrollChanged() {
        fe0 fe0Var = this.f;
        if (fe0Var != null) {
            fe0Var.m(T1(), h(), j(), fe0.n(T1()));
        }
    }

    @Override // android.view.View.OnTouchListener
    public final synchronized boolean onTouch(View view, MotionEvent motionEvent) {
        fe0 fe0Var = this.f;
        if (fe0Var != null) {
            View viewT1 = T1();
            synchronized (fe0Var) {
                fe0Var.k.a(view, motionEvent, viewT1);
            }
        }
        return false;
    }

    @Override // c.d.b.a.e.a.eg0
    public final synchronized String p() {
        return "1007";
    }

    @Override // c.d.b.a.e.a.eg0
    public final synchronized c.d.b.a.c.a u() {
        return null;
    }

    @Override // c.d.b.a.e.a.eg0
    public final synchronized View z3(String str) {
        WeakReference<View> weakReference = this.f4098e.get(str);
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }
}
