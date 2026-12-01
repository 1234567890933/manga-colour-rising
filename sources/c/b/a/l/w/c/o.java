package c.b.a.l.w.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class o implements c.b.a.l.s<Drawable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.b.a.l.s<Bitmap> f2724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2725c;

    public o(c.b.a.l.s<Bitmap> sVar, boolean z) {
        this.f2724b = sVar;
        this.f2725c = z;
    }

    @Override // c.b.a.l.s
    public c.b.a.l.u.w<Drawable> a(Context context, c.b.a.l.u.w<Drawable> wVar, int i, int i2) {
        c.b.a.l.u.c0.d dVar = c.b.a.b.b(context).f2249b;
        Drawable drawable = wVar.get();
        c.b.a.l.u.w<Bitmap> wVarA = n.a(dVar, drawable, i, i2);
        if (wVarA != null) {
            c.b.a.l.u.w<Bitmap> wVarA2 = this.f2724b.a(context, wVarA, i, i2);
            if (!wVarA2.equals(wVarA)) {
                return u.e(context.getResources(), wVarA2);
            }
            wVarA2.d();
            return wVar;
        }
        if (!this.f2725c) {
            return wVar;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // c.b.a.l.m
    public void b(MessageDigest messageDigest) {
        this.f2724b.b(messageDigest);
    }

    @Override // c.b.a.l.m
    public boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.f2724b.equals(((o) obj).f2724b);
        }
        return false;
    }

    @Override // c.b.a.l.m
    public int hashCode() {
        return this.f2724b.hashCode();
    }
}
