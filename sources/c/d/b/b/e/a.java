package c.d.b.b.e;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import b.i.j.p;
import c.d.b.b.b;
import c.d.b.b.t.j;
import c.d.b.b.t.m;
import c.d.b.b.y.g;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class a extends Drawable implements j.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference<Context> f10019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f10020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f10021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f10022e;
    public final float f;
    public final float g;
    public final float h;
    public final C0087a i;
    public float j;
    public float k;
    public int l;
    public float m;
    public float n;
    public float o;
    public WeakReference<View> p;
    public WeakReference<FrameLayout> q;

    /* JADX INFO: renamed from: c.d.b.b.e.a$a, reason: collision with other inner class name */
    public static final class C0087a implements Parcelable {
        public static final Parcelable.Creator<C0087a> CREATOR = new C0088a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f10023b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10024c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f10025d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f10026e;
        public int f;
        public CharSequence g;
        public int h;
        public int i;
        public int j;
        public boolean k;
        public int l;
        public int m;

        /* JADX INFO: renamed from: c.d.b.b.e.a$a$a, reason: collision with other inner class name */
        public static class C0088a implements Parcelable.Creator<C0087a> {
            @Override // android.os.Parcelable.Creator
            public C0087a createFromParcel(Parcel parcel) {
                return new C0087a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public C0087a[] newArray(int i) {
                return new C0087a[i];
            }
        }

        public C0087a(Context context) {
            this.f10025d = 255;
            this.f10026e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.TextAppearance_MaterialComponents_Badge, b.E);
            typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            ColorStateList colorStateListL = c.d.b.b.a.l(context, typedArrayObtainStyledAttributes, 3);
            c.d.b.b.a.l(context, typedArrayObtainStyledAttributes, 4);
            c.d.b.b.a.l(context, typedArrayObtainStyledAttributes, 5);
            typedArrayObtainStyledAttributes.getInt(2, 0);
            typedArrayObtainStyledAttributes.getInt(1, 1);
            int i = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
            typedArrayObtainStyledAttributes.getResourceId(i, 0);
            typedArrayObtainStyledAttributes.getString(i);
            typedArrayObtainStyledAttributes.getBoolean(14, false);
            c.d.b.b.a.l(context, typedArrayObtainStyledAttributes, 6);
            typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(R.style.TextAppearance_MaterialComponents_Badge, b.w);
            typedArrayObtainStyledAttributes2.hasValue(0);
            typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes2.recycle();
            this.f10024c = colorStateListL.getDefaultColor();
            this.g = context.getString(R.string.mtrl_badge_numberless_content_description);
            this.h = R.plurals.mtrl_badge_content_description;
            this.i = R.string.mtrl_exceed_max_badge_number_content_description;
            this.k = true;
        }

        public C0087a(Parcel parcel) {
            this.f10025d = 255;
            this.f10026e = -1;
            this.f10023b = parcel.readInt();
            this.f10024c = parcel.readInt();
            this.f10025d = parcel.readInt();
            this.f10026e = parcel.readInt();
            this.f = parcel.readInt();
            this.g = parcel.readString();
            this.h = parcel.readInt();
            this.j = parcel.readInt();
            this.l = parcel.readInt();
            this.m = parcel.readInt();
            this.k = parcel.readInt() != 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f10023b);
            parcel.writeInt(this.f10024c);
            parcel.writeInt(this.f10025d);
            parcel.writeInt(this.f10026e);
            parcel.writeInt(this.f);
            parcel.writeString(this.g.toString());
            parcel.writeInt(this.h);
            parcel.writeInt(this.j);
            parcel.writeInt(this.l);
            parcel.writeInt(this.m);
            parcel.writeInt(this.k ? 1 : 0);
        }
    }

    public a(Context context) {
        c.d.b.b.v.b bVar;
        Context context2;
        WeakReference<Context> weakReference = new WeakReference<>(context);
        this.f10019b = weakReference;
        m.c(context, m.f10228b, "Theme.MaterialComponents");
        Resources resources = context.getResources();
        this.f10022e = new Rect();
        this.f10020c = new g();
        this.f = resources.getDimensionPixelSize(R.dimen.mtrl_badge_radius);
        this.h = resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding);
        this.g = resources.getDimensionPixelSize(R.dimen.mtrl_badge_with_text_radius);
        j jVar = new j(this);
        this.f10021d = jVar;
        jVar.f10220a.setTextAlign(Paint.Align.CENTER);
        this.i = new C0087a(context);
        Context context3 = weakReference.get();
        if (context3 == null || jVar.f == (bVar = new c.d.b.b.v.b(context3, R.style.TextAppearance_MaterialComponents_Badge)) || (context2 = weakReference.get()) == null) {
            return;
        }
        jVar.b(bVar, context2);
        g();
    }

    @Override // c.d.b.b.t.j.b
    public void a() {
        invalidateSelf();
    }

    public final String b() {
        if (d() <= this.l) {
            return NumberFormat.getInstance().format(d());
        }
        Context context = this.f10019b.get();
        return context == null ? "" : context.getString(R.string.mtrl_exceed_max_badge_number_suffix, Integer.valueOf(this.l), "+");
    }

    public FrameLayout c() {
        WeakReference<FrameLayout> weakReference = this.q;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int d() {
        if (e()) {
            return this.i.f10026e;
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBounds().isEmpty() || this.i.f10025d == 0 || !isVisible()) {
            return;
        }
        this.f10020c.draw(canvas);
        if (e()) {
            Rect rect = new Rect();
            String strB = b();
            this.f10021d.f10220a.getTextBounds(strB, 0, strB.length(), rect);
            canvas.drawText(strB, this.j, this.k + (rect.height() / 2), this.f10021d.f10220a);
        }
    }

    public boolean e() {
        return this.i.f10026e != -1;
    }

    public void f(View view, FrameLayout frameLayout) {
        this.p = new WeakReference<>(view);
        this.q = new WeakReference<>(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        g();
        invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d1  */
    public final void g() {
        float fA;
        float f;
        Context context = this.f10019b.get();
        WeakReference<View> weakReference = this.p;
        View view = weakReference != null ? weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.f10022e);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference<FrameLayout> weakReference2 = this.q;
        FrameLayout frameLayout = weakReference2 != null ? weakReference2.get() : null;
        if (frameLayout != null) {
            if (frameLayout == null) {
                frameLayout = (ViewGroup) view.getParent();
            }
            frameLayout.offsetDescendantRectToMyCoords(view, rect2);
        }
        C0087a c0087a = this.i;
        int i = c0087a.j;
        this.k = (i == 8388691 || i == 8388693) ? rect2.bottom - c0087a.m : rect2.top + c0087a.m;
        if (d() <= 9) {
            fA = !e() ? this.f : this.g;
            this.m = fA;
            this.o = fA;
        } else {
            float f2 = this.g;
            this.m = f2;
            this.o = f2;
            fA = (this.f10021d.a(b()) / 2.0f) + this.h;
        }
        this.n = fA;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(e() ? R.dimen.mtrl_badge_text_horizontal_edge_offset : R.dimen.mtrl_badge_horizontal_edge_offset);
        int i2 = this.i.j;
        if (i2 == 8388659 || i2 == 8388691) {
            AtomicInteger atomicInteger = p.f1567a;
            if (view.getLayoutDirection() == 0) {
                f = (rect2.left - this.n) + dimensionPixelSize + this.i.l;
            } else {
                f = ((rect2.right + this.n) - dimensionPixelSize) - this.i.l;
            }
        } else {
            AtomicInteger atomicInteger2 = p.f1567a;
            if (view.getLayoutDirection() == 0) {
                f = ((rect2.right + this.n) - dimensionPixelSize) - this.i.l;
            } else {
                f = (rect2.left - this.n) + dimensionPixelSize + this.i.l;
            }
        }
        this.j = f;
        Rect rect3 = this.f10022e;
        float f3 = this.k;
        float f4 = this.n;
        float f5 = this.o;
        rect3.set((int) (f - f4), (int) (f3 - f5), (int) (f + f4), (int) (f3 + f5));
        g gVar = this.f10020c;
        gVar.f10263b.f10268a = gVar.f10263b.f10268a.e(this.m);
        gVar.invalidateSelf();
        if (rect.equals(this.f10022e)) {
            return;
        }
        this.f10020c.setBounds(this.f10022e);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.i.f10025d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f10022e.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f10022e.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable, c.d.b.b.t.j.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.i.f10025d = i;
        this.f10021d.f10220a.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
