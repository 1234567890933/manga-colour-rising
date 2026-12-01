package c.b.a.l.u.c0;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class j implements d {
    public static final Bitmap.Config j = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f2419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<Bitmap.Config> f2420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f2421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2423e;
    public int f;
    public int g;
    public int h;
    public int i;

    public interface a {
    }

    public static final class b implements a {
    }

    public j(long j2) {
        m mVar = new m();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i = Build.VERSION.SDK_INT;
        hashSet.add(null);
        if (i >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        Set<Bitmap.Config> setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.f2422d = j2;
        this.f2419a = mVar;
        this.f2420b = setUnmodifiableSet;
        this.f2421c = new b();
    }

    @Override // c.b.a.l.u.c0.d
    @SuppressLint({"InlinedApi"})
    public void a(int i) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i);
        }
        if (i >= 40 || i >= 20) {
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "clearMemory");
            }
            i(0L);
        } else if (i >= 20 || i == 15) {
            i(this.f2422d / 2);
        }
    }

    @Override // c.b.a.l.u.c0.d
    public void b() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        i(0L);
    }

    @Override // c.b.a.l.u.c0.d
    public Bitmap c(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapH = h(i, i2, config);
        if (bitmapH != null) {
            return bitmapH;
        }
        if (config == null) {
            config = j;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // c.b.a.l.u.c0.d
    public Bitmap d(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapH = h(i, i2, config);
        if (bitmapH != null) {
            bitmapH.eraseColor(0);
            return bitmapH;
        }
        if (config == null) {
            config = j;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // c.b.a.l.u.c0.d
    public synchronized void e(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable()) {
                Objects.requireNonNull((m) this.f2419a);
                if (c.b.a.r.j.d(bitmap) <= this.f2422d && this.f2420b.contains(bitmap.getConfig())) {
                    Objects.requireNonNull((m) this.f2419a);
                    int iD = c.b.a.r.j.d(bitmap);
                    ((m) this.f2419a).f(bitmap);
                    Objects.requireNonNull((b) this.f2421c);
                    this.h++;
                    this.f2423e += (long) iD;
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Put bitmap in pool=");
                        sb.append(((m) this.f2419a).e(bitmap));
                        Log.v("LruBitmapPool", sb.toString());
                    }
                    f();
                    i(this.f2422d);
                    return;
                }
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Reject bitmap from pool, bitmap: ");
                sb2.append(((m) this.f2419a).e(bitmap));
                sb2.append(", is mutable: ");
                sb2.append(bitmap.isMutable());
                sb2.append(", is allowed config: ");
                sb2.append(this.f2420b.contains(bitmap.getConfig()));
                Log.v("LruBitmapPool", sb2.toString());
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void f() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            g();
        }
    }

    public final void g() {
        StringBuilder sbJ = c.a.a.a.a.j("Hits=");
        sbJ.append(this.f);
        sbJ.append(", misses=");
        sbJ.append(this.g);
        sbJ.append(", puts=");
        sbJ.append(this.h);
        sbJ.append(", evictions=");
        sbJ.append(this.i);
        sbJ.append(", currentSize=");
        sbJ.append(this.f2423e);
        sbJ.append(", maxSize=");
        sbJ.append(this.f2422d);
        sbJ.append("\nStrategy=");
        sbJ.append(this.f2419a);
        Log.v("LruBitmapPool", sbJ.toString());
    }

    public final synchronized Bitmap h(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapB;
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
        bitmapB = ((m) this.f2419a).b(i, i2, config != null ? config : j);
        if (bitmapB == null) {
            if (Log.isLoggable("LruBitmapPool", 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Missing bitmap=");
                Objects.requireNonNull((m) this.f2419a);
                sb.append(m.c(c.b.a.r.j.c(i, i2, config), config));
                Log.d("LruBitmapPool", sb.toString());
            }
            this.g++;
        } else {
            this.f++;
            long j2 = this.f2423e;
            Objects.requireNonNull((m) this.f2419a);
            this.f2423e = j2 - ((long) c.b.a.r.j.d(bitmapB));
            Objects.requireNonNull((b) this.f2421c);
            bitmapB.setHasAlpha(true);
            bitmapB.setPremultiplied(true);
        }
        if (Log.isLoggable("LruBitmapPool", 2)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Get bitmap=");
            Objects.requireNonNull((m) this.f2419a);
            sb2.append(m.c(c.b.a.r.j.c(i, i2, config), config));
            Log.v("LruBitmapPool", sb2.toString());
        }
        f();
        return bitmapB;
    }

    public final synchronized void i(long j2) {
        while (this.f2423e > j2) {
            m mVar = (m) this.f2419a;
            Bitmap bitmapC = mVar.f2427b.c();
            if (bitmapC != null) {
                mVar.a(Integer.valueOf(c.b.a.r.j.d(bitmapC)), bitmapC);
            }
            if (bitmapC == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Log.w("LruBitmapPool", "Size mismatch, resetting");
                    g();
                }
                this.f2423e = 0L;
                return;
            }
            Objects.requireNonNull((b) this.f2421c);
            long j3 = this.f2423e;
            Objects.requireNonNull((m) this.f2419a);
            this.f2423e = j3 - ((long) c.b.a.r.j.d(bitmapC));
            this.i++;
            if (Log.isLoggable("LruBitmapPool", 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Evicting bitmap=");
                sb.append(((m) this.f2419a).e(bitmapC));
                Log.d("LruBitmapPool", sb.toString());
            }
            f();
            bitmapC.recycle();
        }
    }
}
