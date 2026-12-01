package c.b.a.l.v;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class b<Data> implements n<byte[], Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0065b<Data> f2581a;

    public static class a implements o<byte[], ByteBuffer> {

        /* JADX INFO: renamed from: c.b.a.l.v.b$a$a, reason: collision with other inner class name */
        public class C0064a implements InterfaceC0065b<ByteBuffer> {
            public C0064a(a aVar) {
            }

            @Override // c.b.a.l.v.b.InterfaceC0065b
            public Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            @Override // c.b.a.l.v.b.InterfaceC0065b
            public ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // c.b.a.l.v.o
        public n<byte[], ByteBuffer> b(r rVar) {
            return new b(new C0064a(this));
        }
    }

    /* JADX INFO: renamed from: c.b.a.l.v.b$b, reason: collision with other inner class name */
    public interface InterfaceC0065b<Data> {
        Class<Data> a();

        Data b(byte[] bArr);
    }

    public static class c<Data> implements c.b.a.l.t.d<Data> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f2582b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final InterfaceC0065b<Data> f2583c;

        public c(byte[] bArr, InterfaceC0065b<Data> interfaceC0065b) {
            this.f2582b = bArr;
            this.f2583c = interfaceC0065b;
        }

        @Override // c.b.a.l.t.d
        public Class<Data> a() {
            return this.f2583c.a();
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
        public void f(c.b.a.e eVar, c.b.a.l.t.d.a<? super Data> aVar) {
            aVar.d(this.f2583c.b(this.f2582b));
        }
    }

    public static class d implements o<byte[], InputStream> {

        public class a implements InterfaceC0065b<InputStream> {
            public a(d dVar) {
            }

            @Override // c.b.a.l.v.b.InterfaceC0065b
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // c.b.a.l.v.b.InterfaceC0065b
            public InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // c.b.a.l.v.o
        public n<byte[], InputStream> b(r rVar) {
            return new b(new a(this));
        }
    }

    public b(InterfaceC0065b<Data> interfaceC0065b) {
        this.f2581a = interfaceC0065b;
    }

    @Override // c.b.a.l.v.n
    public n.a a(byte[] bArr, int i, int i2, c.b.a.l.o oVar) {
        byte[] bArr2 = bArr;
        return new n.a(new c.b.a.q.d(bArr2), new c(bArr2, this.f2581a));
    }

    @Override // c.b.a.l.v.n
    public /* bridge */ /* synthetic */ boolean b(byte[] bArr) {
        return true;
    }
}
