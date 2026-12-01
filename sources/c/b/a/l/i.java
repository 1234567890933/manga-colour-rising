package c.b.a.l;

import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class i implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InputStream f2336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.b.a.l.u.c0.b f2337b;

    public i(InputStream inputStream, c.b.a.l.u.c0.b bVar) {
        this.f2336a = inputStream;
        this.f2337b = bVar;
    }

    @Override // c.b.a.l.k
    public int a(ImageHeaderParser imageHeaderParser) throws IOException {
        try {
            return imageHeaderParser.b(this.f2336a, this.f2337b);
        } finally {
            this.f2336a.reset();
        }
    }
}
