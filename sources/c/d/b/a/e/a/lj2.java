package c.d.b.a.e.a;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class lj2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f5870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5873d;

    public lj2(Uri uri, byte[] bArr, long j, long j2, long j3) {
        wh1.Y(j >= 0);
        wh1.Y(j2 >= 0);
        wh1.Y(j3 > 0 || j3 == -1);
        this.f5870a = uri;
        this.f5871b = j;
        this.f5872c = j2;
        this.f5873d = j3;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f5870a);
        String string = Arrays.toString((byte[]) null);
        long j = this.f5871b;
        long j2 = this.f5872c;
        long j3 = this.f5873d;
        StringBuilder sb = new StringBuilder(c.a.a.a.a.b(strValueOf.length(), 93, String.valueOf(string).length(), "null".length()));
        c.a.a.a.a.k(sb, "DataSpec[", strValueOf, ", ", string);
        sb.append(", ");
        sb.append(j);
        sb.append(", ");
        sb.append(j2);
        sb.append(", ");
        sb.append(j3);
        sb.append(", null, 0]");
        return sb.toString();
    }
}
