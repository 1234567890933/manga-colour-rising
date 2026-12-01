package c.b.a.l.w.c;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class c implements c.b.a.l.r<Bitmap> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c.b.a.l.n<Integer> f2694b = c.b.a.l.n.a("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c.b.a.l.n<Bitmap.CompressFormat> f2695c = new c.b.a.l.n<>("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, c.b.a.l.n.f2341e);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.b.a.l.u.c0.b f2696a;

    public c(c.b.a.l.u.c0.b bVar) {
        this.f2696a = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0075 A[Catch: all -> 0x00c3, TRY_LEAVE, TryCatch #1 {, blocks: (B:10:0x0026, B:32:0x006b, B:34:0x006f, B:36:0x0075, B:40:0x00bf, B:41:0x00c2), top: B:46:0x0026 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x0075, please report this as an issue */
    @Override // c.b.a.l.d
    public boolean a(Object obj, File file, c.b.a.l.o oVar) {
        FileOutputStream fileOutputStream;
        Bitmap bitmap = (Bitmap) ((c.b.a.l.u.w) obj).get();
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) oVar.c(f2695c);
        if (compressFormat == null) {
            compressFormat = bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
        }
        bitmap.getWidth();
        bitmap.getHeight();
        int i = c.b.a.r.f.f2886b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        int iIntValue = ((Integer) oVar.c(f2694b)).intValue();
        boolean z = false;
        OutputStream cVar = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        cVar = this.f2696a != null ? new c.b.a.l.t.c(fileOutputStream, this.f2696a) : fileOutputStream;
                        bitmap.compress(compressFormat, iIntValue, cVar);
                        cVar.close();
                        z = true;
                    } catch (IOException e2) {
                        e = e2;
                        cVar = fileOutputStream;
                        if (Log.isLoggable("BitmapEncoder", 3)) {
                            Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                        }
                        if (cVar != null) {
                        }
                        if (Log.isLoggable("BitmapEncoder", 2)) {
                            Log.v("BitmapEncoder", "Compressed with type: " + compressFormat + " of size " + c.b.a.r.j.d(bitmap) + " in " + c.b.a.r.f.a(jElapsedRealtimeNanos) + ", options format: " + oVar.c(f2695c) + ", hasAlpha: " + bitmap.hasAlpha());
                        }
                        return z;
                    } catch (Throwable th) {
                        th = th;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = null;
                }
            } catch (IOException e3) {
                e = e3;
            }
            cVar.close();
        } catch (IOException unused2) {
        }
        if (Log.isLoggable("BitmapEncoder", 2)) {
            Log.v("BitmapEncoder", "Compressed with type: " + compressFormat + " of size " + c.b.a.r.j.d(bitmap) + " in " + c.b.a.r.f.a(jElapsedRealtimeNanos) + ", options format: " + oVar.c(f2695c) + ", hasAlpha: " + bitmap.hasAlpha());
        }
        return z;
    }

    @Override // c.b.a.l.r
    public c.b.a.l.c b(c.b.a.l.o oVar) {
        return c.b.a.l.c.TRANSFORMED;
    }
}
