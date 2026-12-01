package c.b.a.l.v;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class d implements n<File, ByteBuffer> {

    public static final class a implements c.b.a.l.t.d<ByteBuffer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final File f2584b;

        public a(File file) {
            this.f2584b = file;
        }

        @Override // c.b.a.l.t.d
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        @Override // c.b.a.l.t.d
        public void b() {
        }

        @Override // c.b.a.l.t.d
        public void cancel() {
        }

        @Override // c.b.a.l.t.d
        public c.b.a.l.a e() {
            return c.b.a.l.a.LOCAL;
        }

        @Override // c.b.a.l.t.d
        public void f(c.b.a.e eVar, c.b.a.l.t.d.a<? super ByteBuffer> aVar) {
            try {
                aVar.d(c.b.a.r.a.a(this.f2584b));
            } catch (IOException e2) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e2);
                }
                aVar.c(e2);
            }
        }
    }

    public static class b implements o<File, ByteBuffer> {
        @Override // c.b.a.l.v.o
        public n<File, ByteBuffer> b(r rVar) {
            return new d();
        }
    }

    @Override // c.b.a.l.v.n
    public n.a<ByteBuffer> a(File file, int i, int i2, c.b.a.l.o oVar) {
        File file2 = file;
        return new n.a<>(new c.b.a.q.d(file2), new a(file2));
    }

    @Override // c.b.a.l.v.n
    public /* bridge */ /* synthetic */ boolean b(File file) {
        return true;
    }
}
