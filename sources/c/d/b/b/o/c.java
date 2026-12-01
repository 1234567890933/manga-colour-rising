package c.d.b.b.o;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f10109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f10110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f10111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f10112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f10113e;
    public final b f;
    public final b g;
    public final Paint h;

    public c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(c.d.b.b.a.y(context, R.attr.materialCalendarStyle, g.class.getCanonicalName()), c.d.b.b.b.q);
        this.f10109a = b.a(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
        this.g = b.a(context, typedArrayObtainStyledAttributes.getResourceId(1, 0));
        this.f10110b = b.a(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        this.f10111c = b.a(context, typedArrayObtainStyledAttributes.getResourceId(4, 0));
        ColorStateList colorStateListL = c.d.b.b.a.l(context, typedArrayObtainStyledAttributes, 6);
        this.f10112d = b.a(context, typedArrayObtainStyledAttributes.getResourceId(8, 0));
        this.f10113e = b.a(context, typedArrayObtainStyledAttributes.getResourceId(7, 0));
        this.f = b.a(context, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        Paint paint = new Paint();
        this.h = paint;
        paint.setColor(colorStateListL.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
