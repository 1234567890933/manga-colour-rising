package c.d.b.b.k;

import android.R;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import androidx.cardview.widget.CardView;
import c.d.b.b.b;
import c.d.b.b.y.d;
import c.d.b.b.y.e;
import c.d.b.b.y.g;
import c.d.b.b.y.i;
import c.d.b.b.y.j;
import com.google.android.material.card.MaterialCardView;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static final int[] t = {R.attr.state_checked};
    public static final double u = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialCardView f10077a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f10079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f10080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10081e;
    public int f;
    public int g;
    public Drawable h;
    public Drawable i;
    public ColorStateList j;
    public ColorStateList k;
    public j l;
    public ColorStateList m;
    public Drawable n;
    public LayerDrawable o;
    public g p;
    public g q;
    public boolean s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f10078b = new Rect();
    public boolean r = false;

    /* JADX INFO: renamed from: c.d.b.b.k.a$a, reason: collision with other inner class name */
    public class C0090a extends InsetDrawable {
        public C0090a(a aVar, Drawable drawable, int i, int i2, int i3, int i4) {
            super(drawable, i, i2, i3, i4);
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return -1;
        }

        @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return false;
        }
    }

    public a(MaterialCardView materialCardView, AttributeSet attributeSet, int i, int i2) {
        this.f10077a = materialCardView;
        g gVar = new g(materialCardView.getContext(), attributeSet, i, i2);
        this.f10079c = gVar;
        gVar.n(materialCardView.getContext());
        gVar.s(-12303292);
        j jVar = gVar.f10263b.f10268a;
        Objects.requireNonNull(jVar);
        j.b bVar = new j.b(jVar);
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, b.f9909d, i, tech.maryandrew.mangacolorizer.R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            bVar.c(typedArrayObtainStyledAttributes.getDimension(3, 0.0f));
        }
        this.f10080d = new g();
        h(bVar.a());
        typedArrayObtainStyledAttributes.recycle();
    }

    public final float a() {
        float fB = b(this.l.f10274a, this.f10079c.l());
        d dVar = this.l.f10275b;
        g gVar = this.f10079c;
        float fMax = Math.max(fB, b(dVar, gVar.f10263b.f10268a.f.a(gVar.h())));
        d dVar2 = this.l.f10276c;
        g gVar2 = this.f10079c;
        float fB2 = b(dVar2, gVar2.f10263b.f10268a.g.a(gVar2.h()));
        d dVar3 = this.l.f10277d;
        g gVar3 = this.f10079c;
        return Math.max(fMax, Math.max(fB2, b(dVar3, gVar3.f10263b.f10268a.h.a(gVar3.h()))));
    }

    public final float b(d dVar, float f) {
        if (dVar instanceof i) {
            return (float) ((1.0d - u) * ((double) f));
        }
        if (dVar instanceof e) {
            return f / 2.0f;
        }
        return 0.0f;
    }

    public final float c() {
        return this.f10077a.getMaxCardElevation() + (j() ? a() : 0.0f);
    }

    public final float d() {
        return (this.f10077a.getMaxCardElevation() * 1.5f) + (j() ? a() : 0.0f);
    }

    public final Drawable e() {
        if (this.n == null) {
            int[] iArr = c.d.b.b.w.a.f10250a;
            this.q = new g(this.l);
            this.n = new RippleDrawable(this.j, null, this.q);
        }
        if (this.o == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            Drawable drawable = this.i;
            if (drawable != null) {
                stateListDrawable.addState(t, drawable);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.n, this.f10080d, stateListDrawable});
            this.o = layerDrawable;
            layerDrawable.setId(2, tech.maryandrew.mangacolorizer.R.id.mtrl_card_checked_layer_id);
        }
        return this.o;
    }

    public final Drawable f(Drawable drawable) {
        int iCeil;
        int i;
        if (this.f10077a.getUseCompatPadding()) {
            int iCeil2 = (int) Math.ceil(d());
            iCeil = (int) Math.ceil(c());
            i = iCeil2;
        } else {
            iCeil = 0;
            i = 0;
        }
        return new C0090a(this, drawable, iCeil, i, iCeil, i);
    }

    public void g(Drawable drawable) {
        this.i = drawable;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.i = drawableMutate;
            drawableMutate.setTintList(this.k);
        }
        if (this.o != null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            Drawable drawable2 = this.i;
            if (drawable2 != null) {
                stateListDrawable.addState(t, drawable2);
            }
            this.o.setDrawableByLayerId(tech.maryandrew.mangacolorizer.R.id.mtrl_card_checked_layer_id, stateListDrawable);
        }
    }

    public void h(j jVar) {
        this.l = jVar;
        g gVar = this.f10079c;
        gVar.f10263b.f10268a = jVar;
        gVar.invalidateSelf();
        g gVar2 = this.f10079c;
        gVar2.w = !gVar2.o();
        g gVar3 = this.f10080d;
        if (gVar3 != null) {
            gVar3.f10263b.f10268a = jVar;
            gVar3.invalidateSelf();
        }
        g gVar4 = this.q;
        if (gVar4 != null) {
            gVar4.f10263b.f10268a = jVar;
            gVar4.invalidateSelf();
        }
        g gVar5 = this.p;
        if (gVar5 != null) {
            gVar5.f10263b.f10268a = jVar;
            gVar5.invalidateSelf();
        }
    }

    public final boolean i() {
        return this.f10077a.getPreventCornerOverlap() && !this.f10079c.o();
    }

    public final boolean j() {
        return this.f10077a.getPreventCornerOverlap() && this.f10079c.o() && this.f10077a.getUseCompatPadding();
    }

    public void k() {
        float cardViewRadius = 0.0f;
        float fA = i() || j() ? a() : 0.0f;
        if (this.f10077a.getPreventCornerOverlap() && this.f10077a.getUseCompatPadding()) {
            cardViewRadius = (float) ((1.0d - u) * ((double) this.f10077a.getCardViewRadius()));
        }
        int i = (int) (fA - cardViewRadius);
        MaterialCardView materialCardView = this.f10077a;
        Rect rect = this.f10078b;
        materialCardView.f.set(rect.left + i, rect.top + i, rect.right + i, rect.bottom + i);
        ((b.e.c.a) CardView.j).c(materialCardView.h);
    }

    public void l() {
        if (!this.r) {
            this.f10077a.setBackgroundInternal(f(this.f10079c));
        }
        this.f10077a.setForeground(f(this.h));
    }

    public final void m() {
        int[] iArr = c.d.b.b.w.a.f10250a;
        Drawable drawable = this.n;
        if (drawable != null) {
            ((RippleDrawable) drawable).setColor(this.j);
            return;
        }
        g gVar = this.p;
        if (gVar != null) {
            gVar.q(this.j);
        }
    }

    public void n() {
        this.f10080d.u(this.g, this.m);
    }
}
