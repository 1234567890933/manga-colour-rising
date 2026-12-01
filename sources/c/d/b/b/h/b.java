package c.d.b.b.h;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import b.b.h.i.i;
import b.b.h.i.n;
import b.i.j.o;
import b.i.j.p;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class b extends FrameLayout implements n.a {
    public static final int[] r = {R.attr.state_checked};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f10054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10055e;
    public int f;
    public boolean g;
    public ImageView h;
    public final ViewGroup i;
    public final TextView j;
    public final TextView k;
    public int l;
    public i m;
    public ColorStateList n;
    public Drawable o;
    public Drawable p;
    public c.d.b.b.e.a q;

    public b(Context context) {
        super(context, null, 0);
        this.l = -1;
        Resources resources = getResources();
        LayoutInflater.from(context).inflate(tech.maryandrew.mangacolorizer.R.layout.design_bottom_navigation_item, (ViewGroup) this, true);
        setBackgroundResource(tech.maryandrew.mangacolorizer.R.drawable.design_bottom_navigation_item_background);
        this.f10052b = resources.getDimensionPixelSize(tech.maryandrew.mangacolorizer.R.dimen.design_bottom_navigation_margin);
        this.h = (ImageView) findViewById(tech.maryandrew.mangacolorizer.R.id.icon);
        ViewGroup viewGroup = (ViewGroup) findViewById(tech.maryandrew.mangacolorizer.R.id.labelGroup);
        this.i = viewGroup;
        TextView textView = (TextView) findViewById(tech.maryandrew.mangacolorizer.R.id.smallLabel);
        this.j = textView;
        TextView textView2 = (TextView) findViewById(tech.maryandrew.mangacolorizer.R.id.largeLabel);
        this.k = textView2;
        viewGroup.setTag(tech.maryandrew.mangacolorizer.R.id.mtrl_view_tag_bottom_padding, Integer.valueOf(viewGroup.getPaddingBottom()));
        AtomicInteger atomicInteger = p.f1567a;
        textView.setImportantForAccessibility(2);
        textView2.setImportantForAccessibility(2);
        setFocusable(true);
        a(textView.getTextSize(), textView2.getTextSize());
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new a(this));
        }
    }

    public static void c(View view, int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        layoutParams.gravity = i2;
        view.setLayoutParams(layoutParams);
    }

    public static void e(View view, float f, float f2, int i) {
        view.setScaleX(f);
        view.setScaleY(f2);
        view.setVisibility(i);
    }

    public static void f(View view, int i) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i = 0;
        for (int i2 = 0; i2 < iIndexOfChild; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if ((childAt instanceof b) && childAt.getVisibility() == 0) {
                i++;
            }
        }
        return i;
    }

    public final void a(float f, float f2) {
        this.f10053c = f - f2;
        this.f10054d = (f2 * 1.0f) / f;
        this.f10055e = (f * 1.0f) / f2;
    }

    public final boolean b() {
        return this.q != null;
    }

    @Override // b.b.h.i.n.a
    public void d(i iVar, int i) {
        this.m = iVar;
        setCheckable(iVar.isCheckable());
        setChecked(iVar.isChecked());
        setEnabled(iVar.isEnabled());
        setIcon(iVar.getIcon());
        setTitle(iVar.f886e);
        setId(iVar.f882a);
        if (!TextUtils.isEmpty(iVar.q)) {
            setContentDescription(iVar.q);
        }
        b.b.a.c(this, !TextUtils.isEmpty(iVar.r) ? iVar.r : iVar.f886e);
        setVisibility(iVar.isVisible() ? 0 : 8);
    }

    public c.d.b.b.e.a getBadge() {
        return this.q;
    }

    @Override // b.b.h.i.n.a
    public i getItemData() {
        return this.m;
    }

    public int getItemPosition() {
        return this.l;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        i iVar = this.m;
        if (iVar != null && iVar.isCheckable() && this.m.isChecked()) {
            FrameLayout.mergeDrawableStates(iArrOnCreateDrawableState, r);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        Context context;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        c.d.b.b.e.a aVar = this.q;
        if (aVar != null && aVar.isVisible()) {
            i iVar = this.m;
            CharSequence charSequence = iVar.f886e;
            if (!TextUtils.isEmpty(iVar.q)) {
                charSequence = this.m.q;
            }
            StringBuilder sb = new StringBuilder();
            sb.append((Object) charSequence);
            sb.append(", ");
            c.d.b.b.e.a aVar2 = this.q;
            Object quantityString = null;
            if (aVar2.isVisible()) {
                if (!aVar2.e()) {
                    quantityString = aVar2.i.g;
                } else if (aVar2.i.h > 0 && (context = aVar2.f10019b.get()) != null) {
                    int iD = aVar2.d();
                    int i = aVar2.l;
                    quantityString = iD <= i ? context.getResources().getQuantityString(aVar2.i.h, aVar2.d(), Integer.valueOf(aVar2.d())) : context.getString(aVar2.i.i, Integer.valueOf(i));
                }
            }
            sb.append(quantityString);
            accessibilityNodeInfo.setContentDescription(sb.toString());
        }
        accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) b.i.j.b0.b.c.a(0, 1, getItemVisiblePosition(), 1, false, isSelected()).f1530a);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) b.i.j.b0.b.a.f1524e.f1525a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(tech.maryandrew.mangacolorizer.R.string.item_view_role_description));
    }

    public void setBadge(c.d.b.b.e.a aVar) {
        this.q = aVar;
        ImageView imageView = this.h;
        if (imageView == null || !b() || imageView == null) {
            return;
        }
        setClipChildren(false);
        setClipToPadding(false);
        c.d.b.b.e.a aVar2 = this.q;
        Rect rect = new Rect();
        imageView.getDrawingRect(rect);
        aVar2.setBounds(rect);
        aVar2.f(imageView, null);
        if (aVar2.c() != null) {
            aVar2.c().setForeground(aVar2);
        } else {
            imageView.getOverlay().add(aVar2);
        }
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x006a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0083  */
    /* JADX WARN: Code duplicated, block: B:16:0x009d A[PHI: r0 r1
      0x009d: PHI (r0v12 android.widget.ImageView) = (r0v7 android.widget.ImageView), (r0v21 android.widget.ImageView) binds: [B:22:0x00d0, B:15:0x009b] A[DONT_GENERATE, DONT_INLINE]
      0x009d: PHI (r1v16 int) = (r1v14 int), (r1v27 int) binds: [B:22:0x00d0, B:15:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x00b5 A[PHI: r0 r1
      0x00b5: PHI (r0v8 android.widget.ImageView) = (r0v7 android.widget.ImageView), (r0v21 android.widget.ImageView) binds: [B:22:0x00d0, B:15:0x009b] A[DONT_GENERATE, DONT_INLINE]
      0x00b5: PHI (r1v15 int) = (r1v14 int), (r1v27 int) binds: [B:22:0x00d0, B:15:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    public void setChecked(boolean z) {
        ImageView imageView;
        int i;
        TextView textView = this.k;
        textView.setPivotX(textView.getWidth() / 2);
        TextView textView2 = this.k;
        textView2.setPivotY(textView2.getBaseline());
        TextView textView3 = this.j;
        textView3.setPivotX(textView3.getWidth() / 2);
        TextView textView4 = this.j;
        textView4.setPivotY(textView4.getBaseline());
        int i2 = this.f;
        if (i2 != -1) {
            if (i2 == 0) {
                imageView = this.h;
                i = this.f10052b;
                if (z) {
                    c(imageView, i, 49);
                    ViewGroup viewGroup = this.i;
                    f(viewGroup, ((Integer) viewGroup.getTag(tech.maryandrew.mangacolorizer.R.id.mtrl_view_tag_bottom_padding)).intValue());
                    this.k.setVisibility(0);
                } else {
                    c(imageView, i, 17);
                    f(this.i, 0);
                    this.k.setVisibility(4);
                }
                this.j.setVisibility(4);
            } else if (i2 == 1) {
                ViewGroup viewGroup2 = this.i;
                f(viewGroup2, ((Integer) viewGroup2.getTag(tech.maryandrew.mangacolorizer.R.id.mtrl_view_tag_bottom_padding)).intValue());
                if (z) {
                    c(this.h, (int) (this.f10052b + this.f10053c), 49);
                    e(this.k, 1.0f, 1.0f, 0);
                    TextView textView5 = this.j;
                    float f = this.f10054d;
                    e(textView5, f, f, 4);
                } else {
                    c(this.h, this.f10052b, 49);
                    TextView textView6 = this.k;
                    float f2 = this.f10055e;
                    e(textView6, f2, f2, 4);
                    e(this.j, 1.0f, 1.0f, 0);
                }
            } else if (i2 == 2) {
                c(this.h, this.f10052b, 17);
                this.k.setVisibility(8);
                this.j.setVisibility(8);
            }
        } else if (this.g) {
            imageView = this.h;
            i = this.f10052b;
            if (z) {
                c(imageView, i, 49);
                ViewGroup viewGroup3 = this.i;
                f(viewGroup3, ((Integer) viewGroup3.getTag(tech.maryandrew.mangacolorizer.R.id.mtrl_view_tag_bottom_padding)).intValue());
                this.k.setVisibility(0);
            } else {
                c(imageView, i, 17);
                f(this.i, 0);
                this.k.setVisibility(4);
            }
            this.j.setVisibility(4);
        } else {
            ViewGroup viewGroup4 = this.i;
            f(viewGroup4, ((Integer) viewGroup4.getTag(tech.maryandrew.mangacolorizer.R.id.mtrl_view_tag_bottom_padding)).intValue());
            if (z) {
                c(this.h, (int) (this.f10052b + this.f10053c), 49);
                e(this.k, 1.0f, 1.0f, 0);
                TextView textView7 = this.j;
                float f3 = this.f10054d;
                e(textView7, f3, f3, 4);
            } else {
                c(this.h, this.f10052b, 49);
                TextView textView8 = this.k;
                float f4 = this.f10055e;
                e(textView8, f4, f4, 4);
                e(this.j, 1.0f, 1.0f, 0);
            }
        }
        refreshDrawableState();
        setSelected(z);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        int i = Build.VERSION.SDK_INT;
        super.setEnabled(z);
        this.j.setEnabled(z);
        this.k.setEnabled(z);
        this.h.setEnabled(z);
        if (!z) {
            AtomicInteger atomicInteger = p.f1567a;
            if (i >= 24) {
                setPointerIcon(null);
                return;
            }
            return;
        }
        o oVar = i >= 24 ? new o(PointerIcon.getSystemIcon(getContext(), 1002)) : new o(null);
        AtomicInteger atomicInteger2 = p.f1567a;
        if (i >= 24) {
            setPointerIcon((PointerIcon) oVar.f1566a);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.o) {
            return;
        }
        this.o = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = drawable.mutate();
            this.p = drawable;
            ColorStateList colorStateList = this.n;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }
        this.h.setImageDrawable(drawable);
    }

    public void setIconSize(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        this.h.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.n = colorStateList;
        if (this.m == null || (drawable = this.p) == null) {
            return;
        }
        drawable.setTintList(colorStateList);
        this.p.invalidateSelf();
    }

    public void setItemBackground(int i) {
        Drawable drawableB;
        if (i == 0) {
            drawableB = null;
        } else {
            Context context = getContext();
            Object obj = b.i.c.a.f1379a;
            drawableB = b.i.c.a.c.b(context, i);
        }
        setItemBackground(drawableB);
    }

    public void setItemPosition(int i) {
        this.l = i;
    }

    public void setLabelVisibilityMode(int i) {
        if (this.f != i) {
            this.f = i;
            i iVar = this.m;
            if (iVar != null) {
                setChecked(iVar.isChecked());
            }
        }
    }

    public void setShifting(boolean z) {
        if (this.g != z) {
            this.g = z;
            i iVar = this.m;
            if (iVar != null) {
                setChecked(iVar.isChecked());
            }
        }
    }

    public void setTextAppearanceActive(int i) {
        this.k.setTextAppearance(i);
        a(this.j.getTextSize(), this.k.getTextSize());
    }

    public void setTextAppearanceInactive(int i) {
        this.j.setTextAppearance(i);
        a(this.j.getTextSize(), this.k.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.j.setTextColor(colorStateList);
            this.k.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.j.setText(charSequence);
        this.k.setText(charSequence);
        i iVar = this.m;
        if (iVar == null || TextUtils.isEmpty(iVar.q)) {
            setContentDescription(charSequence);
        }
        i iVar2 = this.m;
        if (iVar2 != null && !TextUtils.isEmpty(iVar2.r)) {
            charSequence = this.m.r;
        }
        b.b.a.c(this, charSequence);
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        AtomicInteger atomicInteger = p.f1567a;
        setBackground(drawable);
    }
}
