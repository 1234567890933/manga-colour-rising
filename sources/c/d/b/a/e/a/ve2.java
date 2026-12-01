package c.d.b.a.e.a;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class ve2 implements ae2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7908b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7909c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7910d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ByteBuffer f7911e;
    public ByteBuffer f;
    public boolean g;

    public ve2() {
        ByteBuffer byteBuffer = ae2.f3467a;
        this.f7911e = byteBuffer;
        this.f = byteBuffer;
    }

    @Override // c.d.b.a.e.a.ae2
    public final boolean a() {
        int i = this.f7910d;
        return (i == 0 || i == 2) ? false : true;
    }

    @Override // c.d.b.a.e.a.ae2
    public final int b() {
        return this.f7909c;
    }

    @Override // c.d.b.a.e.a.ae2
    public final boolean c(int i, int i2, int i3) throws zd2 {
        if (i3 != 3 && i3 != 2 && i3 != Integer.MIN_VALUE && i3 != 1073741824) {
            throw new zd2(i, i2, i3);
        }
        if (this.f7908b == i && this.f7909c == i2 && this.f7910d == i3) {
            return false;
        }
        this.f7908b = i;
        this.f7909c = i2;
        this.f7910d = i3;
        if (i3 != 2) {
            return true;
        }
        this.f7911e = ae2.f3467a;
        return true;
    }

    @Override // c.d.b.a.e.a.ae2
    public final void d() {
        this.g = true;
    }

    @Override // c.d.b.a.e.a.ae2
    public final int e() {
        return 2;
    }

    @Override // c.d.b.a.e.a.ae2
    public final boolean f() {
        return this.g && this.f == ae2.f3467a;
    }

    @Override // c.d.b.a.e.a.ae2
    public final ByteBuffer g() {
        ByteBuffer byteBuffer = this.f;
        this.f = ae2.f3467a;
        return byteBuffer;
    }

    @Override // c.d.b.a.e.a.ae2
    public final void h() {
        i();
        this.f7911e = ae2.f3467a;
        this.f7908b = -1;
        this.f7909c = -1;
        this.f7910d = 0;
    }

    @Override // c.d.b.a.e.a.ae2
    public final void i() {
        this.f = ae2.f3467a;
        this.g = false;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0039  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0044 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0046 A[ADDED_TO_REGION, LOOP:0: B:19:0x0046->B:20:0x0048, LOOP_START, PHI: r0
      0x0046: PHI (r0v6 int) = (r0v0 int), (r0v7 int) binds: [B:18:0x0044, B:20:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0048 A[LOOP:0: B:19:0x0046->B:20:0x0048, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0061  */
    /* JADX WARN: Code duplicated, block: B:23:0x0067 A[ADDED_TO_REGION, LOOP:1: B:23:0x0067->B:24:0x0069, LOOP_START, PHI: r0
      0x0067: PHI (r0v4 int) = (r0v0 int), (r0v5 int) binds: [B:17:0x0042, B:24:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x0069 A[LOOP:1: B:23:0x0067->B:24:0x0069, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0080 A[ADDED_TO_REGION, LOOP:2: B:25:0x0080->B:26:0x0082, LOOP_START, PHI: r0
      0x0080: PHI (r0v1 int) = (r0v0 int), (r0v2 int) binds: [B:16:0x0040, B:26:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x0082 A[LOOP:2: B:25:0x0080->B:26:0x0082, LOOP_END] */
    @Override // c.d.b.a.e.a.ae2
    public final void j(ByteBuffer byteBuffer) {
        int i;
        int i2;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i3 = iLimit - iPosition;
        int i4 = this.f7910d;
        if (i4 != Integer.MIN_VALUE) {
            if (i4 != 3) {
                if (i4 != 1073741824) {
                    throw new IllegalStateException();
                }
                i = i3 / 2;
            }
            if (this.f7911e.capacity() < i) {
                this.f7911e = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
            } else {
                this.f7911e.clear();
            }
            i2 = this.f7910d;
            if (i2 != Integer.MIN_VALUE) {
                while (iPosition < iLimit) {
                    this.f7911e.put(byteBuffer.get(iPosition + 1));
                    this.f7911e.put(byteBuffer.get(iPosition + 2));
                    iPosition += 3;
                }
            } else if (i2 != 3) {
                while (iPosition < iLimit) {
                    this.f7911e.put((byte) 0);
                    this.f7911e.put((byte) ((byteBuffer.get(iPosition) & 255) - 128));
                    iPosition++;
                }
            } else {
                if (i2 == 1073741824) {
                    throw new IllegalStateException();
                }
                while (iPosition < iLimit) {
                    this.f7911e.put(byteBuffer.get(iPosition + 2));
                    this.f7911e.put(byteBuffer.get(iPosition + 3));
                    iPosition += 4;
                }
            }
            byteBuffer.position(byteBuffer.limit());
            this.f7911e.flip();
            this.f = this.f7911e;
        }
        i3 /= 3;
        i = i3 + i3;
        if (this.f7911e.capacity() < i) {
            this.f7911e = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f7911e.clear();
        }
        i2 = this.f7910d;
        if (i2 != Integer.MIN_VALUE) {
            while (iPosition < iLimit) {
                this.f7911e.put(byteBuffer.get(iPosition + 1));
                this.f7911e.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else if (i2 != 3) {
            while (iPosition < iLimit) {
                this.f7911e.put((byte) 0);
                this.f7911e.put((byte) ((byteBuffer.get(iPosition) & 255) - 128));
                iPosition++;
            }
        } else {
            if (i2 == 1073741824) {
                throw new IllegalStateException();
            }
            while (iPosition < iLimit) {
                this.f7911e.put(byteBuffer.get(iPosition + 2));
                this.f7911e.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        this.f7911e.flip();
        this.f = this.f7911e;
    }
}
