package b.b.i;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class b0 extends TextView implements b.i.k.f, b.i.k.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f929e;
    public Future<b.i.h.b> f;

    public b0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        x0.a(context);
        this.f929e = false;
        v0.a(this, getContext());
        e eVar = new e(this);
        this.f926b = eVar;
        eVar.d(attributeSet, i);
        z zVar = new z(this);
        this.f927c = zVar;
        zVar.e(attributeSet, i);
        zVar.b();
        this.f928d = new y(this);
    }

    public final void c() {
        Future<b.i.h.b> future = this.f;
        if (future != null) {
            try {
                this.f = null;
                b.i.h.b bVar = future.get();
                if (Build.VERSION.SDK_INT >= 29) {
                    Objects.requireNonNull(bVar);
                    setText((CharSequence) null);
                } else {
                    b.i.b.e.y(this);
                    Objects.requireNonNull(bVar);
                    throw null;
                }
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f926b;
        if (eVar != null) {
            eVar.a();
        }
        z zVar = this.f927c;
        if (zVar != null) {
            zVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (b.i.k.b.f1600a) {
            return super.getAutoSizeMaxTextSize();
        }
        z zVar = this.f927c;
        if (zVar != null) {
            return Math.round(zVar.i.f942e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (b.i.k.b.f1600a) {
            return super.getAutoSizeMinTextSize();
        }
        z zVar = this.f927c;
        if (zVar != null) {
            return Math.round(zVar.i.f941d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (b.i.k.b.f1600a) {
            return super.getAutoSizeStepGranularity();
        }
        z zVar = this.f927c;
        if (zVar != null) {
            return Math.round(zVar.i.f940c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (b.i.k.b.f1600a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        z zVar = this.f927c;
        return zVar != null ? zVar.i.f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (b.i.k.b.f1600a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        z zVar = this.f927c;
        if (zVar != null) {
            return zVar.i.f938a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f926b;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f926b;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        y0 y0Var = this.f927c.h;
        if (y0Var != null) {
            return y0Var.f1097a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        y0 y0Var = this.f927c.h;
        if (y0Var != null) {
            return y0Var.f1098b;
        }
        return null;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        c();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        y yVar;
        return (Build.VERSION.SDK_INT >= 28 || (yVar = this.f928d) == null) ? super.getTextClassifier() : yVar.a();
    }

    public b.i.h.b.a getTextMetricsParamsCompat() {
        return b.i.b.e.y(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f927c.g(this, inputConnectionOnCreateInputConnection, editorInfo);
        b.b.a.b(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        z zVar = this.f927c;
        if (zVar == null || b.i.k.b.f1600a) {
            return;
        }
        zVar.i.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        c();
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        z zVar = this.f927c;
        if (zVar == null || b.i.k.b.f1600a || !zVar.d()) {
            return;
        }
        this.f927c.i.a();
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (b.i.k.b.f1600a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        z zVar = this.f927c;
        if (zVar != null) {
            zVar.h(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (b.i.k.b.f1600a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        z zVar = this.f927c;
        if (zVar != null) {
            zVar.i(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (b.i.k.b.f1600a) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        z zVar = this.f927c;
        if (zVar != null) {
            zVar.j(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f926b;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        e eVar = this.f926b;
        if (eVar != null) {
            eVar.f(i);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        z zVar = this.f927c;
        if (zVar != null) {
            zVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        z zVar = this.f927c;
        if (zVar != null) {
            zVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? b.b.d.a.a.a(context, i) : null, i2 != 0 ? b.b.d.a.a.a(context, i2) : null, i3 != 0 ? b.b.d.a.a.a(context, i3) : null, i4 != 0 ? b.b.d.a.a.a(context, i4) : null);
        z zVar = this.f927c;
        if (zVar != null) {
            zVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? b.b.d.a.a.a(context, i) : null, i2 != 0 ? b.b.d.a.a.a(context, i2) : null, i3 != 0 ? b.b.d.a.a.a(context, i3) : null, i4 != 0 ? b.b.d.a.a.a(context, i4) : null);
        z zVar = this.f927c;
        if (zVar != null) {
            zVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(b.i.b.e.S(this, callback));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setFirstBaselineToTopHeight(i);
        } else {
            b.i.b.e.J(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setLastBaselineToBottomHeight(i);
        } else {
            b.i.b.e.K(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        b.i.b.e.L(this, i);
    }

    public void setPrecomputedText(b.i.h.b bVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            Objects.requireNonNull(bVar);
            setText((CharSequence) null);
        } else {
            b.i.b.e.y(this);
            Objects.requireNonNull(bVar);
            throw null;
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f926b;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f926b;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // b.i.k.f
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f927c.k(colorStateList);
        this.f927c.b();
    }

    @Override // b.i.k.f
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f927c.l(mode);
        this.f927c.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        z zVar = this.f927c;
        if (zVar != null) {
            zVar.f(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        y yVar;
        if (Build.VERSION.SDK_INT >= 28 || (yVar = this.f928d) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            yVar.f1096b = textClassifier;
        }
    }

    public void setTextFuture(Future<b.i.h.b> future) {
        this.f = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(b.i.h.b.a aVar) {
        TextDirectionHeuristic textDirectionHeuristic = aVar.f1483b;
        int i = 1;
        if (textDirectionHeuristic != TextDirectionHeuristics.FIRSTSTRONG_RTL && textDirectionHeuristic != TextDirectionHeuristics.FIRSTSTRONG_LTR) {
            if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
                i = 2;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
                i = 3;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
                i = 4;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
                i = 5;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_LTR) {
                i = 6;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_RTL) {
                i = 7;
            }
        }
        setTextDirection(i);
        getPaint().set(aVar.f1482a);
        setBreakStrategy(aVar.f1484c);
        setHyphenationFrequency(aVar.f1485d);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        boolean z = b.i.k.b.f1600a;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        z zVar = this.f927c;
        if (zVar == null || z || zVar.d()) {
            return;
        }
        zVar.i.f(i, f);
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i) {
        if (this.f929e) {
            return;
        }
        Typeface typefaceCreate = null;
        if (typeface != null && i > 0) {
            Context context = getContext();
            b.i.d.k kVar = b.i.d.d.f1413a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typefaceCreate = Typeface.create(typeface, i);
        }
        this.f929e = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.f929e = false;
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        z zVar = this.f927c;
        if (zVar != null) {
            zVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        z zVar = this.f927c;
        if (zVar != null) {
            zVar.b();
        }
    }
}
