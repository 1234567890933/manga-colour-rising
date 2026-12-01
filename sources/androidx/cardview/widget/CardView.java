package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import b.e.c.b;
import b.e.c.c;
import b.e.c.d;

/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {
    public static final int[] i = {R.attr.colorBackground};
    public static final c j = new b.e.c.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f113e;
    public final Rect f;
    public final Rect g;
    public final b h;

    public class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Drawable f114a;

        public a() {
        }

        public boolean a() {
            return CardView.this.getPreventCornerOverlap();
        }

        public void b(int i, int i2, int i3, int i4) {
            CardView.this.g.set(i, i2, i3, i4);
            CardView cardView = CardView.this;
            Rect rect = cardView.f;
            CardView.super.setPadding(i + rect.left, i2 + rect.top, i3 + rect.right, i4 + rect.bottom);
        }
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, tech.maryandrew.mangacolorizer.R.attr.cardViewStyle);
    }

    public CardView(Context context, AttributeSet attributeSet, int i2) {
        Resources resources;
        int i3;
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i2);
        Rect rect = new Rect();
        this.f = rect;
        this.g = new Rect();
        a aVar = new a();
        this.h = aVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.e.b.f1138a, i2, tech.maryandrew.mangacolorizer.R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(i);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            if (fArr[2] > 0.5f) {
                resources = getResources();
                i3 = tech.maryandrew.mangacolorizer.R.color.cardview_light_background;
            } else {
                resources = getResources();
                i3 = tech.maryandrew.mangacolorizer.R.color.cardview_dark_background;
            }
            colorStateListValueOf = ColorStateList.valueOf(resources.getColor(i3));
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.f110b = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.f111c = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f112d = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f113e = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        b.e.c.a aVar2 = (b.e.c.a) j;
        d dVar = new d(colorStateListValueOf, dimension);
        a aVar3 = aVar;
        aVar3.f114a = dVar;
        CardView.this.setBackgroundDrawable(dVar);
        CardView cardView = CardView.this;
        cardView.setClipToOutline(true);
        cardView.setElevation(dimension2);
        aVar2.b(aVar, dimension3);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((d) ((a) this.h).f114a).h;
    }

    public float getCardElevation() {
        return CardView.this.getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f.left;
    }

    public int getContentPaddingRight() {
        return this.f.right;
    }

    public int getContentPaddingTop() {
        return this.f.top;
    }

    public float getMaxCardElevation() {
        return ((d) ((a) this.h).f114a).f1143e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f111c;
    }

    public float getRadius() {
        return ((d) ((a) this.h).f114a).f1139a;
    }

    public boolean getUseCompatPadding() {
        return this.f110b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
    }

    public void setCardBackgroundColor(int i2) {
        b bVar = this.h;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i2);
        d dVar = (d) ((a) bVar).f114a;
        dVar.b(colorStateListValueOf);
        dVar.invalidateSelf();
    }

    public void setCardElevation(float f) {
        CardView.this.setElevation(f);
    }

    public void setMaxCardElevation(float f) {
        ((b.e.c.a) j).b(this.h, f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i2) {
        this.f113e = i2;
        super.setMinimumHeight(i2);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i2) {
        this.f112d = i2;
        super.setMinimumWidth(i2);
    }

    @Override // android.view.View
    public void setPadding(int i2, int i3, int i4, int i5) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i2, int i3, int i4, int i5) {
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.f111c) {
            this.f111c = z;
            c cVar = j;
            b bVar = this.h;
            b.e.c.a aVar = (b.e.c.a) cVar;
            aVar.b(bVar, aVar.a(bVar).f1143e);
        }
    }

    public void setRadius(float f) {
        d dVar = (d) ((a) this.h).f114a;
        if (f == dVar.f1139a) {
            return;
        }
        dVar.f1139a = f;
        dVar.c(null);
        dVar.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f110b != z) {
            this.f110b = z;
            c cVar = j;
            b bVar = this.h;
            b.e.c.a aVar = (b.e.c.a) cVar;
            aVar.b(bVar, aVar.a(bVar).f1143e);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        d dVar = (d) ((a) this.h).f114a;
        dVar.b(colorStateList);
        dVar.invalidateSelf();
    }
}
