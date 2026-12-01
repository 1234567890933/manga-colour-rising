package c.d.b.a.e.a;

import java.security.Provider;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes.dex */
public final class g22 implements l22<Cipher> {
    @Override // c.d.b.a.e.a.l22
    public final /* bridge */ /* synthetic */ Cipher a(String str, Provider provider) {
        return provider == null ? Cipher.getInstance(str) : Cipher.getInstance(str, provider);
    }
}
