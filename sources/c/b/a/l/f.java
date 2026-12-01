package c.b.a.l;

import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class f implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InputStream f2332a;

    public f(InputStream inputStream) {
        this.f2332a = inputStream;
    }

    @Override // c.b.a.l.l
    public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) throws IOException {
        try {
            return imageHeaderParser.c(this.f2332a);
        } finally {
            this.f2332a.reset();
        }
    }
}
