package c.d.b.b.x;

import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static final int[] i = new int[3];
    public static final float[] j = {0.0f, 0.5f, 1.0f};
    public static final int[] k = new int[4];
    public static final float[] l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f10256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f10257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10259e;
    public int f;
    public final Path g = new Path();
    public Paint h = new Paint();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f10255a = new Paint();

    public a() {
        a(-16777216);
        this.h.setColor(0);
        Paint paint = new Paint(4);
        this.f10256b = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f10257c = new Paint(paint);
    }

    public void a(int i2) {
        this.f10258d = b.i.d.a.c(i2, 68);
        this.f10259e = b.i.d.a.c(i2, 20);
        this.f = b.i.d.a.c(i2, 0);
        this.f10255a.setColor(this.f10258d);
    }
}
