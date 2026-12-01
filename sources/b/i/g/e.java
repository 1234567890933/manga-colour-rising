package b.i.g;

import android.util.Base64;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<List<byte[]>> f1439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f1440e;

    public e(String str, String str2, String str3, List<List<byte[]>> list) {
        this.f1436a = str;
        this.f1437b = str2;
        this.f1438c = str3;
        Objects.requireNonNull(list);
        this.f1439d = list;
        this.f1440e = str + "-" + str2 + "-" + str3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sbJ = c.a.a.a.a.j("FontRequest {mProviderAuthority: ");
        sbJ.append(this.f1436a);
        sbJ.append(", mProviderPackage: ");
        sbJ.append(this.f1437b);
        sbJ.append(", mQuery: ");
        sbJ.append(this.f1438c);
        sbJ.append(", mCertificates:");
        sb.append(sbJ.toString());
        for (int i = 0; i < this.f1439d.size(); i++) {
            sb.append(" [");
            List<byte[]> list = this.f1439d.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        return c.a.a.a.a.f(sb, "}", "mCertificatesArray: 0");
    }
}
