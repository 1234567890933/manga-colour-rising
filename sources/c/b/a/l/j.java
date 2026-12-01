package c.b.a.l;

import c.b.a.l.w.c.w;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class j implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.b.a.l.t.m f2338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.b.a.l.u.c0.b f2339b;

    public j(c.b.a.l.t.m mVar, c.b.a.l.u.c0.b bVar) {
        this.f2338a = mVar;
        this.f2339b = bVar;
    }

    @Override // c.b.a.l.k
    public int a(ImageHeaderParser imageHeaderParser) throws Throwable {
        w wVar = null;
        try {
            w wVar2 = new w(new FileInputStream(this.f2338a.a().getFileDescriptor()), this.f2339b);
            try {
                int iB = imageHeaderParser.b(wVar2, this.f2339b);
                try {
                    wVar2.close();
                } catch (IOException unused) {
                }
                this.f2338a.a();
                return iB;
            } catch (Throwable th) {
                th = th;
                wVar = wVar2;
                if (wVar != null) {
                    try {
                        wVar.close();
                    } catch (IOException unused2) {
                    }
                }
                this.f2338a.a();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
