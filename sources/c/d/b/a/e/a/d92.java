package c.d.b.a.e.a;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class d92 implements ty {
    public static final k92 i = k92.b(d92.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4060b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ByteBuffer f4063e;
    public long f;
    public aq h;
    public long g = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4062d = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4061c = true;

    public d92(String str) {
        this.f4060b = str;
    }

    @Override // c.d.b.a.e.a.ty
    public final String a() {
        return this.f4060b;
    }

    public final synchronized void b() {
        if (this.f4062d) {
            return;
        }
        try {
            k92 k92Var = i;
            String str = this.f4060b;
            k92Var.a(str.length() != 0 ? "mem mapping ".concat(str) : new String("mem mapping "));
            this.f4063e = this.h.f(this.f, this.g);
            this.f4062d = true;
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // c.d.b.a.e.a.ty
    public final void c(aq aqVar, ByteBuffer byteBuffer, long j, zv zvVar) {
        this.f = aqVar.c();
        byteBuffer.remaining();
        this.g = j;
        this.h = aqVar;
        aqVar.d(aqVar.c() + j);
        this.f4062d = false;
        this.f4061c = false;
        f();
    }

    @Override // c.d.b.a.e.a.ty
    public final void d(uz uzVar) {
    }

    public abstract void e(ByteBuffer byteBuffer);

    public final synchronized void f() {
        b();
        k92 k92Var = i;
        String str = this.f4060b;
        k92Var.a(str.length() != 0 ? "parsing details of ".concat(str) : new String("parsing details of "));
        ByteBuffer byteBuffer = this.f4063e;
        if (byteBuffer != null) {
            this.f4061c = true;
            byteBuffer.rewind();
            e(byteBuffer);
            if (byteBuffer.remaining() > 0) {
                byteBuffer.slice();
            }
            this.f4063e = null;
        }
    }
}
