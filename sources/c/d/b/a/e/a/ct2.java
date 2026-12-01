package c.d.b.a.e.a;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import java.util.UUID;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ct2 {
    public static final ct2 j = new ct2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final im f3976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final at2 f3977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p2 f3979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q2 f3980e;
    public final u2 f;
    public final tm g;
    public final Random h;
    public final WeakHashMap<c.d.b.a.a.a0.a, String> i;

    public ct2() {
        im imVar = new im();
        at2 at2Var = new at2(new cs2(), new bs2(), new q1(), new c7(), new jj(), new lg(), new d7());
        p2 p2Var = new p2();
        q2 q2Var = new q2();
        u2 u2Var = new u2();
        UUID uuidRandomUUID = UUID.randomUUID();
        byte[] byteArray = BigInteger.valueOf(uuidRandomUUID.getLeastSignificantBits()).toByteArray();
        byte[] byteArray2 = BigInteger.valueOf(uuidRandomUUID.getMostSignificantBits()).toByteArray();
        String string = new BigInteger(1, byteArray).toString();
        for (int i = 0; i < 2; i++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(byteArray);
                messageDigest.update(byteArray2);
                byte[] bArr = new byte[8];
                System.arraycopy(messageDigest.digest(), 0, bArr, 0, 8);
                string = new BigInteger(1, bArr).toString();
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        tm tmVar = new tm(0, 210402000, true, false, false);
        Random random = new Random();
        WeakHashMap<c.d.b.a.a.a0.a, String> weakHashMap = new WeakHashMap<>();
        this.f3976a = imVar;
        this.f3977b = at2Var;
        this.f3979d = p2Var;
        this.f3980e = q2Var;
        this.f = u2Var;
        this.f3978c = string;
        this.g = tmVar;
        this.h = random;
        this.i = weakHashMap;
    }
}
