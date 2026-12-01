package c.d.b.b.y;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f10260a;

    public a(float f) {
        this.f10260a = f;
    }

    @Override // c.d.b.b.y.c
    public float a(RectF rectF) {
        return this.f10260a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f10260a == ((a) obj).f10260a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f10260a)});
    }
}
