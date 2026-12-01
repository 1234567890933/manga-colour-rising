package b.b.i;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
public class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TypedArray f923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f924c;

    public a1(Context context, TypedArray typedArray) {
        this.f922a = context;
        this.f923b = typedArray;
    }

    public static a1 q(Context context, AttributeSet attributeSet, int[] iArr) {
        return new a1(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static a1 r(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new a1(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public boolean a(int i, boolean z) {
        return this.f923b.getBoolean(i, z);
    }

    public int b(int i, int i2) {
        return this.f923b.getColor(i, i2);
    }

    public ColorStateList c(int i) {
        int resourceId;
        if (this.f923b.hasValue(i) && (resourceId = this.f923b.getResourceId(i, 0)) != 0) {
            Context context = this.f922a;
            ThreadLocal<TypedValue> threadLocal = b.b.d.a.a.f776a;
            ColorStateList colorStateList = context.getColorStateList(resourceId);
            if (colorStateList != null) {
                return colorStateList;
            }
        }
        return this.f923b.getColorStateList(i);
    }

    public float d(int i, float f) {
        return this.f923b.getDimension(i, f);
    }

    public int e(int i, int i2) {
        return this.f923b.getDimensionPixelOffset(i, i2);
    }

    public int f(int i, int i2) {
        return this.f923b.getDimensionPixelSize(i, i2);
    }

    public Drawable g(int i) {
        int resourceId;
        return (!this.f923b.hasValue(i) || (resourceId = this.f923b.getResourceId(i, 0)) == 0) ? this.f923b.getDrawable(i) : b.b.d.a.a.a(this.f922a, resourceId);
    }

    public Drawable h(int i) {
        int resourceId;
        Drawable drawableG;
        if (!this.f923b.hasValue(i) || (resourceId = this.f923b.getResourceId(i, 0)) == 0) {
            return null;
        }
        j jVarA = j.a();
        Context context = this.f922a;
        synchronized (jVarA) {
            drawableG = jVarA.f998a.g(context, resourceId, true);
        }
        return drawableG;
    }

    public Typeface i(int i, int i2, b.i.c.b.h.a aVar) {
        int resourceId = this.f923b.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f924c == null) {
            this.f924c = new TypedValue();
        }
        Context context = this.f922a;
        TypedValue typedValue = this.f924c;
        ThreadLocal<TypedValue> threadLocal = b.i.c.b.h.f1396a;
        if (context.isRestricted()) {
            return null;
        }
        return b.i.c.b.h.a(context, resourceId, typedValue, i2, aVar, null, true, false);
    }

    public int j(int i, int i2) {
        return this.f923b.getInt(i, i2);
    }

    public int k(int i, int i2) {
        return this.f923b.getInteger(i, i2);
    }

    public int l(int i, int i2) {
        return this.f923b.getLayoutDimension(i, i2);
    }

    public int m(int i, int i2) {
        return this.f923b.getResourceId(i, i2);
    }

    public String n(int i) {
        return this.f923b.getString(i);
    }

    public CharSequence o(int i) {
        return this.f923b.getText(i);
    }

    public boolean p(int i) {
        return this.f923b.hasValue(i);
    }
}
