package c.b.a.l;

import com.bumptech.glide.load.ImageHeaderParser;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class g implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ByteBuffer f2333a;

    public g(ByteBuffer byteBuffer) {
        this.f2333a = byteBuffer;
    }

    @Override // c.b.a.l.l
    public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) {
        return imageHeaderParser.a(this.f2333a);
    }
}
