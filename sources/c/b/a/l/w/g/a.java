package c.b.a.l.w.g;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import c.b.a.l.o;
import c.b.a.l.q;
import c.b.a.l.u.w;
import com.bumptech.glide.load.ImageHeaderParser;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class a implements q<ByteBuffer, c> {
    public static final C0071a f = new C0071a();
    public static final b g = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<ImageHeaderParser> f2763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f2764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0071a f2765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c.b.a.l.w.g.b f2766e;

    /* JADX INFO: renamed from: c.b.a.l.w.g.a$a, reason: collision with other inner class name */
    public static class C0071a {
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Queue<c.b.a.k.d> f2767a;

        public b() {
            char[] cArr = c.b.a.r.j.f2894a;
            this.f2767a = new ArrayDeque(0);
        }

        public synchronized void a(c.b.a.k.d dVar) {
            dVar.f2313b = null;
            dVar.f2314c = null;
            this.f2767a.offer(dVar);
        }
    }

    public a(Context context, List<ImageHeaderParser> list, c.b.a.l.u.c0.d dVar, c.b.a.l.u.c0.b bVar) {
        b bVar2 = g;
        C0071a c0071a = f;
        this.f2762a = context.getApplicationContext();
        this.f2763b = list;
        this.f2765d = c0071a;
        this.f2766e = new c.b.a.l.w.g.b(dVar, bVar);
        this.f2764c = bVar2;
    }

    public static int d(c.b.a.k.c cVar, int i, int i2) {
        int iMin = Math.min(cVar.g / i2, cVar.f / i);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i + "x" + i2 + "], actual dimens: [" + cVar.f + "x" + cVar.g + "]");
        }
        return iMax;
    }

    @Override // c.b.a.l.q
    public w<c> a(ByteBuffer byteBuffer, int i, int i2, o oVar) {
        c.b.a.k.d dVar;
        ByteBuffer byteBuffer2 = byteBuffer;
        b bVar = this.f2764c;
        synchronized (bVar) {
            c.b.a.k.d dVarPoll = bVar.f2767a.poll();
            if (dVarPoll == null) {
                dVarPoll = new c.b.a.k.d();
            }
            dVar = dVarPoll;
            dVar.f2313b = null;
            Arrays.fill(dVar.f2312a, (byte) 0);
            dVar.f2314c = new c.b.a.k.c();
            dVar.f2315d = 0;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer2.asReadOnlyBuffer();
            dVar.f2313b = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            dVar.f2313b.order(ByteOrder.LITTLE_ENDIAN);
        }
        try {
            return c(byteBuffer2, i, i2, dVar, oVar);
        } finally {
            this.f2764c.a(dVar);
        }
    }

    @Override // c.b.a.l.q
    public boolean b(ByteBuffer byteBuffer, o oVar) {
        ByteBuffer byteBuffer2 = byteBuffer;
        if (!((Boolean) oVar.c(i.f2785b)).booleanValue()) {
            if ((byteBuffer2 == null ? ImageHeaderParser.ImageType.UNKNOWN : b.v.c.A(this.f2763b, new c.b.a.l.g(byteBuffer2))) == ImageHeaderParser.ImageType.GIF) {
                return true;
            }
        }
        return false;
    }

    public final e c(ByteBuffer byteBuffer, int i, int i2, c.b.a.k.d dVar, o oVar) {
        int i3 = c.b.a.r.f.f2886b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            c.b.a.k.c cVarB = dVar.b();
            if (cVarB.f2309c > 0 && cVarB.f2308b == 0) {
                Bitmap.Config config = oVar.c(i.f2784a) == c.b.a.l.b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                int iD = d(cVarB, i, i2);
                C0071a c0071a = this.f2765d;
                c.b.a.l.w.g.b bVar = this.f2766e;
                Objects.requireNonNull(c0071a);
                c.b.a.k.e eVar = new c.b.a.k.e(bVar, cVarB, byteBuffer, iD);
                eVar.i(config);
                eVar.k = (eVar.k + 1) % eVar.l.f2309c;
                Bitmap bitmapB = eVar.b();
                if (bitmapB == null) {
                    return null;
                }
                return new e(new c(this.f2762a, eVar, (c.b.a.l.w.b) c.b.a.l.w.b.f2681b, i, i2, bitmapB));
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                StringBuilder sbJ = c.a.a.a.a.j("Decoded GIF from stream in ");
                sbJ.append(c.b.a.r.f.a(jElapsedRealtimeNanos));
                Log.v("BufferGifDecoder", sbJ.toString());
            }
        }
    }
}
