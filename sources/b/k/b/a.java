package b.k.b;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import b.f.i;
import b.i.j.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends b.i.j.a {
    public static final Rect n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    public static final b.k.b.b<b.i.j.b0.b> o = new C0035a();
    public static final b.k.b.c<i<b.i.j.b0.b>, b.i.j.b0.b> p = new b();
    public final AccessibilityManager h;
    public final View i;
    public c j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f1615d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f1616e = new Rect();
    public final Rect f = new Rect();
    public final int[] g = new int[2];
    public int k = Integer.MIN_VALUE;
    public int l = Integer.MIN_VALUE;
    private int m = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: b.k.b.a$a, reason: collision with other inner class name */
    public static class C0035a implements b.k.b.b<b.i.j.b0.b> {
        public void a(Object obj, Rect rect) {
            ((b.i.j.b0.b) obj).f1521a.getBoundsInParent(rect);
        }
    }

    public static class b implements b.k.b.c<i<b.i.j.b0.b>, b.i.j.b0.b> {
    }

    public class c extends b.i.j.b0.c {
        public c() {
        }

        @Override // b.i.j.b0.c
        public b.i.j.b0.b a(int i) {
            return new b.i.j.b0.b(AccessibilityNodeInfo.obtain(a.this.q(i).f1521a));
        }

        @Override // b.i.j.b0.c
        public b.i.j.b0.b b(int i) {
            int i2 = i == 2 ? a.this.k : a.this.l;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return new b.i.j.b0.b(AccessibilityNodeInfo.obtain(a.this.q(i2).f1521a));
        }

        @Override // b.i.j.b0.c
        public boolean c(int i, int i2, Bundle bundle) {
            int i3;
            a aVar = a.this;
            if (i == -1) {
                View view = aVar.i;
                AtomicInteger atomicInteger = p.f1567a;
                return view.performAccessibilityAction(i2, bundle);
            }
            boolean z = true;
            if (i2 == 1) {
                return aVar.v(i);
            }
            if (i2 == 2) {
                return aVar.k(i);
            }
            if (i2 != 64) {
                return i2 != 128 ? aVar.r(i, i2, bundle) : aVar.j(i);
            }
            if (aVar.h.isEnabled() && aVar.h.isTouchExplorationEnabled() && (i3 = aVar.k) != i) {
                if (i3 != Integer.MIN_VALUE) {
                    aVar.j(i3);
                }
                aVar.k = i;
                aVar.i.invalidate();
                aVar.w(i, 32768);
            } else {
                z = false;
            }
            return z;
        }
    }

    public a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.i = view;
        this.h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        AtomicInteger atomicInteger = p.f1567a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    @Override // b.i.j.a
    public b.i.j.b0.c b(View view) {
        if (this.j == null) {
            this.j = new c();
        }
        return this.j;
    }

    @Override // b.i.j.a
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f1500a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // b.i.j.a
    public void d(View view, b.i.j.b0.b bVar) {
        this.f1500a.onInitializeAccessibilityNodeInfo(view, bVar.f1521a);
        s(bVar);
    }

    public final boolean j(int i) {
        if (this.k != i) {
            return false;
        }
        this.k = Integer.MIN_VALUE;
        this.i.invalidate();
        w(i, 65536);
        return true;
    }

    public final boolean k(int i) {
        if (this.l != i) {
            return false;
        }
        this.l = Integer.MIN_VALUE;
        u(i, false);
        w(i, 8);
        return true;
    }

    public final b.i.j.b0.b l(int i) {
        AccessibilityNodeInfo accessibilityNodeInfo;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        b.i.j.b0.b bVar = new b.i.j.b0.b(accessibilityNodeInfoObtain);
        accessibilityNodeInfoObtain.setEnabled(true);
        bVar.f1521a.setFocusable(true);
        bVar.f1521a.setClassName("android.view.View");
        Rect rect = n;
        bVar.f1521a.setBoundsInParent(rect);
        bVar.f1521a.setBoundsInScreen(rect);
        View view = this.i;
        bVar.f1522b = -1;
        bVar.f1521a.setParent(view);
        t(i, bVar);
        if (bVar.g() == null && bVar.e() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        bVar.f1521a.getBoundsInParent(this.f1616e);
        if (this.f1616e.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = bVar.f1521a.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        int i2 = 128;
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        bVar.f1521a.setPackageName(this.i.getContext().getPackageName());
        View view2 = this.i;
        bVar.f1523c = i;
        bVar.f1521a.setSource(view2, i);
        boolean z = false;
        if (this.k == i) {
            bVar.f1521a.setAccessibilityFocused(true);
            accessibilityNodeInfo = bVar.f1521a;
        } else {
            bVar.f1521a.setAccessibilityFocused(false);
            accessibilityNodeInfo = bVar.f1521a;
            i2 = 64;
        }
        accessibilityNodeInfo.addAction(i2);
        boolean z2 = this.l == i;
        if (z2) {
            bVar.f1521a.addAction(2);
        } else if (bVar.f1521a.isFocusable()) {
            bVar.f1521a.addAction(1);
        }
        bVar.f1521a.setFocused(z2);
        this.i.getLocationOnScreen(this.g);
        bVar.f1521a.getBoundsInScreen(this.f1615d);
        if (this.f1615d.equals(rect)) {
            bVar.f1521a.getBoundsInParent(this.f1615d);
            if (bVar.f1522b != -1) {
                b.i.j.b0.b bVar2 = new b.i.j.b0.b(AccessibilityNodeInfo.obtain());
                for (int i3 = bVar.f1522b; i3 != -1; i3 = bVar2.f1522b) {
                    View view3 = this.i;
                    bVar2.f1522b = -1;
                    bVar2.f1521a.setParent(view3, -1);
                    bVar2.f1521a.setBoundsInParent(n);
                    t(i3, bVar2);
                    bVar2.f1521a.getBoundsInParent(this.f1616e);
                    Rect rect2 = this.f1615d;
                    Rect rect3 = this.f1616e;
                    rect2.offset(rect3.left, rect3.top);
                }
                bVar2.f1521a.recycle();
            }
            this.f1615d.offset(this.g[0] - this.i.getScrollX(), this.g[1] - this.i.getScrollY());
        }
        if (this.i.getLocalVisibleRect(this.f)) {
            this.f.offset(this.g[0] - this.i.getScrollX(), this.g[1] - this.i.getScrollY());
            if (this.f1615d.intersect(this.f)) {
                bVar.f1521a.setBoundsInScreen(this.f1615d);
                Rect rect4 = this.f1615d;
                if (rect4 != null && !rect4.isEmpty() && this.i.getWindowVisibility() == 0) {
                    View view4 = this.i;
                    do {
                        Object parent = view4.getParent();
                        if (!(parent instanceof View)) {
                            if (parent == null) {
                                break;
                            }
                            z = true;
                            break;
                        }
                        view4 = (View) parent;
                        if (view4.getAlpha() <= 0.0f) {
                            break;
                        }
                    } while (view4.getVisibility() == 0);
                }
                if (z) {
                    bVar.f1521a.setVisibleToUser(true);
                }
            }
        }
        return bVar;
    }

    public final boolean m(MotionEvent motionEvent) {
        int i;
        if (!this.h.isEnabled() || !this.h.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iN = n(motionEvent.getX(), motionEvent.getY());
            int i2 = this.m;
            if (i2 != iN) {
                this.m = iN;
                w(iN, 128);
                w(i2, 256);
            }
            return iN != Integer.MIN_VALUE;
        }
        if (action != 10 || (i = this.m) == Integer.MIN_VALUE) {
            return false;
        }
        if (i != Integer.MIN_VALUE) {
            this.m = Integer.MIN_VALUE;
            w(Integer.MIN_VALUE, 128);
            w(i, 256);
        }
        return true;
    }

    public abstract int n(float f, float f2);

    public abstract void o(List<Integer> list);

    /* JADX WARN: Code duplicated, block: B:117:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00de  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:67:0x0109  */
    /* JADX WARN: Code duplicated, block: B:70:0x012c  */
    /* JADX WARN: Code duplicated, block: B:72:0x012f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0185  */
    public final boolean p(int i, Rect rect) {
        Object obj;
        b.i.j.b0.b bVar;
        int iE;
        int iWidth;
        int iG;
        Rect rect2;
        int i2;
        b.i.j.b0.b bVar2;
        boolean z;
        int i3;
        int iD;
        int iE2;
        int iHeight;
        ArrayList arrayList = new ArrayList();
        o(arrayList);
        i iVar = new i();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            iVar.f(i4, l(i4));
        }
        int i5 = this.l;
        b.i.j.b0.b bVar3 = i5 == Integer.MIN_VALUE ? null : (b.i.j.b0.b) iVar.c(i5);
        int i6 = -1;
        if (i == 1 || i == 2) {
            View view = this.i;
            AtomicInteger atomicInteger = p.f1567a;
            boolean z2 = view.getLayoutDirection() == 1;
            b.k.b.c<i<b.i.j.b0.b>, b.i.j.b0.b> cVar = p;
            b.k.b.b<b.i.j.b0.b> bVar4 = o;
            Objects.requireNonNull((b) cVar);
            int iG2 = iVar.g();
            ArrayList arrayList2 = new ArrayList(iG2);
            for (int i7 = 0; i7 < iG2; i7++) {
                arrayList2.add((b.i.j.b0.b) iVar.f1183c[i7]);
            }
            Collections.sort(arrayList2, new d(z2, bVar4));
            if (i == 1) {
                int size = arrayList2.size();
                if (bVar3 != null) {
                    size = arrayList2.indexOf(bVar3);
                }
                int i8 = size - 1;
                if (i8 >= 0) {
                    obj = arrayList2.get(i8);
                } else {
                    obj = null;
                }
            } else {
                if (i != 2) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
                int size2 = arrayList2.size();
                int iLastIndexOf = (bVar3 == null ? -1 : arrayList2.lastIndexOf(bVar3)) + 1;
                if (iLastIndexOf < size2) {
                    obj = arrayList2.get(iLastIndexOf);
                } else {
                    obj = null;
                }
            }
            bVar = (b.i.j.b0.b) obj;
        } else {
            if (i != 17 && i != 33 && i != 66 && i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect3 = new Rect();
            int i9 = this.l;
            if (i9 != Integer.MIN_VALUE) {
                q(i9).f1521a.getBoundsInParent(rect3);
            } else if (rect != null) {
                rect3.set(rect);
            } else {
                View view2 = this.i;
                int width = view2.getWidth();
                int height = view2.getHeight();
                if (i == 17) {
                    rect3.set(width, 0, width, height);
                } else if (i == 33) {
                    rect3.set(0, height, width, height);
                } else if (i == 66) {
                    rect3.set(-1, 0, -1, height);
                } else {
                    if (i != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    rect3.set(0, -1, width, -1);
                }
            }
            b.k.b.c<i<b.i.j.b0.b>, b.i.j.b0.b> cVar2 = p;
            b.k.b.b<b.i.j.b0.b> bVar5 = o;
            Rect rect4 = new Rect(rect3);
            if (i != 17) {
                if (i == 33) {
                    iHeight = rect3.height() + 1;
                } else if (i == 66) {
                    iWidth = -(rect3.width() + 1);
                } else {
                    if (i != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    iHeight = -(rect3.height() + 1);
                }
                rect4.offset(0, iHeight);
                Objects.requireNonNull((b) cVar2);
                iG = iVar.g();
                rect2 = new Rect();
                bVar = null;
                for (i2 = 0; i2 < iG; i2++) {
                    bVar2 = (b.i.j.b0.b) iVar.f1183c[i2];
                    if (bVar2 == bVar3) {
                        ((C0035a) bVar5).a(bVar2, rect2);
                        if (b.i.b.e.B(rect3, rect2, i)) {
                            if (b.i.b.e.B(rect3, rect4, i) && !b.i.b.e.a(i, rect3, rect2, rect4)) {
                                if (!b.i.b.e.a(i, rect3, rect4, rect2)) {
                                    int iD2 = b.i.b.e.D(i, rect3, rect2);
                                    int iE3 = b.i.b.e.E(i, rect3, rect2);
                                    i3 = (iE3 * iE3) + (iD2 * 13 * iD2);
                                    iD = b.i.b.e.D(i, rect3, rect4);
                                    iE2 = b.i.b.e.E(i, rect3, rect4);
                                    if (i3 < (iE2 * iE2) + (iD * 13 * iD)) {
                                    }
                                }
                                z = false;
                            }
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            rect4.set(rect2);
                            bVar = bVar2;
                        }
                    }
                }
            } else {
                iWidth = rect3.width() + 1;
            }
            rect4.offset(iWidth, 0);
            Objects.requireNonNull((b) cVar2);
            iG = iVar.g();
            rect2 = new Rect();
            bVar = null;
            while (i2 < iG) {
                bVar2 = (b.i.j.b0.b) iVar.f1183c[i2];
                if (bVar2 == bVar3) {
                    ((C0035a) bVar5).a(bVar2, rect2);
                    if (b.i.b.e.B(rect3, rect2, i)) {
                        if (b.i.b.e.B(rect3, rect4, i)) {
                            if (!b.i.b.e.a(i, rect3, rect4, rect2)) {
                                int iD3 = b.i.b.e.D(i, rect3, rect2);
                                int iE4 = b.i.b.e.E(i, rect3, rect2);
                                i3 = (iE4 * iE4) + (iD3 * 13 * iD3);
                                iD = b.i.b.e.D(i, rect3, rect4);
                                iE2 = b.i.b.e.E(i, rect3, rect4);
                                if (i3 < (iE2 * iE2) + (iD * 13 * iD)) {
                                }
                            }
                            z = false;
                        }
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        rect4.set(rect2);
                        bVar = bVar2;
                    }
                }
            }
        }
        b.i.j.b0.b bVar6 = bVar;
        if (bVar6 == null) {
            iE = Integer.MIN_VALUE;
        } else {
            for (int i10 = 0; i10 < iVar.f1184d; i10++) {
                if (iVar.f1183c[i10] == bVar6) {
                    i6 = i10;
                    break;
                }
            }
            iE = iVar.e(i6);
        }
        return v(iE);
    }

    public b.i.j.b0.b q(int i) {
        if (i != -1) {
            return l(i);
        }
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(this.i);
        b.i.j.b0.b bVar = new b.i.j.b0.b(accessibilityNodeInfoObtain);
        View view = this.i;
        AtomicInteger atomicInteger = p.f1567a;
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        o(arrayList);
        if (bVar.f1521a.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            bVar.f1521a.addChild(this.i, ((Integer) arrayList.get(i2)).intValue());
        }
        return bVar;
    }

    public abstract boolean r(int i, int i2, Bundle bundle);

    public void s(b.i.j.b0.b bVar) {
    }

    public abstract void t(int i, b.i.j.b0.b bVar);

    public void u(int i, boolean z) {
    }

    public final boolean v(int i) {
        int i2;
        if ((!this.i.isFocused() && !this.i.requestFocus()) || (i2 = this.l) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            k(i2);
        }
        this.l = i;
        u(i, true);
        w(i, 8);
        return true;
    }

    public final boolean w(int i, int i2) {
        ViewParent parent;
        AccessibilityEvent accessibilityEventObtain;
        if (i == Integer.MIN_VALUE || !this.h.isEnabled() || (parent = this.i.getParent()) == null) {
            return false;
        }
        if (i != -1) {
            accessibilityEventObtain = AccessibilityEvent.obtain(i2);
            b.i.j.b0.b bVarQ = q(i);
            accessibilityEventObtain.getText().add(bVarQ.g());
            accessibilityEventObtain.setContentDescription(bVarQ.e());
            accessibilityEventObtain.setScrollable(bVarQ.f1521a.isScrollable());
            accessibilityEventObtain.setPassword(bVarQ.f1521a.isPassword());
            accessibilityEventObtain.setEnabled(bVarQ.f1521a.isEnabled());
            accessibilityEventObtain.setChecked(bVarQ.f1521a.isChecked());
            if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
                throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            }
            accessibilityEventObtain.setClassName(bVarQ.f1521a.getClassName());
            accessibilityEventObtain.setSource(this.i, i);
            accessibilityEventObtain.setPackageName(this.i.getContext().getPackageName());
        } else {
            accessibilityEventObtain = AccessibilityEvent.obtain(i2);
            this.i.onInitializeAccessibilityEvent(accessibilityEventObtain);
        }
        return parent.requestSendAccessibilityEvent(this.i, accessibilityEventObtain);
    }

    public final void x(int i) {
        int i2 = this.m;
        if (i2 == i) {
            return;
        }
        this.m = i;
        w(i, 128);
        w(i2, 256);
    }
}
