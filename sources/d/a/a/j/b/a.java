package d.a.a.j.b;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ByteBuffer f10841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f10842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10843c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f10844d = true;

    public a() {
        a(new int[]{0});
    }

    public a(int[] iArr) {
        a(iArr);
    }

    public static int b(int[] iArr) {
        c.d.b.b.a.c(iArr, "Shape cannot be null.");
        int i = 1;
        for (int i2 : iArr) {
            i *= i2;
        }
        return i;
    }

    public static a d(int[] iArr, d.a.a.a aVar) {
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            return new b(iArr);
        }
        if (iOrdinal == 2) {
            return new c(iArr);
        }
        throw new AssertionError("TensorBuffer does not support data type: " + aVar);
    }

    public static boolean h(int[] iArr) {
        if (iArr.length == 0) {
            return true;
        }
        for (int i : iArr) {
            if (i < 0) {
                return false;
            }
        }
        return true;
    }

    public final void a(int[] iArr) {
        c.d.b.b.a.c(iArr, "TensorBuffer shape cannot be null.");
        c.d.b.b.a.b(h(iArr), "Values in TensorBuffer shape should be non-negative.");
        int iB = b(iArr);
        this.f10842b = (int[]) iArr.clone();
        if (this.f10843c == iB) {
            return;
        }
        this.f10843c = iB;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(g() * iB);
        this.f10841a = byteBufferAllocateDirect;
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
    }

    public synchronized void c() {
        if (this.f10841a.isReadOnly()) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.f10841a.capacity());
            byteBufferAllocateDirect.order(this.f10841a.order());
            byteBufferAllocateDirect.put(this.f10841a);
            byteBufferAllocateDirect.rewind();
            this.f10841a = byteBufferAllocateDirect;
        }
    }

    public abstract d.a.a.a e();

    public abstract int[] f();

    public abstract int g();

    public abstract void i(float[] fArr, int[] iArr);

    public void j(int[] iArr) {
        if (this.f10844d) {
            a(iArr);
        } else {
            if (!Arrays.equals(iArr, this.f10842b)) {
                throw new IllegalArgumentException();
            }
            this.f10842b = (int[]) iArr.clone();
        }
    }
}
