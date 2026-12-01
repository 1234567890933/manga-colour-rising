package com.google.android.material.switchmaterial;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import b.b.i.u0;
import c.d.b.b.b;
import c.d.b.b.q.a;
import c.d.b.b.t.m;

/* JADX INFO: loaded from: classes.dex */
public class SwitchMaterial extends u0 {
    public static final int[][] U = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public final a Q;
    public ColorStateList R;
    public ColorStateList S;
    public boolean T;

    public SwitchMaterial(Context context, AttributeSet attributeSet) {
        super(c.d.b.b.c0.a.a.a(context, attributeSet, tech.maryandrew.mangacolorizer.R.attr.switchStyle, tech.maryandrew.mangacolorizer.R.style.Widget_MaterialComponents_CompoundButton_Switch), attributeSet, tech.maryandrew.mangacolorizer.R.attr.switchStyle);
        Context context2 = getContext();
        this.Q = new a(context2);
        TypedArray typedArrayD = m.d(context2, attributeSet, b.D, tech.maryandrew.mangacolorizer.R.attr.switchStyle, tech.maryandrew.mangacolorizer.R.style.Widget_MaterialComponents_CompoundButton_Switch, new int[0]);
        this.T = typedArrayD.getBoolean(0, false);
        typedArrayD.recycle();
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.R == null) {
            int iK = c.d.b.b.a.k(this, tech.maryandrew.mangacolorizer.R.attr.colorSurface);
            int iK2 = c.d.b.b.a.k(this, tech.maryandrew.mangacolorizer.R.attr.colorControlActivated);
            float dimension = getResources().getDimension(tech.maryandrew.mangacolorizer.R.dimen.mtrl_switch_thumb_elevation);
            if (this.Q.f10163a) {
                dimension += c.d.b.b.a.o(this);
            }
            int iA = this.Q.a(iK, dimension);
            int[][] iArr = U;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = c.d.b.b.a.s(iK, iK2, 1.0f);
            iArr2[1] = iA;
            iArr2[2] = c.d.b.b.a.s(iK, iK2, 0.38f);
            iArr2[3] = iA;
            this.R = new ColorStateList(iArr, iArr2);
        }
        return this.R;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.S == null) {
            int[][] iArr = U;
            int[] iArr2 = new int[iArr.length];
            int iK = c.d.b.b.a.k(this, tech.maryandrew.mangacolorizer.R.attr.colorSurface);
            int iK2 = c.d.b.b.a.k(this, tech.maryandrew.mangacolorizer.R.attr.colorControlActivated);
            int iK3 = c.d.b.b.a.k(this, tech.maryandrew.mangacolorizer.R.attr.colorOnSurface);
            iArr2[0] = c.d.b.b.a.s(iK, iK2, 0.54f);
            iArr2[1] = c.d.b.b.a.s(iK, iK3, 0.32f);
            iArr2[2] = c.d.b.b.a.s(iK, iK2, 0.12f);
            iArr2[3] = c.d.b.b.a.s(iK, iK3, 0.12f);
            this.S = new ColorStateList(iArr, iArr2);
        }
        return this.S;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.T && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.T && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        ColorStateList materialThemeColorsTrackTintList;
        this.T = z;
        if (z) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            materialThemeColorsTrackTintList = getMaterialThemeColorsTrackTintList();
        } else {
            materialThemeColorsTrackTintList = null;
            setThumbTintList(null);
        }
        setTrackTintList(materialThemeColorsTrackTintList);
    }
}
