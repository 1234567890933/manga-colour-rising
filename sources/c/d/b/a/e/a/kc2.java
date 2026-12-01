package c.d.b.a.e.a;

import java.lang.reflect.Method;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public final class kc2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final eb2 f5596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5598c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class<?>[] f5600e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile Method f5599d = null;
    public final CountDownLatch f = new CountDownLatch(1);

    public kc2(eb2 eb2Var, String str, String str2, Class<?>... clsArr) {
        this.f5596a = eb2Var;
        this.f5597b = str;
        this.f5598c = str2;
        this.f5600e = clsArr;
        eb2Var.f4296b.submit(new jc2(this));
    }

    public final String a(byte[] bArr, String str) {
        return new String(this.f5596a.f4298d.b(bArr, str), "UTF-8");
    }
}
