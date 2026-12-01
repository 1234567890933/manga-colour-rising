package c.d.b.b.o;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f10102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f10103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f10104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ColorStateList f10105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10106e;
    public final c.d.b.b.y.j f;

    public b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i, c.d.b.b.y.j jVar, Rect rect) {
        b.i.b.e.e(rect.left);
        b.i.b.e.e(rect.top);
        b.i.b.e.e(rect.right);
        b.i.b.e.e(rect.bottom);
        this.f10102a = rect;
        this.f10103b = colorStateList2;
        this.f10104c = colorStateList;
        this.f10105d = colorStateList3;
        this.f10106e = i;
        this.f = jVar;
    }

    public static b a(Context context, int i) {
        if (!(i != 0)) {
            throw new IllegalArgumentException("Cannot create a CalendarItemStyle with a styleResId of 0");
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, c.d.b.b.b.r);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
        ColorStateList colorStateListL = c.d.b.b.a.l(context, typedArrayObtainStyledAttributes, 4);
        ColorStateList colorStateListL2 = c.d.b.b.a.l(context, typedArrayObtainStyledAttributes, 9);
        ColorStateList colorStateListL3 = c.d.b.b.a.l(context, typedArrayObtainStyledAttributes, 7);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        c.d.b.b.y.j jVarA = c.d.b.b.y.j.a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0), typedArrayObtainStyledAttributes.getResourceId(6, 0), new c.d.b.b.y.a(0)).a();
        typedArrayObtainStyledAttributes.recycle();
        return new b(colorStateListL, colorStateListL2, colorStateListL3, dimensionPixelSize, jVarA, rect);
    }

    public void b(TextView textView) {
        c.d.b.b.y.g gVar = new c.d.b.b.y.g();
        c.d.b.b.y.g gVar2 = new c.d.b.b.y.g();
        gVar.setShapeAppearanceModel(this.f);
        gVar2.setShapeAppearanceModel(this.f);
        gVar.q(this.f10104c);
        gVar.u(this.f10106e, this.f10105d);
        textView.setTextColor(this.f10103b);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f10103b.withAlpha(30), gVar, gVar2);
        Rect rect = this.f10102a;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom);
        AtomicInteger atomicInteger = b.i.j.p.f1567a;
        textView.setBackground(insetDrawable);
    }
}
