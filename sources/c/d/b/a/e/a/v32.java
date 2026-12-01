package c.d.b.a.e.a;

import java.io.OutputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class v32 extends OutputStream {
    public static final byte[] g = new byte[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7850d;
    public int f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7848b = 128;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<x32> f7849c = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f7851e = new byte[128];

    public v32(int i) {
    }

    public final synchronized x32 a() {
        int i = this.f;
        byte[] bArr = this.f7851e;
        int length = bArr.length;
        if (i >= length) {
            this.f7849c.add(new u32(bArr));
            this.f7851e = g;
        } else if (i > 0) {
            byte[] bArr2 = new byte[i];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(length, i));
            this.f7849c.add(new u32(bArr2));
        }
        this.f7850d += this.f;
        this.f = 0;
        return x32.F(this.f7849c);
    }

    public final void c(int i) {
        this.f7849c.add(new u32(this.f7851e));
        int length = this.f7850d + this.f7851e.length;
        this.f7850d = length;
        this.f7851e = new byte[Math.max(this.f7848b, Math.max(i, length >>> 1))];
        this.f = 0;
    }

    public final String toString() {
        int i;
        Object[] objArr = new Object[2];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        synchronized (this) {
            i = this.f7850d + this.f;
        }
        objArr[1] = Integer.valueOf(i);
        return String.format("<ByteString.Output@%s size=%d>", objArr);
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i) {
        if (this.f == this.f7851e.length) {
            c(1);
        }
        byte[] bArr = this.f7851e;
        int i2 = this.f;
        this.f = i2 + 1;
        bArr[i2] = (byte) i;
    }

    @Override // java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i, int i2) {
        byte[] bArr2 = this.f7851e;
        int length = bArr2.length;
        int i3 = this.f;
        int i4 = length - i3;
        if (i2 <= i4) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.f += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i4);
        int i5 = i2 - i4;
        c(i5);
        System.arraycopy(bArr, i + i4, this.f7851e, 0, i5);
        this.f = i5;
    }
}
