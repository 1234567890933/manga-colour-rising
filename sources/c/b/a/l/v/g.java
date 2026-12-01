package c.b.a.l.v;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class g implements c.b.a.l.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f2595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final URL f2596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f2598e;
    public URL f;
    public volatile byte[] g;
    public int h;

    public g(String str) {
        h hVar = h.f2599a;
        this.f2596c = null;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        this.f2597d = str;
        Objects.requireNonNull(hVar, "Argument must not be null");
        this.f2595b = hVar;
    }

    @Override // c.b.a.l.m
    public void b(MessageDigest messageDigest) {
        if (this.g == null) {
            this.g = c().getBytes(c.b.a.l.m.f2340a);
        }
        messageDigest.update(this.g);
    }

    public String c() {
        String str = this.f2597d;
        if (str != null) {
            return str;
        }
        URL url = this.f2596c;
        Objects.requireNonNull(url, "Argument must not be null");
        return url.toString();
    }

    public URL d() {
        if (this.f == null) {
            if (TextUtils.isEmpty(this.f2598e)) {
                String string = this.f2597d;
                if (TextUtils.isEmpty(string)) {
                    URL url = this.f2596c;
                    Objects.requireNonNull(url, "Argument must not be null");
                    string = url.toString();
                }
                this.f2598e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
            }
            this.f = new URL(this.f2598e);
        }
        return this.f;
    }

    @Override // c.b.a.l.m
    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return c().equals(gVar.c()) && this.f2595b.equals(gVar.f2595b);
    }

    @Override // c.b.a.l.m
    public int hashCode() {
        if (this.h == 0) {
            int iHashCode = c().hashCode();
            this.h = iHashCode;
            this.h = this.f2595b.hashCode() + (iHashCode * 31);
        }
        return this.h;
    }

    public String toString() {
        return c();
    }

    public g(URL url) {
        h hVar = h.f2599a;
        Objects.requireNonNull(url, "Argument must not be null");
        this.f2596c = url;
        this.f2597d = null;
        Objects.requireNonNull(hVar, "Argument must not be null");
        this.f2595b = hVar;
    }
}
