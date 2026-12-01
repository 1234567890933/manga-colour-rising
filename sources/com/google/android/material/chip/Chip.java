package com.google.android.material.chip;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import b.b.i.g;
import b.i.b.e;
import b.i.j.p;
import c.d.b.b.t.m;
import c.d.b.b.v.d;
import c.d.b.b.y.j;
import c.d.b.b.y.n;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class Chip extends g implements c.d.b.b.m.b.a, n {
    public static final Rect u = new Rect();
    public static final int[] v = {R.attr.state_selected};
    public static final int[] w = {R.attr.state_checkable};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c.d.b.b.m.b f10737e;
    public InsetDrawable f;
    public RippleDrawable g;
    public View.OnClickListener h;
    public CompoundButton.OnCheckedChangeListener i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public int o;
    public int p;
    public final b q;
    public final Rect r;
    public final RectF s;
    public final d t;

    public class a extends d {
        public a() {
        }

        @Override // c.d.b.b.v.d
        public void a(int i) {
        }

        @Override // c.d.b.b.v.d
        public void b(Typeface typeface, boolean z) {
            Chip chip = Chip.this;
            c.d.b.b.m.b bVar = chip.f10737e;
            chip.setText(bVar.F0 ? bVar.G : chip.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    public class b extends b.k.b.a {
        public b(Chip chip) {
            super(chip);
        }

        @Override // b.k.b.a
        public int n(float f, float f2) {
            Chip chip = Chip.this;
            Rect rect = Chip.u;
            return (chip.e() && Chip.this.getCloseIconTouchBounds().contains(f, f2)) ? 1 : 0;
        }

        @Override // b.k.b.a
        public void o(List<Integer> list) {
            boolean z = false;
            list.add(0);
            Chip chip = Chip.this;
            Rect rect = Chip.u;
            if (chip.e()) {
                Chip chip2 = Chip.this;
                c.d.b.b.m.b bVar = chip2.f10737e;
                if (bVar != null && bVar.M) {
                    z = true;
                }
                if (!z || chip2.h == null) {
                    return;
                }
                list.add(1);
            }
        }

        @Override // b.k.b.a
        public boolean r(int i, int i2, Bundle bundle) {
            boolean z = false;
            if (i2 == 16) {
                if (i == 0) {
                    return Chip.this.performClick();
                }
                if (i == 1) {
                    Chip chip = Chip.this;
                    chip.playSoundEffect(0);
                    View.OnClickListener onClickListener = chip.h;
                    if (onClickListener != null) {
                        onClickListener.onClick(chip);
                        z = true;
                    }
                    chip.q.w(1, 1);
                }
            }
            return z;
        }

        @Override // b.k.b.a
        public void s(b.i.j.b0.b bVar) {
            bVar.f1521a.setCheckable(Chip.this.f());
            bVar.f1521a.setClickable(Chip.this.isClickable());
            if (Chip.this.f() || Chip.this.isClickable()) {
                bVar.f1521a.setClassName(Chip.this.f() ? "android.widget.CompoundButton" : "android.widget.Button");
            } else {
                bVar.f1521a.setClassName("android.view.View");
            }
            bVar.f1521a.setText(Chip.this.getText());
        }

        @Override // b.k.b.a
        public void t(int i, b.i.j.b0.b bVar) {
            if (i != 1) {
                bVar.f1521a.setContentDescription("");
                bVar.f1521a.setBoundsInParent(Chip.u);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription == null) {
                CharSequence text = Chip.this.getText();
                Context context = Chip.this.getContext();
                Object[] objArr = new Object[1];
                objArr[0] = TextUtils.isEmpty(text) ? "" : text;
                closeIconContentDescription = context.getString(tech.maryandrew.mangacolorizer.R.string.mtrl_chip_close_icon_content_description, objArr).trim();
            }
            bVar.f1521a.setContentDescription(closeIconContentDescription);
            bVar.f1521a.setBoundsInParent(Chip.this.getCloseIconTouchBoundsInt());
            bVar.a(b.i.j.b0.b.a.f1524e);
            bVar.f1521a.setEnabled(Chip.this.isEnabled());
        }

        @Override // b.k.b.a
        public void u(int i, boolean z) {
            if (i == 1) {
                Chip chip = Chip.this;
                chip.m = z;
                chip.refreshDrawableState();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0188  */
    /* JADX WARN: Code duplicated, block: B:75:0x021d  */
    /* JADX WARN: Code duplicated, block: B:78:0x030e  */
    /* JADX WARN: Code duplicated, block: B:81:0x032e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0341  */
    public Chip(Context context, AttributeSet attributeSet) {
        TextUtils.TruncateAt truncateAt;
        boolean zHasValue;
        int resourceId;
        super(c.d.b.b.c0.a.a.a(context, attributeSet, tech.maryandrew.mangacolorizer.R.attr.chipStyle, tech.maryandrew.mangacolorizer.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, tech.maryandrew.mangacolorizer.R.attr.chipStyle);
        this.r = new Rect();
        this.s = new RectF();
        this.t = new a();
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        c.d.b.b.m.b bVar = new c.d.b.b.m.b(context2, attributeSet, tech.maryandrew.mangacolorizer.R.attr.chipStyle, tech.maryandrew.mangacolorizer.R.style.Widget_MaterialComponents_Chip_Action);
        Context context3 = bVar.g0;
        int[] iArr = c.d.b.b.b.f9910e;
        TypedArray typedArrayD = m.d(context3, attributeSet, iArr, tech.maryandrew.mangacolorizer.R.attr.chipStyle, tech.maryandrew.mangacolorizer.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        bVar.H0 = typedArrayD.hasValue(37);
        ColorStateList colorStateListL = c.d.b.b.a.l(bVar.g0, typedArrayD, 24);
        if (bVar.z != colorStateListL) {
            bVar.z = colorStateListL;
            bVar.onStateChange(bVar.getState());
        }
        bVar.Q(c.d.b.b.a.l(bVar.g0, typedArrayD, 11));
        bVar.X(typedArrayD.getDimension(19, 0.0f));
        if (typedArrayD.hasValue(12)) {
            bVar.R(typedArrayD.getDimension(12, 0.0f));
        }
        bVar.Z(c.d.b.b.a.l(bVar.g0, typedArrayD, 22));
        bVar.a0(typedArrayD.getDimension(23, 0.0f));
        bVar.k0(c.d.b.b.a.l(bVar.g0, typedArrayD, 36));
        bVar.l0(typedArrayD.getText(5));
        c.d.b.b.v.b bVar2 = (!typedArrayD.hasValue(0) || (resourceId = typedArrayD.getResourceId(0, 0)) == 0) ? null : new c.d.b.b.v.b(bVar.g0, resourceId);
        bVar2.k = typedArrayD.getDimension(1, bVar2.k);
        bVar.m0.b(bVar2, bVar.g0);
        int i = typedArrayD.getInt(3, 0);
        if (i == 1) {
            truncateAt = TextUtils.TruncateAt.START;
        } else {
            if (i != 2) {
                if (i == 3) {
                    truncateAt = TextUtils.TruncateAt.END;
                }
                bVar.W(typedArrayD.getBoolean(18, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
                    bVar.W(typedArrayD.getBoolean(15, false));
                }
                bVar.T(c.d.b.b.a.n(bVar.g0, typedArrayD, 14));
                if (typedArrayD.hasValue(17)) {
                    bVar.V(c.d.b.b.a.l(bVar.g0, typedArrayD, 17));
                }
                bVar.U(typedArrayD.getDimension(16, -1.0f));
                bVar.h0(typedArrayD.getBoolean(31, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
                    bVar.h0(typedArrayD.getBoolean(26, false));
                }
                bVar.b0(c.d.b.b.a.n(bVar.g0, typedArrayD, 25));
                bVar.g0(c.d.b.b.a.l(bVar.g0, typedArrayD, 30));
                bVar.d0(typedArrayD.getDimension(28, 0.0f));
                bVar.M(typedArrayD.getBoolean(6, false));
                bVar.P(typedArrayD.getBoolean(10, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
                    bVar.P(typedArrayD.getBoolean(8, false));
                }
                bVar.N(c.d.b.b.a.n(bVar.g0, typedArrayD, 7));
                if (typedArrayD.hasValue(9)) {
                    bVar.O(c.d.b.b.a.l(bVar.g0, typedArrayD, 9));
                }
                bVar.W = c.d.b.b.c.g.a(bVar.g0, typedArrayD, 39);
                bVar.X = c.d.b.b.c.g.a(bVar.g0, typedArrayD, 33);
                bVar.Y(typedArrayD.getDimension(21, 0.0f));
                bVar.j0(typedArrayD.getDimension(35, 0.0f));
                bVar.i0(typedArrayD.getDimension(34, 0.0f));
                bVar.n0(typedArrayD.getDimension(41, 0.0f));
                bVar.m0(typedArrayD.getDimension(40, 0.0f));
                bVar.e0(typedArrayD.getDimension(29, 0.0f));
                bVar.c0(typedArrayD.getDimension(27, 0.0f));
                bVar.S(typedArrayD.getDimension(13, 0.0f));
                bVar.G0 = typedArrayD.getDimensionPixelSize(4, Integer.MAX_VALUE);
                typedArrayD.recycle();
                m.a(context2, attributeSet, tech.maryandrew.mangacolorizer.R.attr.chipStyle, tech.maryandrew.mangacolorizer.R.style.Widget_MaterialComponents_Chip_Action);
                m.b(context2, attributeSet, iArr, tech.maryandrew.mangacolorizer.R.attr.chipStyle, tech.maryandrew.mangacolorizer.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
                TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, tech.maryandrew.mangacolorizer.R.attr.chipStyle, tech.maryandrew.mangacolorizer.R.style.Widget_MaterialComponents_Chip_Action);
                this.n = typedArrayObtainStyledAttributes.getBoolean(32, false);
                this.p = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(20, (float) Math.ceil(TypedValue.applyDimension(1, 48, getContext().getResources().getDisplayMetrics()))));
                typedArrayObtainStyledAttributes.recycle();
                setChipDrawable(bVar);
                bVar.p(getElevation());
                m.a(context2, attributeSet, tech.maryandrew.mangacolorizer.R.attr.chipStyle, tech.maryandrew.mangacolorizer.R.style.Widget_MaterialComponents_Chip_Action);
                m.b(context2, attributeSet, iArr, tech.maryandrew.mangacolorizer.R.attr.chipStyle, tech.maryandrew.mangacolorizer.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
                TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, tech.maryandrew.mangacolorizer.R.attr.chipStyle, tech.maryandrew.mangacolorizer.R.style.Widget_MaterialComponents_Chip_Action);
                zHasValue = typedArrayObtainStyledAttributes2.hasValue(37);
                typedArrayObtainStyledAttributes2.recycle();
                this.q = new b(this);
                h();
                if (!zHasValue) {
                    setOutlineProvider(new c.d.b.b.m.a(this));
                }
                setChecked(this.j);
                setText(bVar.G);
                setEllipsize(bVar.E0);
                k();
                if (!this.f10737e.F0) {
                    setLines(1);
                    setHorizontallyScrolling(true);
                }
                setGravity(8388627);
                j();
                if (this.n) {
                    setMinHeight(this.p);
                }
                this.o = getLayoutDirection();
            }
            truncateAt = TextUtils.TruncateAt.MIDDLE;
        }
        bVar.E0 = truncateAt;
        bVar.W(typedArrayD.getBoolean(18, false));
        if (attributeSet != null) {
            bVar.W(typedArrayD.getBoolean(15, false));
        }
        bVar.T(c.d.b.b.a.n(bVar.g0, typedArrayD, 14));
        if (typedArrayD.hasValue(17)) {
            bVar.V(c.d.b.b.a.l(bVar.g0, typedArrayD, 17));
        }
        bVar.U(typedArrayD.getDimension(16, -1.0f));
        bVar.h0(typedArrayD.getBoolean(31, false));
        if (attributeSet != null) {
            bVar.h0(typedArrayD.getBoolean(26, false));
        }
        bVar.b0(c.d.b.b.a.n(bVar.g0, typedArrayD, 25));
        bVar.g0(c.d.b.b.a.l(bVar.g0, typedArrayD, 30));
        bVar.d0(typedArrayD.getDimension(28, 0.0f));
        bVar.M(typedArrayD.getBoolean(6, false));
        bVar.P(typedArrayD.getBoolean(10, false));
        if (attributeSet != null) {
            bVar.P(typedArrayD.getBoolean(8, false));
        }
        bVar.N(c.d.b.b.a.n(bVar.g0, typedArrayD, 7));
        if (typedArrayD.hasValue(9)) {
            bVar.O(c.d.b.b.a.l(bVar.g0, typedArrayD, 9));
        }
        bVar.W = c.d.b.b.c.g.a(bVar.g0, typedArrayD, 39);
        bVar.X = c.d.b.b.c.g.a(bVar.g0, typedArrayD, 33);
        bVar.Y(typedArrayD.getDimension(21, 0.0f));
        bVar.j0(typedArrayD.getDimension(35, 0.0f));
        bVar.i0(typedArrayD.getDimension(34, 0.0f));
        bVar.n0(typedArrayD.getDimension(41, 0.0f));
        bVar.m0(typedArrayD.getDimension(40, 0.0f));
        bVar.e0(typedArrayD.getDimension(29, 0.0f));
        bVar.c0(typedArrayD.getDimension(27, 0.0f));
        bVar.S(typedArrayD.getDimension(13, 0.0f));
        bVar.G0 = typedArrayD.getDimensionPixelSize(4, Integer.MAX_VALUE);
        typedArrayD.recycle();
        m.a(context2, attributeSet, tech.maryandrew.mangacolorizer.R.attr.chipStyle, tech.maryandrew.mangacolorizer.R.style.Widget_MaterialComponents_Chip_Action);
        m.b(context2, attributeSet, iArr, tech.maryandrew.mangacolorizer.R.attr.chipStyle, tech.maryandrew.mangacolorizer.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr, tech.maryandrew.mangacolorizer.R.attr.chipStyle, tech.maryandrew.mangacolorizer.R.style.Widget_MaterialComponents_Chip_Action);
        this.n = typedArrayObtainStyledAttributes3.getBoolean(32, false);
        this.p = (int) Math.ceil(typedArrayObtainStyledAttributes3.getDimension(20, (float) Math.ceil(TypedValue.applyDimension(1, 48, getContext().getResources().getDisplayMetrics()))));
        typedArrayObtainStyledAttributes3.recycle();
        setChipDrawable(bVar);
        bVar.p(getElevation());
        m.a(context2, attributeSet, tech.maryandrew.mangacolorizer.R.attr.chipStyle, tech.maryandrew.mangacolorizer.R.style.Widget_MaterialComponents_Chip_Action);
        m.b(context2, attributeSet, iArr, tech.maryandrew.mangacolorizer.R.attr.chipStyle, tech.maryandrew.mangacolorizer.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes4 = context2.obtainStyledAttributes(attributeSet, iArr, tech.maryandrew.mangacolorizer.R.attr.chipStyle, tech.maryandrew.mangacolorizer.R.style.Widget_MaterialComponents_Chip_Action);
        zHasValue = typedArrayObtainStyledAttributes4.hasValue(37);
        typedArrayObtainStyledAttributes4.recycle();
        this.q = new b(this);
        h();
        if (!zHasValue) {
            setOutlineProvider(new c.d.b.b.m.a(this));
        }
        setChecked(this.j);
        setText(bVar.G);
        setEllipsize(bVar.E0);
        k();
        if (!this.f10737e.F0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        j();
        if (this.n) {
            setMinHeight(this.p);
        }
        this.o = getLayoutDirection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        this.s.setEmpty();
        if (e() && this.h != null) {
            c.d.b.b.m.b bVar = this.f10737e;
            bVar.D(bVar.getBounds(), this.s);
        }
        return this.s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.r.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.r;
    }

    private c.d.b.b.v.b getTextAppearance() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.m0.f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z) {
        if (this.l != z) {
            this.l = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.k != z) {
            this.k = z;
            refreshDrawableState();
        }
    }

    @Override // c.d.b.b.m.b.a
    public void a() {
        d(this.p);
        requestLayout();
        invalidateOutline();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    public boolean d(int i) {
        this.p = i;
        if (!this.n) {
            if (this.f != null) {
                g();
            } else {
                int[] iArr = c.d.b.b.w.a.f10250a;
                i();
            }
            return false;
        }
        int iMax = Math.max(0, i - ((int) this.f10737e.B));
        int iMax2 = Math.max(0, i - this.f10737e.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            if (this.f != null) {
                g();
            } else {
                int[] iArr2 = c.d.b.b.w.a.f10250a;
                i();
            }
            return false;
        }
        int i2 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i3 = iMax > 0 ? iMax / 2 : 0;
        if (this.f != null) {
            Rect rect = new Rect();
            this.f.getPadding(rect);
            if (rect.top != i3 || rect.bottom != i3 || rect.left != i2 || rect.right != i2) {
                if (getMinHeight() != i) {
                    setMinHeight(i);
                }
                if (getMinWidth() != i) {
                    setMinWidth(i);
                }
                this.f = new InsetDrawable((Drawable) this.f10737e, i2, i3, i2, i3);
            }
        } else {
            if (getMinHeight() != i) {
                setMinHeight(i);
            }
            if (getMinWidth() != i) {
                setMinWidth(i);
            }
            this.f = new InsetDrawable((Drawable) this.f10737e, i2, i3, i2, i3);
        }
        int[] iArr3 = c.d.b.b.w.a.f10250a;
        i();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0051  */
    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        boolean z;
        if (motionEvent.getAction() == 10) {
            try {
                Field declaredField = b.k.b.a.class.getDeclaredField("m");
                declaredField.setAccessible(true);
                if (((Integer) declaredField.get(this.q)).intValue() != Integer.MIN_VALUE) {
                    Method declaredMethod = b.k.b.a.class.getDeclaredMethod("x", Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(this.q, Integer.MIN_VALUE);
                    z = true;
                } else {
                    z = false;
                }
            } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e2) {
                Log.e("Chip", "Unable to send Accessibility Exit event", e2);
            }
        } else {
            z = false;
        }
        return z || this.q.m(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i;
        b bVar = this.q;
        Objects.requireNonNull(bVar);
        boolean zP = false;
        int i2 = 0;
        zP = false;
        zP = false;
        zP = false;
        zP = false;
        zP = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i3 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case ModuleDescriptor.MODULE_VERSION /* 20 */:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i3 = 33;
                                } else if (keyCode == 21) {
                                    i3 = 17;
                                } else if (keyCode != 22) {
                                    i3 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z = false;
                                while (i2 < repeatCount && bVar.p(i3, null)) {
                                    i2++;
                                    z = true;
                                }
                                zP = z;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                i = bVar.l;
                                if (i != Integer.MIN_VALUE) {
                                    bVar.r(i, 16, null);
                                }
                                zP = true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    i = bVar.l;
                    if (i != Integer.MIN_VALUE) {
                        bVar.r(i, 16, null);
                    }
                    zP = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                zP = bVar.p(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                zP = bVar.p(1, null);
            }
        }
        if (!zP || this.q.l == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // b.b.i.g, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        int i;
        super.drawableStateChanged();
        c.d.b.b.m.b bVar = this.f10737e;
        boolean zF0 = false;
        int i2 = 0;
        zF0 = false;
        if (bVar != null && c.d.b.b.m.b.J(bVar.N)) {
            c.d.b.b.m.b bVar2 = this.f10737e;
            ?? IsEnabled = isEnabled();
            if (this.m) {
                i = IsEnabled;
                i = IsEnabled + 1;
            }
            i = IsEnabled;
            int i3 = i;
            if (this.l) {
                i3 = i + 1;
            }
            int i4 = i3;
            if (this.k) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (isChecked()) {
                i5 = i4 + 1;
            }
            int[] iArr = new int[i5];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i2 = 1;
            }
            if (this.m) {
                iArr[i2] = 16842908;
                i2++;
            }
            if (this.l) {
                iArr[i2] = 16843623;
                i2++;
            }
            if (this.k) {
                iArr[i2] = 16842919;
                i2++;
            }
            if (isChecked()) {
                iArr[i2] = 16842913;
            }
            zF0 = bVar2.f0(iArr);
        }
        if (zF0) {
            invalidate();
        }
    }

    public final boolean e() {
        c.d.b.b.m.b bVar = this.f10737e;
        return (bVar == null || bVar.G() == null) ? false : true;
    }

    public boolean f() {
        c.d.b.b.m.b bVar = this.f10737e;
        return bVar != null && bVar.S;
    }

    public final void g() {
        if (this.f != null) {
            this.f = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            int[] iArr = c.d.b.b.w.a.f10250a;
            i();
        }
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f;
        return insetDrawable == null ? this.f10737e : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.U;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.V;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.A;
        }
        return null;
    }

    public float getChipCornerRadius() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return Math.max(0.0f, bVar.F());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f10737e;
    }

    public float getChipEndPadding() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.f0;
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        Drawable drawable;
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar == null || (drawable = bVar.I) == null) {
            return null;
        }
        return e.R(drawable);
    }

    public float getChipIconSize() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.K;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.J;
        }
        return null;
    }

    public float getChipMinHeight() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.B;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.Y;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.D;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.E;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.G();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.R;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.e0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.Q;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.d0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.P;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.E0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        b bVar = this.q;
        if (bVar.l == 1 || bVar.k == 1) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public c.d.b.b.c.g getHideMotionSpec() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.X;
        }
        return null;
    }

    public float getIconEndPadding() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.a0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.Z;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.F;
        }
        return null;
    }

    public j getShapeAppearanceModel() {
        return this.f10737e.f10263b.f10268a;
    }

    public c.d.b.b.c.g getShowMotionSpec() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.W;
        }
        return null;
    }

    public float getTextEndPadding() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.c0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            return bVar.b0;
        }
        return 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001a  */
    public final void h() {
        b bVar;
        if (e()) {
            c.d.b.b.m.b bVar2 = this.f10737e;
            if (!(bVar2 != null && bVar2.M) || this.h == null) {
                bVar = null;
            } else {
                bVar = this.q;
            }
        } else {
            bVar = null;
        }
        p.p(this, bVar);
    }

    public final void i() {
        this.g = new RippleDrawable(c.d.b.b.w.a.b(this.f10737e.F), getBackgroundDrawable(), null);
        this.f10737e.o0(false);
        RippleDrawable rippleDrawable = this.g;
        AtomicInteger atomicInteger = p.f1567a;
        setBackground(rippleDrawable);
        j();
    }

    public final void j() {
        c.d.b.b.m.b bVar;
        if (TextUtils.isEmpty(getText()) || (bVar = this.f10737e) == null) {
            return;
        }
        int iE = (int) (bVar.E() + bVar.f0 + bVar.c0);
        c.d.b.b.m.b bVar2 = this.f10737e;
        int iB = (int) (bVar2.B() + bVar2.Y + bVar2.b0);
        if (this.f != null) {
            Rect rect = new Rect();
            this.f.getPadding(rect);
            iB += rect.left;
            iE += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        AtomicInteger atomicInteger = p.f1567a;
        setPaddingRelative(iB, paddingTop, iE, paddingBottom);
    }

    public final void k() {
        TextPaint paint = getPaint();
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            paint.drawableState = bVar.getState();
        }
        c.d.b.b.v.b textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.c(getContext(), paint, this.t);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        c.d.b.b.a.A(this, this.f10737e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            CheckBox.mergeDrawableStates(iArrOnCreateDrawableState, v);
        }
        if (f()) {
            CheckBox.mergeDrawableStates(iArrOnCreateDrawableState, w);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        b bVar = this.q;
        int i2 = bVar.l;
        if (i2 != Integer.MIN_VALUE) {
            bVar.k(i2);
        }
        if (z) {
            bVar.p(i, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        boolean zContains;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10) {
                zContains = false;
            }
            return super.onHoverEvent(motionEvent);
        }
        zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        setCloseIconHovered(zContains);
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (f() || isClickable()) {
            str = f() ? "android.widget.CompoundButton" : "android.widget.Button";
        } else {
            str = "android.view.View";
        }
        accessibilityNodeInfo.setClassName(str);
        accessibilityNodeInfo.setCheckable(f());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            if (chipGroup.f10211d) {
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    if (i2 >= chipGroup.getChildCount()) {
                        i3 = -1;
                        break;
                    }
                    if (chipGroup.getChildAt(i2) instanceof Chip) {
                        if (((Chip) chipGroup.getChildAt(i2)) == this) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    i2++;
                }
                i = i3;
            } else {
                i = -1;
            }
            Object tag = getTag(tech.maryandrew.mangacolorizer.R.id.row_index_key);
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) b.i.j.b0.b.c.a(tag instanceof Integer ? ((Integer) tag).intValue() : -1, 1, i, 1, false, isChecked()).f1530a);
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return PointerIcon.getSystemIcon(getContext(), 1002);
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    @TargetApi(17)
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.o != i) {
            this.o = i;
            j();
        }
    }

    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.k) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z = true;
                }
                z = false;
            } else {
                if (this.k) {
                    playSoundEffect(0);
                    View.OnClickListener onClickListener = this.h;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    this.q.w(1, 1);
                    z = true;
                }
                setCloseIconPressed(false);
            }
            z = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z = true;
        } else {
            z = false;
        }
        return z || super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.g) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // b.b.i.g, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.g) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // b.b.i.g, android.view.View
    public void setBackgroundResource(int i) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.M(z);
        }
    }

    public void setCheckableResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.M(bVar.g0.getResources().getBoolean(i));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar == null) {
            this.j = z;
            return;
        }
        if (bVar.S) {
            boolean zIsChecked = isChecked();
            super.setChecked(z);
            if (zIsChecked == z || (onCheckedChangeListener = this.i) == null) {
                return;
            }
            onCheckedChangeListener.onCheckedChanged(this, z);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.N(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.N(b.b.d.a.a.a(bVar.g0, i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.O(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            Context context = bVar.g0;
            ThreadLocal<TypedValue> threadLocal = b.b.d.a.a.f776a;
            bVar.O(context.getColorStateList(i));
        }
    }

    public void setCheckedIconVisible(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.P(bVar.g0.getResources().getBoolean(i));
        }
    }

    public void setCheckedIconVisible(boolean z) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.P(z);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar == null || bVar.A == colorStateList) {
            return;
        }
        bVar.A = colorStateList;
        bVar.onStateChange(bVar.getState());
    }

    public void setChipBackgroundColorResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            Context context = bVar.g0;
            ThreadLocal<TypedValue> threadLocal = b.b.d.a.a.f776a;
            bVar.Q(context.getColorStateList(i));
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.R(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.R(bVar.g0.getResources().getDimension(i));
        }
    }

    public void setChipDrawable(c.d.b.b.m.b bVar) {
        c.d.b.b.m.b bVar2 = this.f10737e;
        if (bVar2 != bVar) {
            if (bVar2 != null) {
                bVar2.D0 = new WeakReference<>(null);
            }
            this.f10737e = bVar;
            bVar.F0 = false;
            Objects.requireNonNull(bVar);
            bVar.D0 = new WeakReference<>(this);
            d(this.p);
        }
    }

    public void setChipEndPadding(float f) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar == null || bVar.f0 == f) {
            return;
        }
        bVar.f0 = f;
        bVar.invalidateSelf();
        bVar.K();
    }

    public void setChipEndPaddingResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.S(bVar.g0.getResources().getDimension(i));
        }
    }

    public void setChipIcon(Drawable drawable) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.T(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.T(b.b.d.a.a.a(bVar.g0, i));
        }
    }

    public void setChipIconSize(float f) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.U(f);
        }
    }

    public void setChipIconSizeResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.U(bVar.g0.getResources().getDimension(i));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.V(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            Context context = bVar.g0;
            ThreadLocal<TypedValue> threadLocal = b.b.d.a.a.f776a;
            bVar.V(context.getColorStateList(i));
        }
    }

    public void setChipIconVisible(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.W(bVar.g0.getResources().getBoolean(i));
        }
    }

    public void setChipIconVisible(boolean z) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.W(z);
        }
    }

    public void setChipMinHeight(float f) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar == null || bVar.B == f) {
            return;
        }
        bVar.B = f;
        bVar.invalidateSelf();
        bVar.K();
    }

    public void setChipMinHeightResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.X(bVar.g0.getResources().getDimension(i));
        }
    }

    public void setChipStartPadding(float f) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar == null || bVar.Y == f) {
            return;
        }
        bVar.Y = f;
        bVar.invalidateSelf();
        bVar.K();
    }

    public void setChipStartPaddingResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.Y(bVar.g0.getResources().getDimension(i));
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.Z(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            Context context = bVar.g0;
            ThreadLocal<TypedValue> threadLocal = b.b.d.a.a.f776a;
            bVar.Z(context.getColorStateList(i));
        }
    }

    public void setChipStrokeWidth(float f) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.a0(f);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.a0(bVar.g0.getResources().getDimension(i));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(Drawable drawable) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.b0(drawable);
        }
        h();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar == null || bVar.R == charSequence) {
            return;
        }
        b.i.h.a aVarC = b.i.h.a.c();
        bVar.R = aVarC.d(charSequence, aVarC.f1476c, true);
        bVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.c0(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.c0(bVar.g0.getResources().getDimension(i));
        }
    }

    public void setCloseIconResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.b0(b.b.d.a.a.a(bVar.g0, i));
        }
        h();
    }

    public void setCloseIconSize(float f) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.d0(f);
        }
    }

    public void setCloseIconSizeResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.d0(bVar.g0.getResources().getDimension(i));
        }
    }

    public void setCloseIconStartPadding(float f) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.e0(f);
        }
    }

    public void setCloseIconStartPaddingResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.e0(bVar.g0.getResources().getDimension(i));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.g0(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            Context context = bVar.g0;
            ThreadLocal<TypedValue> threadLocal = b.b.d.a.a.f776a;
            bVar.g0(context.getColorStateList(i));
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    public void setCloseIconVisible(boolean z) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.h0(z);
        }
        h();
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            c.d.b.b.y.g.b bVar2 = bVar.f10263b;
            if (bVar2.o != f) {
                bVar2.o = f;
                bVar.y();
            }
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f10737e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.E0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.n = z;
        d(this.p);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(c.d.b.b.c.g gVar) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.X = gVar;
        }
    }

    public void setHideMotionSpecResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.X = c.d.b.b.c.g.b(bVar.g0, i);
        }
    }

    public void setIconEndPadding(float f) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.i0(f);
        }
    }

    public void setIconEndPaddingResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.i0(bVar.g0.getResources().getDimension(i));
        }
    }

    public void setIconStartPadding(float f) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.j0(f);
        }
    }

    public void setIconStartPaddingResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.j0(bVar.g0.getResources().getDimension(i));
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.f10737e == null) {
            return;
        }
        super.setLayoutDirection(i);
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        super.setMaxWidth(i);
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.G0 = i;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i);
    }

    public void setOnCheckedChangeListenerInternal(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.h = onClickListener;
        h();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.k0(colorStateList);
        }
        if (this.f10737e.B0) {
            return;
        }
        i();
    }

    public void setRippleColorResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            Context context = bVar.g0;
            ThreadLocal<TypedValue> threadLocal = b.b.d.a.a.f776a;
            bVar.k0(context.getColorStateList(i));
            if (this.f10737e.B0) {
                return;
            }
            i();
        }
    }

    @Override // c.d.b.b.y.n
    public void setShapeAppearanceModel(j jVar) {
        c.d.b.b.m.b bVar = this.f10737e;
        bVar.f10263b.f10268a = jVar;
        bVar.invalidateSelf();
    }

    public void setShowMotionSpec(c.d.b.b.c.g gVar) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.W = gVar;
        }
    }

    public void setShowMotionSpecResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.W = c.d.b.b.c.g.b(bVar.g0, i);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        if (!z) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(bVar.F0 ? null : charSequence, bufferType);
        c.d.b.b.m.b bVar2 = this.f10737e;
        if (bVar2 != null) {
            bVar2.l0(charSequence);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.m0.b(new c.d.b.b.v.b(bVar.g0, i), bVar.g0);
        }
        k();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar == null || bVar.c0 == f) {
            return;
        }
        bVar.c0 = f;
        bVar.invalidateSelf();
        bVar.K();
    }

    public void setTextEndPaddingResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.m0(bVar.g0.getResources().getDimension(i));
        }
    }

    public void setTextStartPadding(float f) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar == null || bVar.b0 == f) {
            return;
        }
        bVar.b0 = f;
        bVar.invalidateSelf();
        bVar.K();
    }

    public void setTextStartPaddingResource(int i) {
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.n0(bVar.g0.getResources().getDimension(i));
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        c.d.b.b.m.b bVar = this.f10737e;
        if (bVar != null) {
            bVar.m0.b(new c.d.b.b.v.b(bVar.g0, i), bVar.g0);
        }
        k();
    }

    public void setTextAppearance(c.d.b.b.v.b bVar) {
        c.d.b.b.m.b bVar2 = this.f10737e;
        if (bVar2 != null) {
            bVar2.m0.b(bVar, bVar2.g0);
        }
        k();
    }
}
