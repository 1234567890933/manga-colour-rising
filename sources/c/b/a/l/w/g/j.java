package c.b.a.l.w.g;

import android.util.Log;
import c.b.a.l.o;
import c.b.a.l.q;
import c.b.a.l.u.w;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class j implements q<InputStream, c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<ImageHeaderParser> f2786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q<ByteBuffer, c> f2787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.b.a.l.u.c0.b f2788c;

    public j(List<ImageHeaderParser> list, q<ByteBuffer, c> qVar, c.b.a.l.u.c0.b bVar) {
        this.f2786a = list;
        this.f2787b = qVar;
        this.f2788c = bVar;
    }

    @Override // c.b.a.l.q
    public w<c> a(InputStream inputStream, int i, int i2, o oVar) {
        byte[] byteArray;
        InputStream inputStream2 = inputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i3 = inputStream2.read(bArr);
                if (i3 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i3);
            }
            byteArrayOutputStream.flush();
            byteArray = byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            if (Log.isLoggable("StreamGifDecoder", 5)) {
                Log.w("StreamGifDecoder", "Error reading data from stream", e2);
            }
            byteArray = null;
        }
        if (byteArray == null) {
            return null;
        }
        return this.f2787b.a(ByteBuffer.wrap(byteArray), i, i2, oVar);
    }

    @Override // c.b.a.l.q
    public boolean b(InputStream inputStream, o oVar) {
        return !((Boolean) oVar.c(i.f2785b)).booleanValue() && b.v.c.z(this.f2786a, inputStream, this.f2788c) == ImageHeaderParser.ImageType.GIF;
    }
}
