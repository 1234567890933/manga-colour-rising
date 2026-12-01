package c.d.b.a.e.a;

import java.security.GeneralSecurityException;
import java.security.interfaces.ECPublicKey;

/* JADX INFO: loaded from: classes.dex */
public final class c22 implements yt1 {
    public static final byte[] f = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d22 f3829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f3831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final vw1 f3832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3833e;

    public c22(ECPublicKey eCPublicKey, byte[] bArr, String str, int i, vw1 vw1Var) throws GeneralSecurityException {
        wh1.X(eCPublicKey.getW(), eCPublicKey.getParams().getCurve());
        this.f3829a = new d22(eCPublicKey);
        this.f3831c = bArr;
        this.f3830b = str;
        this.f3833e = i;
        this.f3832d = vw1Var;
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // c.d.b.a.e.a.yt1
    public final byte[] a(byte[] r18, byte[] r19) {
        /*
            Method dump skipped, instruction units count: 1274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.c22.a(byte[], byte[]):byte[]");
    }
}
