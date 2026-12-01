package c.d.b.a.e.d;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b.f.a<String, Uri> f9000a = new b.f.a<>();

    public static synchronized Uri a(String str) {
        Uri orDefault;
        b.f.a<String, Uri> aVar = f9000a;
        orDefault = aVar.getOrDefault(str, null);
        if (orDefault == null) {
            String strValueOf = String.valueOf(Uri.encode(str));
            orDefault = Uri.parse(strValueOf.length() != 0 ? "content://com.google.android.gms.phenotype/".concat(strValueOf) : new String("content://com.google.android.gms.phenotype/"));
            aVar.put(str, orDefault);
        }
        return orDefault;
    }
}
