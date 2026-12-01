package c.d.b.a.e.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class pf {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Comparator<byte[]> f6655d = new qe();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<byte[]> f6656a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<byte[]> f6657b = new ArrayList(64);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6658c = 0;

    public pf(int i) {
    }

    public final synchronized byte[] a(int i) {
        for (int i2 = 0; i2 < this.f6657b.size(); i2++) {
            byte[] bArr = this.f6657b.get(i2);
            int length = bArr.length;
            if (length >= i) {
                this.f6658c -= length;
                this.f6657b.remove(i2);
                this.f6656a.remove(bArr);
                return bArr;
            }
        }
        return new byte[i];
    }

    public final synchronized void b(byte[] bArr) {
        if (bArr != null) {
            int length = bArr.length;
            if (length <= 4096) {
                this.f6656a.add(bArr);
                int iBinarySearch = Collections.binarySearch(this.f6657b, bArr, f6655d);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                this.f6657b.add(iBinarySearch, bArr);
                this.f6658c += length;
                synchronized (this) {
                    while (this.f6658c > 4096) {
                        byte[] bArrRemove = this.f6656a.remove(0);
                        this.f6657b.remove(bArrRemove);
                        this.f6658c -= bArrRemove.length;
                    }
                }
            }
        }
    }
}
