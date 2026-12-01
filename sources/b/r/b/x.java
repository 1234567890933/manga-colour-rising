package b.r.b;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class x extends b.i.j.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RecyclerView f2001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f2002e;

    public static class a extends b.i.j.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final x f2003d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Map<View, b.i.j.a> f2004e = new WeakHashMap();

        public a(x xVar) {
            this.f2003d = xVar;
        }

        @Override // b.i.j.a
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            b.i.j.a aVar = this.f2004e.get(view);
            return aVar != null ? aVar.a(view, accessibilityEvent) : this.f1500a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // b.i.j.a
        public b.i.j.b0.c b(View view) {
            b.i.j.a aVar = this.f2004e.get(view);
            return aVar != null ? aVar.b(view) : super.b(view);
        }

        @Override // b.i.j.a
        public void c(View view, AccessibilityEvent accessibilityEvent) {
            b.i.j.a aVar = this.f2004e.get(view);
            if (aVar != null) {
                aVar.c(view, accessibilityEvent);
            } else {
                this.f1500a.onInitializeAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // b.i.j.a
        public void d(View view, b.i.j.b0.b bVar) {
            if (!this.f2003d.j() && this.f2003d.f2001d.getLayoutManager() != null) {
                this.f2003d.f2001d.getLayoutManager().l0(view, bVar);
                b.i.j.a aVar = this.f2004e.get(view);
                if (aVar != null) {
                    aVar.d(view, bVar);
                    return;
                }
            }
            this.f1500a.onInitializeAccessibilityNodeInfo(view, bVar.f1521a);
        }

        @Override // b.i.j.a
        public void e(View view, AccessibilityEvent accessibilityEvent) {
            b.i.j.a aVar = this.f2004e.get(view);
            if (aVar != null) {
                aVar.e(view, accessibilityEvent);
            } else {
                this.f1500a.onPopulateAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // b.i.j.a
        public boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            b.i.j.a aVar = this.f2004e.get(viewGroup);
            return aVar != null ? aVar.f(viewGroup, view, accessibilityEvent) : this.f1500a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        @Override // b.i.j.a
        public boolean g(View view, int i, Bundle bundle) {
            if (this.f2003d.j() || this.f2003d.f2001d.getLayoutManager() == null) {
                return super.g(view, i, bundle);
            }
            b.i.j.a aVar = this.f2004e.get(view);
            if (aVar != null) {
                if (aVar.g(view, i, bundle)) {
                    return true;
                }
            } else if (super.g(view, i, bundle)) {
                return true;
            }
            RecyclerView.m layoutManager = this.f2003d.f2001d.getLayoutManager();
            RecyclerView.s sVar = layoutManager.f229b.f207c;
            return layoutManager.D0();
        }

        @Override // b.i.j.a
        public void h(View view, int i) {
            b.i.j.a aVar = this.f2004e.get(view);
            if (aVar != null) {
                aVar.h(view, i);
            } else {
                this.f1500a.sendAccessibilityEvent(view, i);
            }
        }

        @Override // b.i.j.a
        public void i(View view, AccessibilityEvent accessibilityEvent) {
            b.i.j.a aVar = this.f2004e.get(view);
            if (aVar != null) {
                aVar.i(view, accessibilityEvent);
            } else {
                this.f1500a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            }
        }
    }

    public x(RecyclerView recyclerView) {
        this.f2001d = recyclerView;
        a aVar = this.f2002e;
        this.f2002e = aVar == null ? new a(this) : aVar;
    }

    @Override // b.i.j.a
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f1500a.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || j()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().j0(accessibilityEvent);
        }
    }

    @Override // b.i.j.a
    public void d(View view, b.i.j.b0.b bVar) {
        this.f1500a.onInitializeAccessibilityNodeInfo(view, bVar.f1521a);
        if (j() || this.f2001d.getLayoutManager() == null) {
            return;
        }
        RecyclerView.m layoutManager = this.f2001d.getLayoutManager();
        RecyclerView recyclerView = layoutManager.f229b;
        RecyclerView.s sVar = recyclerView.f207c;
        RecyclerView.x xVar = recyclerView.h0;
        if (recyclerView.canScrollVertically(-1) || layoutManager.f229b.canScrollHorizontally(-1)) {
            bVar.f1521a.addAction(8192);
            bVar.f1521a.setScrollable(true);
        }
        if (layoutManager.f229b.canScrollVertically(1) || layoutManager.f229b.canScrollHorizontally(1)) {
            bVar.f1521a.addAction(4096);
            bVar.f1521a.setScrollable(true);
        }
        bVar.i(b.i.j.b0.b.C0030b.a(layoutManager.T(sVar, xVar), layoutManager.A(sVar, xVar), layoutManager.X(), layoutManager.U()));
    }

    @Override // b.i.j.a
    public boolean g(View view, int i, Bundle bundle) {
        if (super.g(view, i, bundle)) {
            return true;
        }
        if (j() || this.f2001d.getLayoutManager() == null) {
            return false;
        }
        RecyclerView.m layoutManager = this.f2001d.getLayoutManager();
        RecyclerView.s sVar = layoutManager.f229b.f207c;
        return layoutManager.C0(i);
    }

    public boolean j() {
        return this.f2001d.M();
    }
}
