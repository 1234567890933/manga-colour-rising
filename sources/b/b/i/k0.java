package b.b.i;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class k0 extends ViewGroup {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1017e;
    public int f;
    public int g;
    public float h;
    public boolean i;
    public int[] j;
    public int[] k;
    public Drawable l;
    public int m;
    public int n;
    public int o;
    public int p;

    public static class a extends LinearLayout.LayoutParams {
        public a(int i, int i2) {
            super(i, i2);
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public k0(Context context) {
        this(context, null);
    }

    public k0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public k0(Context context, AttributeSet attributeSet, int i) {
        int resourceId;
        super(context, attributeSet, i);
        this.f1014b = true;
        this.f1015c = -1;
        this.f1016d = 0;
        this.f = 8388659;
        int[] iArr = b.b.b.m;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        b.i.j.p.o(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(1, -1);
        if (i2 >= 0) {
            setOrientation(i2);
        }
        int i3 = typedArrayObtainStyledAttributes.getInt(0, -1);
        if (i3 >= 0) {
            setGravity(i3);
        }
        boolean z = typedArrayObtainStyledAttributes.getBoolean(2, true);
        if (!z) {
            setBaselineAligned(z);
        }
        this.h = typedArrayObtainStyledAttributes.getFloat(4, -1.0f);
        this.f1015c = typedArrayObtainStyledAttributes.getInt(3, -1);
        this.i = typedArrayObtainStyledAttributes.getBoolean(7, false);
        setDividerDrawable((!typedArrayObtainStyledAttributes.hasValue(5) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(5, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(5) : b.b.d.a.a.a(context, resourceId));
        this.o = typedArrayObtainStyledAttributes.getInt(8, 0);
        this.p = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    public void f(Canvas canvas, int i) {
        this.l.setBounds(getPaddingLeft() + this.p, i, (getWidth() - getPaddingRight()) - this.p, this.n + i);
        this.l.draw(canvas);
    }

    public void g(Canvas canvas, int i) {
        this.l.setBounds(i, getPaddingTop() + this.p, this.m + i, (getHeight() - getPaddingBottom()) - this.p);
        this.l.draw(canvas);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.f1015c < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.f1015c;
        if (childCount <= i2) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i2);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f1015c == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f1016d;
        if (this.f1017e == 1 && (i = this.f & 112) != 48) {
            if (i == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.g) / 2;
            } else if (i == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.g;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f1015c;
    }

    public Drawable getDividerDrawable() {
        return this.l;
    }

    public int getDividerPadding() {
        return this.p;
    }

    public int getDividerWidth() {
        return this.m;
    }

    public int getGravity() {
        return this.f;
    }

    public int getOrientation() {
        return this.f1017e;
    }

    public int getShowDividers() {
        return this.o;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.h;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        int i = this.f1017e;
        if (i == 0) {
            return new a(-2, -2);
        }
        if (i == 1) {
            return new a(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    public int k() {
        return 0;
    }

    public int l() {
        return 0;
    }

    public int m() {
        return 0;
    }

    public boolean n(int i) {
        if (i == 0) {
            return (this.o & 1) != 0;
        }
        if (i == getChildCount()) {
            return (this.o & 4) != 0;
        }
        if ((this.o & 2) == 0) {
            return false;
        }
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (getChildAt(i2).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    public void o(View view, int i, int i2, int i3, int i4) {
        measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int right;
        int left;
        int paddingRight;
        int bottom;
        if (this.l == null) {
            return;
        }
        int i = 0;
        if (this.f1017e == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i < virtualChildCount) {
                View childAt = getChildAt(i);
                if (childAt != null && childAt.getVisibility() != 8 && n(i)) {
                    f(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((a) childAt.getLayoutParams())).topMargin) - this.n);
                }
                i++;
            }
            if (n(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                if (childAt2 == null) {
                    bottom = (getHeight() - getPaddingBottom()) - this.n;
                } else {
                    bottom = childAt2.getBottom() + ((LinearLayout.LayoutParams) ((a) childAt2.getLayoutParams())).bottomMargin;
                }
                f(canvas, bottom);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean zB = g1.b(this);
        while (i < virtualChildCount2) {
            View childAt3 = getChildAt(i);
            if (childAt3 != null && childAt3.getVisibility() != 8 && n(i)) {
                a aVar = (a) childAt3.getLayoutParams();
                g(canvas, zB ? childAt3.getRight() + ((LinearLayout.LayoutParams) aVar).rightMargin : (childAt3.getLeft() - ((LinearLayout.LayoutParams) aVar).leftMargin) - this.m);
            }
            i++;
        }
        if (n(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                a aVar2 = (a) childAt4.getLayoutParams();
                if (zB) {
                    left = childAt4.getLeft();
                    paddingRight = ((LinearLayout.LayoutParams) aVar2).leftMargin;
                    right = (left - paddingRight) - this.m;
                } else {
                    right = childAt4.getRight() + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                }
            } else if (zB) {
                right = getPaddingLeft();
            } else {
                left = getWidth();
                paddingRight = getPaddingRight();
                right = (left - paddingRight) - this.m;
            }
            g(canvas, right);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x016c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0176  */
    /* JADX WARN: Code duplicated, block: B:65:0x017a  */
    /* JADX WARN: Code duplicated, block: B:67:0x017e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0181  */
    /* JADX WARN: Code duplicated, block: B:70:0x0189  */
    /* JADX WARN: Code duplicated, block: B:71:0x0197  */
    /* JADX WARN: Code duplicated, block: B:73:0x019d  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b8  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft;
        int i5;
        int iK;
        int i6;
        int i7;
        int baseline;
        int i8;
        int i9;
        int measuredHeight;
        int paddingTop;
        int i10;
        int i11;
        int iM;
        int i12 = 8;
        int i13 = 5;
        if (this.f1017e == 1) {
            int paddingLeft2 = getPaddingLeft();
            int i14 = i3 - i;
            int paddingRight = i14 - getPaddingRight();
            int paddingRight2 = (i14 - paddingLeft2) - getPaddingRight();
            int virtualChildCount = getVirtualChildCount();
            int i15 = this.f;
            int i16 = i15 & 112;
            int i17 = 8388615 & i15;
            if (i16 != 16) {
                paddingTop = i16 != 80 ? getPaddingTop() : ((getPaddingTop() + i4) - i2) - this.g;
            } else {
                paddingTop = getPaddingTop() + (((i4 - i2) - this.g) / 2);
            }
            int iK2 = 0;
            while (iK2 < virtualChildCount) {
                View childAt = getChildAt(iK2);
                if (childAt == null) {
                    iM = p() + paddingTop;
                } else {
                    if (childAt.getVisibility() != i12) {
                        int measuredWidth = childAt.getMeasuredWidth();
                        int measuredHeight2 = childAt.getMeasuredHeight();
                        a aVar = (a) childAt.getLayoutParams();
                        int i18 = ((LinearLayout.LayoutParams) aVar).gravity;
                        if (i18 < 0) {
                            i18 = i17;
                        }
                        AtomicInteger atomicInteger = b.i.j.p.f1567a;
                        int absoluteGravity = Gravity.getAbsoluteGravity(i18, getLayoutDirection()) & 7;
                        if (absoluteGravity != 1) {
                            if (absoluteGravity != i13) {
                                i11 = ((LinearLayout.LayoutParams) aVar).leftMargin + paddingLeft2;
                            } else {
                                i10 = paddingRight - measuredWidth;
                            }
                            if (n(iK2)) {
                                paddingTop += this.n;
                            }
                            int i19 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                            int iL = l() + i19;
                            childAt.layout(i11, iL, measuredWidth + i11, measuredHeight2 + iL);
                            iM = m() + measuredHeight2 + ((LinearLayout.LayoutParams) aVar).bottomMargin + i19;
                            iK2 = k() + iK2;
                        } else {
                            i10 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft2 + ((LinearLayout.LayoutParams) aVar).leftMargin;
                        }
                        i11 = i10 - ((LinearLayout.LayoutParams) aVar).rightMargin;
                        if (n(iK2)) {
                            paddingTop += this.n;
                        }
                        int i110 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                        int iL2 = l() + i110;
                        childAt.layout(i11, iL2, measuredWidth + i11, measuredHeight2 + iL2);
                        iM = m() + measuredHeight2 + ((LinearLayout.LayoutParams) aVar).bottomMargin + i110;
                        iK2 = k() + iK2;
                    }
                    iK2++;
                    i12 = 8;
                    i13 = 5;
                }
                paddingTop = iM;
                iK2++;
                i12 = 8;
                i13 = 5;
            }
            return;
        }
        boolean zB = g1.b(this);
        int paddingTop2 = getPaddingTop();
        int i20 = i4 - i2;
        int paddingBottom = i20 - getPaddingBottom();
        int paddingBottom2 = (i20 - paddingTop2) - getPaddingBottom();
        int virtualChildCount2 = getVirtualChildCount();
        int i21 = this.f;
        int i22 = 8388615 & i21;
        int i23 = i21 & 112;
        boolean z2 = this.f1014b;
        int[] iArr = this.j;
        int[] iArr2 = this.k;
        AtomicInteger atomicInteger2 = b.i.j.p.f1567a;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i22, getLayoutDirection());
        if (absoluteGravity2 != 1) {
            paddingLeft = absoluteGravity2 != 5 ? getPaddingLeft() : ((getPaddingLeft() + i3) - i) - this.g;
        } else {
            paddingLeft = getPaddingLeft() + (((i3 - i) - this.g) / 2);
        }
        if (zB) {
            i6 = virtualChildCount2 - 1;
            iK = 0;
            i5 = -1;
        } else {
            i5 = 1;
            iK = 0;
            i6 = 0;
        }
        while (iK < virtualChildCount2) {
            int i24 = (i5 * iK) + i6;
            View childAt2 = getChildAt(i24);
            if (childAt2 == null) {
                paddingLeft = p() + paddingLeft;
            } else {
                if (childAt2.getVisibility() != 8) {
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight3 = childAt2.getMeasuredHeight();
                    a aVar2 = (a) childAt2.getLayoutParams();
                    if (z2) {
                        i7 = i23;
                        baseline = ((LinearLayout.LayoutParams) aVar2).height != -1 ? childAt2.getBaseline() : -1;
                        i8 = ((LinearLayout.LayoutParams) aVar2).gravity;
                        if (i8 < 0) {
                            i8 = i7;
                        }
                        i9 = i8 & 112;
                        if (i9 != 16) {
                            measuredHeight = ((((paddingBottom2 - measuredHeight3) / 2) + paddingTop2) + ((LinearLayout.LayoutParams) aVar2).topMargin) - ((LinearLayout.LayoutParams) aVar2).bottomMargin;
                        } else if (i9 != 48) {
                            measuredHeight = ((LinearLayout.LayoutParams) aVar2).topMargin + paddingTop2;
                            if (baseline != -1) {
                                measuredHeight = (iArr[1] - baseline) + measuredHeight;
                            }
                        } else if (i9 != 80) {
                            measuredHeight = paddingTop2;
                        } else {
                            measuredHeight = (paddingBottom - measuredHeight3) - ((LinearLayout.LayoutParams) aVar2).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight -= iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                            }
                        }
                        if (n(i24)) {
                            paddingLeft += this.m;
                        }
                        int i25 = paddingLeft + ((LinearLayout.LayoutParams) aVar2).leftMargin;
                        int iL3 = l() + i25;
                        childAt2.layout(iL3, measuredHeight, measuredWidth2 + iL3, measuredHeight3 + measuredHeight);
                        paddingLeft = i25 + m() + measuredWidth2 + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                        iK = k() + iK;
                    } else {
                        i7 = i23;
                    }
                    i8 = ((LinearLayout.LayoutParams) aVar2).gravity;
                    if (i8 < 0) {
                        i8 = i7;
                    }
                    i9 = i8 & 112;
                    if (i9 != 16) {
                        measuredHeight = ((((paddingBottom2 - measuredHeight3) / 2) + paddingTop2) + ((LinearLayout.LayoutParams) aVar2).topMargin) - ((LinearLayout.LayoutParams) aVar2).bottomMargin;
                    } else if (i9 != 48) {
                        measuredHeight = ((LinearLayout.LayoutParams) aVar2).topMargin + paddingTop2;
                        if (baseline != -1) {
                            measuredHeight = (iArr[1] - baseline) + measuredHeight;
                        }
                    } else if (i9 != 80) {
                        measuredHeight = paddingTop2;
                    } else {
                        measuredHeight = (paddingBottom - measuredHeight3) - ((LinearLayout.LayoutParams) aVar2).bottomMargin;
                        if (baseline != -1) {
                            measuredHeight -= iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                        }
                    }
                    if (n(i24)) {
                        paddingLeft += this.m;
                    }
                    int i26 = paddingLeft + ((LinearLayout.LayoutParams) aVar2).leftMargin;
                    int iL4 = l() + i26;
                    childAt2.layout(iL4, measuredHeight, measuredWidth2 + iL4, measuredHeight3 + measuredHeight);
                    paddingLeft = i26 + m() + measuredWidth2 + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                    iK = k() + iK;
                }
                iK++;
                virtualChildCount2 = virtualChildCount2;
                i23 = i7;
                z2 = z2;
            }
            i7 = i23;
            iK++;
            virtualChildCount2 = virtualChildCount2;
            i23 = i7;
            z2 = z2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:147:0x0306  */
    /* JADX WARN: Code duplicated, block: B:153:0x0314  */
    /* JADX WARN: Code duplicated, block: B:213:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:214:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:217:0x04df  */
    /* JADX WARN: Code duplicated, block: B:218:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:221:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:222:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:224:0x0512  */
    /* JADX WARN: Code duplicated, block: B:230:0x0526  */
    /* JADX WARN: Code duplicated, block: B:239:0x0569  */
    /* JADX WARN: Code duplicated, block: B:245:0x0579  */
    /* JADX WARN: Code duplicated, block: B:248:0x0581 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:249:0x0583  */
    /* JADX WARN: Code duplicated, block: B:251:0x058c  */
    /* JADX WARN: Code duplicated, block: B:253:0x0590  */
    /* JADX WARN: Code duplicated, block: B:280:0x0627  */
    /* JADX WARN: Code duplicated, block: B:282:0x062d  */
    /* JADX WARN: Code duplicated, block: B:283:0x0637  */
    /* JADX WARN: Code duplicated, block: B:285:0x063f  */
    /* JADX WARN: Code duplicated, block: B:286:0x0645  */
    /* JADX WARN: Code duplicated, block: B:288:0x064f  */
    /* JADX WARN: Code duplicated, block: B:289:0x065c  */
    /* JADX WARN: Code duplicated, block: B:315:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:317:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:320:0x070a  */
    /* JADX WARN: Code duplicated, block: B:322:0x0710  */
    /* JADX WARN: Code duplicated, block: B:336:0x0762  */
    /* JADX WARN: Code duplicated, block: B:366:0x0814  */
    /* JADX WARN: Code duplicated, block: B:368:0x081f  */
    /* JADX WARN: Code duplicated, block: B:372:0x084a  */
    /* JADX WARN: Code duplicated, block: B:380:0x085c  */
    /* JADX WARN: Code duplicated, block: B:383:0x088e  */
    /* JADX WARN: Code duplicated, block: B:386:0x0893  */
    /* JADX WARN: Code duplicated, block: B:389:0x08b5  */
    /* JADX WARN: Code duplicated, block: B:391:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:393:0x08d0  */
    /* JADX WARN: Code duplicated, block: B:395:0x08dc  */
    /* JADX WARN: Code duplicated, block: B:396:0x08f1  */
    /* JADX WARN: Code duplicated, block: B:434:0x08f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:439:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        char c2;
        int i3;
        float f;
        int i4;
        int iCombineMeasuredStates;
        int i5;
        int i6;
        int i7;
        char c3;
        int i8;
        View childAt;
        int i9;
        int i10;
        int iMax;
        int i11;
        int baseline;
        int measuredWidth;
        int iMakeMeasureSpec;
        int i12;
        int i13;
        View childAt2;
        a aVar;
        int iK;
        View childAt3;
        a aVar2;
        int i14;
        int iMax2;
        float f2;
        int i15;
        int i16;
        int i17;
        int iMax3;
        int i18;
        int i19;
        boolean z;
        boolean z2;
        a aVar3;
        int measuredWidth2;
        int i20;
        boolean z3;
        int i21;
        boolean z4;
        int i22;
        int measuredHeight;
        boolean z5;
        int baseline2;
        int i23;
        int i24;
        boolean z6;
        boolean z7;
        int measuredHeight2;
        int i25;
        a aVar4;
        boolean z8;
        boolean z9;
        int i26;
        boolean z10;
        int iMax4;
        int i27 = -2;
        int i28 = Integer.MIN_VALUE;
        int i29 = 8;
        float f3 = 0.0f;
        int i30 = 1073741824;
        boolean z11 = true;
        if (this.f1017e == 1) {
            this.g = 0;
            int virtualChildCount = getVirtualChildCount();
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int i31 = this.f1015c;
            boolean z12 = this.i;
            int iK2 = 0;
            int iMax5 = 0;
            int iMax6 = 0;
            int iMax7 = 0;
            int i32 = 0;
            boolean z13 = false;
            int i33 = 0;
            boolean z14 = false;
            boolean z15 = true;
            float f4 = 0.0f;
            while (iK2 < virtualChildCount) {
                View childAt4 = getChildAt(iK2);
                if (childAt4 == null) {
                    this.g = p() + this.g;
                } else {
                    if (childAt4.getVisibility() == i29) {
                        iK2 += k();
                    } else {
                        if (n(iK2)) {
                            this.g += this.n;
                        }
                        a aVar5 = (a) childAt4.getLayoutParams();
                        float f5 = ((LinearLayout.LayoutParams) aVar5).weight;
                        f4 += f5;
                        if (mode2 == i30 && ((LinearLayout.LayoutParams) aVar5).height == 0 && f5 > f3) {
                            int i34 = this.g;
                            this.g = Math.max(i34, ((LinearLayout.LayoutParams) aVar5).topMargin + i34 + ((LinearLayout.LayoutParams) aVar5).bottomMargin);
                            i31 = i31;
                            aVar4 = aVar5;
                            z9 = true;
                            z8 = true;
                        } else {
                            if (((LinearLayout.LayoutParams) aVar5).height != 0 || f5 <= f3) {
                                i25 = i28;
                            } else {
                                ((LinearLayout.LayoutParams) aVar5).height = i27;
                                i25 = 0;
                            }
                            int i35 = f4 == f3 ? this.g : 0;
                            aVar4 = aVar5;
                            z8 = true;
                            o(childAt4, i, 0, i2, i35);
                            if (i25 != i28) {
                                ((LinearLayout.LayoutParams) aVar4).height = i25;
                            }
                            int measuredHeight3 = childAt4.getMeasuredHeight();
                            int i36 = this.g;
                            this.g = Math.max(i36, m() + i36 + measuredHeight3 + ((LinearLayout.LayoutParams) aVar4).topMargin + ((LinearLayout.LayoutParams) aVar4).bottomMargin);
                            int i37 = iMax6;
                            if (z12) {
                                iMax6 = Math.max(measuredHeight3, i37);
                            }
                            z9 = z13;
                        }
                        if (i31 >= 0 && i31 == iK2 + 1) {
                            this.f1016d = this.g;
                        }
                        if (iK2 < i31 && ((LinearLayout.LayoutParams) aVar4).weight > 0.0f) {
                            throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                        }
                        i26 = mode;
                        if (i26 == 1073741824 || ((LinearLayout.LayoutParams) aVar4).width != -1) {
                            z10 = false;
                        } else {
                            z10 = z8;
                            z14 = z10;
                        }
                        int i38 = ((LinearLayout.LayoutParams) aVar4).leftMargin + ((LinearLayout.LayoutParams) aVar4).rightMargin;
                        int measuredWidth3 = childAt4.getMeasuredWidth() + i38;
                        iMax4 = Math.max(i32, measuredWidth3);
                        int iCombineMeasuredStates2 = View.combineMeasuredStates(i33, childAt4.getMeasuredState());
                        boolean z16 = (z15 && ((LinearLayout.LayoutParams) aVar4).width == -1) ? z8 : false;
                        if (((LinearLayout.LayoutParams) aVar4).weight > 0.0f) {
                            if (!z10) {
                                i38 = measuredWidth3;
                            }
                            iMax5 = Math.max(iMax5, i38);
                        } else {
                            int i39 = iMax5;
                            if (!z10) {
                                i38 = measuredWidth3;
                            }
                            iMax7 = Math.max(iMax7, i38);
                            iMax5 = i39;
                        }
                        iK2 += k();
                        z13 = z9;
                        z15 = z16;
                        i33 = iCombineMeasuredStates2;
                    }
                    iK2++;
                    mode = i26;
                    i32 = iMax4;
                    i31 = i31;
                    z11 = z8;
                    mode2 = mode2;
                    virtualChildCount = virtualChildCount;
                    i27 = -2;
                    i28 = Integer.MIN_VALUE;
                    i29 = 8;
                    f3 = 0.0f;
                    i30 = 1073741824;
                }
                i31 = i31;
                mode2 = mode2;
                i26 = mode;
                virtualChildCount = virtualChildCount;
                z8 = z11;
                iMax4 = i32;
                iK2++;
                mode = i26;
                i32 = iMax4;
                i31 = i31;
                z11 = z8;
                mode2 = mode2;
                virtualChildCount = virtualChildCount;
                i27 = -2;
                i28 = Integer.MIN_VALUE;
                i29 = 8;
                f3 = 0.0f;
                i30 = 1073741824;
            }
            int i40 = mode2;
            int i41 = mode;
            int i42 = virtualChildCount;
            boolean z17 = z11;
            int i43 = iMax5;
            int i44 = iMax6;
            int iMax8 = iMax7;
            int iMax9 = i32;
            int iCombineMeasuredStates3 = i33;
            if (this.g > 0 && n(i42)) {
                this.g += this.n;
            }
            int i45 = i40;
            if (z12 && (i45 == Integer.MIN_VALUE || i45 == 0)) {
                this.g = 0;
                int iK3 = 0;
                while (iK3 < i42) {
                    View childAt5 = getChildAt(iK3);
                    if (childAt5 == null) {
                        this.g = p() + this.g;
                    } else if (childAt5.getVisibility() == 8) {
                        iK3 += k();
                    } else {
                        a aVar6 = (a) childAt5.getLayoutParams();
                        int i46 = this.g;
                        this.g = Math.max(i46, m() + i46 + i44 + ((LinearLayout.LayoutParams) aVar6).topMargin + ((LinearLayout.LayoutParams) aVar6).bottomMargin);
                    }
                    iK3++;
                }
            }
            int paddingBottom = getPaddingBottom() + getPaddingTop() + this.g;
            this.g = paddingBottom;
            int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, 0);
            int i47 = (16777215 & iResolveSizeAndState) - this.g;
            if (z13 || (i47 != 0 && f4 > 0.0f)) {
                float f6 = this.h;
                if (f6 > 0.0f) {
                    f4 = f6;
                }
                this.g = 0;
                int i48 = 0;
                while (i48 < i42) {
                    View childAt6 = getChildAt(i48);
                    if (childAt6.getVisibility() != 8) {
                        a aVar7 = (a) childAt6.getLayoutParams();
                        float f7 = ((LinearLayout.LayoutParams) aVar7).weight;
                        if (f7 > 0.0f) {
                            int i49 = (int) ((i47 * f7) / f4);
                            f4 -= f7;
                            int i50 = i47 - i49;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + ((LinearLayout.LayoutParams) aVar7).leftMargin + ((LinearLayout.LayoutParams) aVar7).rightMargin, ((LinearLayout.LayoutParams) aVar7).width);
                            if (((LinearLayout.LayoutParams) aVar7).height != 0 || i45 != 1073741824) {
                                measuredHeight2 = childAt6.getMeasuredHeight() + i49;
                                if (measuredHeight2 < 0) {
                                    measuredHeight2 = 0;
                                }
                            } else if (i49 > 0) {
                                measuredHeight2 = i49;
                            } else {
                                measuredHeight2 = 0;
                            }
                            childAt6.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
                            iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, childAt6.getMeasuredState() & (-256));
                            i47 = i50;
                        }
                        int i51 = ((LinearLayout.LayoutParams) aVar7).leftMargin + ((LinearLayout.LayoutParams) aVar7).rightMargin;
                        int measuredWidth4 = childAt6.getMeasuredWidth() + i51;
                        iMax9 = Math.max(iMax9, measuredWidth4);
                        if (i41 != 1073741824) {
                            i23 = i47;
                            i24 = -1;
                            z6 = ((LinearLayout.LayoutParams) aVar7).width == -1 ? z17 : false;
                            if (!z6) {
                                i51 = measuredWidth4;
                            }
                            iMax8 = Math.max(iMax8, i51);
                            if (z15 || ((LinearLayout.LayoutParams) aVar7).width != i24) {
                                z7 = false;
                            } else {
                                z7 = z17;
                            }
                            int i52 = this.g;
                            this.g = Math.max(i52, m() + childAt6.getMeasuredHeight() + i52 + ((LinearLayout.LayoutParams) aVar7).topMargin + ((LinearLayout.LayoutParams) aVar7).bottomMargin);
                            z15 = z7;
                            i47 = i23;
                        } else {
                            i23 = i47;
                            i24 = -1;
                        }
                        if (!z6) {
                            i51 = measuredWidth4;
                        }
                        iMax8 = Math.max(iMax8, i51);
                        if (z15) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        int i53 = this.g;
                        this.g = Math.max(i53, m() + childAt6.getMeasuredHeight() + i53 + ((LinearLayout.LayoutParams) aVar7).topMargin + ((LinearLayout.LayoutParams) aVar7).bottomMargin);
                        z15 = z7;
                        i47 = i23;
                    }
                    i48++;
                    i45 = i45;
                }
                this.g = getPaddingBottom() + getPaddingTop() + this.g;
            } else {
                iMax8 = Math.max(iMax8, i43);
                if (z12 && i45 != 1073741824) {
                    for (int i54 = 0; i54 < i42; i54++) {
                        View childAt7 = getChildAt(i54);
                        if (childAt7 != null && childAt7.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) childAt7.getLayoutParams())).weight > 0.0f) {
                            childAt7.measure(View.MeasureSpec.makeMeasureSpec(childAt7.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i44, 1073741824));
                        }
                    }
                }
            }
            int i55 = iMax9;
            if (z15 || i41 == 1073741824) {
                iMax8 = i55;
            }
            setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax8, getSuggestedMinimumWidth()), i, iCombineMeasuredStates3), iResolveSizeAndState);
            if (z14) {
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
                for (int i56 = 0; i56 < i42; i56++) {
                    View childAt8 = getChildAt(i56);
                    if (childAt8.getVisibility() != 8) {
                        a aVar8 = (a) childAt8.getLayoutParams();
                        if (((LinearLayout.LayoutParams) aVar8).width == -1) {
                            int i57 = ((LinearLayout.LayoutParams) aVar8).height;
                            ((LinearLayout.LayoutParams) aVar8).height = childAt8.getMeasuredHeight();
                            measureChildWithMargins(childAt8, iMakeMeasureSpec2, 0, i2, 0);
                            ((LinearLayout.LayoutParams) aVar8).height = i57;
                        }
                    }
                }
                return;
            }
            return;
        }
        this.g = 0;
        int virtualChildCount2 = getVirtualChildCount();
        int mode3 = View.MeasureSpec.getMode(i);
        int mode4 = View.MeasureSpec.getMode(i2);
        if (this.j == null || this.k == null) {
            this.j = new int[4];
            this.k = new int[4];
        }
        int[] iArr = this.j;
        int[] iArr2 = this.k;
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        boolean z18 = this.f1014b;
        boolean z19 = this.i;
        boolean z20 = mode3 == 1073741824;
        boolean z21 = true;
        int iMax10 = 0;
        float f8 = 0.0f;
        int i58 = 0;
        int iK4 = 0;
        int iMax11 = 0;
        int i59 = 0;
        int iMax12 = 0;
        boolean z22 = false;
        boolean z23 = false;
        while (iK4 < virtualChildCount2) {
            View childAt9 = getChildAt(iK4);
            if (childAt9 == null) {
                this.g = p() + this.g;
                z = z19;
                z2 = z18;
            } else {
                int i60 = iMax10;
                int i61 = i58;
                if (childAt9.getVisibility() == 8) {
                    iK4 += k();
                    z2 = z18;
                    iMax10 = i60;
                    i58 = i61;
                    z = z19;
                } else {
                    if (n(iK4)) {
                        this.g += this.m;
                    }
                    a aVar9 = (a) childAt9.getLayoutParams();
                    float f9 = ((LinearLayout.LayoutParams) aVar9).weight;
                    float f10 = f8 + f9;
                    if (mode3 == 1073741824 && ((LinearLayout.LayoutParams) aVar9).width == 0 && f9 > 0.0f) {
                        if (z20) {
                            this.g = ((LinearLayout.LayoutParams) aVar9).leftMargin + ((LinearLayout.LayoutParams) aVar9).rightMargin + this.g;
                        } else {
                            int i62 = this.g;
                            this.g = Math.max(i62, ((LinearLayout.LayoutParams) aVar9).leftMargin + i62 + ((LinearLayout.LayoutParams) aVar9).rightMargin);
                        }
                        if (z18) {
                            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            childAt9.measure(iMakeMeasureSpec3, iMakeMeasureSpec3);
                            aVar3 = aVar9;
                            i17 = i60;
                            iMax3 = i61;
                            i19 = iK4;
                            z = z19;
                            z2 = z18;
                        } else {
                            aVar3 = aVar9;
                            i17 = i60;
                            iMax3 = i61;
                            i19 = iK4;
                            i21 = 1073741824;
                            z = z19;
                            z2 = z18;
                            z3 = true;
                        }
                        if (mode4 == i21 && ((LinearLayout.LayoutParams) aVar3).height == -1) {
                            z4 = true;
                            z23 = true;
                        } else {
                            z4 = false;
                        }
                        i22 = ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin;
                        measuredHeight = childAt9.getMeasuredHeight() + i22;
                        int iCombineMeasuredStates4 = View.combineMeasuredStates(i59, childAt9.getMeasuredState());
                        if (!z2 && (baseline2 = childAt9.getBaseline()) != -1) {
                            int i63 = ((LinearLayout.LayoutParams) aVar3).gravity;
                            if (i63 < 0) {
                                i63 = this.f;
                            }
                            int i64 = (((i63 & 112) >> 4) & (-2)) >> 1;
                            iArr[i64] = Math.max(iArr[i64], baseline2);
                            iArr2[i64] = Math.max(iArr2[i64], measuredHeight - baseline2);
                        }
                        int iMax13 = Math.max(iMax12, measuredHeight);
                        if (z21 || ((LinearLayout.LayoutParams) aVar3).height != -1) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        if (((LinearLayout.LayoutParams) aVar3).weight > 0.0f) {
                            if (z4) {
                                measuredHeight = i22;
                            }
                            iMax10 = Math.max(i17, measuredHeight);
                        } else {
                            int i65 = i17;
                            if (z4) {
                                measuredHeight = i22;
                            }
                            iMax3 = Math.max(iMax3, measuredHeight);
                            iMax10 = i65;
                        }
                        iK4 = k() + i19;
                        iMax12 = iMax13;
                        i59 = iCombineMeasuredStates4;
                        z22 = z3;
                        z21 = z5;
                        f8 = f10;
                        i58 = iMax3;
                    } else {
                        int i66 = iK4;
                        if (((LinearLayout.LayoutParams) aVar9).width == 0) {
                            f2 = 0.0f;
                            if (f9 > 0.0f) {
                                ((LinearLayout.LayoutParams) aVar9).width = -2;
                                i15 = 0;
                            }
                            if (f10 == f2) {
                                i16 = this.g;
                            } else {
                                i16 = 0;
                            }
                            i17 = i60;
                            iMax3 = i61;
                            i18 = i15;
                            i19 = i66;
                            z = z19;
                            z2 = z18;
                            o(childAt9, i, i16, i2, 0);
                            if (i18 != Integer.MIN_VALUE) {
                                aVar3 = aVar9;
                                ((LinearLayout.LayoutParams) aVar3).width = i18;
                            } else {
                                aVar3 = aVar9;
                            }
                            measuredWidth2 = childAt9.getMeasuredWidth();
                            i20 = this.g;
                            if (z20) {
                                this.g = m() + ((LinearLayout.LayoutParams) aVar3).leftMargin + measuredWidth2 + ((LinearLayout.LayoutParams) aVar3).rightMargin + i20;
                            } else {
                                this.g = Math.max(i20, m() + i20 + measuredWidth2 + ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin);
                            }
                            if (z) {
                                iMax11 = Math.max(measuredWidth2, iMax11);
                            }
                        } else {
                            f2 = 0.0f;
                        }
                        i15 = Integer.MIN_VALUE;
                        if (f10 == f2) {
                            i16 = this.g;
                        } else {
                            i16 = 0;
                        }
                        i17 = i60;
                        iMax3 = i61;
                        i18 = i15;
                        i19 = i66;
                        z = z19;
                        z2 = z18;
                        o(childAt9, i, i16, i2, 0);
                        if (i18 != Integer.MIN_VALUE) {
                            aVar3 = aVar9;
                            ((LinearLayout.LayoutParams) aVar3).width = i18;
                        } else {
                            aVar3 = aVar9;
                        }
                        measuredWidth2 = childAt9.getMeasuredWidth();
                        i20 = this.g;
                        if (z20) {
                            this.g = m() + ((LinearLayout.LayoutParams) aVar3).leftMargin + measuredWidth2 + ((LinearLayout.LayoutParams) aVar3).rightMargin + i20;
                        } else {
                            this.g = Math.max(i20, m() + i20 + measuredWidth2 + ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin);
                        }
                        if (z) {
                            iMax11 = Math.max(measuredWidth2, iMax11);
                        }
                    }
                    z3 = z22;
                    i21 = 1073741824;
                    if (mode4 == i21) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    i22 = ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin;
                    measuredHeight = childAt9.getMeasuredHeight() + i22;
                    int iCombineMeasuredStates5 = View.combineMeasuredStates(i59, childAt9.getMeasuredState());
                    if (!z2) {
                    }
                    int iMax14 = Math.max(iMax12, measuredHeight);
                    if (z21) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    if (((LinearLayout.LayoutParams) aVar3).weight > 0.0f) {
                        if (z4) {
                            measuredHeight = i22;
                        }
                        iMax10 = Math.max(i17, measuredHeight);
                    } else {
                        int i67 = i17;
                        if (z4) {
                            measuredHeight = i22;
                        }
                        iMax3 = Math.max(iMax3, measuredHeight);
                        iMax10 = i67;
                    }
                    iK4 = k() + i19;
                    iMax12 = iMax14;
                    i59 = iCombineMeasuredStates5;
                    z22 = z3;
                    z21 = z5;
                    f8 = f10;
                    i58 = iMax3;
                }
            }
            iK4++;
            z19 = z;
            z18 = z2;
        }
        boolean z24 = z19;
        boolean z25 = z18;
        int i68 = i58;
        int i69 = iMax10;
        int iMax15 = i68;
        if (this.g > 0 && n(virtualChildCount2)) {
            this.g += this.m;
        }
        if (iArr[1] == -1 && iArr[0] == -1 && iArr[2] == -1) {
            c2 = 3;
            if (iArr[3] != -1) {
            }
            if (z24 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
                this.g = 0;
                iK = 0;
                while (iK < virtualChildCount2) {
                    childAt3 = getChildAt(iK);
                    if (childAt3 == null) {
                        this.g = p() + this.g;
                    } else if (childAt3.getVisibility() == 8) {
                        iK += k();
                    } else {
                        aVar2 = (a) childAt3.getLayoutParams();
                        i14 = this.g;
                        if (z20) {
                            iMax2 = m() + ((LinearLayout.LayoutParams) aVar2).leftMargin + iMax11 + ((LinearLayout.LayoutParams) aVar2).rightMargin + i14;
                        } else {
                            iMax2 = Math.max(i14, m() + i14 + iMax11 + ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin);
                        }
                        this.g = iMax2;
                    }
                    iK++;
                }
            }
            int paddingRight = getPaddingRight() + getPaddingLeft() + this.g;
            this.g = paddingRight;
            int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, 0);
            i3 = (16777215 & iResolveSizeAndState2) - this.g;
            if (!z22 || (i3 != 0 && f8 > 0.0f)) {
                f = this.h;
                if (f > 0.0f) {
                    f8 = f;
                }
                iArr[3] = -1;
                iArr[2] = -1;
                iArr[1] = -1;
                iArr[0] = -1;
                iArr2[3] = -1;
                iArr2[2] = -1;
                iArr2[1] = -1;
                iArr2[0] = -1;
                this.g = 0;
                i4 = i3;
                iCombineMeasuredStates = i59;
                int iMax16 = -1;
                i5 = 0;
                while (i5 < virtualChildCount2) {
                    childAt = getChildAt(i5);
                    if (childAt != null || childAt.getVisibility() == 8) {
                        i9 = i4;
                        virtualChildCount2 = virtualChildCount2;
                    } else {
                        a aVar10 = (a) childAt.getLayoutParams();
                        float f11 = ((LinearLayout.LayoutParams) aVar10).weight;
                        if (f11 > 0.0f) {
                            int i70 = (int) ((i4 * f11) / f8);
                            float f12 = f8 - f11;
                            int i71 = i4 - i70;
                            int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, getPaddingBottom() + getPaddingTop() + ((LinearLayout.LayoutParams) aVar10).topMargin + ((LinearLayout.LayoutParams) aVar10).bottomMargin, ((LinearLayout.LayoutParams) aVar10).height);
                            if (((LinearLayout.LayoutParams) aVar10).width != 0 || mode3 != 1073741824) {
                                measuredWidth = childAt.getMeasuredWidth() + i70;
                                if (measuredWidth < 0) {
                                    measuredWidth = 0;
                                }
                            } else if (i70 > 0) {
                                measuredWidth = i70;
                            } else {
                                measuredWidth = 0;
                            }
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), childMeasureSpec2);
                            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState() & (-16777216));
                            f8 = f12;
                            i10 = i71;
                        } else {
                            i10 = i4;
                        }
                        if (z20) {
                            iMax = m() + childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) aVar10).leftMargin + ((LinearLayout.LayoutParams) aVar10).rightMargin + this.g;
                        } else {
                            int i72 = this.g;
                            iMax = Math.max(i72, m() + childAt.getMeasuredWidth() + i72 + ((LinearLayout.LayoutParams) aVar10).leftMargin + ((LinearLayout.LayoutParams) aVar10).rightMargin);
                        }
                        this.g = iMax;
                        boolean z26 = mode4 != 1073741824 && ((LinearLayout.LayoutParams) aVar10).height == -1;
                        int i73 = ((LinearLayout.LayoutParams) aVar10).topMargin + ((LinearLayout.LayoutParams) aVar10).bottomMargin;
                        int measuredHeight4 = childAt.getMeasuredHeight() + i73;
                        iMax16 = Math.max(iMax16, measuredHeight4);
                        if (!z26) {
                            i73 = measuredHeight4;
                        }
                        iMax15 = Math.max(iMax15, i73);
                        if (z21) {
                            i11 = -1;
                            boolean z27 = ((LinearLayout.LayoutParams) aVar10).height == -1;
                            if (!z25 && (baseline = childAt.getBaseline()) != i11) {
                                int i74 = ((LinearLayout.LayoutParams) aVar10).gravity;
                                if (i74 < 0) {
                                    i74 = this.f;
                                }
                                int i75 = (((i74 & 112) >> 4) & (-2)) >> 1;
                                iArr[i75] = Math.max(iArr[i75], baseline);
                                iArr2[i75] = Math.max(iArr2[i75], measuredHeight4 - baseline);
                            }
                            z21 = z27;
                            i9 = i10;
                            f8 = f8;
                        } else {
                            i11 = -1;
                        }
                        if (!z25) {
                        }
                        z21 = z27;
                        i9 = i10;
                        f8 = f8;
                    }
                    i5++;
                    i4 = i9;
                    virtualChildCount2 = virtualChildCount2;
                }
                i6 = i2;
                i7 = virtualChildCount2;
                this.g = getPaddingRight() + getPaddingLeft() + this.g;
                if (iArr[1] != -1 && iArr[0] == -1 && iArr[2] == -1) {
                    c3 = 3;
                    if (iArr[3] == -1) {
                        iMax12 = iMax16;
                    }
                    if (z21 || mode4 == 1073741824) {
                        iMax15 = iMax12;
                    }
                    setMeasuredDimension(((-16777216) & iCombineMeasuredStates) | iResolveSizeAndState2, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax15, getSuggestedMinimumHeight()), i6, iCombineMeasuredStates << 16));
                    if (z23) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
                        i13 = i7;
                        for (i12 = i8; i12 < i13; i12++) {
                            childAt2 = getChildAt(i12);
                            if (childAt2.getVisibility() != 8) {
                                aVar = (a) childAt2.getLayoutParams();
                                if (((LinearLayout.LayoutParams) aVar).height == -1) {
                                    int i76 = ((LinearLayout.LayoutParams) aVar).width;
                                    ((LinearLayout.LayoutParams) aVar).width = childAt2.getMeasuredWidth();
                                    measureChildWithMargins(childAt2, i, 0, iMakeMeasureSpec, 0);
                                    ((LinearLayout.LayoutParams) aVar).width = i76;
                                }
                            }
                        }
                    }
                }
                c3 = 3;
                i8 = 0;
                iMax12 = Math.max(iMax16, Math.max(iArr2[c3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
                if (z21) {
                    iMax15 = iMax12;
                } else {
                    iMax15 = iMax12;
                }
                setMeasuredDimension(((-16777216) & iCombineMeasuredStates) | iResolveSizeAndState2, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax15, getSuggestedMinimumHeight()), i6, iCombineMeasuredStates << 16));
                if (z23) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
                    i13 = i7;
                    while (i12 < i13) {
                        childAt2 = getChildAt(i12);
                        if (childAt2.getVisibility() != 8) {
                            aVar = (a) childAt2.getLayoutParams();
                            if (((LinearLayout.LayoutParams) aVar).height == -1) {
                                int i77 = ((LinearLayout.LayoutParams) aVar).width;
                                ((LinearLayout.LayoutParams) aVar).width = childAt2.getMeasuredWidth();
                                measureChildWithMargins(childAt2, i, 0, iMakeMeasureSpec, 0);
                                ((LinearLayout.LayoutParams) aVar).width = i77;
                            }
                        }
                    }
                }
            }
            iMax15 = Math.max(iMax15, i69);
            if (z24 && mode3 != 1073741824) {
                for (int i78 = 0; i78 < virtualChildCount2; i78++) {
                    View childAt10 = getChildAt(i78);
                    if (childAt10 != null && childAt10.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) childAt10.getLayoutParams())).weight > 0.0f) {
                        childAt10.measure(View.MeasureSpec.makeMeasureSpec(iMax11, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt10.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i6 = i2;
            i7 = virtualChildCount2;
            iCombineMeasuredStates = i59;
            i8 = 0;
            if (z21) {
                iMax15 = iMax12;
            } else {
                iMax15 = iMax12;
            }
            setMeasuredDimension(((-16777216) & iCombineMeasuredStates) | iResolveSizeAndState2, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax15, getSuggestedMinimumHeight()), i6, iCombineMeasuredStates << 16));
            if (z23) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
                i13 = i7;
                while (i12 < i13) {
                    childAt2 = getChildAt(i12);
                    if (childAt2.getVisibility() != 8) {
                        aVar = (a) childAt2.getLayoutParams();
                        if (((LinearLayout.LayoutParams) aVar).height == -1) {
                            int i79 = ((LinearLayout.LayoutParams) aVar).width;
                            ((LinearLayout.LayoutParams) aVar).width = childAt2.getMeasuredWidth();
                            measureChildWithMargins(childAt2, i, 0, iMakeMeasureSpec, 0);
                            ((LinearLayout.LayoutParams) aVar).width = i79;
                        }
                    }
                }
            }
        }
        c2 = 3;
        iMax12 = Math.max(iMax12, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c2], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
        if (z24) {
            this.g = 0;
            iK = 0;
            while (iK < virtualChildCount2) {
                childAt3 = getChildAt(iK);
                if (childAt3 == null) {
                    this.g = p() + this.g;
                } else if (childAt3.getVisibility() == 8) {
                    iK += k();
                } else {
                    aVar2 = (a) childAt3.getLayoutParams();
                    i14 = this.g;
                    if (z20) {
                        iMax2 = m() + ((LinearLayout.LayoutParams) aVar2).leftMargin + iMax11 + ((LinearLayout.LayoutParams) aVar2).rightMargin + i14;
                    } else {
                        iMax2 = Math.max(i14, m() + i14 + iMax11 + ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin);
                    }
                    this.g = iMax2;
                }
                iK++;
            }
        }
        int paddingRight2 = getPaddingRight() + getPaddingLeft() + this.g;
        this.g = paddingRight2;
        int iResolveSizeAndState3 = View.resolveSizeAndState(Math.max(paddingRight2, getSuggestedMinimumWidth()), i, 0);
        i3 = (16777215 & iResolveSizeAndState3) - this.g;
        if (z22) {
            f = this.h;
            if (f > 0.0f) {
                f8 = f;
            }
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            this.g = 0;
            i4 = i3;
            iCombineMeasuredStates = i59;
            int iMax17 = -1;
            i5 = 0;
            while (i5 < virtualChildCount2) {
                childAt = getChildAt(i5);
                if (childAt != null) {
                    i9 = i4;
                    virtualChildCount2 = virtualChildCount2;
                } else {
                    i9 = i4;
                    virtualChildCount2 = virtualChildCount2;
                }
                i5++;
                i4 = i9;
                virtualChildCount2 = virtualChildCount2;
            }
            i6 = i2;
            i7 = virtualChildCount2;
            this.g = getPaddingRight() + getPaddingLeft() + this.g;
            if (iArr[1] != -1) {
                c3 = 3;
            } else {
                c3 = 3;
            }
            i8 = 0;
            iMax12 = Math.max(iMax17, Math.max(iArr2[c3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
        } else {
            f = this.h;
            if (f > 0.0f) {
                f8 = f;
            }
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            this.g = 0;
            i4 = i3;
            iCombineMeasuredStates = i59;
            int iMax18 = -1;
            i5 = 0;
            while (i5 < virtualChildCount2) {
                childAt = getChildAt(i5);
                if (childAt != null) {
                    i9 = i4;
                    virtualChildCount2 = virtualChildCount2;
                } else {
                    i9 = i4;
                    virtualChildCount2 = virtualChildCount2;
                }
                i5++;
                i4 = i9;
                virtualChildCount2 = virtualChildCount2;
            }
            i6 = i2;
            i7 = virtualChildCount2;
            this.g = getPaddingRight() + getPaddingLeft() + this.g;
            if (iArr[1] != -1) {
                c3 = 3;
            } else {
                c3 = 3;
            }
            i8 = 0;
            iMax12 = Math.max(iMax18, Math.max(iArr2[c3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
        }
        if (z21) {
            iMax15 = iMax12;
        } else {
            iMax15 = iMax12;
        }
        setMeasuredDimension(((-16777216) & iCombineMeasuredStates) | iResolveSizeAndState3, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax15, getSuggestedMinimumHeight()), i6, iCombineMeasuredStates << 16));
        if (z23) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
            i13 = i7;
            while (i12 < i13) {
                childAt2 = getChildAt(i12);
                if (childAt2.getVisibility() != 8) {
                    aVar = (a) childAt2.getLayoutParams();
                    if (((LinearLayout.LayoutParams) aVar).height == -1) {
                        int i710 = ((LinearLayout.LayoutParams) aVar).width;
                        ((LinearLayout.LayoutParams) aVar).width = childAt2.getMeasuredWidth();
                        measureChildWithMargins(childAt2, i, 0, iMakeMeasureSpec, 0);
                        ((LinearLayout.LayoutParams) aVar).width = i710;
                    }
                }
            }
        }
    }

    public int p() {
        return 0;
    }

    public void setBaselineAligned(boolean z) {
        this.f1014b = z;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i >= 0 && i < getChildCount()) {
            this.f1015c = i;
            return;
        }
        StringBuilder sbJ = c.a.a.a.a.j("base aligned child index out of range (0, ");
        sbJ.append(getChildCount());
        sbJ.append(")");
        throw new IllegalArgumentException(sbJ.toString());
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.l) {
            return;
        }
        this.l = drawable;
        if (drawable != null) {
            this.m = drawable.getIntrinsicWidth();
            this.n = drawable.getIntrinsicHeight();
        } else {
            this.m = 0;
            this.n = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i) {
        this.p = i;
    }

    public void setGravity(int i) {
        if (this.f != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.f = i;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & 8388615;
        int i3 = this.f;
        if ((8388615 & i3) != i2) {
            this.f = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z) {
        this.i = z;
    }

    public void setOrientation(int i) {
        if (this.f1017e != i) {
            this.f1017e = i;
            requestLayout();
        }
    }

    public void setShowDividers(int i) {
        if (i != this.o) {
            requestLayout();
        }
        this.o = i;
    }

    public void setVerticalGravity(int i) {
        int i2 = i & 112;
        int i3 = this.f;
        if ((i3 & 112) != i2) {
            this.f = i2 | (i3 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f) {
        this.h = Math.max(0.0f, f);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
