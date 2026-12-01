package c.b.a.l.w.d;

import c.b.a.l.t.e;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class a implements e<ByteBuffer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f2756a;

    /* JADX INFO: renamed from: c.b.a.l.w.d.a$a, reason: collision with other inner class name */
    public static class C0070a implements e.a<ByteBuffer> {
        @Override // c.b.a.l.t.e.a
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        @Override // c.b.a.l.t.e.a
        public e<ByteBuffer> b(ByteBuffer byteBuffer) {
            return new a(byteBuffer);
        }
    }

    public a(ByteBuffer byteBuffer) {
        this.f2756a = byteBuffer;
    }

    @Override // c.b.a.l.t.e
    public ByteBuffer a() {
        this.f2756a.position(0);
        return this.f2756a;
    }

    @Override // c.b.a.l.t.e
    public void b() {
    }
}
