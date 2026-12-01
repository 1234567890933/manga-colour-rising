package c.d.b.a.e.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class qf2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f6866a;

    public qf2(byte[] bArr) {
        this.f6866a = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && qf2.class == obj.getClass() && Arrays.equals(this.f6866a, ((qf2) obj).f6866a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f6866a) + 31;
    }
}
