package c.d.b.b.l;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import b.b.i.g;
import c.d.b.b.b;
import c.d.b.b.t.m;

/* JADX INFO: loaded from: classes.dex */
public class a extends g {
    public static final int[][] g = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f10082e;
    public boolean f;

    public a(Context context, AttributeSet attributeSet) {
        super(c.d.b.b.c0.a.a.a(context, attributeSet, tech.maryandrew.mangacolorizer.R.attr.checkboxStyle, tech.maryandrew.mangacolorizer.R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, tech.maryandrew.mangacolorizer.R.attr.checkboxStyle);
        Context context2 = getContext();
        TypedArray typedArrayD = m.d(context2, attributeSet, b.t, tech.maryandrew.mangacolorizer.R.attr.checkboxStyle, tech.maryandrew.mangacolorizer.R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        if (typedArrayD.hasValue(0)) {
            setButtonTintList(c.d.b.b.a.l(context2, typedArrayD, 0));
        }
        this.f = typedArrayD.getBoolean(1, false);
        typedArrayD.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f10082e == null) {
            int[][] iArr = g;
            int[] iArr2 = new int[iArr.length];
            int iK = c.d.b.b.a.k(this, tech.maryandrew.mangacolorizer.R.attr.colorControlActivated);
            int iK2 = c.d.b.b.a.k(this, tech.maryandrew.mangacolorizer.R.attr.colorSurface);
            int iK3 = c.d.b.b.a.k(this, tech.maryandrew.mangacolorizer.R.attr.colorOnSurface);
            iArr2[0] = c.d.b.b.a.s(iK2, iK, 1.0f);
            iArr2[1] = c.d.b.b.a.s(iK2, iK3, 0.54f);
            iArr2[2] = c.d.b.b.a.s(iK2, iK3, 0.38f);
            iArr2[3] = c.d.b.b.a.s(iK2, iK3, 0.38f);
            this.f10082e = new ColorStateList(iArr, iArr2);
        }
        return this.f10082e;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f = z;
        setButtonTintList(z ? getMaterialThemeColorsTintList() : null);
    }
}
