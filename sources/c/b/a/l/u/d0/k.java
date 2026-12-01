package c.b.a.l.u.d0;

import c.b.a.l.m;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.b.a.r.g<m, String> f2462a = new c.b.a.r.g<>(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.i.i.c<b> f2463b = c.b.a.r.k.a.a(10, new a(this));

    public class a implements c.b.a.r.k.a.b<b> {
        public a(k kVar) {
        }

        @Override // c.b.a.r.k.a.b
        public b a() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    public static final class b implements c.b.a.r.k.a.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MessageDigest f2464b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c.b.a.r.k.d f2465c = new c.b.a.r.k.d.b();

        public b(MessageDigest messageDigest) {
            this.f2464b = messageDigest;
        }

        @Override // c.b.a.r.k.a.d
        public c.b.a.r.k.d j() {
            return this.f2465c;
        }
    }

    public String a(m mVar) {
        String strA;
        synchronized (this.f2462a) {
            strA = this.f2462a.a(mVar);
        }
        if (strA == null) {
            b bVarB = this.f2463b.b();
            Objects.requireNonNull(bVarB, "Argument must not be null");
            b bVar = bVarB;
            try {
                mVar.b(bVar.f2464b);
                byte[] bArrDigest = bVar.f2464b.digest();
                char[] cArr = c.b.a.r.j.f2895b;
                synchronized (cArr) {
                    for (int i = 0; i < bArrDigest.length; i++) {
                        int i2 = bArrDigest[i] & 255;
                        int i3 = i * 2;
                        char[] cArr2 = c.b.a.r.j.f2894a;
                        cArr[i3] = cArr2[i2 >>> 4];
                        cArr[i3 + 1] = cArr2[i2 & 15];
                    }
                    strA = new String(cArr);
                }
                this.f2463b.a(bVar);
            } catch (Throwable th) {
                this.f2463b.a(bVar);
                throw th;
            }
        }
        synchronized (this.f2462a) {
            this.f2462a.d(mVar, strA);
        }
        return strA;
    }
}
