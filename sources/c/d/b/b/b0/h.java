package c.d.b.b.b0;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class h extends m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextWatcher f9924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View.OnFocusChangeListener f9925e;
    public final TextInputLayout.e f;
    public final TextInputLayout.f g;

    @SuppressLint({"ClickableViewAccessibility"})
    public final TextInputLayout.g h;
    public boolean i;
    public boolean j;
    public long k;
    public StateListDrawable l;
    public c.d.b.b.y.g m;
    public AccessibilityManager n;
    public ValueAnimator o;
    public ValueAnimator p;

    public class a extends c.d.b.b.t.l {

        /* JADX INFO: renamed from: c.d.b.b.b0.h$a$a, reason: collision with other inner class name */
        public class RunnableC0086a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AutoCompleteTextView f9927b;

            public RunnableC0086a(AutoCompleteTextView autoCompleteTextView) {
                this.f9927b = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean zIsPopupShowing = this.f9927b.isPopupShowing();
                h.g(h.this, zIsPopupShowing);
                h.this.i = zIsPopupShowing;
            }
        }

        public a() {
        }

        @Override // c.d.b.b.t.l, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            AutoCompleteTextView autoCompleteTextViewE = h.e(h.this.f9941a.getEditText());
            if (h.this.n.isTouchExplorationEnabled() && h.f(autoCompleteTextViewE) && !h.this.f9943c.hasFocus()) {
                autoCompleteTextViewE.dismissDropDown();
            }
            autoCompleteTextViewE.post(new RunnableC0086a(autoCompleteTextViewE));
        }
    }

    public class b implements View.OnFocusChangeListener {
        public b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z) {
            h.this.f9941a.setEndIconActivated(z);
            if (z) {
                return;
            }
            h.g(h.this, false);
            h.this.i = false;
        }
    }

    public class c extends TextInputLayout.e {
        public c(TextInputLayout textInputLayout) {
            super(textInputLayout);
        }

        @Override // com.google.android.material.textfield.TextInputLayout.e, b.i.j.a
        public void d(View view, b.i.j.b0.b bVar) {
            boolean zIsShowingHintText;
            super.d(view, bVar);
            if (!h.f(h.this.f9941a.getEditText())) {
                bVar.f1521a.setClassName(Spinner.class.getName());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                zIsShowingHintText = bVar.f1521a.isShowingHintText();
            } else {
                Bundle bundleF = bVar.f();
                zIsShowingHintText = bundleF != null && (bundleF.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & 4) == 4;
            }
            if (zIsShowingHintText) {
                bVar.k(null);
            }
        }

        @Override // b.i.j.a
        public void e(View view, AccessibilityEvent accessibilityEvent) {
            this.f1500a.onPopulateAccessibilityEvent(view, accessibilityEvent);
            AutoCompleteTextView autoCompleteTextViewE = h.e(h.this.f9941a.getEditText());
            if (accessibilityEvent.getEventType() == 1 && h.this.n.isTouchExplorationEnabled() && !h.f(h.this.f9941a.getEditText())) {
                h.h(h.this, autoCompleteTextViewE);
            }
        }
    }

    public class d implements TextInputLayout.f {
        public d() {
        }

        /* JADX WARN: Code duplicated, block: B:10:0x002a  */
        /* JADX WARN: Code duplicated, block: B:11:0x002c  */
        /* JADX WARN: Code duplicated, block: B:14:0x0031  */
        /* JADX WARN: Code duplicated, block: B:16:0x0058  */
        /* JADX WARN: Code duplicated, block: B:17:0x00ab A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:18:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:21:0x0104  */
        /* JADX WARN: Code duplicated, block: B:23:0x0107  */
        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(TextInputLayout textInputLayout) {
            Drawable drawable;
            h hVar;
            boolean z;
            int boxBackgroundMode;
            c.d.b.b.y.g boxBackground;
            int iK;
            int[][] iArr;
            AutoCompleteTextView autoCompleteTextViewE = h.e(textInputLayout.getEditText());
            h hVar2 = h.this;
            int boxBackgroundMode2 = hVar2.f9941a.getBoxBackgroundMode();
            if (boxBackgroundMode2 != 2) {
                if (boxBackgroundMode2 == 1) {
                    drawable = hVar2.l;
                }
                hVar = h.this;
                Objects.requireNonNull(hVar);
                if (autoCompleteTextViewE.getKeyListener() != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    boxBackgroundMode = hVar.f9941a.getBoxBackgroundMode();
                    boxBackground = hVar.f9941a.getBoxBackground();
                    iK = c.d.b.b.a.k(autoCompleteTextViewE, R.attr.colorControlHighlight);
                    iArr = new int[][]{new int[]{android.R.attr.state_pressed}, new int[0]};
                    if (boxBackgroundMode == 2) {
                        int iK2 = c.d.b.b.a.k(autoCompleteTextViewE, R.attr.colorSurface);
                        c.d.b.b.y.g gVar = new c.d.b.b.y.g(boxBackground.f10263b.f10268a);
                        int iS = c.d.b.b.a.s(iK, iK2, 0.1f);
                        gVar.q(new ColorStateList(iArr, new int[]{iS, 0}));
                        gVar.setTint(iK2);
                        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iS, iK2});
                        c.d.b.b.y.g gVar2 = new c.d.b.b.y.g(boxBackground.f10263b.f10268a);
                        gVar2.setTint(-1);
                        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar, gVar2), boxBackground});
                        AtomicInteger atomicInteger = b.i.j.p.f1567a;
                        autoCompleteTextViewE.setBackground(layerDrawable);
                    } else if (boxBackgroundMode == 1) {
                        int boxBackgroundColor = hVar.f9941a.getBoxBackgroundColor();
                        RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{c.d.b.b.a.s(iK, boxBackgroundColor, 0.1f), boxBackgroundColor}), boxBackground, boxBackground);
                        AtomicInteger atomicInteger2 = b.i.j.p.f1567a;
                        autoCompleteTextViewE.setBackground(rippleDrawable);
                    }
                }
                h hVar3 = h.this;
                Objects.requireNonNull(hVar3);
                autoCompleteTextViewE.setOnTouchListener(new j(hVar3, autoCompleteTextViewE));
                autoCompleteTextViewE.setOnFocusChangeListener(hVar3.f9925e);
                autoCompleteTextViewE.setOnDismissListener(new k(hVar3));
                autoCompleteTextViewE.setThreshold(0);
                autoCompleteTextViewE.removeTextChangedListener(h.this.f9924d);
                autoCompleteTextViewE.addTextChangedListener(h.this.f9924d);
                textInputLayout.setEndIconCheckable(true);
                textInputLayout.setErrorIconDrawable((Drawable) null);
                if (!(autoCompleteTextViewE.getKeyListener() != null)) {
                    CheckableImageButton checkableImageButton = h.this.f9943c;
                    AtomicInteger atomicInteger3 = b.i.j.p.f1567a;
                    checkableImageButton.setImportantForAccessibility(2);
                }
                textInputLayout.setTextInputAccessibilityDelegate(h.this.f);
                textInputLayout.setEndIconVisible(true);
            }
            drawable = hVar2.m;
            autoCompleteTextViewE.setDropDownBackgroundDrawable(drawable);
            hVar = h.this;
            Objects.requireNonNull(hVar);
            if (autoCompleteTextViewE.getKeyListener() != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                boxBackgroundMode = hVar.f9941a.getBoxBackgroundMode();
                boxBackground = hVar.f9941a.getBoxBackground();
                iK = c.d.b.b.a.k(autoCompleteTextViewE, R.attr.colorControlHighlight);
                iArr = new int[][]{new int[]{android.R.attr.state_pressed}, new int[0]};
                if (boxBackgroundMode == 2) {
                    int iK3 = c.d.b.b.a.k(autoCompleteTextViewE, R.attr.colorSurface);
                    c.d.b.b.y.g gVar3 = new c.d.b.b.y.g(boxBackground.f10263b.f10268a);
                    int iS2 = c.d.b.b.a.s(iK, iK3, 0.1f);
                    gVar3.q(new ColorStateList(iArr, new int[]{iS2, 0}));
                    gVar3.setTint(iK3);
                    ColorStateList colorStateList2 = new ColorStateList(iArr, new int[]{iS2, iK3});
                    c.d.b.b.y.g gVar4 = new c.d.b.b.y.g(boxBackground.f10263b.f10268a);
                    gVar4.setTint(-1);
                    LayerDrawable layerDrawable2 = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList2, gVar3, gVar4), boxBackground});
                    AtomicInteger atomicInteger4 = b.i.j.p.f1567a;
                    autoCompleteTextViewE.setBackground(layerDrawable2);
                } else if (boxBackgroundMode == 1) {
                    int boxBackgroundColor2 = hVar.f9941a.getBoxBackgroundColor();
                    RippleDrawable rippleDrawable2 = new RippleDrawable(new ColorStateList(iArr, new int[]{c.d.b.b.a.s(iK, boxBackgroundColor2, 0.1f), boxBackgroundColor2}), boxBackground, boxBackground);
                    AtomicInteger atomicInteger5 = b.i.j.p.f1567a;
                    autoCompleteTextViewE.setBackground(rippleDrawable2);
                }
            }
            h hVar4 = h.this;
            Objects.requireNonNull(hVar4);
            autoCompleteTextViewE.setOnTouchListener(new j(hVar4, autoCompleteTextViewE));
            autoCompleteTextViewE.setOnFocusChangeListener(hVar4.f9925e);
            autoCompleteTextViewE.setOnDismissListener(new k(hVar4));
            autoCompleteTextViewE.setThreshold(0);
            autoCompleteTextViewE.removeTextChangedListener(h.this.f9924d);
            autoCompleteTextViewE.addTextChangedListener(h.this.f9924d);
            textInputLayout.setEndIconCheckable(true);
            textInputLayout.setErrorIconDrawable((Drawable) null);
            if (!(autoCompleteTextViewE.getKeyListener() != null)) {
                CheckableImageButton checkableImageButton2 = h.this.f9943c;
                AtomicInteger atomicInteger6 = b.i.j.p.f1567a;
                checkableImageButton2.setImportantForAccessibility(2);
            }
            textInputLayout.setTextInputAccessibilityDelegate(h.this.f);
            textInputLayout.setEndIconVisible(true);
        }
    }

    public class e implements TextInputLayout.g {

        public class a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AutoCompleteTextView f9933b;

            public a(AutoCompleteTextView autoCompleteTextView) {
                this.f9933b = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f9933b.removeTextChangedListener(h.this.f9924d);
            }
        }

        public e() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(TextInputLayout textInputLayout, int i) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) textInputLayout.getEditText();
            if (autoCompleteTextView == null || i != 3) {
                return;
            }
            autoCompleteTextView.post(new a(autoCompleteTextView));
            if (autoCompleteTextView.getOnFocusChangeListener() == h.this.f9925e) {
                autoCompleteTextView.setOnFocusChangeListener(null);
            }
            autoCompleteTextView.setOnTouchListener(null);
            autoCompleteTextView.setOnDismissListener(null);
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h.h(h.this, (AutoCompleteTextView) h.this.f9941a.getEditText());
        }
    }

    public h(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f9924d = new a();
        this.f9925e = new b();
        this.f = new c(this.f9941a);
        this.g = new d();
        this.h = new e();
        this.i = false;
        this.j = false;
        this.k = Long.MAX_VALUE;
    }

    public static AutoCompleteTextView e(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    public static boolean f(EditText editText) {
        return editText.getKeyListener() != null;
    }

    public static void g(h hVar, boolean z) {
        if (hVar.j != z) {
            hVar.j = z;
            hVar.p.cancel();
            hVar.o.start();
        }
    }

    public static void h(h hVar, AutoCompleteTextView autoCompleteTextView) {
        Objects.requireNonNull(hVar);
        if (autoCompleteTextView == null) {
            return;
        }
        if (hVar.j()) {
            hVar.i = false;
        }
        if (hVar.i) {
            hVar.i = false;
            return;
        }
        boolean z = hVar.j;
        boolean z2 = !z;
        if (z != z2) {
            hVar.j = z2;
            hVar.p.cancel();
            hVar.o.start();
        }
        if (!hVar.j) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            autoCompleteTextView.showDropDown();
        }
    }

    @Override // c.d.b.b.b0.m
    public void a() {
        float dimensionPixelOffset = this.f9942b.getResources().getDimensionPixelOffset(R.dimen.mtrl_shape_corner_size_small_component);
        float dimensionPixelOffset2 = this.f9942b.getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        int dimensionPixelOffset3 = this.f9942b.getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        c.d.b.b.y.g gVarI = i(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        c.d.b.b.y.g gVarI2 = i(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.m = gVarI;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.l = stateListDrawable;
        stateListDrawable.addState(new int[]{android.R.attr.state_above_anchor}, gVarI);
        this.l.addState(new int[0], gVarI2);
        this.f9941a.setEndIconDrawable(b.b.d.a.a.a(this.f9942b, R.drawable.mtrl_dropdown_arrow));
        TextInputLayout textInputLayout = this.f9941a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.exposed_dropdown_menu_content_description));
        this.f9941a.setEndIconOnClickListener(new f());
        this.f9941a.a(this.g);
        this.f9941a.g0.add(this.h);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = c.d.b.b.c.a.f9964a;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(67);
        valueAnimatorOfFloat.addUpdateListener(new i(this));
        this.p = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(50);
        valueAnimatorOfFloat2.addUpdateListener(new i(this));
        this.o = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new l(this));
        this.n = (AccessibilityManager) this.f9942b.getSystemService("accessibility");
    }

    @Override // c.d.b.b.b0.m
    public boolean b(int i) {
        return i != 0;
    }

    @Override // c.d.b.b.b0.m
    public boolean d() {
        return true;
    }

    public final c.d.b.b.y.g i(float f2, float f3, float f4, int i) {
        c.d.b.b.y.j.b bVar = new c.d.b.b.y.j.b();
        bVar.f10283e = new c.d.b.b.y.a(f2);
        bVar.f = new c.d.b.b.y.a(f2);
        bVar.h = new c.d.b.b.y.a(f3);
        bVar.g = new c.d.b.b.y.a(f3);
        c.d.b.b.y.j jVarA = bVar.a();
        Context context = this.f9942b;
        String str = c.d.b.b.y.g.x;
        int iY = c.d.b.b.a.y(context, R.attr.colorSurface, c.d.b.b.y.g.class.getSimpleName());
        c.d.b.b.y.g gVar = new c.d.b.b.y.g();
        gVar.f10263b.f10269b = new c.d.b.b.q.a(context);
        gVar.y();
        gVar.q(ColorStateList.valueOf(iY));
        c.d.b.b.y.g.b bVar2 = gVar.f10263b;
        if (bVar2.o != f4) {
            bVar2.o = f4;
            gVar.y();
        }
        gVar.f10263b.f10268a = jVarA;
        gVar.invalidateSelf();
        c.d.b.b.y.g.b bVar3 = gVar.f10263b;
        if (bVar3.i == null) {
            bVar3.i = new Rect();
        }
        gVar.f10263b.i.set(0, i, 0, i);
        gVar.invalidateSelf();
        return gVar;
    }

    public final boolean j() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.k;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }
}
