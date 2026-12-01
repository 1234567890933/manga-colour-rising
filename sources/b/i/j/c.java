package b.i.j;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClipData f1533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Uri f1536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f1537e;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ClipData f1538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1539b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1540c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Uri f1541d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Bundle f1542e;

        public a(ClipData clipData, int i) {
            this.f1538a = clipData;
            this.f1539b = i;
        }
    }

    public c(a aVar) {
        ClipData clipData = aVar.f1538a;
        Objects.requireNonNull(clipData);
        this.f1533a = clipData;
        int i = aVar.f1539b;
        if (i < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", "source", 0, 3));
        }
        if (i > 3) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", "source", 0, 3));
        }
        this.f1534b = i;
        int i2 = aVar.f1540c;
        if ((i2 & 1) == i2) {
            this.f1535c = i2;
            this.f1536d = aVar.f1541d;
            this.f1537e = aVar.f1542e;
        } else {
            StringBuilder sbJ = c.a.a.a.a.j("Requested flags 0x");
            sbJ.append(Integer.toHexString(i2));
            sbJ.append(", but only 0x");
            sbJ.append(Integer.toHexString(1));
            sbJ.append(" are allowed");
            throw new IllegalArgumentException(sbJ.toString());
        }
    }

    public String toString() {
        String strValueOf;
        String string;
        StringBuilder sbJ = c.a.a.a.a.j("ContentInfoCompat{clip=");
        sbJ.append(this.f1533a.getDescription());
        sbJ.append(", source=");
        int i = this.f1534b;
        if (i == 0) {
            strValueOf = "SOURCE_APP";
        } else if (i == 1) {
            strValueOf = "SOURCE_CLIPBOARD";
        } else if (i != 2) {
            strValueOf = i != 3 ? String.valueOf(i) : "SOURCE_DRAG_AND_DROP";
        } else {
            strValueOf = "SOURCE_INPUT_METHOD";
        }
        sbJ.append(strValueOf);
        sbJ.append(", flags=");
        int i2 = this.f1535c;
        sbJ.append((i2 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i2));
        if (this.f1536d == null) {
            string = "";
        } else {
            StringBuilder sbJ2 = c.a.a.a.a.j(", hasLinkUri(");
            sbJ2.append(this.f1536d.toString().length());
            sbJ2.append(")");
            string = sbJ2.toString();
        }
        sbJ.append(string);
        return c.a.a.a.a.f(sbJ, this.f1537e != null ? ", hasExtras" : "", "}");
    }
}
