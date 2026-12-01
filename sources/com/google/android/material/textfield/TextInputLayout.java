package com.google.android.material.textfield;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import b.b.i.a1;
import b.b.i.b0;
import b.b.i.g0;
import b.i.j.p;
import c.d.b.b.b0.m;
import c.d.b.b.b0.n;
import c.d.b.b.b0.q;
import c.d.b.b.b0.r;
import c.d.b.b.y.j;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {
    public CharSequence A;
    public int A0;
    public boolean B;
    public int B0;
    public c.d.b.b.y.g C;
    public int C0;
    public c.d.b.b.y.g D;
    public boolean D0;
    public j E;
    public final c.d.b.b.t.c E0;
    public final int F;
    public boolean F0;
    public int G;
    public boolean G0;
    public int H;
    public ValueAnimator H0;
    public int I;
    public boolean I0;
    public int J;
    public boolean J0;
    public int K;
    public int L;
    public int M;
    public final Rect N;
    public final Rect O;
    public final RectF P;
    public Typeface Q;
    public final CheckableImageButton R;
    public ColorStateList S;
    public boolean T;
    public PorterDuff.Mode U;
    public boolean V;
    public Drawable W;
    public int a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f10778b;
    public View.OnLongClickListener b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f10779c;
    public final LinkedHashSet<f> c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f10780d;
    public int d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FrameLayout f10781e;
    public final SparseArray<m> e0;
    public EditText f;
    public final CheckableImageButton f0;
    public CharSequence g;
    public final LinkedHashSet<g> g0;
    public final n h;
    public ColorStateList h0;
    public boolean i;
    public boolean i0;
    public int j;
    public PorterDuff.Mode j0;
    public boolean k;
    public boolean k0;
    public TextView l;
    public Drawable l0;
    public int m;
    public int m0;
    public int n;
    public Drawable n0;
    public CharSequence o;
    public View.OnLongClickListener o0;
    public boolean p;
    public View.OnLongClickListener p0;
    public TextView q;
    public final CheckableImageButton q0;
    public ColorStateList r;
    public ColorStateList r0;
    public int s;
    public ColorStateList s0;
    public ColorStateList t;
    public ColorStateList t0;
    public ColorStateList u;
    public int u0;
    public CharSequence v;
    public int v0;
    public final TextView w;
    public int w0;
    public CharSequence x;
    public ColorStateList x0;
    public final TextView y;
    public int y0;
    public boolean z;
    public int z0;

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.y(!textInputLayout.J0, false);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.i) {
                textInputLayout2.t(editable.length());
            }
            TextInputLayout textInputLayout3 = TextInputLayout.this;
            if (textInputLayout3.p) {
                textInputLayout3.z(editable.length());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f0.performClick();
            TextInputLayout.this.f0.jumpDrawablesToCurrentState();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f.requestLayout();
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.E0.o(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class e extends b.i.j.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final TextInputLayout f10786d;

        public e(TextInputLayout textInputLayout) {
            this.f10786d = textInputLayout;
        }

        @Override // b.i.j.a
        public void d(View view, b.i.j.b0.b bVar) {
            this.f1500a.onInitializeAccessibilityNodeInfo(view, bVar.f1521a);
            EditText editText = this.f10786d.getEditText();
            Editable text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f10786d.getHint();
            CharSequence error = this.f10786d.getError();
            CharSequence placeholderText = this.f10786d.getPlaceholderText();
            int counterMaxLength = this.f10786d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f10786d.getCounterOverflowDescription();
            boolean z = !TextUtils.isEmpty(text);
            boolean z2 = !TextUtils.isEmpty(hint);
            boolean z3 = !this.f10786d.D0;
            boolean z4 = !TextUtils.isEmpty(error);
            boolean z5 = z4 || !TextUtils.isEmpty(counterOverflowDescription);
            String string = z2 ? hint.toString() : "";
            if (z) {
                bVar.f1521a.setText(text);
            } else if (!TextUtils.isEmpty(string)) {
                bVar.f1521a.setText(string);
                if (z3 && placeholderText != null) {
                    placeholderText = string + ", " + ((Object) placeholderText);
                    bVar.f1521a.setText(placeholderText);
                }
            } else if (placeholderText != null) {
                bVar.f1521a.setText(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                int i = Build.VERSION.SDK_INT;
                if (i >= 26) {
                    bVar.k(string);
                } else {
                    if (z) {
                        string = ((Object) text) + ", " + string;
                    }
                    bVar.f1521a.setText(string);
                }
                boolean z6 = !z;
                if (i >= 26) {
                    bVar.f1521a.setShowingHintText(z6);
                } else {
                    bVar.h(4, z6);
                }
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            bVar.f1521a.setMaxTextLength(counterMaxLength);
            if (z5) {
                if (!z4) {
                    error = counterOverflowDescription;
                }
                bVar.f1521a.setError(error);
            }
            if (editText != null) {
                editText.setLabelFor(R.id.textinput_helper_text);
            }
        }
    }

    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    public interface g {
        void a(TextInputLayout textInputLayout, int i);
    }

    public static class h extends b.k.a.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CharSequence f10787d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f10788e;
        public CharSequence f;
        public CharSequence g;
        public CharSequence h;

        public static class a implements Parcelable.ClassLoaderCreator<h> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new h[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f10787d = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f10788e = parcel.readInt() == 1;
            this.f = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.h = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder sbJ = c.a.a.a.a.j("TextInputLayout.SavedState{");
            sbJ.append(Integer.toHexString(System.identityHashCode(this)));
            sbJ.append(" error=");
            sbJ.append((Object) this.f10787d);
            sbJ.append(" hint=");
            sbJ.append((Object) this.f);
            sbJ.append(" helperText=");
            sbJ.append((Object) this.g);
            sbJ.append(" placeholderText=");
            sbJ.append((Object) this.h);
            sbJ.append("}");
            return sbJ.toString();
        }

        @Override // b.k.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f1614b, i);
            TextUtils.writeToParcel(this.f10787d, parcel, i);
            parcel.writeInt(this.f10788e ? 1 : 0);
            TextUtils.writeToParcel(this.f, parcel, i);
            TextUtils.writeToParcel(this.g, parcel, i);
            TextUtils.writeToParcel(this.h, parcel, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:89:0x04df  */
    public TextInputLayout(Context context, AttributeSet attributeSet) {
        int i;
        AttributeSet attributeSet2;
        int colorForState;
        super(c.d.b.b.c0.a.a.a(context, attributeSet, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout), attributeSet, R.attr.textInputStyle);
        this.h = new n(this);
        this.N = new Rect();
        this.O = new Rect();
        this.P = new RectF();
        this.c0 = new LinkedHashSet<>();
        this.d0 = 0;
        SparseArray<m> sparseArray = new SparseArray<>();
        this.e0 = sparseArray;
        this.g0 = new LinkedHashSet<>();
        c.d.b.b.t.c cVar = new c.d.b.b.t.c(this);
        this.E0 = cVar;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f10778b = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        addView(frameLayout);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.f10779c = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        frameLayout.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(context2);
        this.f10780d = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        frameLayout.addView(linearLayout2);
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.f10781e = frameLayout2;
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        TimeInterpolator timeInterpolator = c.d.b.b.c.a.f9964a;
        cVar.H = timeInterpolator;
        cVar.k();
        cVar.G = timeInterpolator;
        cVar.k();
        cVar.n(8388659);
        int[] iArr = c.d.b.b.b.G;
        c.d.b.b.t.m.a(context2, attributeSet, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout);
        c.d.b.b.t.m.b(context2, attributeSet, iArr, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout, 18, 16, 31, 36, 40);
        a1 a1Var = new a1(context2, context2.obtainStyledAttributes(attributeSet, iArr, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout));
        this.z = a1Var.a(39, true);
        setHint(a1Var.o(2));
        this.G0 = a1Var.a(38, true);
        this.F0 = a1Var.a(33, true);
        this.E = j.b(context2, attributeSet, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout, new c.d.b.b.y.a(0)).a();
        this.F = context2.getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.H = a1Var.e(5, 0);
        this.J = a1Var.f(12, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_default));
        this.K = a1Var.f(13, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.I = this.J;
        float fD = a1Var.d(9, -1.0f);
        float fD2 = a1Var.d(8, -1.0f);
        float fD3 = a1Var.d(6, -1.0f);
        float fD4 = a1Var.d(7, -1.0f);
        j jVar = this.E;
        Objects.requireNonNull(jVar);
        j.b bVar = new j.b(jVar);
        if (fD >= 0.0f) {
            bVar.f(fD);
        }
        if (fD2 >= 0.0f) {
            bVar.g(fD2);
        }
        if (fD3 >= 0.0f) {
            bVar.e(fD3);
        }
        if (fD4 >= 0.0f) {
            bVar.d(fD4);
        }
        this.E = bVar.a();
        ColorStateList colorStateListM = c.d.b.b.a.m(context2, a1Var, 3);
        if (colorStateListM != null) {
            int defaultColor = colorStateListM.getDefaultColor();
            this.y0 = defaultColor;
            this.M = defaultColor;
            if (colorStateListM.isStateful()) {
                i = -1;
                this.z0 = colorStateListM.getColorForState(new int[]{-16842910}, -1);
                this.A0 = colorStateListM.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
                colorForState = colorStateListM.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
            } else {
                i = -1;
                this.A0 = this.y0;
                ThreadLocal<TypedValue> threadLocal = b.b.d.a.a.f776a;
                ColorStateList colorStateList = context2.getColorStateList(R.color.mtrl_filled_background_color);
                this.z0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
                colorForState = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered}, -1);
            }
            this.B0 = colorForState;
        } else {
            i = -1;
            this.M = 0;
            this.y0 = 0;
            this.z0 = 0;
            this.A0 = 0;
            this.B0 = 0;
        }
        if (a1Var.p(1)) {
            ColorStateList colorStateListC = a1Var.c(1);
            this.t0 = colorStateListC;
            this.s0 = colorStateListC;
        }
        ColorStateList colorStateListM2 = c.d.b.b.a.m(context2, a1Var, 10);
        this.w0 = a1Var.b(10, 0);
        Object obj = b.i.c.a.f1379a;
        this.u0 = b.i.c.a.d.a(context2, R.color.mtrl_textinput_default_box_stroke_color);
        this.C0 = b.i.c.a.d.a(context2, R.color.mtrl_textinput_disabled_color);
        this.v0 = b.i.c.a.d.a(context2, R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListM2 != null) {
            setBoxStrokeColorStateList(colorStateListM2);
        }
        if (a1Var.p(11)) {
            setBoxStrokeErrorColor(c.d.b.b.a.m(context2, a1Var, 11));
        }
        if (a1Var.m(40, i) != i) {
            setHintTextAppearance(a1Var.m(40, 0));
        }
        int iM = a1Var.m(31, 0);
        CharSequence charSequenceO = a1Var.o(26);
        boolean zA = a1Var.a(27, false);
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_end_icon, (ViewGroup) linearLayout2, false);
        this.q0 = checkableImageButton;
        checkableImageButton.setId(R.id.text_input_error_icon);
        checkableImageButton.setVisibility(8);
        if (c.d.b.b.a.p(context2)) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        if (a1Var.p(28)) {
            setErrorIconDrawable(a1Var.g(28));
        }
        if (a1Var.p(29)) {
            setErrorIconTintList(c.d.b.b.a.m(context2, a1Var, 29));
        }
        if (a1Var.p(30)) {
            setErrorIconTintMode(c.d.b.b.a.u(a1Var.j(30, i), null));
        }
        checkableImageButton.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        AtomicInteger atomicInteger = p.f1567a;
        checkableImageButton.setImportantForAccessibility(2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setFocusable(false);
        int iM2 = a1Var.m(36, 0);
        boolean zA2 = a1Var.a(35, false);
        CharSequence charSequenceO2 = a1Var.o(34);
        int iM3 = a1Var.m(48, 0);
        CharSequence charSequenceO3 = a1Var.o(47);
        int iM4 = a1Var.m(51, 0);
        CharSequence charSequenceO4 = a1Var.o(50);
        int iM5 = a1Var.m(61, 0);
        CharSequence charSequenceO5 = a1Var.o(60);
        boolean zA3 = a1Var.a(14, false);
        setCounterMaxLength(a1Var.j(15, -1));
        this.n = a1Var.m(18, 0);
        this.m = a1Var.m(16, 0);
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) linearLayout, false);
        this.R = checkableImageButton2;
        checkableImageButton2.setVisibility(8);
        if (c.d.b.b.a.p(context2)) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton2.getLayoutParams()).setMarginEnd(0);
        }
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        if (a1Var.p(57)) {
            setStartIconDrawable(a1Var.g(57));
            if (a1Var.p(56)) {
                setStartIconContentDescription(a1Var.o(56));
            }
            setStartIconCheckable(a1Var.a(55, true));
        }
        if (a1Var.p(58)) {
            setStartIconTintList(c.d.b.b.a.m(context2, a1Var, 58));
        }
        if (a1Var.p(59)) {
            setStartIconTintMode(c.d.b.b.a.u(a1Var.j(59, -1), null));
        }
        setBoxBackgroundMode(a1Var.j(4, 0));
        CheckableImageButton checkableImageButton3 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_end_icon, (ViewGroup) frameLayout2, false);
        this.f0 = checkableImageButton3;
        frameLayout2.addView(checkableImageButton3);
        checkableImageButton3.setVisibility(8);
        if (c.d.b.b.a.p(context2)) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton3.getLayoutParams()).setMarginStart(0);
        }
        sparseArray.append(-1, new c.d.b.b.b0.f(this));
        sparseArray.append(0, new q(this));
        sparseArray.append(1, new r(this));
        sparseArray.append(2, new c.d.b.b.b0.a(this));
        sparseArray.append(3, new c.d.b.b.b0.h(this));
        if (a1Var.p(23)) {
            setEndIconMode(a1Var.j(23, 0));
            if (a1Var.p(22)) {
                setEndIconDrawable(a1Var.g(22));
            }
            if (a1Var.p(21)) {
                setEndIconContentDescription(a1Var.o(21));
            }
            setEndIconCheckable(a1Var.a(20, true));
        } else if (a1Var.p(44)) {
            setEndIconMode(a1Var.a(44, false) ? 1 : 0);
            setEndIconDrawable(a1Var.g(43));
            setEndIconContentDescription(a1Var.o(42));
            if (a1Var.p(45)) {
                setEndIconTintList(c.d.b.b.a.m(context2, a1Var, 45));
            }
            if (a1Var.p(46)) {
                setEndIconTintMode(c.d.b.b.a.u(a1Var.j(46, -1), null));
            }
        }
        if (a1Var.p(44)) {
            attributeSet2 = null;
        } else {
            if (a1Var.p(24)) {
                setEndIconTintList(c.d.b.b.a.m(context2, a1Var, 24));
            }
            if (a1Var.p(25)) {
                attributeSet2 = null;
                setEndIconTintMode(c.d.b.b.a.u(a1Var.j(25, -1), null));
            } else {
                attributeSet2 = null;
            }
        }
        b0 b0Var = new b0(context2, attributeSet2);
        this.w = b0Var;
        b0Var.setId(R.id.textinput_prefix_text);
        b0Var.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        b0Var.setAccessibilityLiveRegion(1);
        linearLayout.addView(checkableImageButton2);
        linearLayout.addView(b0Var);
        b0 b0Var2 = new b0(context2, attributeSet2);
        this.y = b0Var2;
        b0Var2.setId(R.id.textinput_suffix_text);
        b0Var2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        b0Var2.setAccessibilityLiveRegion(1);
        linearLayout2.addView(b0Var2);
        linearLayout2.addView(checkableImageButton);
        linearLayout2.addView(frameLayout2);
        setHelperTextEnabled(zA2);
        setHelperText(charSequenceO2);
        setHelperTextTextAppearance(iM2);
        setErrorEnabled(zA);
        setErrorTextAppearance(iM);
        setErrorContentDescription(charSequenceO);
        setCounterTextAppearance(this.n);
        setCounterOverflowTextAppearance(this.m);
        setPlaceholderText(charSequenceO3);
        setPlaceholderTextAppearance(iM3);
        setPrefixText(charSequenceO4);
        setPrefixTextAppearance(iM4);
        setSuffixText(charSequenceO5);
        setSuffixTextAppearance(iM5);
        if (a1Var.p(32)) {
            setErrorTextColor(a1Var.c(32));
        }
        if (a1Var.p(37)) {
            setHelperTextColor(a1Var.c(37));
        }
        if (a1Var.p(41)) {
            setHintTextColor(a1Var.c(41));
        }
        if (a1Var.p(19)) {
            setCounterTextColor(a1Var.c(19));
        }
        if (a1Var.p(17)) {
            setCounterOverflowTextColor(a1Var.c(17));
        }
        if (a1Var.p(49)) {
            setPlaceholderTextColor(a1Var.c(49));
        }
        if (a1Var.p(52)) {
            setPrefixTextColor(a1Var.c(52));
        }
        if (a1Var.p(62)) {
            setSuffixTextColor(a1Var.c(62));
        }
        setCounterEnabled(zA3);
        setEnabled(a1Var.a(0, true));
        a1Var.f923b.recycle();
        setImportantForAccessibility(2);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 26 || i2 < 26) {
            return;
        }
        setImportantForAutofill(1);
    }

    private m getEndIconDelegate() {
        m mVar = this.e0.get(this.d0);
        return mVar != null ? mVar : this.e0.get(0);
    }

    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        if (this.q0.getVisibility() == 0) {
            return this.q0;
        }
        if (j() && k()) {
            return this.f0;
        }
        return null;
    }

    public static void n(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                n((ViewGroup) childAt, z);
            }
        }
    }

    public static void q(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        AtomicInteger atomicInteger = p.f1567a;
        boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z = onLongClickListener != null;
        boolean z2 = zHasOnClickListeners || z;
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.setPressable(zHasOnClickListeners);
        checkableImageButton.setLongClickable(z);
        checkableImageButton.setImportantForAccessibility(z2 ? 1 : 2);
    }

    private void setEditText(EditText editText) {
        if (this.f != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (this.d0 != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f = editText;
        l();
        setTextInputAccessibilityDelegate(new e(this));
        this.E0.q(this.f.getTypeface());
        c.d.b.b.t.c cVar = this.E0;
        float textSize = this.f.getTextSize();
        if (cVar.i != textSize) {
            cVar.i = textSize;
            cVar.k();
        }
        int gravity = this.f.getGravity();
        this.E0.n((gravity & (-113)) | 48);
        c.d.b.b.t.c cVar2 = this.E0;
        if (cVar2.g != gravity) {
            cVar2.g = gravity;
            cVar2.k();
        }
        this.f.addTextChangedListener(new a());
        if (this.s0 == null) {
            this.s0 = this.f.getHintTextColors();
        }
        if (this.z) {
            if (TextUtils.isEmpty(this.A)) {
                CharSequence hint = this.f.getHint();
                this.g = hint;
                setHint(hint);
                this.f.setHint((CharSequence) null);
            }
            this.B = true;
        }
        if (this.l != null) {
            t(this.f.getText().length());
        }
        w();
        this.h.b();
        this.f10779c.bringToFront();
        this.f10780d.bringToFront();
        this.f10781e.bringToFront();
        this.q0.bringToFront();
        Iterator<f> it = this.c0.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
        A();
        D();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        y(false, true);
    }

    private void setErrorIconVisible(boolean z) {
        this.q0.setVisibility(z ? 0 : 8);
        this.f10781e.setVisibility(z ? 8 : 0);
        D();
        if (j()) {
            return;
        }
        v();
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.A)) {
            return;
        }
        this.A = charSequence;
        c.d.b.b.t.c cVar = this.E0;
        if (charSequence == null || !TextUtils.equals(cVar.w, charSequence)) {
            cVar.w = charSequence;
            cVar.x = null;
            Bitmap bitmap = cVar.z;
            if (bitmap != null) {
                bitmap.recycle();
                cVar.z = null;
            }
            cVar.k();
        }
        if (this.D0) {
            return;
        }
        m();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.p == z) {
            return;
        }
        if (z) {
            b0 b0Var = new b0(getContext(), null);
            this.q = b0Var;
            b0Var.setId(R.id.textinput_placeholder);
            TextView textView = this.q;
            AtomicInteger atomicInteger = p.f1567a;
            textView.setAccessibilityLiveRegion(1);
            setPlaceholderTextAppearance(this.s);
            setPlaceholderTextColor(this.r);
            TextView textView2 = this.q;
            if (textView2 != null) {
                this.f10778b.addView(textView2);
                this.q.setVisibility(0);
            }
        } else {
            TextView textView3 = this.q;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            this.q = null;
        }
        this.p = z;
    }

    public final void A() {
        if (this.f == null) {
            return;
        }
        int paddingStart = 0;
        if (!(this.R.getVisibility() == 0)) {
            EditText editText = this.f;
            AtomicInteger atomicInteger = p.f1567a;
            paddingStart = editText.getPaddingStart();
        }
        TextView textView = this.w;
        int compoundPaddingTop = this.f.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = this.f.getCompoundPaddingBottom();
        AtomicInteger atomicInteger2 = p.f1567a;
        textView.setPaddingRelative(paddingStart, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    public final void B() {
        this.w.setVisibility((this.v == null || this.D0) ? 8 : 0);
        v();
    }

    public final void C(boolean z, boolean z2) {
        int defaultColor = this.x0.getDefaultColor();
        int colorForState = this.x0.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.x0.getColorForState(new int[]{android.R.attr.state_activated, android.R.attr.state_enabled}, defaultColor);
        if (z) {
            this.L = colorForState2;
        } else if (z2) {
            this.L = colorForState;
        } else {
            this.L = defaultColor;
        }
    }

    public final void D() {
        if (this.f == null) {
            return;
        }
        int paddingEnd = 0;
        if (!k()) {
            if (!(this.q0.getVisibility() == 0)) {
                EditText editText = this.f;
                AtomicInteger atomicInteger = p.f1567a;
                paddingEnd = editText.getPaddingEnd();
            }
        }
        TextView textView = this.y;
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = this.f.getPaddingTop();
        int paddingBottom = this.f.getPaddingBottom();
        AtomicInteger atomicInteger2 = p.f1567a;
        textView.setPaddingRelative(dimensionPixelSize, paddingTop, paddingEnd, paddingBottom);
    }

    public final void E() {
        int visibility = this.y.getVisibility();
        boolean z = (this.x == null || this.D0) ? false : true;
        this.y.setVisibility(z ? 0 : 8);
        if (visibility != this.y.getVisibility()) {
            getEndIconDelegate().c(z);
        }
        v();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x005d  */
    /* JADX WARN: Code duplicated, block: B:50:0x007a  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f5  */
    public void F() {
        int currentTextColor;
        TextView textView;
        int i;
        int i2;
        n nVar;
        EditText editText;
        EditText editText2;
        if (this.C == null || this.G == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.f) != null && editText2.hasFocus());
        boolean z3 = isHovered() || ((editText = this.f) != null && editText.isHovered());
        if (isEnabled()) {
            if (this.h.e()) {
                if (this.x0 != null) {
                    C(z2, z3);
                } else {
                    currentTextColor = this.h.g();
                }
            } else if (!this.k || (textView = this.l) == null) {
                if (z2) {
                    currentTextColor = this.w0;
                } else {
                    currentTextColor = z3 ? this.v0 : this.u0;
                }
            } else if (this.x0 != null) {
                C(z2, z3);
            } else {
                currentTextColor = textView.getCurrentTextColor();
            }
            if (getErrorIconDrawable() != null) {
                nVar = this.h;
                if (nVar.k && nVar.e()) {
                    z = true;
                }
            }
            setErrorIconVisible(z);
            p(this.q0, this.r0);
            p(this.R, this.S);
            o();
            if (getEndIconDelegate().d()) {
                if (this.h.e() || getEndIconDrawable() == null) {
                    d();
                } else {
                    Drawable drawableMutate = getEndIconDrawable().mutate();
                    drawableMutate.setTint(this.h.g());
                    this.f0.setImageDrawable(drawableMutate);
                }
            }
            if (z2 || !isEnabled()) {
                i = this.J;
            } else {
                i = this.K;
            }
            this.I = i;
            if (this.G == 1) {
                if (!isEnabled()) {
                    i2 = this.z0;
                } else if (!z3 && !z2) {
                    i2 = this.B0;
                } else if (z2) {
                    i2 = this.A0;
                } else {
                    i2 = this.y0;
                }
                this.M = i2;
            }
            c();
        }
        currentTextColor = this.C0;
        this.L = currentTextColor;
        if (getErrorIconDrawable() != null) {
            nVar = this.h;
            if (nVar.k) {
                z = true;
            }
        }
        setErrorIconVisible(z);
        p(this.q0, this.r0);
        p(this.R, this.S);
        o();
        if (getEndIconDelegate().d()) {
            if (this.h.e()) {
                d();
            } else {
                d();
            }
        }
        if (z2) {
            i = this.J;
        } else {
            i = this.J;
        }
        this.I = i;
        if (this.G == 1) {
            if (!isEnabled()) {
                i2 = this.z0;
            } else if (!z3) {
                if (z2) {
                    i2 = this.A0;
                } else {
                    i2 = this.y0;
                }
            } else if (z2) {
                i2 = this.A0;
            } else {
                i2 = this.y0;
            }
            this.M = i2;
        }
        c();
    }

    public void a(f fVar) {
        this.c0.add(fVar);
        if (this.f != null) {
            fVar.a(this);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f10778b.addView(view, layoutParams2);
        this.f10778b.setLayoutParams(layoutParams);
        x();
        setEditText((EditText) view);
    }

    public void b(float f2) {
        if (this.E0.f10204c == f2) {
            return;
        }
        if (this.H0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.H0 = valueAnimator;
            valueAnimator.setInterpolator(c.d.b.b.c.a.f9965b);
            this.H0.setDuration(167L);
            this.H0.addUpdateListener(new d());
        }
        this.H0.setFloatValues(this.E0.f10204c, f2);
        this.H0.start();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0021  */
    public final void c() {
        boolean z;
        c.d.b.b.y.g gVar = this.C;
        if (gVar == null) {
            return;
        }
        gVar.setShapeAppearanceModel(this.E);
        boolean z2 = false;
        if (this.G != 2) {
            z = false;
        } else {
            if (this.I > -1 && this.L != 0) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            this.C.t(this.I, this.L);
        }
        int iA = this.M;
        if (this.G == 1) {
            iA = b.i.d.a.a(this.M, c.d.b.b.a.j(getContext(), R.attr.colorSurface, 0));
        }
        this.M = iA;
        this.C.q(ColorStateList.valueOf(iA));
        if (this.d0 == 3) {
            this.f.getBackground().invalidateSelf();
        }
        c.d.b.b.y.g gVar2 = this.D;
        if (gVar2 != null) {
            if (this.I > -1 && this.L != 0) {
                z2 = true;
            }
            if (z2) {
                gVar2.q(ColorStateList.valueOf(this.L));
            }
            invalidate();
        }
        invalidate();
    }

    public final void d() {
        e(this.f0, this.i0, this.h0, this.k0, this.j0);
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.f;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.g != null) {
            boolean z = this.B;
            this.B = false;
            CharSequence hint = editText.getHint();
            this.f.setHint(this.g);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.f.setHint(hint);
                this.B = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        viewStructure.setChildCount(this.f10778b.getChildCount());
        for (int i2 = 0; i2 < this.f10778b.getChildCount(); i2++) {
            View childAt = this.f10778b.getChildAt(i2);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i);
            if (childAt == this.f) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.J0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.J0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.z) {
            c.d.b.b.t.c cVar = this.E0;
            Objects.requireNonNull(cVar);
            int iSave = canvas.save();
            if (cVar.x != null && cVar.f10203b) {
                cVar.N.getLineLeft(0);
                cVar.E.setTextSize(cVar.B);
                float f2 = cVar.q;
                float f3 = cVar.r;
                float f4 = cVar.A;
                if (f4 != 1.0f) {
                    canvas.scale(f4, f4, f2, f3);
                }
                canvas.translate(f2, f3);
                cVar.N.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        c.d.b.b.y.g gVar = this.D;
        if (gVar != null) {
            Rect bounds = gVar.getBounds();
            bounds.top = bounds.bottom - this.I;
            this.D.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        boolean z;
        ColorStateList colorStateList;
        boolean z2;
        if (this.I0) {
            return;
        }
        this.I0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        c.d.b.b.t.c cVar = this.E0;
        if (cVar != null) {
            cVar.C = drawableState;
            ColorStateList colorStateList2 = cVar.l;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = cVar.k) != null && colorStateList.isStateful())) {
                cVar.k();
                z2 = true;
            } else {
                z2 = false;
            }
            z = z2 | false;
        } else {
            z = false;
        }
        if (this.f != null) {
            AtomicInteger atomicInteger = p.f1567a;
            y(isLaidOut() && isEnabled(), false);
        }
        w();
        F();
        if (z) {
            invalidate();
        }
        this.I0 = false;
    }

    public final void e(CheckableImageButton checkableImageButton, boolean z, ColorStateList colorStateList, boolean z2, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z || z2)) {
            drawable = drawable.mutate();
            if (z) {
                drawable.setTintList(colorStateList);
            }
            if (z2) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public final int f() {
        float f2;
        if (!this.z) {
            return 0;
        }
        int i = this.G;
        if (i == 0 || i == 1) {
            f2 = this.E0.f();
        } else {
            if (i != 2) {
                return 0;
            }
            f2 = this.E0.f() / 2.0f;
        }
        return (int) f2;
    }

    public final boolean g() {
        return this.z && !TextUtils.isEmpty(this.A) && (this.C instanceof c.d.b.b.b0.g);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f;
        if (editText == null) {
            return super.getBaseline();
        }
        return f() + getPaddingTop() + editText.getBaseline();
    }

    public c.d.b.b.y.g getBoxBackground() {
        int i = this.G;
        if (i == 1 || i == 2) {
            return this.C;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.M;
    }

    public int getBoxBackgroundMode() {
        return this.G;
    }

    public float getBoxCornerRadiusBottomEnd() {
        c.d.b.b.y.g gVar = this.C;
        return gVar.f10263b.f10268a.h.a(gVar.h());
    }

    public float getBoxCornerRadiusBottomStart() {
        c.d.b.b.y.g gVar = this.C;
        return gVar.f10263b.f10268a.g.a(gVar.h());
    }

    public float getBoxCornerRadiusTopEnd() {
        c.d.b.b.y.g gVar = this.C;
        return gVar.f10263b.f10268a.f.a(gVar.h());
    }

    public float getBoxCornerRadiusTopStart() {
        return this.C.l();
    }

    public int getBoxStrokeColor() {
        return this.w0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.x0;
    }

    public int getBoxStrokeWidth() {
        return this.J;
    }

    public int getBoxStrokeWidthFocused() {
        return this.K;
    }

    public int getCounterMaxLength() {
        return this.j;
    }

    public CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.i && this.k && (textView = this.l) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.t;
    }

    public ColorStateList getCounterTextColor() {
        return this.t;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.s0;
    }

    public EditText getEditText() {
        return this.f;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f0.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f0.getDrawable();
    }

    public int getEndIconMode() {
        return this.d0;
    }

    public CheckableImageButton getEndIconView() {
        return this.f0;
    }

    public CharSequence getError() {
        n nVar = this.h;
        if (nVar.k) {
            return nVar.j;
        }
        return null;
    }

    public CharSequence getErrorContentDescription() {
        return this.h.m;
    }

    public int getErrorCurrentTextColors() {
        return this.h.g();
    }

    public Drawable getErrorIconDrawable() {
        return this.q0.getDrawable();
    }

    public final int getErrorTextCurrentColor() {
        return this.h.g();
    }

    public CharSequence getHelperText() {
        n nVar = this.h;
        if (nVar.q) {
            return nVar.p;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        TextView textView = this.h.r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.z) {
            return this.A;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.E0.f();
    }

    public final int getHintCurrentCollapsedTextColor() {
        return this.E0.g();
    }

    public ColorStateList getHintTextColor() {
        return this.t0;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f0.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f0.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.p) {
            return this.o;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.s;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.r;
    }

    public CharSequence getPrefixText() {
        return this.v;
    }

    public ColorStateList getPrefixTextColor() {
        return this.w.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.w;
    }

    public CharSequence getStartIconContentDescription() {
        return this.R.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.R.getDrawable();
    }

    public CharSequence getSuffixText() {
        return this.x;
    }

    public ColorStateList getSuffixTextColor() {
        return this.y.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.y;
    }

    public Typeface getTypeface() {
        return this.Q;
    }

    public final int h(int i, boolean z) {
        int compoundPaddingLeft = this.f.getCompoundPaddingLeft() + i;
        return (this.v == null || z) ? compoundPaddingLeft : (compoundPaddingLeft - this.w.getMeasuredWidth()) + this.w.getPaddingLeft();
    }

    public final int i(int i, boolean z) {
        int compoundPaddingRight = i - this.f.getCompoundPaddingRight();
        return (this.v == null || !z) ? compoundPaddingRight : compoundPaddingRight + (this.w.getMeasuredWidth() - this.w.getPaddingRight());
    }

    public final boolean j() {
        return this.d0 != 0;
    }

    public boolean k() {
        return this.f10781e.getVisibility() == 0 && this.f0.getVisibility() == 0;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0069  */
    /* JADX WARN: Code duplicated, block: B:30:0x006c  */
    /* JADX WARN: Code duplicated, block: B:33:0x007c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0086  */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0098  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:54:0x010e  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    public final void l() {
        EditText editText;
        boolean z;
        EditText editText2;
        int paddingStart;
        int dimensionPixelSize;
        int paddingEnd;
        Resources resources;
        int i;
        Resources resources2;
        int i2;
        int i3 = this.G;
        if (i3 != 0) {
            if (i3 == 1) {
                this.C = new c.d.b.b.y.g(this.E);
                this.D = new c.d.b.b.y.g();
            } else {
                if (i3 != 2) {
                    throw new IllegalArgumentException(this.G + " is illegal; only @BoxBackgroundMode constants are supported.");
                }
                this.C = (!this.z || (this.C instanceof c.d.b.b.b0.g)) ? new c.d.b.b.y.g(this.E) : new c.d.b.b.b0.g(this.E);
            }
            editText = this.f;
            if (editText != null || this.C == null || editText.getBackground() != null || this.G == 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                EditText editText3 = this.f;
                c.d.b.b.y.g gVar = this.C;
                AtomicInteger atomicInteger = p.f1567a;
                editText3.setBackground(gVar);
            }
            F();
            if (this.G == 1) {
                if (c.d.b.b.a.q(getContext())) {
                    resources2 = getResources();
                    i2 = R.dimen.material_font_2_0_box_collapsed_padding_top;
                } else if (c.d.b.b.a.p(getContext())) {
                    resources2 = getResources();
                    i2 = R.dimen.material_font_1_3_box_collapsed_padding_top;
                }
                this.H = resources2.getDimensionPixelSize(i2);
            }
            if (this.f != null && this.G == 1) {
                if (c.d.b.b.a.q(getContext())) {
                    editText2 = this.f;
                    AtomicInteger atomicInteger2 = p.f1567a;
                    paddingStart = editText2.getPaddingStart();
                    dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_top);
                    paddingEnd = this.f.getPaddingEnd();
                    resources = getResources();
                    i = R.dimen.material_filled_edittext_font_2_0_padding_bottom;
                } else if (c.d.b.b.a.p(getContext())) {
                    editText2 = this.f;
                    AtomicInteger atomicInteger3 = p.f1567a;
                    paddingStart = editText2.getPaddingStart();
                    dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_top);
                    paddingEnd = this.f.getPaddingEnd();
                    resources = getResources();
                    i = R.dimen.material_filled_edittext_font_1_3_padding_bottom;
                }
                editText2.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, resources.getDimensionPixelSize(i));
            }
            if (this.G != 0) {
                x();
            }
        }
        this.C = null;
        this.D = null;
        editText = this.f;
        if (editText != null) {
            z = false;
        } else {
            z = false;
        }
        if (z) {
            EditText editText4 = this.f;
            c.d.b.b.y.g gVar2 = this.C;
            AtomicInteger atomicInteger4 = p.f1567a;
            editText4.setBackground(gVar2);
        }
        F();
        if (this.G == 1) {
            if (c.d.b.b.a.q(getContext())) {
                resources2 = getResources();
                i2 = R.dimen.material_font_2_0_box_collapsed_padding_top;
            } else if (c.d.b.b.a.p(getContext())) {
                resources2 = getResources();
                i2 = R.dimen.material_font_1_3_box_collapsed_padding_top;
            }
            this.H = resources2.getDimensionPixelSize(i2);
        }
        if (this.f != null) {
            if (c.d.b.b.a.q(getContext())) {
                editText2 = this.f;
                AtomicInteger atomicInteger5 = p.f1567a;
                paddingStart = editText2.getPaddingStart();
                dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_top);
                paddingEnd = this.f.getPaddingEnd();
                resources = getResources();
                i = R.dimen.material_filled_edittext_font_2_0_padding_bottom;
            } else if (c.d.b.b.a.p(getContext())) {
                editText2 = this.f;
                AtomicInteger atomicInteger6 = p.f1567a;
                paddingStart = editText2.getPaddingStart();
                dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_top);
                paddingEnd = this.f.getPaddingEnd();
                resources = getResources();
                i = R.dimen.material_filled_edittext_font_1_3_padding_bottom;
            }
            editText2.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, resources.getDimensionPixelSize(i));
        }
        if (this.G != 0) {
            x();
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0081  */
    public final void m() {
        float f2;
        float fB;
        float f3;
        float fB2;
        if (g()) {
            RectF rectF = this.P;
            c.d.b.b.t.c cVar = this.E0;
            int width = this.f.getWidth();
            int gravity = this.f.getGravity();
            boolean zC = cVar.c(cVar.w);
            cVar.y = zC;
            if (gravity != 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5 ? !zC : zC) {
                    f2 = cVar.f10206e.right;
                    fB = cVar.b();
                } else {
                    f3 = cVar.f10206e.left;
                }
                rectF.left = f3;
                Rect rect = cVar.f10206e;
                rectF.top = rect.top;
                if (gravity != 17 || (gravity & 7) == 1) {
                    fB2 = (width / 2.0f) + (cVar.b() / 2.0f);
                } else {
                    fB2 = ((gravity & 8388613) == 8388613 || (gravity & 5) == 5 ? !cVar.y : cVar.y) ? rect.right : cVar.b() + f3;
                }
                rectF.right = fB2;
                float f4 = cVar.f() + cVar.f10206e.top;
                rectF.bottom = f4;
                float f5 = rectF.left;
                float f6 = this.F;
                rectF.left = f5 - f6;
                rectF.top -= f6;
                rectF.right += f6;
                rectF.bottom = f4 + f6;
                rectF.offset(-getPaddingLeft(), -getPaddingTop());
                c.d.b.b.b0.g gVar = (c.d.b.b.b0.g) this.C;
                Objects.requireNonNull(gVar);
                gVar.z(rectF.left, rectF.top, rectF.right, rectF.bottom);
            }
            f2 = width / 2.0f;
            fB = cVar.b() / 2.0f;
            f3 = f2 - fB;
            rectF.left = f3;
            Rect rect2 = cVar.f10206e;
            rectF.top = rect2.top;
            if (gravity != 17) {
                fB2 = (width / 2.0f) + (cVar.b() / 2.0f);
            } else {
                fB2 = (width / 2.0f) + (cVar.b() / 2.0f);
            }
            rectF.right = fB2;
            float f7 = cVar.f() + cVar.f10206e.top;
            rectF.bottom = f7;
            float f8 = rectF.left;
            float f9 = this.F;
            rectF.left = f8 - f9;
            rectF.top -= f9;
            rectF.right += f9;
            rectF.bottom = f7 + f9;
            rectF.offset(-getPaddingLeft(), -getPaddingTop());
            c.d.b.b.b0.g gVar2 = (c.d.b.b.b0.g) this.C;
            Objects.requireNonNull(gVar2);
            gVar2.z(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
    }

    public void o() {
        p(this.f0, this.h0);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:39:0x0105  */
    /* JADX WARN: Code duplicated, block: B:41:0x0108  */
    /* JADX WARN: Code duplicated, block: B:42:0x0114  */
    /* JADX WARN: Code duplicated, block: B:49:0x0139  */
    /* JADX WARN: Code duplicated, block: B:50:0x013f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0158  */
    /* JADX WARN: Code duplicated, block: B:59:0x0175  */
    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingTop;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        c.d.b.b.t.c cVar;
        Rect rect;
        float f2;
        boolean z2;
        int compoundPaddingTop;
        int compoundPaddingBottom;
        int i10;
        int i11;
        int i12;
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.f;
        if (editText != null) {
            Rect rect2 = this.N;
            c.d.b.b.t.d.a(this, editText, rect2);
            c.d.b.b.y.g gVar = this.D;
            if (gVar != null) {
                int i13 = rect2.bottom;
                gVar.setBounds(rect2.left, i13 - this.K, rect2.right, i13);
            }
            if (this.z) {
                c.d.b.b.t.c cVar2 = this.E0;
                float textSize = this.f.getTextSize();
                if (cVar2.i != textSize) {
                    cVar2.i = textSize;
                    cVar2.k();
                }
                int gravity = this.f.getGravity();
                this.E0.n((gravity & (-113)) | 48);
                c.d.b.b.t.c cVar3 = this.E0;
                if (cVar3.g != gravity) {
                    cVar3.g = gravity;
                    cVar3.k();
                }
                c.d.b.b.t.c cVar4 = this.E0;
                if (this.f == null) {
                    throw new IllegalStateException();
                }
                Rect rect3 = this.O;
                AtomicInteger atomicInteger = p.f1567a;
                boolean z3 = false;
                boolean z4 = getLayoutDirection() == 1;
                rect3.bottom = rect2.bottom;
                int i14 = this.G;
                if (i14 != 1) {
                    if (i14 != 2) {
                        rect3.left = h(rect2.left, z4);
                        paddingTop = getPaddingTop();
                    } else {
                        rect3.left = this.f.getPaddingLeft() + rect2.left;
                        rect3.top = rect2.top - f();
                        i5 = rect2.right - this.f.getPaddingRight();
                    }
                    rect3.right = i5;
                    Objects.requireNonNull(cVar4);
                    i6 = rect3.left;
                    i7 = rect3.top;
                    i8 = rect3.right;
                    i9 = rect3.bottom;
                    if (!c.d.b.b.t.c.l(cVar4.f10206e, i6, i7, i8, i9)) {
                        cVar4.f10206e.set(i6, i7, i8, i9);
                        cVar4.D = true;
                        cVar4.j();
                    }
                    cVar = this.E0;
                    if (this.f != null) {
                        throw new IllegalStateException();
                    }
                    rect = this.O;
                    TextPaint textPaint = cVar.F;
                    textPaint.setTextSize(cVar.i);
                    textPaint.setTypeface(cVar.t);
                    textPaint.setLetterSpacing(0.0f);
                    f2 = -cVar.F.ascent();
                    rect.left = this.f.getCompoundPaddingLeft() + rect2.left;
                    if (this.G == 1 || this.f.getMinLines() > 1) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        compoundPaddingTop = (int) (rect2.centerY() - (f2 / 2.0f));
                    } else {
                        compoundPaddingTop = rect2.top + this.f.getCompoundPaddingTop();
                    }
                    rect.top = compoundPaddingTop;
                    rect.right = rect2.right - this.f.getCompoundPaddingRight();
                    if (this.G == 1 && this.f.getMinLines() <= 1) {
                        z3 = true;
                    }
                    if (z3) {
                        compoundPaddingBottom = (int) (rect.top + f2);
                    } else {
                        compoundPaddingBottom = rect2.bottom - this.f.getCompoundPaddingBottom();
                    }
                    rect.bottom = compoundPaddingBottom;
                    i10 = rect.left;
                    i11 = rect.top;
                    i12 = rect.right;
                    if (!c.d.b.b.t.c.l(cVar.f10205d, i10, i11, i12, compoundPaddingBottom)) {
                        cVar.f10205d.set(i10, i11, i12, compoundPaddingBottom);
                        cVar.D = true;
                        cVar.j();
                    }
                    this.E0.k();
                    if (g() || this.D0) {
                    }
                    m();
                    return;
                }
                rect3.left = h(rect2.left, z4);
                paddingTop = rect2.top + this.H;
                rect3.top = paddingTop;
                i5 = i(rect2.right, z4);
                rect3.right = i5;
                Objects.requireNonNull(cVar4);
                i6 = rect3.left;
                i7 = rect3.top;
                i8 = rect3.right;
                i9 = rect3.bottom;
                if (!c.d.b.b.t.c.l(cVar4.f10206e, i6, i7, i8, i9)) {
                    cVar4.f10206e.set(i6, i7, i8, i9);
                    cVar4.D = true;
                    cVar4.j();
                }
                cVar = this.E0;
                if (this.f != null) {
                    throw new IllegalStateException();
                }
                rect = this.O;
                TextPaint textPaint2 = cVar.F;
                textPaint2.setTextSize(cVar.i);
                textPaint2.setTypeface(cVar.t);
                textPaint2.setLetterSpacing(0.0f);
                f2 = -cVar.F.ascent();
                rect.left = this.f.getCompoundPaddingLeft() + rect2.left;
                if (this.G == 1) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (z2) {
                    compoundPaddingTop = (int) (rect2.centerY() - (f2 / 2.0f));
                } else {
                    compoundPaddingTop = rect2.top + this.f.getCompoundPaddingTop();
                }
                rect.top = compoundPaddingTop;
                rect.right = rect2.right - this.f.getCompoundPaddingRight();
                if (this.G == 1) {
                    z3 = true;
                }
                if (z3) {
                    compoundPaddingBottom = (int) (rect.top + f2);
                } else {
                    compoundPaddingBottom = rect2.bottom - this.f.getCompoundPaddingBottom();
                }
                rect.bottom = compoundPaddingBottom;
                i10 = rect.left;
                i11 = rect.top;
                i12 = rect.right;
                if (!c.d.b.b.t.c.l(cVar.f10205d, i10, i11, i12, compoundPaddingBottom)) {
                    cVar.f10205d.set(i10, i11, i12, compoundPaddingBottom);
                    cVar.D = true;
                    cVar.j();
                }
                this.E0.k();
                if (g()) {
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        EditText editText;
        int iMax;
        super.onMeasure(i, i2);
        boolean z = false;
        if (this.f != null && this.f.getMeasuredHeight() < (iMax = Math.max(this.f10780d.getMeasuredHeight(), this.f10779c.getMeasuredHeight()))) {
            this.f.setMinimumHeight(iMax);
            z = true;
        }
        boolean zV = v();
        if (z || zV) {
            this.f.post(new c());
        }
        if (this.q != null && (editText = this.f) != null) {
            this.q.setGravity(editText.getGravity());
            this.q.setPadding(this.f.getCompoundPaddingLeft(), this.f.getCompoundPaddingTop(), this.f.getCompoundPaddingRight(), this.f.getCompoundPaddingBottom());
        }
        A();
        D();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.f1614b);
        setError(hVar.f10787d);
        if (hVar.f10788e) {
            this.f0.post(new b());
        }
        setHint(hVar.f);
        setHelperText(hVar.g);
        setPlaceholderText(hVar.h);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        if (this.h.e()) {
            hVar.f10787d = getError();
        }
        hVar.f10788e = j() && this.f0.isChecked();
        hVar.f = getHint();
        hVar.g = getHelperText();
        hVar.h = getPlaceholderText();
        return hVar;
    }

    public final void p(CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = drawable.mutate();
        drawableMutate.setTintList(ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public void r(TextView textView, int i) {
        boolean z = true;
        try {
            textView.setTextAppearance(i);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                z = false;
            }
        } catch (Exception unused) {
        }
        if (z) {
            textView.setTextAppearance(R.style.TextAppearance_AppCompat_Caption);
            Context context = getContext();
            Object obj = b.i.c.a.f1379a;
            textView.setTextColor(b.i.c.a.d.a(context, R.color.design_error));
        }
    }

    public final void s() {
        if (this.l != null) {
            EditText editText = this.f;
            t(editText == null ? 0 : editText.getText().length());
        }
    }

    public void setBoxBackgroundColor(int i) {
        if (this.M != i) {
            this.M = i;
            this.y0 = i;
            this.A0 = i;
            this.B0 = i;
            c();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        Context context = getContext();
        Object obj = b.i.c.a.f1379a;
        setBoxBackgroundColor(b.i.c.a.d.a(context, i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.y0 = defaultColor;
        this.M = defaultColor;
        this.z0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.A0 = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
        this.B0 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
        c();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.G) {
            return;
        }
        this.G = i;
        if (this.f != null) {
            l();
        }
    }

    public void setBoxStrokeColor(int i) {
        if (this.w0 != i) {
            this.w0 = i;
            F();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        int defaultColor;
        if (!colorStateList.isStateful()) {
            if (this.w0 != colorStateList.getDefaultColor()) {
                defaultColor = colorStateList.getDefaultColor();
            }
            F();
        } else {
            this.u0 = colorStateList.getDefaultColor();
            this.C0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.v0 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
            defaultColor = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
        }
        this.w0 = defaultColor;
        F();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.x0 != colorStateList) {
            this.x0 = colorStateList;
            F();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.J = i;
        F();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.K = i;
        F();
    }

    public void setBoxStrokeWidthFocusedResource(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.i != z) {
            if (z) {
                b0 b0Var = new b0(getContext(), null);
                this.l = b0Var;
                b0Var.setId(R.id.textinput_counter);
                Typeface typeface = this.Q;
                if (typeface != null) {
                    this.l.setTypeface(typeface);
                }
                this.l.setMaxLines(1);
                this.h.a(this.l, 2);
                ((ViewGroup.MarginLayoutParams) this.l.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_counter_margin_start));
                u();
                s();
            } else {
                this.h.j(this.l, 2);
                this.l = null;
            }
            this.i = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.j != i) {
            if (i <= 0) {
                i = -1;
            }
            this.j = i;
            if (this.i) {
                s();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.m != i) {
            this.m = i;
            u();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.u != colorStateList) {
            this.u = colorStateList;
            u();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.n != i) {
            this.n = i;
            u();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.t != colorStateList) {
            this.t = colorStateList;
            u();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.s0 = colorStateList;
        this.t0 = colorStateList;
        if (this.f != null) {
            y(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        n(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.f0.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.f0.setCheckable(z);
    }

    public void setEndIconContentDescription(int i) {
        setEndIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.f0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(int i) {
        setEndIconDrawable(i != 0 ? b.b.d.a.a.a(getContext(), i) : null);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f0.setImageDrawable(drawable);
        o();
    }

    public void setEndIconMode(int i) {
        int i2 = this.d0;
        this.d0 = i;
        Iterator<g> it = this.g0.iterator();
        while (it.hasNext()) {
            it.next().a(this, i2);
        }
        setEndIconVisible(i != 0);
        if (getEndIconDelegate().b(this.G)) {
            getEndIconDelegate().a();
            d();
        } else {
            StringBuilder sbJ = c.a.a.a.a.j("The current box background mode ");
            sbJ.append(this.G);
            sbJ.append(" is not supported by the end icon mode ");
            sbJ.append(i);
            throw new IllegalStateException(sbJ.toString());
        }
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        CheckableImageButton checkableImageButton = this.f0;
        View.OnLongClickListener onLongClickListener = this.o0;
        checkableImageButton.setOnClickListener(onClickListener);
        q(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.o0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.f0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        q(checkableImageButton, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.h0 != colorStateList) {
            this.h0 = colorStateList;
            this.i0 = true;
            d();
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.j0 != mode) {
            this.j0 = mode;
            this.k0 = true;
            d();
        }
    }

    public void setEndIconVisible(boolean z) {
        if (k() != z) {
            this.f0.setVisibility(z ? 0 : 8);
            D();
            v();
        }
    }

    public void setError(CharSequence charSequence) {
        if (!this.h.k) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.h.i();
            return;
        }
        n nVar = this.h;
        nVar.c();
        nVar.j = charSequence;
        nVar.l.setText(charSequence);
        int i = nVar.h;
        if (i != 1) {
            nVar.i = 1;
        }
        nVar.l(i, nVar.i, nVar.k(nVar.l, charSequence));
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        n nVar = this.h;
        nVar.m = charSequence;
        TextView textView = nVar.l;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z) {
        n nVar = this.h;
        if (nVar.k == z) {
            return;
        }
        nVar.c();
        if (z) {
            b0 b0Var = new b0(nVar.f9944a, null);
            nVar.l = b0Var;
            b0Var.setId(R.id.textinput_error);
            nVar.l.setTextAlignment(5);
            Typeface typeface = nVar.u;
            if (typeface != null) {
                nVar.l.setTypeface(typeface);
            }
            int i = nVar.n;
            nVar.n = i;
            TextView textView = nVar.l;
            if (textView != null) {
                nVar.f9945b.r(textView, i);
            }
            ColorStateList colorStateList = nVar.o;
            nVar.o = colorStateList;
            TextView textView2 = nVar.l;
            if (textView2 != null && colorStateList != null) {
                textView2.setTextColor(colorStateList);
            }
            CharSequence charSequence = nVar.m;
            nVar.m = charSequence;
            TextView textView3 = nVar.l;
            if (textView3 != null) {
                textView3.setContentDescription(charSequence);
            }
            nVar.l.setVisibility(4);
            TextView textView4 = nVar.l;
            AtomicInteger atomicInteger = p.f1567a;
            textView4.setAccessibilityLiveRegion(1);
            nVar.a(nVar.l, 0);
        } else {
            nVar.i();
            nVar.j(nVar.l, 0);
            nVar.l = null;
            nVar.f9945b.w();
            nVar.f9945b.F();
        }
        nVar.k = z;
    }

    public void setErrorIconDrawable(int i) {
        setErrorIconDrawable(i != 0 ? b.b.d.a.a.a(getContext(), i) : null);
        p(this.q0, this.r0);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        CheckableImageButton checkableImageButton = this.q0;
        View.OnLongClickListener onLongClickListener = this.p0;
        checkableImageButton.setOnClickListener(onClickListener);
        q(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.p0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.q0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        q(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.r0 = colorStateList;
        Drawable drawable = this.q0.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            drawable.setTintList(colorStateList);
        }
        if (this.q0.getDrawable() != drawable) {
            this.q0.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.q0.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            drawable.setTintMode(mode);
        }
        if (this.q0.getDrawable() != drawable) {
            this.q0.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(int i) {
        n nVar = this.h;
        nVar.n = i;
        TextView textView = nVar.l;
        if (textView != null) {
            nVar.f9945b.r(textView, i);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        n nVar = this.h;
        nVar.o = colorStateList;
        TextView textView = nVar.l;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.F0 != z) {
            this.F0 = z;
            y(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (this.h.q) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!this.h.q) {
            setHelperTextEnabled(true);
        }
        n nVar = this.h;
        nVar.c();
        nVar.p = charSequence;
        nVar.r.setText(charSequence);
        int i = nVar.h;
        if (i != 2) {
            nVar.i = 2;
        }
        nVar.l(i, nVar.i, nVar.k(nVar.r, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        n nVar = this.h;
        nVar.t = colorStateList;
        TextView textView = nVar.r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        n nVar = this.h;
        if (nVar.q == z) {
            return;
        }
        nVar.c();
        if (z) {
            b0 b0Var = new b0(nVar.f9944a, null);
            nVar.r = b0Var;
            b0Var.setId(R.id.textinput_helper_text);
            nVar.r.setTextAlignment(5);
            Typeface typeface = nVar.u;
            if (typeface != null) {
                nVar.r.setTypeface(typeface);
            }
            nVar.r.setVisibility(4);
            TextView textView = nVar.r;
            AtomicInteger atomicInteger = p.f1567a;
            textView.setAccessibilityLiveRegion(1);
            int i = nVar.s;
            nVar.s = i;
            TextView textView2 = nVar.r;
            if (textView2 != null) {
                textView2.setTextAppearance(i);
            }
            ColorStateList colorStateList = nVar.t;
            nVar.t = colorStateList;
            TextView textView3 = nVar.r;
            if (textView3 != null && colorStateList != null) {
                textView3.setTextColor(colorStateList);
            }
            nVar.a(nVar.r, 1);
        } else {
            nVar.c();
            int i2 = nVar.h;
            if (i2 == 2) {
                nVar.i = 0;
            }
            nVar.l(i2, nVar.i, nVar.k(nVar.r, null));
            nVar.j(nVar.r, 1);
            nVar.r = null;
            nVar.f9945b.w();
            nVar.f9945b.F();
        }
        nVar.q = z;
    }

    public void setHelperTextTextAppearance(int i) {
        n nVar = this.h;
        nVar.s = i;
        TextView textView = nVar.r;
        if (textView != null) {
            textView.setTextAppearance(i);
        }
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }

    public void setHint(CharSequence charSequence) {
        if (this.z) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.G0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.z) {
            this.z = z;
            if (z) {
                CharSequence hint = this.f.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.A)) {
                        setHint(hint);
                    }
                    this.f.setHint((CharSequence) null);
                }
                this.B = true;
            } else {
                this.B = false;
                if (!TextUtils.isEmpty(this.A) && TextUtils.isEmpty(this.f.getHint())) {
                    this.f.setHint(this.A);
                }
                setHintInternal(null);
            }
            if (this.f != null) {
                x();
            }
        }
    }

    public void setHintTextAppearance(int i) {
        c.d.b.b.t.c cVar = this.E0;
        c.d.b.b.v.b bVar = new c.d.b.b.v.b(cVar.f10202a.getContext(), i);
        ColorStateList colorStateList = bVar.f10240a;
        if (colorStateList != null) {
            cVar.l = colorStateList;
        }
        float f2 = bVar.k;
        if (f2 != 0.0f) {
            cVar.j = f2;
        }
        ColorStateList colorStateList2 = bVar.f10241b;
        if (colorStateList2 != null) {
            cVar.L = colorStateList2;
        }
        cVar.J = bVar.f;
        cVar.K = bVar.g;
        cVar.I = bVar.h;
        cVar.M = bVar.j;
        c.d.b.b.v.a aVar = cVar.v;
        if (aVar != null) {
            aVar.f10239c = true;
        }
        c.d.b.b.t.b bVar2 = new c.d.b.b.t.b(cVar);
        bVar.a();
        cVar.v = new c.d.b.b.v.a(bVar2, bVar.n);
        bVar.b(cVar.f10202a.getContext(), cVar.v);
        cVar.k();
        this.t0 = this.E0.l;
        if (this.f != null) {
            y(false, false);
            x();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.t0 != colorStateList) {
            if (this.s0 == null) {
                c.d.b.b.t.c cVar = this.E0;
                if (cVar.l != colorStateList) {
                    cVar.l = colorStateList;
                    cVar.k();
                }
            }
            this.t0 = colorStateList;
            if (this.f != null) {
                y(false, false);
            }
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        setPasswordVisibilityToggleContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        setPasswordVisibilityToggleDrawable(i != 0 ? b.b.d.a.a.a(getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f0.setImageDrawable(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        if (z && this.d0 != 1) {
            setEndIconMode(1);
        } else {
            if (z) {
                return;
            }
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.h0 = colorStateList;
        this.i0 = true;
        d();
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.j0 = mode;
        this.k0 = true;
        d();
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.p && TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.p) {
                setPlaceholderTextEnabled(true);
            }
            this.o = charSequence;
        }
        EditText editText = this.f;
        z(editText != null ? editText.getText().length() : 0);
    }

    public void setPlaceholderTextAppearance(int i) {
        this.s = i;
        TextView textView = this.q;
        if (textView != null) {
            textView.setTextAppearance(i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.r != colorStateList) {
            this.r = colorStateList;
            TextView textView = this.q;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.v = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.w.setText(charSequence);
        B();
    }

    public void setPrefixTextAppearance(int i) {
        this.w.setTextAppearance(i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.w.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z) {
        this.R.setCheckable(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.R.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? b.b.d.a.a.a(getContext(), i) : null);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.R.setImageDrawable(drawable);
        if (drawable != null) {
            setStartIconVisible(true);
            p(this.R, this.S);
        } else {
            setStartIconVisible(false);
            setStartIconOnClickListener(null);
            setStartIconOnLongClickListener(null);
            setStartIconContentDescription((CharSequence) null);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        CheckableImageButton checkableImageButton = this.R;
        View.OnLongClickListener onLongClickListener = this.b0;
        checkableImageButton.setOnClickListener(onClickListener);
        q(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.b0 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.R;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        q(checkableImageButton, onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        if (this.S != colorStateList) {
            this.S = colorStateList;
            this.T = true;
            e(this.R, true, colorStateList, this.V, this.U);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        if (this.U != mode) {
            this.U = mode;
            this.V = true;
            e(this.R, this.T, this.S, true, mode);
        }
    }

    public void setStartIconVisible(boolean z) {
        if ((this.R.getVisibility() == 0) != z) {
            this.R.setVisibility(z ? 0 : 8);
            A();
            v();
        }
    }

    public void setSuffixText(CharSequence charSequence) {
        this.x = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.y.setText(charSequence);
        E();
    }

    public void setSuffixTextAppearance(int i) {
        this.y.setTextAppearance(i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.y.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(e eVar) {
        EditText editText = this.f;
        if (editText != null) {
            p.p(editText, eVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.Q) {
            this.Q = typeface;
            this.E0.q(typeface);
            n nVar = this.h;
            if (typeface != nVar.u) {
                nVar.u = typeface;
                TextView textView = nVar.l;
                if (textView != null) {
                    textView.setTypeface(typeface);
                }
                TextView textView2 = nVar.r;
                if (textView2 != null) {
                    textView2.setTypeface(typeface);
                }
            }
            TextView textView3 = this.l;
            if (textView3 != null) {
                textView3.setTypeface(typeface);
            }
        }
    }

    public void t(int i) {
        boolean z = this.k;
        int i2 = this.j;
        if (i2 == -1) {
            this.l.setText(String.valueOf(i));
            this.l.setContentDescription(null);
            this.k = false;
        } else {
            this.k = i > i2;
            Context context = getContext();
            this.l.setContentDescription(context.getString(this.k ? R.string.character_counter_overflowed_content_description : R.string.character_counter_content_description, Integer.valueOf(i), Integer.valueOf(this.j)));
            if (z != this.k) {
                u();
            }
            b.i.h.a aVarC = b.i.h.a.c();
            TextView textView = this.l;
            String string = getContext().getString(R.string.character_counter_pattern, Integer.valueOf(i), Integer.valueOf(this.j));
            textView.setText(string != null ? aVarC.d(string, aVarC.f1476c, true).toString() : null);
        }
        if (this.f == null || z == this.k) {
            return;
        }
        y(false, false);
        F();
        w();
    }

    public final void u() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.l;
        if (textView != null) {
            r(textView, this.k ? this.m : this.n);
            if (!this.k && (colorStateList2 = this.t) != null) {
                this.l.setTextColor(colorStateList2);
            }
            if (!this.k || (colorStateList = this.u) == null) {
                return;
            }
            this.l.setTextColor(colorStateList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    public final boolean v() {
        boolean z;
        if (this.f == null) {
            return false;
        }
        boolean z2 = true;
        if (!(getStartIconDrawable() == null && this.v == null) && this.f10779c.getMeasuredWidth() > 0) {
            int measuredWidth = this.f10779c.getMeasuredWidth() - this.f.getPaddingLeft();
            if (this.W == null || this.a0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.W = colorDrawable;
                this.a0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] compoundDrawablesRelative = this.f.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative[0];
            Drawable drawable2 = this.W;
            if (drawable != drawable2) {
                this.f.setCompoundDrawablesRelative(drawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                z = true;
            } else {
                z = false;
            }
        } else if (this.W != null) {
            Drawable[] compoundDrawablesRelative2 = this.f.getCompoundDrawablesRelative();
            this.f.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
            this.W = null;
            z = true;
        } else {
            z = false;
        }
        if ((this.q0.getVisibility() == 0 || ((j() && k()) || this.x != null)) && this.f10780d.getMeasuredWidth() > 0) {
            int measuredWidth2 = this.y.getMeasuredWidth() - this.f.getPaddingRight();
            CheckableImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
                measuredWidth2 = ((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams()).getMarginStart() + endIconToUpdateDummyDrawable.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] compoundDrawablesRelative3 = this.f.getCompoundDrawablesRelative();
            Drawable drawable3 = this.l0;
            if (drawable3 == null || this.m0 == measuredWidth2) {
                if (drawable3 == null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.l0 = colorDrawable2;
                    this.m0 = measuredWidth2;
                    colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable4 = compoundDrawablesRelative3[2];
                Drawable drawable5 = this.l0;
                if (drawable4 != drawable5) {
                    this.n0 = compoundDrawablesRelative3[2];
                    this.f.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], drawable5, compoundDrawablesRelative3[3]);
                } else {
                    z2 = z;
                }
            } else {
                this.m0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                this.f.setCompoundDrawablesRelative(compoundDrawablesRelative3[0], compoundDrawablesRelative3[1], this.l0, compoundDrawablesRelative3[3]);
            }
        } else {
            if (this.l0 == null) {
                return z;
            }
            Drawable[] compoundDrawablesRelative4 = this.f.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative4[2] == this.l0) {
                this.f.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.n0, compoundDrawablesRelative4[3]);
            } else {
                z2 = z;
            }
            this.l0 = null;
        }
        return z2;
    }

    public void w() {
        Drawable background;
        TextView textView;
        int currentTextColor;
        EditText editText = this.f;
        if (editText == null || this.G != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (g0.a(background)) {
            background = background.mutate();
        }
        if (this.h.e()) {
            currentTextColor = this.h.g();
        } else {
            if (!this.k || (textView = this.l) == null) {
                background.clearColorFilter();
                this.f.refreshDrawableState();
                return;
            }
            currentTextColor = textView.getCurrentTextColor();
        }
        background.setColorFilter(b.b.i.j.c(currentTextColor, PorterDuff.Mode.SRC_IN));
    }

    public final void x() {
        if (this.G != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f10778b.getLayoutParams();
            int iF = f();
            if (iF != layoutParams.topMargin) {
                layoutParams.topMargin = iF;
                this.f10778b.requestLayout();
            }
        }
    }

    public final void y(boolean z, boolean z2) {
        ColorStateList textColors;
        c.d.b.b.t.c cVar;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f;
        boolean z3 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f;
        boolean z4 = editText2 != null && editText2.hasFocus();
        boolean zE = this.h.e();
        ColorStateList colorStateList = this.s0;
        if (colorStateList != null) {
            c.d.b.b.t.c cVar2 = this.E0;
            if (cVar2.l != colorStateList) {
                cVar2.l = colorStateList;
                cVar2.k();
            }
            c.d.b.b.t.c cVar3 = this.E0;
            ColorStateList colorStateList2 = this.s0;
            if (cVar3.k != colorStateList2) {
                cVar3.k = colorStateList2;
                cVar3.k();
            }
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.s0;
            int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.C0) : this.C0;
            this.E0.m(ColorStateList.valueOf(colorForState));
            c.d.b.b.t.c cVar4 = this.E0;
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(colorForState);
            if (cVar4.k != colorStateListValueOf) {
                cVar4.k = colorStateListValueOf;
                cVar4.k();
            }
        } else if (zE) {
            c.d.b.b.t.c cVar5 = this.E0;
            TextView textView2 = this.h.l;
            cVar5.m(textView2 != null ? textView2.getTextColors() : null);
        } else {
            if (this.k && (textView = this.l) != null) {
                cVar = this.E0;
                textColors = textView.getTextColors();
            } else if (z4 && (textColors = this.t0) != null) {
                cVar = this.E0;
            }
            cVar.m(textColors);
        }
        if (z3 || !this.F0 || (isEnabled() && z4)) {
            if (z2 || this.D0) {
                ValueAnimator valueAnimator = this.H0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.H0.cancel();
                }
                if (z && this.G0) {
                    b(1.0f);
                } else {
                    this.E0.o(1.0f);
                }
                this.D0 = false;
                if (g()) {
                    m();
                }
                EditText editText3 = this.f;
                z(editText3 != null ? editText3.getText().length() : 0);
                B();
                E();
                return;
            }
            return;
        }
        if (z2 || !this.D0) {
            ValueAnimator valueAnimator2 = this.H0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.H0.cancel();
            }
            if (z && this.G0) {
                b(0.0f);
            } else {
                this.E0.o(0.0f);
            }
            if (g() && (!((c.d.b.b.b0.g) this.C).A.isEmpty()) && g()) {
                ((c.d.b.b.b0.g) this.C).z(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.D0 = true;
            TextView textView3 = this.q;
            if (textView3 != null && this.p) {
                textView3.setText((CharSequence) null);
                this.q.setVisibility(4);
            }
            B();
            E();
        }
    }

    public final void z(int i) {
        if (i != 0 || this.D0) {
            TextView textView = this.q;
            if (textView == null || !this.p) {
                return;
            }
            textView.setText((CharSequence) null);
            this.q.setVisibility(4);
            return;
        }
        TextView textView2 = this.q;
        if (textView2 == null || !this.p) {
            return;
        }
        textView2.setText(this.o);
        this.q.setVisibility(0);
        this.q.bringToFront();
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.q0.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.h.k);
    }
}
