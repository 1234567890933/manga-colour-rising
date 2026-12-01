package b.b.i;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public final class p0 {
    public static p0 i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakHashMap<Context, b.f.i<ColorStateList>> f1037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b.f.h<String, e> f1038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b.f.i<String> f1039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakHashMap<Context, b.f.e<WeakReference<Drawable.ConstantState>>> f1040d = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TypedValue f1041e;
    public boolean f;
    public f g;
    public static final PorterDuff.Mode h = PorterDuff.Mode.SRC_IN;
    public static final c j = new c(6);

    public static class a implements e {
        @Override // b.b.i.p0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return b.b.e.a.a.g(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e2) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e2);
                return null;
            }
        }
    }

    public static class b implements e {
        @Override // b.b.i.p0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                Resources resources = context.getResources();
                b.x.a.a.b bVar = new b.x.a.a.b(context, null, null);
                bVar.inflate(resources, xmlPullParser, attributeSet, theme);
                return bVar;
            } catch (Exception e2) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e2);
                return null;
            }
        }
    }

    public static class c extends b.f.f<Integer, PorterDuffColorFilter> {
        public c(int i) {
            super(i);
        }
    }

    public static class d implements e {
        @Override // b.b.i.p0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute == null) {
                return null;
            }
            try {
                Drawable drawable = (Drawable) d.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                drawable.inflate(context.getResources(), xmlPullParser, attributeSet, theme);
                return drawable;
            } catch (Exception e2) {
                Log.e("DrawableDelegate", "Exception while inflating <drawable>", e2);
                return null;
            }
        }
    }

    public interface e {
        Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    public interface f {
    }

    public static class g implements e {
        @Override // b.b.i.p0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return b.x.a.a.f.a(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e2) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e2);
                return null;
            }
        }
    }

    public static synchronized p0 d() {
        if (i == null) {
            p0 p0Var = new p0();
            i = p0Var;
            j(p0Var);
        }
        return i;
    }

    public static synchronized PorterDuffColorFilter h(int i2, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterA;
        c cVar = j;
        Objects.requireNonNull(cVar);
        int i3 = (i2 + 31) * 31;
        porterDuffColorFilterA = cVar.a(Integer.valueOf(mode.hashCode() + i3));
        if (porterDuffColorFilterA == null) {
            porterDuffColorFilterA = new PorterDuffColorFilter(i2, mode);
            Objects.requireNonNull(cVar);
            cVar.b(Integer.valueOf(mode.hashCode() + i3), porterDuffColorFilterA);
        }
        return porterDuffColorFilterA;
    }

    public static void j(p0 p0Var) {
        if (Build.VERSION.SDK_INT < 24) {
            p0Var.a("vector", new g());
            p0Var.a("animated-vector", new b());
            p0Var.a("animated-selector", new a());
            p0Var.a("drawable", new d());
        }
    }

    public final void a(String str, e eVar) {
        if (this.f1038b == null) {
            this.f1038b = new b.f.h<>();
        }
        this.f1038b.put(str, eVar);
    }

    public final synchronized boolean b(Context context, long j2, Drawable drawable) {
        boolean z;
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            b.f.e<WeakReference<Drawable.ConstantState>> eVar = this.f1040d.get(context);
            if (eVar == null) {
                eVar = new b.f.e<>();
                this.f1040d.put(context, eVar);
            }
            eVar.g(j2, new WeakReference<>(constantState));
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    public final Drawable c(Context context, int i2) {
        int i3;
        if (this.f1041e == null) {
            this.f1041e = new TypedValue();
        }
        TypedValue typedValue = this.f1041e;
        context.getResources().getValue(i2, typedValue, true);
        long j2 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        Drawable drawableE = e(context, j2);
        if (drawableE != null) {
            return drawableE;
        }
        f fVar = this.g;
        LayerDrawable layerDrawableC = null;
        if (fVar != null) {
            j.a aVar = (j.a) fVar;
            if (i2 == R.drawable.abc_cab_background_top_material) {
                layerDrawableC = new LayerDrawable(new Drawable[]{f(context, R.drawable.abc_cab_background_internal_bg), f(context, 2131230744)});
            } else {
                if (i2 == R.drawable.abc_ratingbar_material) {
                    i3 = R.dimen.abc_star_big;
                } else if (i2 == R.drawable.abc_ratingbar_indicator_material) {
                    i3 = R.dimen.abc_star_medium;
                } else if (i2 == R.drawable.abc_ratingbar_small_material) {
                    i3 = R.dimen.abc_star_small;
                }
                layerDrawableC = aVar.c(this, context, i3);
            }
        }
        if (layerDrawableC != null) {
            layerDrawableC.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, j2, layerDrawableC);
        }
        return layerDrawableC;
    }

    public final synchronized Drawable e(Context context, long j2) {
        b.f.e<WeakReference<Drawable.ConstantState>> eVar = this.f1040d.get(context);
        if (eVar == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> weakReferenceF = eVar.f(j2, null);
        if (weakReferenceF != null) {
            Drawable.ConstantState constantState = weakReferenceF.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            int iB = b.f.d.b(eVar.f1155c, eVar.f1157e, j2);
            if (iB >= 0) {
                Object[] objArr = eVar.f1156d;
                Object obj = objArr[iB];
                Object obj2 = b.f.e.f;
                if (obj != obj2) {
                    objArr[iB] = obj2;
                    eVar.f1154b = true;
                }
            }
        }
        return null;
    }

    public synchronized Drawable f(Context context, int i2) {
        return g(context, i2, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        if (r0 != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized Drawable g(Context context, int i2, boolean z) {
        Drawable drawableK;
        if (!this.f) {
            boolean z2 = true;
            this.f = true;
            Drawable drawableF = f(context, R.drawable.abc_vector_test);
            if (drawableF != null) {
                if (!(drawableF instanceof b.x.a.a.f) && !"android.graphics.drawable.VectorDrawable".equals(drawableF.getClass().getName())) {
                    z2 = false;
                }
            }
            this.f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
        drawableK = k(context, i2);
        if (drawableK == null) {
            drawableK = c(context, i2);
        }
        if (drawableK == null) {
            Object obj = b.i.c.a.f1379a;
            drawableK = b.i.c.a.c.b(context, i2);
        }
        if (drawableK != null) {
            drawableK = l(context, i2, z, drawableK);
        }
        if (drawableK != null) {
            int[] iArr = g0.f978a;
        }
        return drawableK;
    }

    public synchronized ColorStateList i(Context context, int i2) {
        ColorStateList colorStateListD;
        b.f.i<ColorStateList> iVar;
        WeakHashMap<Context, b.f.i<ColorStateList>> weakHashMap = this.f1037a;
        colorStateListD = (weakHashMap == null || (iVar = weakHashMap.get(context)) == null) ? null : iVar.d(i2, null);
        if (colorStateListD == null) {
            f fVar = this.g;
            ColorStateList colorStateListD2 = fVar != null ? ((j.a) fVar).d(context, i2) : null;
            if (colorStateListD2 != null) {
                if (this.f1037a == null) {
                    this.f1037a = new WeakHashMap<>();
                }
                b.f.i<ColorStateList> iVar2 = this.f1037a.get(context);
                if (iVar2 == null) {
                    iVar2 = new b.f.i<>();
                    this.f1037a.put(context, iVar2);
                }
                iVar2.a(i2, colorStateListD2);
            }
            colorStateListD = colorStateListD2;
        }
        return colorStateListD;
    }

    public final Drawable k(Context context, int i2) {
        int next;
        b.f.h<String, e> hVar = this.f1038b;
        if (hVar == null || hVar.isEmpty()) {
            return null;
        }
        b.f.i<String> iVar = this.f1039c;
        if (iVar != null) {
            String strD = iVar.d(i2, null);
            if ("appcompat_skip_skip".equals(strD) || (strD != null && this.f1038b.getOrDefault(strD, null) == null)) {
                return null;
            }
        } else {
            this.f1039c = new b.f.i<>();
        }
        if (this.f1041e == null) {
            this.f1041e = new TypedValue();
        }
        TypedValue typedValue = this.f1041e;
        Resources resources = context.getResources();
        resources.getValue(i2, typedValue, true);
        long j2 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        Drawable drawableE = e(context, j2);
        if (drawableE != null) {
            return drawableE;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i2);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f1039c.a(i2, name);
                e eVar = this.f1038b.get(name);
                if (eVar != null) {
                    drawableE = eVar.a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableE != null) {
                    drawableE.setChangingConfigurations(typedValue.changingConfigurations);
                    b(context, j2, drawableE);
                }
            } catch (Exception e2) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e2);
            }
        }
        if (drawableE == null) {
            this.f1039c.a(i2, "appcompat_skip_skip");
        }
        return drawableE;
    }

    public final Drawable l(Context context, int i2, boolean z, Drawable drawable) {
        ColorStateList colorStateListI = i(context, i2);
        PorterDuff.Mode mode = null;
        if (colorStateListI != null) {
            if (g0.a(drawable)) {
                drawable = drawable.mutate();
            }
            drawable.setTintList(colorStateListI);
            f fVar = this.g;
            if (fVar != null) {
                if (i2 == R.drawable.abc_switch_thumb_material) {
                    mode = PorterDuff.Mode.MULTIPLY;
                }
            }
            if (mode == null) {
                return drawable;
            }
            drawable.setTintMode(mode);
            return drawable;
        }
        f fVar2 = this.g;
        if (fVar2 != null) {
            j.a aVar = (j.a) fVar2;
            Objects.requireNonNull(aVar);
            boolean z2 = true;
            if (i2 == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iC = v0.c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = j.f996b;
                aVar.e(drawableFindDrawableByLayerId, iC, mode2);
                aVar.e(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), v0.c(context, R.attr.colorControlNormal), mode2);
                aVar.e(layerDrawable.findDrawableByLayerId(android.R.id.progress), v0.c(context, R.attr.colorControlActivated), mode2);
            } else if (i2 == R.drawable.abc_ratingbar_material || i2 == R.drawable.abc_ratingbar_indicator_material || i2 == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iB = v0.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = j.f996b;
                aVar.e(drawableFindDrawableByLayerId2, iB, mode3);
                aVar.e(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), v0.c(context, R.attr.colorControlActivated), mode3);
                aVar.e(layerDrawable2.findDrawableByLayerId(android.R.id.progress), v0.c(context, R.attr.colorControlActivated), mode3);
            } else {
                z2 = false;
            }
            if (z2) {
                return drawable;
            }
        }
        if (m(context, i2, drawable) || !z) {
            return drawable;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    /* JADX WARN: Code duplicated, block: B:24:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x006e  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    public boolean m(Context context, int i2, Drawable drawable) {
        int i3;
        boolean z;
        int iRound;
        boolean z2;
        f fVar = this.g;
        if (fVar != null) {
            j.a aVar = (j.a) fVar;
            Objects.requireNonNull(aVar);
            PorterDuff.Mode mode = j.f996b;
            boolean zA = aVar.a(aVar.f999a, i2);
            int i4 = android.R.attr.colorBackground;
            if (zA) {
                i4 = R.attr.colorControlNormal;
            } else if (aVar.a(aVar.f1001c, i2)) {
                i4 = R.attr.colorControlActivated;
            } else if (aVar.a(aVar.f1002d, i2)) {
                mode = PorterDuff.Mode.MULTIPLY;
            } else {
                if (i2 == R.drawable.abc_list_divider_mtrl_alpha) {
                    i3 = android.R.attr.colorForeground;
                    iRound = Math.round(40.8f);
                    z = true;
                } else if (i2 != R.drawable.abc_dialog_material_background) {
                    i3 = 0;
                    z = false;
                    iRound = -1;
                }
                if (z) {
                    if (g0.a(drawable)) {
                        drawable = drawable.mutate();
                    }
                    drawable.setColorFilter(j.c(v0.c(context, i3), mode));
                    if (iRound != -1) {
                        drawable.setAlpha(iRound);
                    }
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    return true;
                }
            }
            i3 = i4;
            iRound = -1;
            z = true;
            if (z) {
                if (g0.a(drawable)) {
                    drawable = drawable.mutate();
                }
                drawable.setColorFilter(j.c(v0.c(context, i3), mode));
                if (iRound != -1) {
                    drawable.setAlpha(iRound);
                }
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }
}
