package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b.i.j.p;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.c<View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10800a;

    public class a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f10801b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f10802c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ c.d.b.b.r.a f10803d;

        public a(View view, int i, c.d.b.b.r.a aVar) {
            this.f10801b = view;
            this.f10802c = i;
            this.f10803d = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f10801b.getViewTreeObserver().removeOnPreDrawListener(this);
            ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
            if (expandableBehavior.f10800a == this.f10802c) {
                c.d.b.b.r.a aVar = this.f10803d;
                expandableBehavior.C((View) aVar, this.f10801b, aVar.a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f10800a = 0;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10800a = 0;
    }

    public final boolean B(boolean z) {
        if (!z) {
            return this.f10800a == 1;
        }
        int i = this.f10800a;
        return i == 0 || i == 2;
    }

    public abstract boolean C(View view, View view2, boolean z, boolean z2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean g(CoordinatorLayout coordinatorLayout, View view, View view2) {
        c.d.b.b.r.a aVar = (c.d.b.b.r.a) view2;
        if (!B(aVar.a())) {
            return false;
        }
        this.f10800a = aVar.a() ? 1 : 2;
        return C((View) aVar, view, aVar.a(), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, View view, int i) {
        c.d.b.b.r.a aVar;
        AtomicInteger atomicInteger = p.f1567a;
        if (!view.isLaidOut()) {
            List<View> listE = coordinatorLayout.e(view);
            int size = listE.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    aVar = null;
                    break;
                }
                View view2 = listE.get(i2);
                if (d(coordinatorLayout, view, view2)) {
                    aVar = (c.d.b.b.r.a) view2;
                    break;
                }
                i2++;
            }
            if (aVar != null && B(aVar.a())) {
                int i3 = aVar.a() ? 1 : 2;
                this.f10800a = i3;
                view.getViewTreeObserver().addOnPreDrawListener(new a(view, i3, aVar));
            }
        }
        return false;
    }
}
