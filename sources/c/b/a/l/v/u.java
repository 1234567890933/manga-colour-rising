package c.b.a.l.v;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class u<Data> implements n<String, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n<Uri, Data> f2644a;

    public static final class a implements o<String, AssetFileDescriptor> {
        @Override // c.b.a.l.v.o
        public n<String, AssetFileDescriptor> b(r rVar) {
            return new u(rVar.b(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class b implements o<String, ParcelFileDescriptor> {
        @Override // c.b.a.l.v.o
        public n<String, ParcelFileDescriptor> b(r rVar) {
            return new u(rVar.b(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static class c implements o<String, InputStream> {
        @Override // c.b.a.l.v.o
        public n<String, InputStream> b(r rVar) {
            return new u(rVar.b(Uri.class, InputStream.class));
        }
    }

    public u(n<Uri, Data> nVar) {
        this.f2644a = nVar;
    }

    @Override // c.b.a.l.v.n
    public n.a a(String str, int i, int i2, c.b.a.l.o oVar) {
        Uri uriFromFile;
        File file;
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            uriFromFile = null;
        } else {
            if (str2.charAt(0) == '/') {
                file = new File(str2);
            } else {
                uriFromFile = Uri.parse(str2);
                if (uriFromFile.getScheme() == null) {
                    file = new File(str2);
                }
            }
            uriFromFile = Uri.fromFile(file);
        }
        if (uriFromFile == null || !this.f2644a.b(uriFromFile)) {
            return null;
        }
        return this.f2644a.a(uriFromFile, i, i2, oVar);
    }

    @Override // c.b.a.l.v.n
    public /* bridge */ /* synthetic */ boolean b(String str) {
        return true;
    }
}
