package c.d.b.b.h;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import b.b.h.i.i;
import b.b.h.i.n;
import b.i.j.p;
import c.d.b.b.t.k;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class e extends ViewGroup implements n {
    public static final int[] B = {R.attr.state_checked};
    public static final int[] C = {-16842910};
    public b.b.h.i.g A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.w.n f10057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10060e;
    public final int f;
    public final int g;
    public final View.OnClickListener h;
    public final b.i.i.c<b> i;
    public final SparseArray<View.OnTouchListener> j;
    public boolean k;
    public int l;
    public b[] m;
    public int n;
    public int o;
    public ColorStateList p;
    public int q;
    public ColorStateList r;
    public final ColorStateList s;
    public int t;
    public int u;
    public Drawable v;
    public int w;
    public int[] x;
    public SparseArray<c.d.b.b.e.a> y;
    public f z;

    public e(Context context) {
        super(context, null);
        this.i = new b.i.i.e(5);
        this.j = new SparseArray<>(5);
        this.n = 0;
        this.o = 0;
        this.y = new SparseArray<>(5);
        Resources resources = getResources();
        this.f10058c = resources.getDimensionPixelSize(tech.maryandrew.mangacolorizer.R.dimen.design_bottom_navigation_item_max_width);
        this.f10059d = resources.getDimensionPixelSize(tech.maryandrew.mangacolorizer.R.dimen.design_bottom_navigation_item_min_width);
        this.f10060e = resources.getDimensionPixelSize(tech.maryandrew.mangacolorizer.R.dimen.design_bottom_navigation_active_item_max_width);
        this.f = resources.getDimensionPixelSize(tech.maryandrew.mangacolorizer.R.dimen.design_bottom_navigation_active_item_min_width);
        this.g = resources.getDimensionPixelSize(tech.maryandrew.mangacolorizer.R.dimen.design_bottom_navigation_height);
        this.s = c(R.attr.textColorSecondary);
        b.w.a aVar = new b.w.a();
        this.f10057b = aVar;
        aVar.L(0);
        aVar.J(115L);
        aVar.K(new b.n.a.a.b());
        aVar.H(new k());
        this.h = new d(this);
        this.x = new int[5];
        AtomicInteger atomicInteger = p.f1567a;
        setImportantForAccessibility(1);
    }

    private b getNewItem() {
        b bVarB = this.i.b();
        return bVarB == null ? new b(getContext()) : bVarB;
    }

    private void setBadgeIfNeeded(b bVar) {
        c.d.b.b.e.a aVar;
        int id = bVar.getId();
        if ((id != -1) && (aVar = this.y.get(id)) != null) {
            bVar.setBadge(aVar);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void a() {
        removeAllViews();
        b[] bVarArr = this.m;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                if (bVar != null) {
                    this.i.a(bVar);
                    ImageView imageView = bVar.h;
                    if (bVar.b()) {
                        if (imageView != null) {
                            bVar.setClipChildren(true);
                            bVar.setClipToPadding(true);
                            c.d.b.b.e.a aVar = bVar.q;
                            if (aVar != null) {
                                if (aVar.c() != null) {
                                    aVar.c().setForeground(null);
                                } else {
                                    imageView.getOverlay().remove(aVar);
                                }
                            }
                        }
                        bVar.q = null;
                    }
                }
            }
        }
        if (this.A.size() == 0) {
            this.n = 0;
            this.o = 0;
            this.m = null;
            return;
        }
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.A.size(); i++) {
            hashSet.add(Integer.valueOf(this.A.getItem(i).getItemId()));
        }
        for (int i2 = 0; i2 < this.y.size(); i2++) {
            int iKeyAt = this.y.keyAt(i2);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                this.y.delete(iKeyAt);
            }
        }
        this.m = new b[this.A.size()];
        boolean zD = d(this.l, this.A.l().size());
        for (int i3 = 0; i3 < this.A.size(); i3++) {
            this.z.f10063d = true;
            this.A.getItem(i3).setCheckable(true);
            this.z.f10063d = false;
            b newItem = getNewItem();
            this.m[i3] = newItem;
            newItem.setIconTintList(this.p);
            newItem.setIconSize(this.q);
            newItem.setTextColor(this.s);
            newItem.setTextAppearanceInactive(this.t);
            newItem.setTextAppearanceActive(this.u);
            newItem.setTextColor(this.r);
            Drawable drawable = this.v;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.w);
            }
            newItem.setShifting(zD);
            newItem.setLabelVisibilityMode(this.l);
            i iVar = (i) this.A.getItem(i3);
            newItem.d(iVar, 0);
            newItem.setItemPosition(i3);
            int i4 = iVar.f882a;
            newItem.setOnTouchListener(this.j.get(i4));
            newItem.setOnClickListener(this.h);
            int i5 = this.n;
            if (i5 != 0 && i4 == i5) {
                this.o = i3;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.A.size() - 1, this.o);
        this.o = iMin;
        this.A.getItem(iMin).setChecked(true);
    }

    @Override // b.b.h.i.n
    public void b(b.b.h.i.g gVar) {
        this.A = gVar;
    }

    public ColorStateList c(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        Context context = getContext();
        int i2 = typedValue.resourceId;
        ThreadLocal<TypedValue> threadLocal = b.b.d.a.a.f776a;
        ColorStateList colorStateList = context.getColorStateList(i2);
        if (!getContext().getTheme().resolveAttribute(tech.maryandrew.mangacolorizer.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i3 = typedValue.data;
        int defaultColor = colorStateList.getDefaultColor();
        int[] iArr = C;
        return new ColorStateList(new int[][]{iArr, B, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateList.getColorForState(iArr, defaultColor), i3, defaultColor});
    }

    public final boolean d(int i, int i2) {
        if (i == -1) {
            if (i2 > 3) {
                return true;
            }
        } else if (i == 0) {
            return true;
        }
        return false;
    }

    public SparseArray<c.d.b.b.e.a> getBadgeDrawables() {
        return this.y;
    }

    public ColorStateList getIconTintList() {
        return this.p;
    }

    public Drawable getItemBackground() {
        b[] bVarArr = this.m;
        return (bVarArr == null || bVarArr.length <= 0) ? this.v : bVarArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.w;
    }

    public int getItemIconSize() {
        return this.q;
    }

    public int getItemTextAppearanceActive() {
        return this.u;
    }

    public int getItemTextAppearanceInactive() {
        return this.t;
    }

    public ColorStateList getItemTextColor() {
        return this.r;
    }

    public int getLabelVisibilityMode() {
        return this.l;
    }

    public int getSelectedItemId() {
        return this.n;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) b.i.j.b0.b.C0030b.a(1, this.A.l().size(), false, 1).f1529a);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int measuredWidth = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                AtomicInteger atomicInteger = p.f1567a;
                if (getLayoutDirection() == 1) {
                    int i8 = i5 - measuredWidth;
                    childAt.layout(i8 - childAt.getMeasuredWidth(), 0, i8, i6);
                } else {
                    childAt.layout(measuredWidth, 0, childAt.getMeasuredWidth() + measuredWidth, i6);
                }
                measuredWidth += childAt.getMeasuredWidth();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = this.A.l().size();
        int childCount = getChildCount();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.g, 1073741824);
        if (d(this.l, size2) && this.k) {
            View childAt = getChildAt(this.o);
            int iMax = this.f;
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(this.f10060e, Integer.MIN_VALUE), iMakeMeasureSpec);
                iMax = Math.max(iMax, childAt.getMeasuredWidth());
            }
            int i3 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int iMin = Math.min(size - (this.f10059d * i3), Math.min(iMax, this.f10060e));
            int i4 = size - iMin;
            int iMin2 = Math.min(i4 / (i3 == 0 ? 1 : i3), this.f10058c);
            int i5 = i4 - (i3 * iMin2);
            int i6 = 0;
            while (i6 < childCount) {
                if (getChildAt(i6).getVisibility() != 8) {
                    int[] iArr = this.x;
                    iArr[i6] = i6 == this.o ? iMin : iMin2;
                    if (i5 > 0) {
                        iArr[i6] = iArr[i6] + 1;
                        i5--;
                    }
                } else {
                    this.x[i6] = 0;
                }
                i6++;
            }
        } else {
            int iMin3 = Math.min(size / (size2 == 0 ? 1 : size2), this.f10060e);
            int i7 = size - (size2 * iMin3);
            for (int i8 = 0; i8 < childCount; i8++) {
                if (getChildAt(i8).getVisibility() != 8) {
                    int[] iArr2 = this.x;
                    iArr2[i8] = iMin3;
                    if (i7 > 0) {
                        iArr2[i8] = iArr2[i8] + 1;
                        i7--;
                    }
                } else {
                    this.x[i8] = 0;
                }
            }
        }
        int measuredWidth = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt2 = getChildAt(i9);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(this.x[i9], 1073741824), iMakeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                measuredWidth += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(measuredWidth, View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), 0), View.resolveSizeAndState(this.g, iMakeMeasureSpec, 0));
    }

    public void setBadgeDrawables(SparseArray<c.d.b.b.e.a> sparseArray) {
        this.y = sparseArray;
        b[] bVarArr = this.m;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setBadge(sparseArray.get(bVar.getId()));
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.p = colorStateList;
        b[] bVarArr = this.m;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.v = drawable;
        b[] bVarArr = this.m;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i) {
        this.w = i;
        b[] bVarArr = this.m;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setItemBackground(i);
            }
        }
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
        this.k = z;
    }

    public void setItemIconSize(int i) {
        this.q = i;
        b[] bVarArr = this.m;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setIconSize(i);
            }
        }
    }

    public void setItemTextAppearanceActive(int i) {
        this.u = i;
        b[] bVarArr = this.m;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setTextAppearanceActive(i);
                ColorStateList colorStateList = this.r;
                if (colorStateList != null) {
                    bVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(int i) {
        this.t = i;
        b[] bVarArr = this.m;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setTextAppearanceInactive(i);
                ColorStateList colorStateList = this.r;
                if (colorStateList != null) {
                    bVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.r = colorStateList;
        b[] bVarArr = this.m;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                bVar.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i) {
        this.l = i;
    }

    public void setPresenter(f fVar) {
        this.z = fVar;
    }
}
