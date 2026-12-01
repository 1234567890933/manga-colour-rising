package c.d.b.a.e.a;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class jn2 extends c.d.b.a.b.i.k.a {
    public static final Parcelable.Creator<jn2> CREATOR = new kn2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5453e;
    public final String f;
    public final Bundle g;
    public final boolean h;
    public long i;
    public String j;
    public int k;

    public jn2(String str, long j, String str2, String str3, String str4, Bundle bundle, boolean z, long j2, String str5, int i) {
        this.f5450b = str;
        this.f5451c = j;
        this.f5452d = str2 == null ? "" : str2;
        this.f5453e = str3 == null ? "" : str3;
        this.f = str4 == null ? "" : str4;
        this.g = bundle == null ? new Bundle() : bundle;
        this.h = z;
        this.i = j2;
        this.j = str5;
        this.k = i;
    }

    public static jn2 t(Uri uri) {
        try {
            if (!"gcache".equals(uri.getScheme())) {
                return null;
            }
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments.size() != 2) {
                int size = pathSegments.size();
                StringBuilder sb = new StringBuilder(62);
                sb.append("Expected 2 path parts for namespace and id, found :");
                sb.append(size);
                b.v.c.t1(sb.toString());
                return null;
            }
            String str = pathSegments.get(0);
            String str2 = pathSegments.get(1);
            String host = uri.getHost();
            String queryParameter = uri.getQueryParameter("url");
            boolean zEquals = "1".equals(uri.getQueryParameter("read_only"));
            String queryParameter2 = uri.getQueryParameter("expiration");
            long j = queryParameter2 == null ? 0L : Long.parseLong(queryParameter2);
            Bundle bundle = new Bundle();
            for (String str3 : uri.getQueryParameterNames()) {
                if (str3.startsWith("tag.")) {
                    bundle.putString(str3.substring(4), uri.getQueryParameter(str3));
                }
            }
            return new jn2(queryParameter, j, host, str, str2, bundle, zEquals, 0L, "", 0);
        } catch (NullPointerException | NumberFormatException e2) {
            b.v.c.w1("Unable to parse Uri into cache offering.", e2);
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = b.v.c.D0(parcel, 20293);
        b.v.c.c0(parcel, 2, this.f5450b, false);
        long j = this.f5451c;
        parcel.writeInt(524291);
        parcel.writeLong(j);
        b.v.c.c0(parcel, 4, this.f5452d, false);
        b.v.c.c0(parcel, 5, this.f5453e, false);
        b.v.c.c0(parcel, 6, this.f, false);
        b.v.c.Y(parcel, 7, this.g, false);
        boolean z = this.h;
        parcel.writeInt(262152);
        parcel.writeInt(z ? 1 : 0);
        long j2 = this.i;
        parcel.writeInt(524297);
        parcel.writeLong(j2);
        b.v.c.c0(parcel, 10, this.j, false);
        int i2 = this.k;
        parcel.writeInt(262155);
        parcel.writeInt(i2);
        b.v.c.X0(parcel, iD0);
    }
}
