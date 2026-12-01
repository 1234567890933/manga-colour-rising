package c.b.a.l.w.c;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public interface s {

    public static final class a implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c.b.a.l.t.k f2732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c.b.a.l.u.c0.b f2733b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<ImageHeaderParser> f2734c;

        public a(InputStream inputStream, List<ImageHeaderParser> list, c.b.a.l.u.c0.b bVar) {
            Objects.requireNonNull(bVar, "Argument must not be null");
            this.f2733b = bVar;
            Objects.requireNonNull(list, "Argument must not be null");
            this.f2734c = list;
            this.f2732a = new c.b.a.l.t.k(inputStream, bVar);
        }

        @Override // c.b.a.l.w.c.s
        public Bitmap a(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(this.f2732a.a(), null, options);
        }

        @Override // c.b.a.l.w.c.s
        public void b() {
            w wVar = this.f2732a.f2368a;
            synchronized (wVar) {
                wVar.f2744d = wVar.f2742b.length;
            }
        }

        @Override // c.b.a.l.w.c.s
        public int c() {
            return b.v.c.x(this.f2734c, this.f2732a.a(), this.f2733b);
        }

        @Override // c.b.a.l.w.c.s
        public ImageHeaderParser.ImageType d() {
            return b.v.c.z(this.f2734c, this.f2732a.a(), this.f2733b);
        }
    }

    public static final class b implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c.b.a.l.u.c0.b f2735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<ImageHeaderParser> f2736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c.b.a.l.t.m f2737c;

        public b(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, c.b.a.l.u.c0.b bVar) {
            Objects.requireNonNull(bVar, "Argument must not be null");
            this.f2735a = bVar;
            Objects.requireNonNull(list, "Argument must not be null");
            this.f2736b = list;
            this.f2737c = new c.b.a.l.t.m(parcelFileDescriptor);
        }

        @Override // c.b.a.l.w.c.s
        public Bitmap a(BitmapFactory.Options options) {
            return BitmapFactory.decodeFileDescriptor(this.f2737c.a().getFileDescriptor(), null, options);
        }

        @Override // c.b.a.l.w.c.s
        public void b() {
        }

        @Override // c.b.a.l.w.c.s
        public int c() {
            return b.v.c.y(this.f2736b, new c.b.a.l.j(this.f2737c, this.f2735a));
        }

        @Override // c.b.a.l.w.c.s
        public ImageHeaderParser.ImageType d() {
            return b.v.c.A(this.f2736b, new c.b.a.l.h(this.f2737c, this.f2735a));
        }
    }

    Bitmap a(BitmapFactory.Options options);

    void b();

    int c();

    ImageHeaderParser.ImageType d();
}
