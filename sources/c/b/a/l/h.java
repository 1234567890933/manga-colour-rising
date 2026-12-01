package c.b.a.l;

import c.b.a.l.w.c.w;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class h implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.b.a.l.t.m f2334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.b.a.l.u.c0.b f2335b;

    public h(c.b.a.l.t.m mVar, c.b.a.l.u.c0.b bVar) {
        this.f2334a = mVar;
        this.f2335b = bVar;
    }

    @Override // c.b.a.l.l
    public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) throws Throwable {
        w wVar = null;
        try {
            w wVar2 = new w(new FileInputStream(this.f2334a.a().getFileDescriptor()), this.f2335b);
            try {
                ImageHeaderParser.ImageType imageTypeC = imageHeaderParser.c(wVar2);
                try {
                    wVar2.close();
                } catch (IOException unused) {
                }
                this.f2334a.a();
                return imageTypeC;
            } catch (Throwable th) {
                th = th;
                wVar = wVar2;
                if (wVar != null) {
                    try {
                        wVar.close();
                    } catch (IOException unused2) {
                    }
                }
                this.f2334a.a();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
