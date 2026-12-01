package b.b.i;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f1101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y0 f1102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y0 f1103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y0 f1104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public y0 f1105e;
    public y0 f;
    public y0 g;
    public y0 h;
    public final c0 i;
    public int j = 0;
    public int k = -1;
    public Typeface l;
    public boolean m;

    public class a extends b.i.c.b.h.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f1106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f1107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ WeakReference f1108c;

        public a(int i, int i2, WeakReference weakReference) {
            this.f1106a = i;
            this.f1107b = i2;
            this.f1108c = weakReference;
        }

        @Override // b.i.c.b.h.a
        public void d(int i) {
        }

        @Override // b.i.c.b.h.a
        public void e(Typeface typeface) {
            int i;
            if (Build.VERSION.SDK_INT >= 28 && (i = this.f1106a) != -1) {
                typeface = Typeface.create(typeface, i, (this.f1107b & 2) != 0);
            }
            z zVar = z.this;
            WeakReference weakReference = this.f1108c;
            if (zVar.m) {
                zVar.l = typeface;
                TextView textView = (TextView) weakReference.get();
                if (textView != null) {
                    AtomicInteger atomicInteger = b.i.j.p.f1567a;
                    if (textView.isAttachedToWindow()) {
                        textView.post(new a0(zVar, textView, typeface, zVar.j));
                    } else {
                        textView.setTypeface(typeface, zVar.j);
                    }
                }
            }
        }
    }

    public z(TextView textView) {
        this.f1101a = textView;
        this.i = new c0(textView);
    }

    public static y0 c(Context context, j jVar, int i) {
        ColorStateList colorStateListD = jVar.d(context, i);
        if (colorStateListD == null) {
            return null;
        }
        y0 y0Var = new y0();
        y0Var.f1100d = true;
        y0Var.f1097a = colorStateListD;
        return y0Var;
    }

    public final void a(Drawable drawable, y0 y0Var) {
        if (drawable == null || y0Var == null) {
            return;
        }
        j.f(drawable, y0Var, this.f1101a.getDrawableState());
    }

    public void b() {
        if (this.f1102b != null || this.f1103c != null || this.f1104d != null || this.f1105e != null) {
            Drawable[] compoundDrawables = this.f1101a.getCompoundDrawables();
            a(compoundDrawables[0], this.f1102b);
            a(compoundDrawables[1], this.f1103c);
            a(compoundDrawables[2], this.f1104d);
            a(compoundDrawables[3], this.f1105e);
        }
        if (this.f == null && this.g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f1101a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f);
        a(compoundDrawablesRelative[2], this.g);
    }

    public boolean d() {
        c0 c0Var = this.i;
        return c0Var.i() && c0Var.f938a != 0;
    }

    /* JADX WARN: Code duplicated, block: B:219:0x03af  */
    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"NewApi"})
    public void e(AttributeSet attributeSet, int i) {
        boolean z;
        boolean zA;
        String strN;
        String strN2;
        boolean zA2;
        int i2;
        int i3;
        ColorStateList colorStateList;
        int resourceId;
        int i4;
        int resourceId2;
        int i5;
        int[] iArr = b.b.b.i;
        int[] iArr2 = b.b.b.w;
        int i6 = Build.VERSION.SDK_INT;
        Context context = this.f1101a.getContext();
        j jVarA = j.a();
        int[] iArr3 = b.b.b.h;
        a1 a1VarR = a1.r(context, attributeSet, iArr3, i, 0);
        TextView textView = this.f1101a;
        b.i.j.p.o(textView, textView.getContext(), iArr3, attributeSet, a1VarR.f923b, i, 0);
        int iM = a1VarR.m(0, -1);
        if (a1VarR.p(3)) {
            this.f1102b = c(context, jVarA, a1VarR.m(3, 0));
        }
        if (a1VarR.p(1)) {
            this.f1103c = c(context, jVarA, a1VarR.m(1, 0));
        }
        if (a1VarR.p(4)) {
            this.f1104d = c(context, jVarA, a1VarR.m(4, 0));
        }
        if (a1VarR.p(2)) {
            this.f1105e = c(context, jVarA, a1VarR.m(2, 0));
        }
        if (a1VarR.p(5)) {
            this.f = c(context, jVarA, a1VarR.m(5, 0));
        }
        if (a1VarR.p(6)) {
            this.g = c(context, jVarA, a1VarR.m(6, 0));
        }
        a1VarR.f923b.recycle();
        boolean z2 = this.f1101a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (iM != -1) {
            a1 a1Var = new a1(context, context.obtainStyledAttributes(iM, iArr2));
            if (z2 || !a1Var.p(14)) {
                z = false;
                zA = false;
            } else {
                zA = a1Var.a(14, false);
                z = true;
            }
            m(context, a1Var);
            if (a1Var.p(15)) {
                strN = a1Var.n(15);
                i5 = 26;
            } else {
                i5 = 26;
                strN = null;
            }
            strN2 = (i6 < i5 || !a1Var.p(13)) ? null : a1Var.n(13);
            a1Var.f923b.recycle();
        } else {
            z = false;
            zA = false;
            strN = null;
            strN2 = null;
        }
        a1 a1Var2 = new a1(context, context.obtainStyledAttributes(attributeSet, iArr2, i, 0));
        if (z2 || !a1Var2.p(14)) {
            zA2 = zA;
        } else {
            zA2 = a1Var2.a(14, false);
            z = true;
        }
        if (a1Var2.p(15)) {
            strN = a1Var2.n(15);
        }
        String str = strN;
        if (i6 >= 26 && a1Var2.p(13)) {
            strN2 = a1Var2.n(13);
        }
        String str2 = strN2;
        if (i6 >= 28 && a1Var2.p(0) && a1Var2.f(0, -1) == 0) {
            this.f1101a.setTextSize(0, 0.0f);
        }
        m(context, a1Var2);
        a1Var2.f923b.recycle();
        if (!z2 && z) {
            this.f1101a.setAllCaps(zA2);
        }
        Typeface typeface = this.l;
        if (typeface != null) {
            if (this.k == -1) {
                this.f1101a.setTypeface(typeface, this.j);
            } else {
                this.f1101a.setTypeface(typeface);
            }
        }
        if (str2 != null) {
            this.f1101a.setFontVariationSettings(str2);
        }
        if (str == null) {
            i2 = 0;
        } else if (i6 >= 24) {
            this.f1101a.setTextLocales(LocaleList.forLanguageTags(str));
            i2 = 0;
        } else {
            i2 = 0;
            this.f1101a.setTextLocale(Locale.forLanguageTag(str.substring(0, str.indexOf(44))));
        }
        c0 c0Var = this.i;
        TypedArray typedArrayObtainStyledAttributes = c0Var.j.obtainStyledAttributes(attributeSet, iArr, i, i2);
        TextView textView2 = c0Var.i;
        b.i.j.p.o(textView2, textView2.getContext(), iArr, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            c0Var.f938a = typedArrayObtainStyledAttributes.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(4) ? typedArrayObtainStyledAttributes.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(2) ? typedArrayObtainStyledAttributes.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(1) ? typedArrayObtainStyledAttributes.getDimension(1, -1.0f) : -1.0f;
        if (!typedArrayObtainStyledAttributes.hasValue(3) || (resourceId2 = typedArrayObtainStyledAttributes.getResourceId(3, 0)) <= 0) {
            i3 = -1;
        } else {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                int i7 = 0;
                while (true) {
                    i3 = -1;
                    if (i7 >= length) {
                        break;
                    }
                    iArr4[i7] = typedArrayObtainTypedArray.getDimensionPixelSize(i7, -1);
                    i7++;
                }
                c0Var.f = c0Var.b(iArr4);
                c0Var.h();
            } else {
                i3 = -1;
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!c0Var.i()) {
            c0Var.f938a = 0;
        } else if (c0Var.f938a == 1) {
            if (!c0Var.g) {
                DisplayMetrics displayMetrics = c0Var.j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i4 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i4 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i4, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                c0Var.j(dimension2, dimension3, dimension);
            }
            c0Var.g();
        }
        if (b.i.k.b.f1600a) {
            c0 c0Var2 = this.i;
            if (c0Var2.f938a != 0) {
                int[] iArr5 = c0Var2.f;
                if (iArr5.length > 0) {
                    if (this.f1101a.getAutoSizeStepGranularity() != -1.0f) {
                        this.f1101a.setAutoSizeTextTypeUniformWithConfiguration(Math.round(this.i.f941d), Math.round(this.i.f942e), Math.round(this.i.f940c), 0);
                    } else {
                        this.f1101a.setAutoSizeTextTypeUniformWithPresetSizes(iArr5, 0);
                    }
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr);
        int resourceId3 = typedArrayObtainStyledAttributes2.getResourceId(8, i3);
        Drawable drawableB = resourceId3 != i3 ? jVarA.b(context, resourceId3) : null;
        int resourceId4 = typedArrayObtainStyledAttributes2.getResourceId(13, i3);
        Drawable drawableB2 = resourceId4 != i3 ? jVarA.b(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes2.getResourceId(9, i3);
        Drawable drawableB3 = resourceId5 != i3 ? jVarA.b(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes2.getResourceId(6, i3);
        Drawable drawableB4 = resourceId6 != i3 ? jVarA.b(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes2.getResourceId(10, i3);
        Drawable drawableB5 = resourceId7 != i3 ? jVarA.b(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes2.getResourceId(7, i3);
        Drawable drawableB6 = resourceId8 != i3 ? jVarA.b(context, resourceId8) : null;
        if (drawableB5 != null || drawableB6 != null) {
            Drawable[] compoundDrawablesRelative = this.f1101a.getCompoundDrawablesRelative();
            TextView textView3 = this.f1101a;
            if (drawableB5 == null) {
                drawableB5 = compoundDrawablesRelative[0];
            }
            if (drawableB2 == null) {
                drawableB2 = compoundDrawablesRelative[1];
            }
            if (drawableB6 == null) {
                drawableB6 = compoundDrawablesRelative[2];
            }
            if (drawableB4 == null) {
                drawableB4 = compoundDrawablesRelative[3];
            }
            textView3.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableB5, drawableB2, drawableB6, drawableB4);
        } else if (drawableB != null || drawableB2 != null || drawableB3 != null || drawableB4 != null) {
            Drawable[] compoundDrawablesRelative2 = this.f1101a.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative2[0] == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = this.f1101a.getCompoundDrawables();
                TextView textView4 = this.f1101a;
                if (drawableB == null) {
                    drawableB = compoundDrawables[0];
                }
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawables[1];
                }
                if (drawableB3 == null) {
                    drawableB3 = compoundDrawables[2];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawables[3];
                }
                textView4.setCompoundDrawablesWithIntrinsicBounds(drawableB, drawableB2, drawableB3, drawableB4);
            } else {
                TextView textView5 = this.f1101a;
                Drawable drawable = compoundDrawablesRelative2[0];
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawablesRelative2[1];
                }
                Drawable drawable2 = compoundDrawablesRelative2[2];
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawablesRelative2[3];
                }
                textView5.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableB2, drawable2, drawableB4);
            }
        }
        if (typedArrayObtainStyledAttributes2.hasValue(11)) {
            if (!typedArrayObtainStyledAttributes2.hasValue(11) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(11, 0)) == 0) {
                colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(11);
            } else {
                ThreadLocal<TypedValue> threadLocal = b.b.d.a.a.f776a;
                colorStateList = context.getColorStateList(resourceId);
                if (colorStateList == null) {
                    colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(11);
                }
            }
            TextView textView6 = this.f1101a;
            Objects.requireNonNull(textView6);
            if (i6 >= 24) {
                textView6.setCompoundDrawableTintList(colorStateList);
            } else if (textView6 instanceof b.i.k.f) {
                ((b.i.k.f) textView6).setSupportCompoundDrawablesTintList(colorStateList);
            }
        }
        if (typedArrayObtainStyledAttributes2.hasValue(12)) {
            PorterDuff.Mode modeC = g0.c(typedArrayObtainStyledAttributes2.getInt(12, i3), null);
            TextView textView7 = this.f1101a;
            Objects.requireNonNull(textView7);
            if (i6 >= 24) {
                textView7.setCompoundDrawableTintMode(modeC);
            } else if (textView7 instanceof b.i.k.f) {
                ((b.i.k.f) textView7).setSupportCompoundDrawablesTintMode(modeC);
            }
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes2.getDimensionPixelSize(14, i3);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(17, i3);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(18, i3);
        typedArrayObtainStyledAttributes2.recycle();
        if (dimensionPixelSize != i3) {
            b.i.b.e.J(this.f1101a, dimensionPixelSize);
        }
        if (dimensionPixelSize2 != i3) {
            b.i.b.e.K(this.f1101a, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != i3) {
            b.i.b.e.L(this.f1101a, dimensionPixelSize3);
        }
    }

    public void f(Context context, int i) {
        String strN;
        a1 a1Var = new a1(context, context.obtainStyledAttributes(i, b.b.b.w));
        if (a1Var.p(14)) {
            this.f1101a.setAllCaps(a1Var.a(14, false));
        }
        int i2 = Build.VERSION.SDK_INT;
        if (a1Var.p(0) && a1Var.f(0, -1) == 0) {
            this.f1101a.setTextSize(0, 0.0f);
        }
        m(context, a1Var);
        if (i2 >= 26 && a1Var.p(13) && (strN = a1Var.n(13)) != null) {
            this.f1101a.setFontVariationSettings(strN);
        }
        a1Var.f923b.recycle();
        Typeface typeface = this.l;
        if (typeface != null) {
            this.f1101a.setTypeface(typeface, this.j);
        }
    }

    public void g(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 || inputConnection == null) {
            return;
        }
        CharSequence text = textView.getText();
        if (i >= 30) {
            editorInfo.setInitialSurroundingSubText(text, 0);
            return;
        }
        Objects.requireNonNull(text);
        if (i >= 30) {
            editorInfo.setInitialSurroundingSubText(text, 0);
            return;
        }
        int i2 = editorInfo.initialSelStart;
        int i3 = editorInfo.initialSelEnd;
        int i4 = i2 > i3 ? i3 + 0 : i2 + 0;
        int i5 = i2 > i3 ? i2 - 0 : i3 + 0;
        int length = text.length();
        if (i4 >= 0 && i5 <= length) {
            int i6 = editorInfo.inputType & 4095;
            if (!(i6 == 129 || i6 == 225 || i6 == 18)) {
                if (length <= 2048) {
                    b.i.j.c0.a.b(editorInfo, text, i4, i5);
                    return;
                }
                int i7 = i5 - i4;
                int i8 = i7 > 1024 ? 0 : i7;
                int i9 = 2048 - i8;
                int iMin = Math.min(text.length() - i5, i9 - Math.min(i4, (int) (((double) i9) * 0.8d)));
                int iMin2 = Math.min(i4, i9 - iMin);
                int i10 = i4 - iMin2;
                if (b.i.j.c0.a.a(text, i10, 0)) {
                    i10++;
                    iMin2--;
                }
                if (b.i.j.c0.a.a(text, (i5 + iMin) - 1, 1)) {
                    iMin--;
                }
                CharSequence charSequenceConcat = i8 != i7 ? TextUtils.concat(text.subSequence(i10, i10 + iMin2), text.subSequence(i5, iMin + i5)) : text.subSequence(i10, iMin2 + i8 + iMin + i10);
                int i11 = iMin2 + 0;
                b.i.j.c0.a.b(editorInfo, charSequenceConcat, i11, i8 + i11);
                return;
            }
        }
        b.i.j.c0.a.b(editorInfo, null, 0, 0);
    }

    public void h(int i, int i2, int i3, int i4) {
        c0 c0Var = this.i;
        if (c0Var.i()) {
            DisplayMetrics displayMetrics = c0Var.j.getResources().getDisplayMetrics();
            c0Var.j(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (c0Var.g()) {
                c0Var.a();
            }
        }
    }

    public void i(int[] iArr, int i) {
        c0 c0Var = this.i;
        if (c0Var.i()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = c0Var.j.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArrCopyOf[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                c0Var.f = c0Var.b(iArrCopyOf);
                if (!c0Var.h()) {
                    StringBuilder sbJ = c.a.a.a.a.j("None of the preset sizes is valid: ");
                    sbJ.append(Arrays.toString(iArr));
                    throw new IllegalArgumentException(sbJ.toString());
                }
            } else {
                c0Var.g = false;
            }
            if (c0Var.g()) {
                c0Var.a();
            }
        }
    }

    public void j(int i) {
        c0 c0Var = this.i;
        if (c0Var.i()) {
            if (i == 0) {
                c0Var.f938a = 0;
                c0Var.f941d = -1.0f;
                c0Var.f942e = -1.0f;
                c0Var.f940c = -1.0f;
                c0Var.f = new int[0];
                c0Var.f939b = false;
                return;
            }
            if (i != 1) {
                throw new IllegalArgumentException(c.a.a.a.a.r("Unknown auto-size text type: ", i));
            }
            DisplayMetrics displayMetrics = c0Var.j.getResources().getDisplayMetrics();
            c0Var.j(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (c0Var.g()) {
                c0Var.a();
            }
        }
    }

    public void k(ColorStateList colorStateList) {
        if (this.h == null) {
            this.h = new y0();
        }
        y0 y0Var = this.h;
        y0Var.f1097a = colorStateList;
        y0Var.f1100d = colorStateList != null;
        this.f1102b = y0Var;
        this.f1103c = y0Var;
        this.f1104d = y0Var;
        this.f1105e = y0Var;
        this.f = y0Var;
        this.g = y0Var;
    }

    public void l(PorterDuff.Mode mode) {
        if (this.h == null) {
            this.h = new y0();
        }
        y0 y0Var = this.h;
        y0Var.f1098b = mode;
        y0Var.f1099c = mode != null;
        this.f1102b = y0Var;
        this.f1103c = y0Var;
        this.f1104d = y0Var;
        this.f1105e = y0Var;
        this.f = y0Var;
        this.g = y0Var;
    }

    public final void m(Context context, a1 a1Var) {
        String strN;
        Typeface typefaceCreate;
        Typeface typeface;
        int i = Build.VERSION.SDK_INT;
        this.j = a1Var.j(2, this.j);
        if (i >= 28) {
            int iJ = a1Var.j(11, -1);
            this.k = iJ;
            if (iJ != -1) {
                this.j = (this.j & 2) | 0;
            }
        }
        if (!a1Var.p(10) && !a1Var.p(12)) {
            if (a1Var.p(1)) {
                this.m = false;
                int iJ2 = a1Var.j(1, 1);
                if (iJ2 == 1) {
                    typeface = Typeface.SANS_SERIF;
                } else if (iJ2 == 2) {
                    typeface = Typeface.SERIF;
                } else if (iJ2 != 3) {
                    return;
                } else {
                    typeface = Typeface.MONOSPACE;
                }
                this.l = typeface;
                return;
            }
            return;
        }
        this.l = null;
        int i2 = a1Var.p(12) ? 12 : 10;
        int i3 = this.k;
        int i4 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceI = a1Var.i(i2, this.j, new a(i3, i4, new WeakReference(this.f1101a)));
                if (typefaceI != null) {
                    if (i >= 28 && this.k != -1) {
                        typefaceI = Typeface.create(Typeface.create(typefaceI, 0), this.k, (this.j & 2) != 0);
                    }
                    this.l = typefaceI;
                }
                this.m = this.l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l != null || (strN = a1Var.n(i2)) == null) {
            return;
        }
        if (i < 28 || this.k == -1) {
            typefaceCreate = Typeface.create(strN, this.j);
        } else {
            typefaceCreate = Typeface.create(Typeface.create(strN, 0), this.k, (this.j & 2) != 0);
        }
        this.l = typefaceCreate;
    }
}
