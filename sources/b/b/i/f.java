package b.b.i;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class f extends Button implements b.i.k.b, b.i.k.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f973c;

    public f(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        x0.a(context);
        v0.a(this, getContext());
        e eVar = new e(this);
        this.f972b = eVar;
        eVar.d(attributeSet, i);
        z zVar = new z(this);
        this.f973c = zVar;
        zVar.e(attributeSet, i);
        zVar.b();
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f972b;
        if (eVar != null) {
            eVar.a();
        }
        z zVar = this.f973c;
        if (zVar != null) {
            zVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (b.i.k.b.f1600a) {
            return super.getAutoSizeMaxTextSize();
        }
        z zVar = this.f973c;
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
        z zVar = this.f973c;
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
        z zVar = this.f973c;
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
        z zVar = this.f973c;
        return zVar != null ? zVar.i.f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (b.i.k.b.f1600a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        z zVar = this.f973c;
        if (zVar != null) {
            return zVar.i.f938a;
        }
        return 0;
    }

    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f972b;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f972b;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        y0 y0Var = this.f973c.h;
        if (y0Var != null) {
            return y0Var.f1097a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        y0 y0Var = this.f973c.h;
        if (y0Var != null) {
            return y0Var.f1098b;
        }
        return null;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        z zVar = this.f973c;
        if (zVar == null || b.i.k.b.f1600a) {
            return;
        }
        zVar.i.a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        z zVar = this.f973c;
        if (zVar == null || b.i.k.b.f1600a || !zVar.d()) {
            return;
        }
        this.f973c.i.a();
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (b.i.k.b.f1600a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        z zVar = this.f973c;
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
        z zVar = this.f973c;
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
        z zVar = this.f973c;
        if (zVar != null) {
            zVar.j(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f972b;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        e eVar = this.f972b;
        if (eVar != null) {
            eVar.f(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(b.i.b.e.S(this, callback));
    }

    public void setSupportAllCaps(boolean z) {
        z zVar = this.f973c;
        if (zVar != null) {
            zVar.f1101a.setAllCaps(z);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f972b;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f972b;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // b.i.k.f
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f973c.k(colorStateList);
        this.f973c.b();
    }

    @Override // b.i.k.f
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f973c.l(mode);
        this.f973c.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        z zVar = this.f973c;
        if (zVar != null) {
            zVar.f(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        boolean z = b.i.k.b.f1600a;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        z zVar = this.f973c;
        if (zVar == null || z || zVar.d()) {
            return;
        }
        zVar.i.f(i, f);
    }
}
