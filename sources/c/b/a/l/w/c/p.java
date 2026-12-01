package c.b.a.l.w.c;

import com.bumptech.glide.load.ImageHeaderParser;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class p implements ImageHeaderParser {
    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser.ImageType a(ByteBuffer byteBuffer) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int b(InputStream inputStream, c.b.a.l.u.c0.b bVar) throws Throwable {
        b.l.a.a aVar = new b.l.a.a(inputStream);
        b.l.a.a.b bVarD = aVar.d("Orientation");
        int iF = 1;
        if (bVarD != null) {
            try {
                iF = bVarD.f(aVar.f1632e);
            } catch (NumberFormatException unused) {
            }
        }
        if (iF == 0) {
            return -1;
        }
        return iF;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser.ImageType c(InputStream inputStream) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
