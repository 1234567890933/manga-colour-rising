package c.d.b.b.j;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import b.i.j.p;
import c.d.b.b.y.g;
import c.d.b.b.y.j;
import c.d.b.b.y.n;
import com.google.android.material.button.MaterialButton;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialButton f10072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f10073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10076e;
    public int f;
    public int g;
    public int h;
    public PorterDuff.Mode i;
    public ColorStateList j;
    public ColorStateList k;
    public ColorStateList l;
    public Drawable m;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public boolean q;
    public LayerDrawable r;
    public int s;

    public a(MaterialButton materialButton, j jVar) {
        this.f10072a = materialButton;
        this.f10073b = jVar;
    }

    public n a() {
        LayerDrawable layerDrawable = this.r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return (n) (this.r.getNumberOfLayers() > 2 ? this.r.getDrawable(2) : this.r.getDrawable(1));
    }

    public g b() {
        return c(false);
    }

    public final g c(boolean z) {
        LayerDrawable layerDrawable = this.r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (g) ((LayerDrawable) ((InsetDrawable) this.r.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
    }

    public final g d() {
        return c(true);
    }

    public void e(j jVar) {
        this.f10073b = jVar;
        if (b() != null) {
            g gVarB = b();
            gVarB.f10263b.f10268a = jVar;
            gVarB.invalidateSelf();
        }
        if (d() != null) {
            g gVarD = d();
            gVarD.f10263b.f10268a = jVar;
            gVarD.invalidateSelf();
        }
        if (a() != null) {
            a().setShapeAppearanceModel(jVar);
        }
    }

    public final void f(int i, int i2) {
        MaterialButton materialButton = this.f10072a;
        AtomicInteger atomicInteger = p.f1567a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = this.f10072a.getPaddingTop();
        int paddingEnd = this.f10072a.getPaddingEnd();
        int paddingBottom = this.f10072a.getPaddingBottom();
        int i3 = this.f10076e;
        int i4 = this.f;
        this.f = i2;
        this.f10076e = i;
        if (!this.o) {
            g();
        }
        this.f10072a.setPaddingRelative(paddingStart, (paddingTop + i) - i3, paddingEnd, (paddingBottom + i2) - i4);
    }

    public final void g() {
        MaterialButton materialButton = this.f10072a;
        g gVar = new g(this.f10073b);
        gVar.n(this.f10072a.getContext());
        gVar.setTintList(this.j);
        PorterDuff.Mode mode = this.i;
        if (mode != null) {
            gVar.setTintMode(mode);
        }
        gVar.u(this.h, this.k);
        g gVar2 = new g(this.f10073b);
        gVar2.setTint(0);
        gVar2.t(this.h, this.n ? c.d.b.b.a.k(this.f10072a, R.attr.colorSurface) : 0);
        g gVar3 = new g(this.f10073b);
        this.m = gVar3;
        gVar3.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(c.d.b.b.w.a.b(this.l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{gVar2, gVar}), this.f10074c, this.f10076e, this.f10075d, this.f), this.m);
        this.r = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        g gVarB = b();
        if (gVarB != null) {
            gVarB.p(this.s);
        }
    }

    public final void h() {
        g gVarB = b();
        g gVarD = d();
        if (gVarB != null) {
            gVarB.u(this.h, this.k);
            if (gVarD != null) {
                gVarD.t(this.h, this.n ? c.d.b.b.a.k(this.f10072a, R.attr.colorSurface) : 0);
            }
        }
    }
}
