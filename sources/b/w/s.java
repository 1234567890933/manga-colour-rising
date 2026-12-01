package b.w;

import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f2189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Property<View, Float> f2190b;

    public static class a extends Property<View, Float> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(View view) {
            return Float.valueOf(s.a(view));
        }

        @Override // android.util.Property
        public void set(View view, Float f) {
            float fFloatValue = f.floatValue();
            s.f2189a.e(view, fFloatValue);
        }
    }

    public static class b extends Property<View, Rect> {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Rect get(View view) {
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            return view.getClipBounds();
        }

        @Override // android.util.Property
        public void set(View view, Rect rect) {
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            view.setClipBounds(rect);
        }
    }

    static {
        f2189a = Build.VERSION.SDK_INT >= 29 ? new x() : new w();
        f2190b = new a(Float.class, "translationAlpha");
        new b(Rect.class, "clipBounds");
    }

    public static float a(View view) {
        return f2189a.b(view);
    }

    public static void b(View view, int i, int i2, int i3, int i4) {
        f2189a.d(view, i, i2, i3, i4);
    }
}
