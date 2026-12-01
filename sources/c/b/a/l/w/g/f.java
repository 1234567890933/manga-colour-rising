package c.b.a.l.w.g;

import android.content.Context;
import android.graphics.Bitmap;
import c.b.a.l.s;
import c.b.a.l.u.w;
import java.security.MessageDigest;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class f implements s<c> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s<Bitmap> f2775b;

    public f(s<Bitmap> sVar) {
        Objects.requireNonNull(sVar, "Argument must not be null");
        this.f2775b = sVar;
    }

    @Override // c.b.a.l.s
    public w<c> a(Context context, w<c> wVar, int i, int i2) {
        c cVar = wVar.get();
        w<Bitmap> eVar = new c.b.a.l.w.c.e(cVar.b(), c.b.a.b.b(context).f2249b);
        w<Bitmap> wVarA = this.f2775b.a(context, eVar, i, i2);
        if (!eVar.equals(wVarA)) {
            eVar.d();
        }
        Bitmap bitmap = wVarA.get();
        cVar.f2770b.f2774a.c(this.f2775b, bitmap);
        return wVar;
    }

    @Override // c.b.a.l.m
    public void b(MessageDigest messageDigest) {
        this.f2775b.b(messageDigest);
    }

    @Override // c.b.a.l.m
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f2775b.equals(((f) obj).f2775b);
        }
        return false;
    }

    @Override // c.b.a.l.m
    public int hashCode() {
        return this.f2775b.hashCode();
    }
}
