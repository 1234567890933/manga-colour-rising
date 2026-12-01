package c.d.b.b.q;

import android.content.Context;
import android.graphics.Color;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f10166d;

    public a(Context context) {
        this.f10163a = c.d.b.b.a.x(context, R.attr.elevationOverlayEnabled, false);
        this.f10164b = c.d.b.b.a.j(context, R.attr.elevationOverlayColor, 0);
        this.f10165c = c.d.b.b.a.j(context, R.attr.colorSurface, 0);
        this.f10166d = context.getResources().getDisplayMetrics().density;
    }

    public int a(int i, float f) {
        if (!this.f10163a) {
            return i;
        }
        if (!(b.i.d.a.c(i, 255) == this.f10165c)) {
            return i;
        }
        float f2 = this.f10166d;
        float fMin = 0.0f;
        if (f2 > 0.0f && f > 0.0f) {
            fMin = Math.min(((((float) Math.log1p(f / f2)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        }
        return b.i.d.a.c(c.d.b.b.a.s(b.i.d.a.c(i, 255), this.f10164b, fMin), Color.alpha(i));
    }
}
