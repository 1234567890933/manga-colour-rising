package c.d.b.a.e.a;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes.dex */
public final class q22 extends ThreadLocal<Mac> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r22 f6800a;

    public q22(r22 r22Var) {
        this.f6800a = r22Var;
    }

    @Override // java.lang.ThreadLocal
    public final Mac initialValue() {
        try {
            Mac macA = f22.f.a(this.f6800a.f6997b);
            macA.init(this.f6800a.f6998c);
            return macA;
        } catch (GeneralSecurityException e2) {
            throw new IllegalStateException(e2);
        }
    }
}
