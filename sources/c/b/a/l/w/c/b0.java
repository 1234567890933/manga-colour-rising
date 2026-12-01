package c.b.a.l.w.c;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class b0<T> implements c.b.a.l.q<T, Bitmap> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c.b.a.l.n<Long> f2687d = new c.b.a.l.n<>("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new a());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c.b.a.l.n<Integer> f2688e = new c.b.a.l.n<>("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new b());
    public static final e f = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f<T> f2689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.b.a.l.u.c0.d f2690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f2691c;

    public class a implements c.b.a.l.n.b<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ByteBuffer f2692a = ByteBuffer.allocate(8);

        @Override // c.b.a.l.n.b
        public void a(byte[] bArr, Long l, MessageDigest messageDigest) {
            Long l2 = l;
            messageDigest.update(bArr);
            synchronized (this.f2692a) {
                this.f2692a.position(0);
                messageDigest.update(this.f2692a.putLong(l2.longValue()).array());
            }
        }
    }

    public class b implements c.b.a.l.n.b<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ByteBuffer f2693a = ByteBuffer.allocate(4);

        @Override // c.b.a.l.n.b
        public void a(byte[] bArr, Integer num, MessageDigest messageDigest) {
            Integer num2 = num;
            if (num2 == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.f2693a) {
                this.f2693a.position(0);
                messageDigest.update(this.f2693a.putInt(num2.intValue()).array());
            }
        }
    }

    public static final class c implements f<AssetFileDescriptor> {
        public c(a aVar) {
        }

        @Override // c.b.a.l.w.c.b0.f
        public void a(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            AssetFileDescriptor assetFileDescriptor2 = assetFileDescriptor;
            mediaMetadataRetriever.setDataSource(assetFileDescriptor2.getFileDescriptor(), assetFileDescriptor2.getStartOffset(), assetFileDescriptor2.getLength());
        }
    }

    public static final class d implements f<ByteBuffer> {
        @Override // c.b.a.l.w.c.b0.f
        public void a(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) {
            mediaMetadataRetriever.setDataSource(new c0(this, byteBuffer));
        }
    }

    public static class e {
    }

    public interface f<T> {
        void a(MediaMetadataRetriever mediaMetadataRetriever, T t);
    }

    public static final class g implements f<ParcelFileDescriptor> {
        @Override // c.b.a.l.w.c.b0.f
        public void a(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    public b0(c.b.a.l.u.c0.d dVar, f<T> fVar) {
        e eVar = f;
        this.f2690b = dVar;
        this.f2689a = fVar;
        this.f2691c = eVar;
    }

    public static Bitmap c(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, l lVar) {
        Bitmap scaledFrameAtTime;
        if (Build.VERSION.SDK_INT < 27 || i2 == Integer.MIN_VALUE || i3 == Integer.MIN_VALUE || lVar == l.f2713d) {
            scaledFrameAtTime = null;
        } else {
            try {
                int i4 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
                int i5 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
                int i6 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
                if (i6 == 90 || i6 == 270) {
                    i5 = i4;
                    i4 = i5;
                }
                float fB = lVar.b(i4, i5, i2, i3);
                scaledFrameAtTime = mediaMetadataRetriever.getScaledFrameAtTime(j, i, Math.round(i4 * fB), Math.round(fB * i5));
            } catch (Throwable th) {
                if (Log.isLoggable("VideoDecoder", 3)) {
                    Log.d("VideoDecoder", "Exception trying to decode frame on oreo+", th);
                }
                scaledFrameAtTime = null;
            }
        }
        return scaledFrameAtTime == null ? mediaMetadataRetriever.getFrameAtTime(j, i) : scaledFrameAtTime;
    }

    @Override // c.b.a.l.q
    public c.b.a.l.u.w<Bitmap> a(T t, int i, int i2, c.b.a.l.o oVar) throws IOException {
        long jLongValue = ((Long) oVar.c(f2687d)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + jLongValue);
        }
        Integer num = (Integer) oVar.c(f2688e);
        if (num == null) {
            num = 2;
        }
        l lVar = (l) oVar.c(l.f);
        if (lVar == null) {
            lVar = l.f2714e;
        }
        l lVar2 = lVar;
        Objects.requireNonNull(this.f2691c);
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                this.f2689a.a(mediaMetadataRetriever, t);
                Bitmap bitmapC = c(mediaMetadataRetriever, jLongValue, num.intValue(), i, i2, lVar2);
                mediaMetadataRetriever.release();
                return c.b.a.l.w.c.e.e(bitmapC, this.f2690b);
            } catch (RuntimeException e2) {
                throw new IOException(e2);
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    @Override // c.b.a.l.q
    public boolean b(T t, c.b.a.l.o oVar) {
        return true;
    }
}
