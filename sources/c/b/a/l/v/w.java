package c.b.a.l.v;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class w<Data> implements n<Uri, Data> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set<String> f2648b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", "content")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c<Data> f2649a;

    public static final class a implements o<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentResolver f2650a;

        public a(ContentResolver contentResolver) {
            this.f2650a = contentResolver;
        }

        @Override // c.b.a.l.v.w.c
        public c.b.a.l.t.d<AssetFileDescriptor> a(Uri uri) {
            return new c.b.a.l.t.a(this.f2650a, uri);
        }

        @Override // c.b.a.l.v.o
        public n<Uri, AssetFileDescriptor> b(r rVar) {
            return new w(this);
        }
    }

    public static class b implements o<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentResolver f2651a;

        public b(ContentResolver contentResolver) {
            this.f2651a = contentResolver;
        }

        @Override // c.b.a.l.v.w.c
        public c.b.a.l.t.d<ParcelFileDescriptor> a(Uri uri) {
            return new c.b.a.l.t.i(this.f2651a, uri);
        }

        @Override // c.b.a.l.v.o
        public n<Uri, ParcelFileDescriptor> b(r rVar) {
            return new w(this);
        }
    }

    public interface c<Data> {
        c.b.a.l.t.d<Data> a(Uri uri);
    }

    public static class d implements o<Uri, InputStream>, c<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentResolver f2652a;

        public d(ContentResolver contentResolver) {
            this.f2652a = contentResolver;
        }

        @Override // c.b.a.l.v.w.c
        public c.b.a.l.t.d<InputStream> a(Uri uri) {
            return new c.b.a.l.t.o(this.f2652a, uri);
        }

        @Override // c.b.a.l.v.o
        public n<Uri, InputStream> b(r rVar) {
            return new w(this);
        }
    }

    public w(c<Data> cVar) {
        this.f2649a = cVar;
    }

    @Override // c.b.a.l.v.n
    public n.a a(Uri uri, int i, int i2, c.b.a.l.o oVar) {
        Uri uri2 = uri;
        return new n.a(new c.b.a.q.d(uri2), this.f2649a.a(uri2));
    }

    @Override // c.b.a.l.v.n
    public boolean b(Uri uri) {
        return f2648b.contains(uri.getScheme());
    }
}
