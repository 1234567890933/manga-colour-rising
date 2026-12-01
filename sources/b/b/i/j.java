package b.b.i;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Log;
import android.util.TypedValue;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f996b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static j f997c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p0 f998a;

    public class a implements p0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f999a = {R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f1000b = {R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f1001c = {R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, 2131230744, R.drawable.abc_text_cursor_material, 2131230797, 2131230798, 2131230799};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f1002d = {2131230776, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f1003e = {R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
        public final int[] f = {R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};

        public final boolean a(int[] iArr, int i) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        public final ColorStateList b(Context context, int i) {
            int iC = v0.c(context, R.attr.colorControlHighlight);
            return new ColorStateList(new int[][]{v0.f1074b, v0.f1076d, v0.f1075c, v0.f}, new int[]{v0.b(context, R.attr.colorButtonNormal), b.i.d.a.a(iC, i), b.i.d.a.a(iC, i), i});
        }

        public final LayerDrawable c(p0 p0Var, Context context, int i) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
            Drawable drawableF = p0Var.f(context, R.drawable.abc_star_black_48dp);
            Drawable drawableF2 = p0Var.f(context, R.drawable.abc_star_half_black_48dp);
            if ((drawableF instanceof BitmapDrawable) && drawableF.getIntrinsicWidth() == dimensionPixelSize && drawableF.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableF;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableF.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableF.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableF2 instanceof BitmapDrawable) && drawableF2.getIntrinsicWidth() == dimensionPixelSize && drawableF2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableF2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableF2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableF2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, android.R.id.background);
            layerDrawable.setId(1, android.R.id.secondaryProgress);
            layerDrawable.setId(2, android.R.id.progress);
            return layerDrawable;
        }

        public ColorStateList d(Context context, int i) {
            if (i == R.drawable.abc_edit_text_material) {
                ThreadLocal<TypedValue> threadLocal = b.b.d.a.a.f776a;
                return context.getColorStateList(R.color.abc_tint_edittext);
            }
            if (i == R.drawable.abc_switch_track_mtrl_alpha) {
                ThreadLocal<TypedValue> threadLocal2 = b.b.d.a.a.f776a;
                return context.getColorStateList(R.color.abc_tint_switch_track);
            }
            if (i == R.drawable.abc_switch_thumb_material) {
                int[][] iArr = new int[3][];
                int[] iArr2 = new int[3];
                ColorStateList colorStateListD = v0.d(context, R.attr.colorSwitchThumbNormal);
                if (colorStateListD == null || !colorStateListD.isStateful()) {
                    iArr[0] = v0.f1074b;
                    iArr2[0] = v0.b(context, R.attr.colorSwitchThumbNormal);
                    iArr[1] = v0.f1077e;
                    iArr2[1] = v0.c(context, R.attr.colorControlActivated);
                    iArr[2] = v0.f;
                    iArr2[2] = v0.c(context, R.attr.colorSwitchThumbNormal);
                } else {
                    iArr[0] = v0.f1074b;
                    iArr2[0] = colorStateListD.getColorForState(iArr[0], 0);
                    iArr[1] = v0.f1077e;
                    iArr2[1] = v0.c(context, R.attr.colorControlActivated);
                    iArr[2] = v0.f;
                    iArr2[2] = colorStateListD.getDefaultColor();
                }
                return new ColorStateList(iArr, iArr2);
            }
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return b(context, v0.c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return b(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return b(context, v0.c(context, R.attr.colorAccent));
            }
            if (i == 2131230788 || i == R.drawable.abc_spinner_textfield_background_material) {
                ThreadLocal<TypedValue> threadLocal3 = b.b.d.a.a.f776a;
                return context.getColorStateList(R.color.abc_tint_spinner);
            }
            if (a(this.f1000b, i)) {
                return v0.d(context, R.attr.colorControlNormal);
            }
            if (a(this.f1003e, i)) {
                ThreadLocal<TypedValue> threadLocal4 = b.b.d.a.a.f776a;
                return context.getColorStateList(R.color.abc_tint_default);
            }
            if (a(this.f, i)) {
                ThreadLocal<TypedValue> threadLocal5 = b.b.d.a.a.f776a;
                return context.getColorStateList(R.color.abc_tint_btn_checkable);
            }
            if (i != R.drawable.abc_seekbar_thumb_material) {
                return null;
            }
            ThreadLocal<TypedValue> threadLocal6 = b.b.d.a.a.f776a;
            return context.getColorStateList(R.color.abc_tint_seek_thumb);
        }

        public final void e(Drawable drawable, int i, PorterDuff.Mode mode) {
            if (g0.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = j.f996b;
            }
            drawable.setColorFilter(j.c(i, mode));
        }
    }

    public static synchronized j a() {
        if (f997c == null) {
            e();
        }
        return f997c;
    }

    public static synchronized PorterDuffColorFilter c(int i, PorterDuff.Mode mode) {
        return p0.h(i, mode);
    }

    public static synchronized void e() {
        if (f997c == null) {
            j jVar = new j();
            f997c = jVar;
            jVar.f998a = p0.d();
            p0 p0Var = f997c.f998a;
            a aVar = new a();
            synchronized (p0Var) {
                p0Var.g = aVar;
            }
        }
    }

    public static void f(Drawable drawable, y0 y0Var, int[] iArr) {
        PorterDuff.Mode mode = p0.h;
        if (g0.a(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        boolean z = y0Var.f1100d;
        if (z || y0Var.f1099c) {
            PorterDuffColorFilter porterDuffColorFilterH = null;
            ColorStateList colorStateList = z ? y0Var.f1097a : null;
            PorterDuff.Mode mode2 = y0Var.f1099c ? y0Var.f1098b : p0.h;
            if (colorStateList != null && mode2 != null) {
                porterDuffColorFilterH = p0.h(colorStateList.getColorForState(iArr, 0), mode2);
            }
            drawable.setColorFilter(porterDuffColorFilterH);
        } else {
            drawable.clearColorFilter();
        }
        if (Build.VERSION.SDK_INT <= 23) {
            drawable.invalidateSelf();
        }
    }

    public synchronized Drawable b(Context context, int i) {
        return this.f998a.f(context, i);
    }

    public synchronized ColorStateList d(Context context, int i) {
        return this.f998a.i(context, i);
    }
}
