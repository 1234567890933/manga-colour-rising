package c.d.b.a.e.a;

import java.security.Provider;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes.dex */
public final class k22 implements l22<Mac> {
    @Override // c.d.b.a.e.a.l22
    public final /* bridge */ /* synthetic */ Mac a(String str, Provider provider) {
        return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
    }
}
