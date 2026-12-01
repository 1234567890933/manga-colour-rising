package c.d.b.a.e.d;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class e5 extends IOException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f8936b = 0;

    public e5(String str) {
        super(str);
    }

    public static e5 a() {
        return new e5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static e5 b() {
        return new e5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static e5 c() {
        return new e5("Protocol message contained an invalid tag (zero).");
    }

    public static e5 d() {
        return new e5("Failed to parse the message.");
    }

    public static e5 e() {
        return new e5("Protocol message had invalid UTF-8.");
    }
}
