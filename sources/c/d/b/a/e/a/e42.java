package c.d.b.a.e.a;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class e42 extends IOException {
    /* JADX WARN: Illegal instructions before constructor call */
    public e42(String str, Throwable th) {
        String strValueOf = String.valueOf(str);
        super(strValueOf.length() != 0 ? "CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(strValueOf) : new String("CodedOutputStream was writing to a flat byte array and ran out of space.: "), th);
    }

    public e42(Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
    }
}
