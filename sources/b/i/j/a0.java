package b.i.j;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a0 f1503b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f1504a;

    public static class a extends d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static Field f1505d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static boolean f1506e = false;
        public static Constructor<WindowInsets> f = null;
        public static boolean g = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WindowInsets f1507b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b.i.d.b f1508c;

        /* JADX WARN: Code duplicated, block: B:17:0x0037  */
        /* JADX WARN: Code duplicated, block: B:34:0x003c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:36:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        public a() throws IllegalAccessException, InstantiationException, InvocationTargetException {
            Constructor<WindowInsets> constructor;
            if (!f1506e) {
                try {
                    f1505d = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e2) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e2);
                }
                f1506e = true;
            }
            Field field = f1505d;
            WindowInsets windowInsets = null;
            if (field != null) {
                try {
                    WindowInsets windowInsets2 = (WindowInsets) field.get(null);
                    if (windowInsets2 != null) {
                        windowInsets = new WindowInsets(windowInsets2);
                    } else {
                        if (!g) {
                            try {
                                f = WindowInsets.class.getConstructor(Rect.class);
                            } catch (ReflectiveOperationException e3) {
                                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e3);
                            }
                            g = true;
                        }
                        constructor = f;
                        if (constructor != null) {
                            try {
                                windowInsets = constructor.newInstance(new Rect());
                            } catch (ReflectiveOperationException e4) {
                                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e4);
                            }
                        }
                    }
                } catch (ReflectiveOperationException e5) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e5);
                }
            } else {
                if (!g) {
                    f = WindowInsets.class.getConstructor(Rect.class);
                    g = true;
                }
                constructor = f;
                if (constructor != null) {
                    windowInsets = constructor.newInstance(new Rect());
                }
            }
            this.f1507b = windowInsets;
        }

        public a(a0 a0Var) {
            super(a0Var);
            this.f1507b = a0Var.h();
        }

        @Override // b.i.j.a0.d
        public a0 a() {
            a0 a0VarI = a0.i(this.f1507b);
            a0VarI.f1504a.l(null);
            a0VarI.f1504a.n(this.f1508c);
            return a0VarI;
        }

        @Override // b.i.j.a0.d
        public void b(b.i.d.b bVar) {
            this.f1508c = bVar;
        }

        @Override // b.i.j.a0.d
        public void c(b.i.d.b bVar) {
            WindowInsets windowInsets = this.f1507b;
            if (windowInsets != null) {
                this.f1507b = windowInsets.replaceSystemWindowInsets(bVar.f1407a, bVar.f1408b, bVar.f1409c, bVar.f1410d);
            }
        }
    }

    public static class b extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WindowInsets.Builder f1509b;

        public b() {
            this.f1509b = new WindowInsets.Builder();
        }

        public b(a0 a0Var) {
            super(a0Var);
            WindowInsets windowInsetsH = a0Var.h();
            this.f1509b = windowInsetsH != null ? new WindowInsets.Builder(windowInsetsH) : new WindowInsets.Builder();
        }

        @Override // b.i.j.a0.d
        public a0 a() {
            a0 a0VarI = a0.i(this.f1509b.build());
            a0VarI.f1504a.l(null);
            return a0VarI;
        }

        @Override // b.i.j.a0.d
        public void b(b.i.d.b bVar) {
            this.f1509b.setStableInsets(bVar.c());
        }

        @Override // b.i.j.a0.d
        public void c(b.i.d.b bVar) {
            this.f1509b.setSystemWindowInsets(bVar.c());
        }
    }

    public static class c extends b {
        public c() {
        }

        public c(a0 a0Var) {
            super(a0Var);
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a0 f1510a;

        public d() {
            this.f1510a = new a0((a0) null);
        }

        public d(a0 a0Var) {
            this.f1510a = a0Var;
        }

        public a0 a() {
            throw null;
        }

        public void b(b.i.d.b bVar) {
            throw null;
        }

        public void c(b.i.d.b bVar) {
            throw null;
        }
    }

    public static class e extends j {
        public static boolean h = false;
        public static Method i;
        public static Class<?> j;
        public static Class<?> k;
        public static Field l;
        public static Field m;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WindowInsets f1511c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public b.i.d.b[] f1512d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public b.i.d.b f1513e;
        public a0 f;
        public b.i.d.b g;

        public e(a0 a0Var, WindowInsets windowInsets) {
            super(a0Var);
            this.f1513e = null;
            this.f1511c = windowInsets;
        }

        @Override // b.i.j.a0.j
        public void d(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!h) {
                try {
                    i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                    j = Class.forName("android.view.ViewRootImpl");
                    Class<?> cls = Class.forName("android.view.View$AttachInfo");
                    k = cls;
                    l = cls.getDeclaredField("mVisibleInsets");
                    m = j.getDeclaredField("mAttachInfo");
                    l.setAccessible(true);
                    m.setAccessible(true);
                } catch (ReflectiveOperationException e2) {
                    StringBuilder sbJ = c.a.a.a.a.j("Failed to get visible insets. (Reflection error). ");
                    sbJ.append(e2.getMessage());
                    Log.e("WindowInsetsCompat", sbJ.toString(), e2);
                }
                h = true;
            }
            Method method = i;
            b.i.d.b bVarA = null;
            if (method != null && k != null && l != null) {
                try {
                    Object objInvoke = method.invoke(view, new Object[0]);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    } else {
                        Rect rect = (Rect) l.get(m.get(objInvoke));
                        if (rect != null) {
                            bVarA = b.i.d.b.a(rect.left, rect.top, rect.right, rect.bottom);
                        }
                    }
                } catch (ReflectiveOperationException e3) {
                    StringBuilder sbJ2 = c.a.a.a.a.j("Failed to get visible insets. (Reflection error). ");
                    sbJ2.append(e3.getMessage());
                    Log.e("WindowInsetsCompat", sbJ2.toString(), e3);
                }
            }
            if (bVarA == null) {
                bVarA = b.i.d.b.f1406e;
            }
            this.g = bVarA;
        }

        @Override // b.i.j.a0.j
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.g, ((e) obj).g);
            }
            return false;
        }

        @Override // b.i.j.a0.j
        public final b.i.d.b h() {
            if (this.f1513e == null) {
                this.f1513e = b.i.d.b.a(this.f1511c.getSystemWindowInsetLeft(), this.f1511c.getSystemWindowInsetTop(), this.f1511c.getSystemWindowInsetRight(), this.f1511c.getSystemWindowInsetBottom());
            }
            return this.f1513e;
        }

        @Override // b.i.j.a0.j
        public a0 i(int i2, int i3, int i4, int i5) {
            d bVar;
            a0 a0VarI = a0.i(this.f1511c);
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 30) {
                bVar = new c(a0VarI);
            } else {
                bVar = i6 >= 29 ? new b(a0VarI) : new a(a0VarI);
            }
            bVar.c(a0.e(h(), i2, i3, i4, i5));
            bVar.b(a0.e(g(), i2, i3, i4, i5));
            return bVar.a();
        }

        @Override // b.i.j.a0.j
        public boolean k() {
            return this.f1511c.isRound();
        }

        @Override // b.i.j.a0.j
        public void l(b.i.d.b[] bVarArr) {
            this.f1512d = bVarArr;
        }

        @Override // b.i.j.a0.j
        public void m(a0 a0Var) {
            this.f = a0Var;
        }
    }

    public static class f extends e {
        public b.i.d.b n;

        public f(a0 a0Var, WindowInsets windowInsets) {
            super(a0Var, windowInsets);
            this.n = null;
        }

        @Override // b.i.j.a0.j
        public a0 b() {
            return a0.i(this.f1511c.consumeStableInsets());
        }

        @Override // b.i.j.a0.j
        public a0 c() {
            return a0.i(this.f1511c.consumeSystemWindowInsets());
        }

        @Override // b.i.j.a0.j
        public final b.i.d.b g() {
            if (this.n == null) {
                this.n = b.i.d.b.a(this.f1511c.getStableInsetLeft(), this.f1511c.getStableInsetTop(), this.f1511c.getStableInsetRight(), this.f1511c.getStableInsetBottom());
            }
            return this.n;
        }

        @Override // b.i.j.a0.j
        public boolean j() {
            return this.f1511c.isConsumed();
        }

        @Override // b.i.j.a0.j
        public void n(b.i.d.b bVar) {
            this.n = bVar;
        }
    }

    public static class g extends f {
        public g(a0 a0Var, WindowInsets windowInsets) {
            super(a0Var, windowInsets);
        }

        @Override // b.i.j.a0.j
        public a0 a() {
            return a0.i(this.f1511c.consumeDisplayCutout());
        }

        @Override // b.i.j.a0.j
        public b.i.j.d e() {
            DisplayCutout displayCutout = this.f1511c.getDisplayCutout();
            if (displayCutout == null) {
                return null;
            }
            return new b.i.j.d(displayCutout);
        }

        @Override // b.i.j.a0.e, b.i.j.a0.j
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Objects.equals(this.f1511c, gVar.f1511c) && Objects.equals(this.g, gVar.g);
        }

        @Override // b.i.j.a0.j
        public int hashCode() {
            return this.f1511c.hashCode();
        }
    }

    public static class h extends g {
        public b.i.d.b o;
        public b.i.d.b p;
        public b.i.d.b q;

        public h(a0 a0Var, WindowInsets windowInsets) {
            super(a0Var, windowInsets);
            this.o = null;
            this.p = null;
            this.q = null;
        }

        @Override // b.i.j.a0.j
        public b.i.d.b f() {
            if (this.p == null) {
                this.p = b.i.d.b.b(this.f1511c.getMandatorySystemGestureInsets());
            }
            return this.p;
        }

        @Override // b.i.j.a0.e, b.i.j.a0.j
        public a0 i(int i, int i2, int i3, int i4) {
            return a0.i(this.f1511c.inset(i, i2, i3, i4));
        }

        @Override // b.i.j.a0.f, b.i.j.a0.j
        public void n(b.i.d.b bVar) {
        }
    }

    public static class i extends h {
        public static final a0 r = a0.i(WindowInsets.CONSUMED);

        public i(a0 a0Var, WindowInsets windowInsets) {
            super(a0Var, windowInsets);
        }

        @Override // b.i.j.a0.e, b.i.j.a0.j
        public final void d(View view) {
        }
    }

    public static class j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a0 f1514b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a0 f1515a;

        static {
            d bVar;
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                bVar = new c();
            } else {
                bVar = i >= 29 ? new b() : new a();
            }
            f1514b = bVar.a().f1504a.a().f1504a.b().f1504a.c();
        }

        public j(a0 a0Var) {
            this.f1515a = a0Var;
        }

        public a0 a() {
            return this.f1515a;
        }

        public a0 b() {
            return this.f1515a;
        }

        public a0 c() {
            return this.f1515a;
        }

        public void d(View view) {
        }

        public b.i.j.d e() {
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return k() == jVar.k() && j() == jVar.j() && Objects.equals(h(), jVar.h()) && Objects.equals(g(), jVar.g()) && Objects.equals(e(), jVar.e());
        }

        public b.i.d.b f() {
            return h();
        }

        public b.i.d.b g() {
            return b.i.d.b.f1406e;
        }

        public b.i.d.b h() {
            return b.i.d.b.f1406e;
        }

        public int hashCode() {
            return Objects.hash(Boolean.valueOf(k()), Boolean.valueOf(j()), h(), g(), e());
        }

        public a0 i(int i, int i2, int i3, int i4) {
            return f1514b;
        }

        public boolean j() {
            return false;
        }

        public boolean k() {
            return false;
        }

        public void l(b.i.d.b[] bVarArr) {
        }

        public void m(a0 a0Var) {
        }

        public void n(b.i.d.b bVar) {
        }
    }

    static {
        f1503b = Build.VERSION.SDK_INT >= 30 ? i.r : j.f1514b;
    }

    public a0(WindowInsets windowInsets) {
        int i2 = Build.VERSION.SDK_INT;
        this.f1504a = i2 >= 30 ? new i(this, windowInsets) : i2 >= 29 ? new h(this, windowInsets) : i2 >= 28 ? new g(this, windowInsets) : new f(this, windowInsets);
    }

    public a0(a0 a0Var) {
        this.f1504a = new j(this);
    }

    public static b.i.d.b e(b.i.d.b bVar, int i2, int i3, int i4, int i5) {
        int iMax = Math.max(0, bVar.f1407a - i2);
        int iMax2 = Math.max(0, bVar.f1408b - i3);
        int iMax3 = Math.max(0, bVar.f1409c - i4);
        int iMax4 = Math.max(0, bVar.f1410d - i5);
        return (iMax == i2 && iMax2 == i3 && iMax3 == i4 && iMax4 == i5) ? bVar : b.i.d.b.a(iMax, iMax2, iMax3, iMax4);
    }

    public static a0 i(WindowInsets windowInsets) {
        return j(windowInsets, null);
    }

    public static a0 j(WindowInsets windowInsets, View view) {
        Objects.requireNonNull(windowInsets);
        a0 a0Var = new a0(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            a0Var.f1504a.m(p.i(view));
            a0Var.f1504a.d(view.getRootView());
        }
        return a0Var;
    }

    @Deprecated
    public int a() {
        return this.f1504a.h().f1410d;
    }

    @Deprecated
    public int b() {
        return this.f1504a.h().f1407a;
    }

    @Deprecated
    public int c() {
        return this.f1504a.h().f1409c;
    }

    @Deprecated
    public int d() {
        return this.f1504a.h().f1408b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a0) {
            return Objects.equals(this.f1504a, ((a0) obj).f1504a);
        }
        return false;
    }

    public boolean f() {
        return this.f1504a.j();
    }

    @Deprecated
    public a0 g(int i2, int i3, int i4, int i5) {
        d bVar;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            bVar = new c(this);
        } else {
            bVar = i6 >= 29 ? new b(this) : new a(this);
        }
        bVar.c(b.i.d.b.a(i2, i3, i4, i5));
        return bVar.a();
    }

    public WindowInsets h() {
        j jVar = this.f1504a;
        if (jVar instanceof e) {
            return ((e) jVar).f1511c;
        }
        return null;
    }

    public int hashCode() {
        j jVar = this.f1504a;
        if (jVar == null) {
            return 0;
        }
        return jVar.hashCode();
    }
}
