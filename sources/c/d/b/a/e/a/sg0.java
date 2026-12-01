package c.d.b.a.e.a;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class sg0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.d.b.a.a.v.b.d0 f7276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.b.a.b.k.b f7277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f7278c;

    public sg0(c.d.b.a.a.v.b.d0 d0Var, c.d.b.a.b.k.b bVar, Executor executor) {
        this.f7276a = d0Var;
        this.f7277b = bVar;
        this.f7278c = executor;
    }

    public final Bitmap a(byte[] bArr, BitmapFactory.Options options) {
        long jC = this.f7277b.c();
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        long jC2 = this.f7277b.c();
        if (bitmapDecodeByteArray != null) {
            int width = bitmapDecodeByteArray.getWidth();
            int height = bitmapDecodeByteArray.getHeight();
            int allocationByteCount = bitmapDecodeByteArray.getAllocationByteCount();
            long j = jC2 - jC;
            boolean z = Looper.getMainLooper().getThread() == Thread.currentThread();
            StringBuilder sb = new StringBuilder(108);
            sb.append("Decoded image w: ");
            sb.append(width);
            sb.append(" h:");
            sb.append(height);
            sb.append(" bytes: ");
            sb.append(allocationByteCount);
            sb.append(" time: ");
            sb.append(j);
            sb.append(" on ui thread: ");
            sb.append(z);
            b.v.c.w0(sb.toString());
        }
        return bitmapDecodeByteArray;
    }
}
