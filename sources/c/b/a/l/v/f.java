package c.b.a.l.v;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class f<Data> implements n<File, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<Data> f2590a;

    public static class a<Data> implements o<File, Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d<Data> f2591a;

        public a(d<Data> dVar) {
            this.f2591a = dVar;
        }

        @Override // c.b.a.l.v.o
        public final n<File, Data> b(r rVar) {
            return new f(this.f2591a);
        }
    }

    public static class b extends a<ParcelFileDescriptor> {

        public class a implements d<ParcelFileDescriptor> {
            @Override // c.b.a.l.v.f.d
            public Class<ParcelFileDescriptor> a() {
                return ParcelFileDescriptor.class;
            }

            @Override // c.b.a.l.v.f.d
            public ParcelFileDescriptor b(File file) {
                return ParcelFileDescriptor.open(file, 268435456);
            }

            @Override // c.b.a.l.v.f.d
            public void c(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                parcelFileDescriptor.close();
            }
        }

        public b() {
            super(new a());
        }
    }

    public static final class c<Data> implements c.b.a.l.t.d<Data> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final File f2592b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d<Data> f2593c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Data f2594d;

        public c(File file, d<Data> dVar) {
            this.f2592b = file;
            this.f2593c = dVar;
        }

        @Override // c.b.a.l.t.d
        public Class<Data> a() {
            return this.f2593c.a();
        }

        @Override // c.b.a.l.t.d
        public void b() {
            Data data = this.f2594d;
            if (data != null) {
                try {
                    this.f2593c.c(data);
                } catch (IOException unused) {
                }
            }
        }

        @Override // c.b.a.l.t.d
        public void cancel() {
        }

        @Override // c.b.a.l.t.d
        public c.b.a.l.a e() {
            return c.b.a.l.a.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r3v3, types: [Data, java.lang.Object] */
        @Override // c.b.a.l.t.d
        public void f(c.b.a.e eVar, c.b.a.l.t.d.a<? super Data> aVar) {
            try {
                Data dataB = this.f2593c.b(this.f2592b);
                this.f2594d = dataB;
                aVar.d(dataB);
            } catch (FileNotFoundException e2) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e2);
                }
                aVar.c(e2);
            }
        }
    }

    public interface d<Data> {
        Class<Data> a();

        Data b(File file);

        void c(Data data);
    }

    public static class e extends a<InputStream> {

        public class a implements d<InputStream> {
            @Override // c.b.a.l.v.f.d
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // c.b.a.l.v.f.d
            public InputStream b(File file) {
                return new FileInputStream(file);
            }

            @Override // c.b.a.l.v.f.d
            public void c(InputStream inputStream) throws IOException {
                inputStream.close();
            }
        }

        public e() {
            super(new a());
        }
    }

    public f(d<Data> dVar) {
        this.f2590a = dVar;
    }

    @Override // c.b.a.l.v.n
    public n.a a(File file, int i, int i2, c.b.a.l.o oVar) {
        File file2 = file;
        return new n.a(new c.b.a.q.d(file2), new c(file2, this.f2590a));
    }

    @Override // c.b.a.l.v.n
    public /* bridge */ /* synthetic */ boolean b(File file) {
        return true;
    }
}
