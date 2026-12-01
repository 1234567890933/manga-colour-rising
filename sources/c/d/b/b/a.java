package c.d.b.b;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewParent;
import b.b.i.a1;
import c.d.b.b.n.c;
import c.d.b.b.t.n;
import c.d.b.b.t.o;
import c.d.b.b.t.p;
import c.d.b.b.t.q;
import c.d.b.b.y.g;
import c.d.b.b.y.i;
import c.d.d.g.d;
import c.d.d.g.f;
import c.d.d.m.e;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.KotlinVersion;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static void A(View view, g gVar) {
        c.d.b.b.q.a aVar = gVar.f10263b.f10269b;
        if (aVar != null && aVar.f10163a) {
            float fO = o(view);
            g.b bVar = gVar.f10263b;
            if (bVar.n != fO) {
                bVar.n = fO;
                gVar.y();
            }
        }
    }

    public static String B(d.a.a.a aVar) {
        switch (aVar.ordinal()) {
            case 0:
                return "float";
            case 1:
                return "int";
            case 2:
            case 7:
                return "byte";
            case 3:
                return "long";
            case 4:
                return "string";
            case 5:
                return "bool";
            case 6:
                return "short";
            default:
                throw new IllegalArgumentException("DataType error: DataType " + aVar + " is not supported yet");
        }
    }

    public static PorterDuffColorFilter C(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(drawable.getState(), 0), mode);
    }

    public static void a(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static void b(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static <T> T c(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    public static d<?> d(String str, String str2) {
        final c.d.d.m.a aVar = new c.d.d.m.a(str, str2);
        d.b bVarA = d.a(e.class);
        bVarA.f10370d = 1;
        bVarA.c(new f(aVar) { // from class: c.d.d.g.c

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Object f10361a;

            {
                this.f10361a = aVar;
            }

            @Override // c.d.d.g.f
            public Object a(e eVar) {
                return this.f10361a;
            }
        });
        return bVarA.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Animator e(c cVar, float f, float f2, float f3) {
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(cVar, (Property<c, V>) c.C0091c.f10087a, (TypeEvaluator) c.b.f10085b, (Object[]) new c.e[]{new c.e(f, f2, f3)});
        c.e revealInfo = cVar.getRevealInfo();
        if (revealInfo == null) {
            throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
        }
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal((View) cVar, (int) f, (int) f2, revealInfo.f10091c, f3);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfObject, animatorCreateCircularReveal);
        return animatorSet;
    }

    public static c.d.b.b.y.d f(int i) {
        if (i != 0) {
            return i != 1 ? new i() : new c.d.b.b.y.e();
        }
        return new i();
    }

    public static String g() {
        try {
            return KotlinVersion.CURRENT.toString();
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }

    public static float h(float f, float f2, float f3, float f4) {
        return (float) Math.hypot(f3 - f, f4 - f2);
    }

    public static void i(View view, p pVar) {
        AtomicInteger atomicInteger = b.i.j.p.f1567a;
        b.i.j.p.q(view, new n(pVar, new q(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom())));
        if (view.isAttachedToWindow()) {
            view.requestApplyInsets();
        } else {
            view.addOnAttachStateChangeListener(new o());
        }
    }

    public static int j(Context context, int i, int i2) {
        TypedValue typedValueW = w(context, i);
        return typedValueW != null ? typedValueW.data : i2;
    }

    public static int k(View view, int i) {
        return y(view.getContext(), i, view.getClass().getCanonicalName());
    }

    public static ColorStateList l(Context context, TypedArray typedArray, int i) {
        int resourceId;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0) {
            ThreadLocal<TypedValue> threadLocal = b.b.d.a.a.f776a;
            ColorStateList colorStateList = context.getColorStateList(resourceId);
            if (colorStateList != null) {
                return colorStateList;
            }
        }
        return typedArray.getColorStateList(i);
    }

    public static ColorStateList m(Context context, a1 a1Var, int i) {
        int resourceId;
        if (a1Var.f923b.hasValue(i) && (resourceId = a1Var.f923b.getResourceId(i, 0)) != 0) {
            ThreadLocal<TypedValue> threadLocal = b.b.d.a.a.f776a;
            ColorStateList colorStateList = context.getColorStateList(resourceId);
            if (colorStateList != null) {
                return colorStateList;
            }
        }
        return a1Var.c(i);
    }

    public static Drawable n(Context context, TypedArray typedArray, int i) {
        int resourceId;
        Drawable drawableA;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (drawableA = b.b.d.a.a.a(context, resourceId)) == null) ? typedArray.getDrawable(i) : drawableA;
    }

    public static float o(View view) {
        float elevation = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            AtomicInteger atomicInteger = b.i.j.p.f1567a;
            elevation += ((View) parent).getElevation();
        }
        return elevation;
    }

    public static boolean p(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static boolean q(Context context) {
        return context.getResources().getConfiguration().fontScale >= 2.0f;
    }

    public static boolean r(View view) {
        AtomicInteger atomicInteger = b.i.j.p.f1567a;
        return view.getLayoutDirection() == 1;
    }

    public static int s(int i, int i2, float f) {
        return b.i.d.a.a(b.i.d.a.c(i2, Math.round(Color.alpha(i2) * f)), i);
    }

    public static float t(float f, float f2, float f3) {
        return (f3 * f2) + ((1.0f - f3) * f);
    }

    public static PorterDuff.Mode u(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void v(AnimatorSet animatorSet, List<Animator> list) {
        int size = list.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            Animator animator = list.get(i);
            jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        valueAnimatorOfInt.setDuration(jMax);
        list.add(0, valueAnimatorOfInt);
        animatorSet.playTogether(list);
    }

    public static TypedValue w(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean x(Context context, int i, boolean z) {
        TypedValue typedValueW = w(context, i);
        if (typedValueW == null || typedValueW.type != 18) {
            return z;
        }
        return typedValueW.data != 0;
    }

    public static int y(Context context, int i, String str) {
        TypedValue typedValueW = w(context, i);
        if (typedValueW != null) {
            return typedValueW.data;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i)));
    }

    public static void z(View view, float f) {
        Drawable background = view.getBackground();
        if (background instanceof g) {
            g gVar = (g) background;
            g.b bVar = gVar.f10263b;
            if (bVar.o != f) {
                bVar.o = f;
                gVar.y();
            }
        }
    }
}
