package b.w;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class b extends b.w.h {
    public int[] y = new int[2];
    public static final String[] z = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final Property<Drawable, PointF> A = new a(PointF.class, "boundsOrigin");
    public static final Property<i, PointF> B = new C0048b(PointF.class, "topLeft");
    public static final Property<i, PointF> C = new c(PointF.class, "bottomRight");
    public static final Property<View, PointF> D = new d(PointF.class, "bottomRight");
    public static final Property<View, PointF> E = new e(PointF.class, "topLeft");
    public static final Property<View, PointF> F = new f(PointF.class, "position");
    public static b.w.f G = new b.w.f();

    public static class a extends Property<Drawable, PointF> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rect f2137a;

        public a(Class cls, String str) {
            super(cls, str);
            this.f2137a = new Rect();
        }

        @Override // android.util.Property
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f2137a);
            Rect rect = this.f2137a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        public void set(Drawable drawable, PointF pointF) {
            Drawable drawable2 = drawable;
            PointF pointF2 = pointF;
            drawable2.copyBounds(this.f2137a);
            this.f2137a.offsetTo(Math.round(pointF2.x), Math.round(pointF2.y));
            drawable2.setBounds(this.f2137a);
        }
    }

    /* JADX INFO: renamed from: b.w.b$b, reason: collision with other inner class name */
    public static class C0048b extends Property<i, PointF> {
        public C0048b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        public void set(i iVar, PointF pointF) {
            i iVar2 = iVar;
            PointF pointF2 = pointF;
            Objects.requireNonNull(iVar2);
            iVar2.f2141a = Math.round(pointF2.x);
            int iRound = Math.round(pointF2.y);
            iVar2.f2142b = iRound;
            int i = iVar2.f + 1;
            iVar2.f = i;
            if (i == iVar2.g) {
                s.b(iVar2.f2145e, iVar2.f2141a, iRound, iVar2.f2143c, iVar2.f2144d);
                iVar2.f = 0;
                iVar2.g = 0;
            }
        }
    }

    public static class c extends Property<i, PointF> {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        public void set(i iVar, PointF pointF) {
            i iVar2 = iVar;
            PointF pointF2 = pointF;
            Objects.requireNonNull(iVar2);
            iVar2.f2143c = Math.round(pointF2.x);
            int iRound = Math.round(pointF2.y);
            iVar2.f2144d = iRound;
            int i = iVar2.g + 1;
            iVar2.g = i;
            if (iVar2.f == i) {
                s.b(iVar2.f2145e, iVar2.f2141a, iVar2.f2142b, iVar2.f2143c, iRound);
                iVar2.f = 0;
                iVar2.g = 0;
            }
        }
    }

    public static class d extends Property<View, PointF> {
        public d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            s.b(view2, view2.getLeft(), view2.getTop(), Math.round(pointF2.x), Math.round(pointF2.y));
        }
    }

    public static class e extends Property<View, PointF> {
        public e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            s.b(view2, Math.round(pointF2.x), Math.round(pointF2.y), view2.getRight(), view2.getBottom());
        }
    }

    public static class f extends Property<View, PointF> {
        public f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            int iRound = Math.round(pointF2.x);
            int iRound2 = Math.round(pointF2.y);
            s.b(view2, iRound, iRound2, view2.getWidth() + iRound, view2.getHeight() + iRound2);
        }
    }

    public class g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i f2138a;
        private i mViewBounds;

        public g(b bVar, i iVar) {
            this.f2138a = iVar;
            this.mViewBounds = iVar;
        }
    }

    public class h extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2139a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f2140b;

        public h(b bVar, ViewGroup viewGroup) {
            this.f2140b = viewGroup;
        }

        @Override // b.w.k, b.w.h.d
        public void b(b.w.h hVar) {
            r.a(this.f2140b, false);
            this.f2139a = true;
        }

        @Override // b.w.k, b.w.h.d
        public void c(b.w.h hVar) {
            r.a(this.f2140b, false);
        }

        @Override // b.w.k, b.w.h.d
        public void d(b.w.h hVar) {
            r.a(this.f2140b, true);
        }

        @Override // b.w.h.d
        public void e(b.w.h hVar) {
            if (!this.f2139a) {
                r.a(this.f2140b, false);
            }
            hVar.v(this);
        }
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2143c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2144d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public View f2145e;
        public int f;
        public int g;

        public i(View view) {
            this.f2145e = view;
        }
    }

    public final void H(p pVar) {
        View view = pVar.f2182b;
        AtomicInteger atomicInteger = b.i.j.p.f1567a;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        pVar.f2181a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        pVar.f2181a.put("android:changeBounds:parent", pVar.f2182b.getParent());
    }

    @Override // b.w.h
    public void d(p pVar) {
        H(pVar);
    }

    @Override // b.w.h
    public void g(p pVar) {
        H(pVar);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0114  */
    @Override // b.w.h
    public Animator k(ViewGroup viewGroup, p pVar, p pVar2) {
        int i2;
        b bVar;
        Path pathA;
        Property<View, PointF> property;
        Animator animatorN;
        if (pVar == null || pVar2 == null) {
            return null;
        }
        Map<String, Object> map = pVar.f2181a;
        Map<String, Object> map2 = pVar2.f2181a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = pVar2.f2182b;
        Rect rect = (Rect) pVar.f2181a.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) pVar2.f2181a.get("android:changeBounds:bounds");
        int i3 = rect.left;
        int i4 = rect2.left;
        int i5 = rect.top;
        int i6 = rect2.top;
        int i7 = rect.right;
        int i8 = rect2.right;
        int i9 = rect.bottom;
        int i10 = rect2.bottom;
        int i11 = i7 - i3;
        int i12 = i9 - i5;
        int i13 = i8 - i4;
        int i14 = i10 - i6;
        Rect rect3 = (Rect) pVar.f2181a.get("android:changeBounds:clip");
        Rect rect4 = (Rect) pVar2.f2181a.get("android:changeBounds:clip");
        if ((i11 == 0 || i12 == 0) && (i13 == 0 || i14 == 0)) {
            i2 = 0;
        } else {
            i2 = (i3 == i4 && i5 == i6) ? 0 : 1;
            if (i7 != i8 || i9 != i10) {
                i2++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i2++;
        }
        int i15 = i2;
        if (i15 <= 0) {
            return null;
        }
        s.b(view, i3, i5, i7, i9);
        if (i15 == 2) {
            if (i11 == i13 && i12 == i14) {
                bVar = this;
                pathA = bVar.u.a(i3, i5, i4, i6);
                property = F;
            } else {
                bVar = this;
                i iVar = new i(view);
                ObjectAnimator objectAnimatorN = b.v.c.N(iVar, B, bVar.u.a(i3, i5, i4, i6));
                ObjectAnimator objectAnimatorN2 = b.v.c.N(iVar, C, bVar.u.a(i7, i9, i8, i10));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorN, objectAnimatorN2);
                animatorSet.addListener(new g(bVar, iVar));
                animatorN = animatorSet;
            }
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                r.a(viewGroup4, true);
                bVar.a(new h(bVar, viewGroup4));
            }
            return animatorN;
        }
        bVar = this;
        if (i3 == i4 && i5 == i6) {
            pathA = bVar.u.a(i7, i9, i8, i10);
            property = D;
        } else {
            pathA = bVar.u.a(i3, i5, i4, i6);
            property = E;
        }
        animatorN = b.v.c.N(view, property, pathA);
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup5 = (ViewGroup) view.getParent();
            r.a(viewGroup5, true);
            bVar.a(new h(bVar, viewGroup5));
        }
        return animatorN;
    }

    @Override // b.w.h
    public String[] p() {
        return z;
    }
}
