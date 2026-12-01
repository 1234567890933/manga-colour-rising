package c.b.a.l.v;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class a<Data> implements n<Uri, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AssetManager f2577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0063a<Data> f2578b;

    /* JADX INFO: renamed from: c.b.a.l.v.a$a, reason: collision with other inner class name */
    public interface InterfaceC0063a<Data> {
        c.b.a.l.t.d<Data> a(AssetManager assetManager, String str);
    }

    public static class b implements o<Uri, ParcelFileDescriptor>, InterfaceC0063a<ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AssetManager f2579a;

        public b(AssetManager assetManager) {
            this.f2579a = assetManager;
        }

        @Override // c.b.a.l.v.a.InterfaceC0063a
        public c.b.a.l.t.d<ParcelFileDescriptor> a(AssetManager assetManager, String str) {
            return new c.b.a.l.t.h(assetManager, str);
        }

        @Override // c.b.a.l.v.o
        public n<Uri, ParcelFileDescriptor> b(r rVar) {
            return new a(this.f2579a, this);
        }
    }

    public static class c implements o<Uri, InputStream>, InterfaceC0063a<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AssetManager f2580a;

        public c(AssetManager assetManager) {
            this.f2580a = assetManager;
        }

        @Override // c.b.a.l.v.a.InterfaceC0063a
        public c.b.a.l.t.d<InputStream> a(AssetManager assetManager, String str) {
            return new c.b.a.l.t.n(assetManager, str);
        }

        @Override // c.b.a.l.v.o
        public n<Uri, InputStream> b(r rVar) {
            return new a(this.f2580a, this);
        }
    }

    public a(AssetManager assetManager, InterfaceC0063a<Data> interfaceC0063a) {
        this.f2577a = assetManager;
        this.f2578b = interfaceC0063a;
    }

    @Override // c.b.a.l.v.n
    public n.a a(Uri uri, int i, int i2, c.b.a.l.o oVar) {
        Uri uri2 = uri;
        return new n.a(new c.b.a.q.d(uri2), this.f2578b.a(this.f2577a, uri2.toString().substring(22)));
    }

    @Override // c.b.a.l.v.n
    public boolean b(Uri uri) {
        Uri uri2 = uri;
        return "file".equals(uri2.getScheme()) && !uri2.getPathSegments().isEmpty() && "android_asset".equals(uri2.getPathSegments().get(0));
    }
}
