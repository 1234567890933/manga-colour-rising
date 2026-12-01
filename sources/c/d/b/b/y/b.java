package c.d.b.b.y;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f10261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f10262b;

    public b(float f, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f10261a;
            f += ((b) cVar).f10262b;
        }
        this.f10261a = cVar;
        this.f10262b = f;
    }

    @Override // c.d.b.b.y.c
    public float a(RectF rectF) {
        return Math.max(0.0f, this.f10261a.a(rectF) + this.f10262b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f10261a.equals(bVar.f10261a) && this.f10262b == bVar.f10262b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10261a, Float.valueOf(this.f10262b)});
    }
}
