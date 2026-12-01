package c.d.b.a.f.b;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a4 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b4 f9280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Throwable f9282d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f9283e;
    public final String f;
    public final Map<String, List<String>> g;

    public a4(String str, b4 b4Var, int i, Throwable th, byte[] bArr, Map map, y3 y3Var) {
        Objects.requireNonNull(b4Var, "null reference");
        this.f9280b = b4Var;
        this.f9281c = i;
        this.f9282d = th;
        this.f9283e = bArr;
        this.f = str;
        this.g = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9280b.a(this.f, this.f9281c, this.f9282d, this.f9283e, this.g);
    }
}
