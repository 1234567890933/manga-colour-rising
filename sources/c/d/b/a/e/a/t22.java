package c.d.b.a.e.a;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes.dex */
public final class t22 extends ThreadLocal<SecureRandom> {
    @Override // java.lang.ThreadLocal
    public final /* bridge */ /* synthetic */ SecureRandom initialValue() {
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextLong();
        return secureRandom;
    }
}
