package c.d.b.a.e.a;

import java.security.Provider;
import javax.crypto.KeyAgreement;

/* JADX INFO: loaded from: classes.dex */
public final class h22 implements l22<KeyAgreement> {
    @Override // c.d.b.a.e.a.l22
    public final /* bridge */ /* synthetic */ KeyAgreement a(String str, Provider provider) {
        return provider == null ? KeyAgreement.getInstance(str) : KeyAgreement.getInstance(str, provider);
    }
}
