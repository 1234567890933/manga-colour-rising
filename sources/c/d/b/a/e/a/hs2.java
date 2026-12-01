package c.d.b.a.e.a;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes.dex */
public final class hs2 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<hs2> CREATOR = new is2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5076e;
    public final int f;
    public final int g;
    public final hs2[] h;
    public final boolean i;
    public final boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;

    public hs2() {
        this("interstitial_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false);
    }

    public hs2(Context context, c.d.b.a.a.f fVar) {
        this(context, new c.d.b.a.a.f[]{fVar});
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ba  */
    public hs2(Context context, c.d.b.a.a.f[] fVarArr) {
        int i;
        int i2;
        String string;
        int dimensionPixelSize;
        c.d.b.a.a.f fVar = fVarArr[0];
        this.f5076e = false;
        int i3 = fVar.f2966a;
        boolean z = i3 == -3 && fVar.f2967b == -4;
        this.j = z;
        this.n = false;
        boolean z2 = fVar.f2969d;
        this.o = z2;
        boolean z3 = fVar.f;
        this.p = z3;
        if (z) {
            c.d.b.a.a.f fVar2 = c.d.b.a.a.f.h;
            this.f = fVar2.f2966a;
            i = fVar2.f2967b;
        } else {
            this.f = i3;
            i = z2 ? fVar.f2970e : z3 ? fVar.g : fVar.f2967b;
        }
        this.f5074c = i;
        int i4 = this.f;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (i4 == -1) {
            ct2 ct2Var = ct2.j;
            im imVar = ct2Var.f3976a;
            if (context.getResources().getConfiguration().orientation != 2) {
                dimensionPixelSize = displayMetrics.widthPixels;
            } else {
                DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
                if (((int) (displayMetrics2.heightPixels / displayMetrics2.density)) < 600) {
                    im imVar2 = ct2Var.f3976a;
                    DisplayMetrics displayMetrics3 = context.getResources().getDisplayMetrics();
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    if (windowManager != null) {
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        defaultDisplay.getRealMetrics(displayMetrics3);
                        int i5 = displayMetrics3.heightPixels;
                        int i6 = displayMetrics3.widthPixels;
                        defaultDisplay.getMetrics(displayMetrics3);
                        int i7 = displayMetrics3.heightPixels;
                        int i8 = displayMetrics3.widthPixels;
                        if (i7 == i5 && i8 == i6) {
                            int i9 = displayMetrics.widthPixels;
                            im imVar3 = ct2Var.f3976a;
                            int identifier = context.getResources().getIdentifier("navigation_bar_width", "dimen", "android");
                            dimensionPixelSize = i9 - (identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0);
                        } else {
                            dimensionPixelSize = displayMetrics.widthPixels;
                        }
                    } else {
                        dimensionPixelSize = displayMetrics.widthPixels;
                    }
                } else {
                    dimensionPixelSize = displayMetrics.widthPixels;
                }
            }
            this.g = dimensionPixelSize;
            double d2 = dimensionPixelSize / displayMetrics.density;
            i2 = (int) d2;
            if (d2 - ((double) i2) >= 0.01d) {
                i2++;
            }
        } else {
            i2 = this.f;
            im imVar4 = ct2.j.f3976a;
            this.g = im.d(displayMetrics, i2);
        }
        int iV = i == -2 ? v(displayMetrics) : this.f5074c;
        im imVar5 = ct2.j.f3976a;
        this.f5075d = im.d(displayMetrics, iV);
        if (i4 == -1 || i == -2) {
            StringBuilder sb = new StringBuilder(26);
            sb.append(i2);
            sb.append("x");
            sb.append(iV);
            sb.append("_as");
            string = sb.toString();
        } else if (this.o || this.p) {
            int i10 = this.f;
            int i11 = this.f5074c;
            StringBuilder sb2 = new StringBuilder(26);
            sb2.append(i10);
            sb2.append("x");
            sb2.append(i11);
            sb2.append("_as");
            string = sb2.toString();
        } else {
            string = z ? "320x50_mb" : fVar.f2968c;
        }
        this.f5073b = string;
        int length = fVarArr.length;
        if (length > 1) {
            this.h = new hs2[length];
            for (int i12 = 0; i12 < fVarArr.length; i12++) {
                this.h[i12] = new hs2(context, fVarArr[i12]);
            }
        } else {
            this.h = null;
        }
        this.i = false;
        this.k = false;
    }

    public hs2(String str, int i, int i2, boolean z, int i3, int i4, hs2[] hs2VarArr, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.f5073b = str;
        this.f5074c = i;
        this.f5075d = i2;
        this.f5076e = z;
        this.f = i3;
        this.g = i4;
        this.h = hs2VarArr;
        this.i = z2;
        this.j = z3;
        this.k = z4;
        this.l = z5;
        this.m = z6;
        this.n = z7;
        this.o = z8;
        this.p = z9;
    }

    public static hs2 t() {
        return new hs2("320x50_mb", 0, 0, false, 0, 0, null, true, false, false, false, false, false, false, false);
    }

    public static hs2 u() {
        return new hs2("invalid", 0, 0, false, 0, 0, null, false, false, false, true, false, false, false, false);
    }

    public static int v(DisplayMetrics displayMetrics) {
        int i = (int) (displayMetrics.heightPixels / displayMetrics.density);
        if (i <= 400) {
            return 32;
        }
        return i <= 720 ? 50 : 90;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.c0(parcel, 2, this.f5073b, false);
        int i2 = this.f5074c;
        parcel.writeInt(262147);
        parcel.writeInt(i2);
        int i3 = this.f5075d;
        parcel.writeInt(262148);
        parcel.writeInt(i3);
        boolean z = this.f5076e;
        parcel.writeInt(262149);
        parcel.writeInt(z ? 1 : 0);
        int i4 = this.f;
        parcel.writeInt(262150);
        parcel.writeInt(i4);
        int i5 = this.g;
        parcel.writeInt(262151);
        parcel.writeInt(i5);
        b.v.c.f0(parcel, 8, this.h, i, false);
        boolean z2 = this.i;
        parcel.writeInt(262153);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.j;
        parcel.writeInt(262154);
        parcel.writeInt(z3 ? 1 : 0);
        boolean z4 = this.k;
        parcel.writeInt(262155);
        parcel.writeInt(z4 ? 1 : 0);
        boolean z5 = this.l;
        parcel.writeInt(262156);
        parcel.writeInt(z5 ? 1 : 0);
        boolean z6 = this.m;
        parcel.writeInt(262157);
        parcel.writeInt(z6 ? 1 : 0);
        boolean z7 = this.n;
        parcel.writeInt(262158);
        parcel.writeInt(z7 ? 1 : 0);
        boolean z8 = this.o;
        parcel.writeInt(262159);
        parcel.writeInt(z8 ? 1 : 0);
        boolean z9 = this.p;
        parcel.writeInt(262160);
        parcel.writeInt(z9 ? 1 : 0);
        b.v.c.X0(parcel, iD0);
    }
}
