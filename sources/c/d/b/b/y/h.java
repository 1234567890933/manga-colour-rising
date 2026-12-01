package c.d.b.b.y;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class h implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f10273a;

    public h(float f) {
        this.f10273a = f;
    }

    @Override // c.d.b.b.y.c
    public float a(RectF rectF) {
        return rectF.height() * this.f10273a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f10273a == ((h) obj).f10273a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f10273a)});
    }
}
