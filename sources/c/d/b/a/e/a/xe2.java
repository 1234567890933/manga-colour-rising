package c.d.b.a.e.a;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class xe2 implements ae2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public we2 f8353d;
    public ByteBuffer g;
    public ShortBuffer h;
    public ByteBuffer i;
    public long j;
    public long k;
    public boolean l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f8354e = 1.0f;
    public float f = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8351b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8352c = -1;

    public xe2() {
        ByteBuffer byteBuffer = ae2.f3467a;
        this.g = byteBuffer;
        this.h = byteBuffer.asShortBuffer();
        this.i = byteBuffer;
    }

    @Override // c.d.b.a.e.a.ae2
    public final boolean a() {
        return Math.abs(this.f8354e + (-1.0f)) >= 0.01f || Math.abs(this.f + (-1.0f)) >= 0.01f;
    }

    @Override // c.d.b.a.e.a.ae2
    public final int b() {
        return this.f8351b;
    }

    @Override // c.d.b.a.e.a.ae2
    public final boolean c(int i, int i2, int i3) throws zd2 {
        if (i3 != 2) {
            throw new zd2(i, i2, i3);
        }
        if (this.f8352c == i && this.f8351b == i2) {
            return false;
        }
        this.f8352c = i;
        this.f8351b = i2;
        return true;
    }

    @Override // c.d.b.a.e.a.ae2
    public final void d() {
        int i;
        we2 we2Var = this.f8353d;
        int i2 = we2Var.q;
        float f = we2Var.o;
        float f2 = we2Var.p;
        int i3 = we2Var.r + ((int) ((((i2 / (f / f2)) + we2Var.s) / f2) + 0.5f));
        int i4 = we2Var.f8139e;
        we2Var.b(i4 + i4 + i2);
        int i5 = 0;
        while (true) {
            int i6 = we2Var.f8139e;
            i = i6 + i6;
            int i7 = we2Var.f8136b;
            if (i5 >= i * i7) {
                break;
            }
            we2Var.h[(i7 * i2) + i5] = 0;
            i5++;
        }
        we2Var.q += i;
        we2Var.f();
        if (we2Var.r > i3) {
            we2Var.r = i3;
        }
        we2Var.q = 0;
        we2Var.t = 0;
        we2Var.s = 0;
        this.l = true;
    }

    @Override // c.d.b.a.e.a.ae2
    public final int e() {
        return 2;
    }

    @Override // c.d.b.a.e.a.ae2
    public final boolean f() {
        we2 we2Var;
        return this.l && ((we2Var = this.f8353d) == null || we2Var.r == 0);
    }

    @Override // c.d.b.a.e.a.ae2
    public final ByteBuffer g() {
        ByteBuffer byteBuffer = this.i;
        this.i = ae2.f3467a;
        return byteBuffer;
    }

    @Override // c.d.b.a.e.a.ae2
    public final void h() {
        this.f8353d = null;
        ByteBuffer byteBuffer = ae2.f3467a;
        this.g = byteBuffer;
        this.h = byteBuffer.asShortBuffer();
        this.i = byteBuffer;
        this.f8351b = -1;
        this.f8352c = -1;
        this.j = 0L;
        this.k = 0L;
        this.l = false;
    }

    @Override // c.d.b.a.e.a.ae2
    public final void i() {
        we2 we2Var = new we2(this.f8352c, this.f8351b);
        this.f8353d = we2Var;
        we2Var.o = this.f8354e;
        we2Var.p = this.f;
        this.i = ae2.f3467a;
        this.j = 0L;
        this.k = 0L;
        this.l = false;
    }

    @Override // c.d.b.a.e.a.ae2
    public final void j(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.j += (long) iRemaining;
            we2 we2Var = this.f8353d;
            Objects.requireNonNull(we2Var);
            int iRemaining2 = shortBufferAsShortBuffer.remaining();
            int i = we2Var.f8136b;
            int i2 = iRemaining2 / i;
            int i3 = i * i2;
            we2Var.b(i2);
            shortBufferAsShortBuffer.get(we2Var.h, we2Var.q * we2Var.f8136b, (i3 + i3) / 2);
            we2Var.q += i2;
            we2Var.f();
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
        int i4 = this.f8353d.r * this.f8351b;
        int i5 = i4 + i4;
        if (i5 > 0) {
            if (this.g.capacity() < i5) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i5).order(ByteOrder.nativeOrder());
                this.g = byteBufferOrder;
                this.h = byteBufferOrder.asShortBuffer();
            } else {
                this.g.clear();
                this.h.clear();
            }
            we2 we2Var2 = this.f8353d;
            ShortBuffer shortBuffer = this.h;
            Objects.requireNonNull(we2Var2);
            int iMin = Math.min(shortBuffer.remaining() / we2Var2.f8136b, we2Var2.r);
            shortBuffer.put(we2Var2.j, 0, we2Var2.f8136b * iMin);
            int i6 = we2Var2.r - iMin;
            we2Var2.r = i6;
            short[] sArr = we2Var2.j;
            int i7 = we2Var2.f8136b;
            System.arraycopy(sArr, iMin * i7, sArr, 0, i6 * i7);
            this.k += (long) i5;
            this.g.limit(i5);
            this.i = this.g;
        }
    }
}
