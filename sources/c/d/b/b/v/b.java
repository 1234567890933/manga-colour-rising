package c.d.b.b.v;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import b.i.c.b.h;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f10240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f10241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10244e;
    public final float f;
    public final float g;
    public final float h;
    public final boolean i;
    public final float j;
    public float k;
    public final int l;
    public boolean m = false;
    public Typeface n;

    public class a extends h.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f10245a;

        public a(d dVar) {
            this.f10245a = dVar;
        }

        @Override // b.i.c.b.h.a
        public void d(int i) {
            b.this.m = true;
            this.f10245a.a(i);
        }

        @Override // b.i.c.b.h.a
        public void e(Typeface typeface) {
            b bVar = b.this;
            bVar.n = Typeface.create(typeface, bVar.f10243d);
            b bVar2 = b.this;
            bVar2.m = true;
            this.f10245a.b(bVar2.n, false);
        }
    }

    public b(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, c.d.b.b.b.E);
        this.k = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.f10240a = c.d.b.b.a.l(context, typedArrayObtainStyledAttributes, 3);
        c.d.b.b.a.l(context, typedArrayObtainStyledAttributes, 4);
        c.d.b.b.a.l(context, typedArrayObtainStyledAttributes, 5);
        this.f10243d = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f10244e = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i2 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.l = typedArrayObtainStyledAttributes.getResourceId(i2, 0);
        this.f10242c = typedArrayObtainStyledAttributes.getString(i2);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f10241b = c.d.b.b.a.l(context, typedArrayObtainStyledAttributes, 6);
        this.f = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.g = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.h = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i, c.d.b.b.b.w);
        this.i = typedArrayObtainStyledAttributes2.hasValue(0);
        this.j = typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void a() {
        Typeface typeface;
        String str;
        if (this.n == null && (str = this.f10242c) != null) {
            this.n = Typeface.create(str, this.f10243d);
        }
        if (this.n == null) {
            int i = this.f10244e;
            if (i == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (i != 2) {
                typeface = i != 3 ? Typeface.DEFAULT : Typeface.MONOSPACE;
            } else {
                typeface = Typeface.SERIF;
            }
            this.n = typeface;
            this.n = Typeface.create(this.n, this.f10243d);
        }
    }

    public void b(Context context, d dVar) {
        a();
        int i = this.l;
        if (i == 0) {
            this.m = true;
        }
        if (this.m) {
            dVar.b(this.n, true);
            return;
        }
        try {
            a aVar = new a(dVar);
            ThreadLocal<TypedValue> threadLocal = h.f1396a;
            if (context.isRestricted()) {
                aVar.a(-4, null);
            } else {
                h.a(context, i, new TypedValue(), 0, aVar, null, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.m = true;
            dVar.a(1);
        } catch (Exception e2) {
            StringBuilder sbJ = c.a.a.a.a.j("Error loading font ");
            sbJ.append(this.f10242c);
            Log.d("TextAppearance", sbJ.toString(), e2);
            this.m = true;
            dVar.a(-3);
        }
    }

    public void c(Context context, TextPaint textPaint, d dVar) {
        a();
        d(textPaint, this.n);
        b(context, new c(this, textPaint, dVar));
        ColorStateList colorStateList = this.f10240a;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f = this.h;
        float f2 = this.f;
        float f3 = this.g;
        ColorStateList colorStateList2 = this.f10241b;
        textPaint.setShadowLayer(f, f2, f3, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void d(TextPaint textPaint, Typeface typeface) {
        textPaint.setTypeface(typeface);
        int i = (~typeface.getStyle()) & this.f10243d;
        textPaint.setFakeBoldText((i & 1) != 0);
        textPaint.setTextSkewX((i & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.k);
        if (this.i) {
            textPaint.setLetterSpacing(this.j);
        }
    }
}
