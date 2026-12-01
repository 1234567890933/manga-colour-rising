package c.d.b.a.e.a;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class j52 extends IOException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f5329b = 0;

    public j52(String str) {
        super(str);
    }

    public static j52 a() {
        return new j52("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static j52 b() {
        return new j52("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static j52 c() {
        return new j52("CodedInputStream encountered a malformed varint.");
    }

    public static j52 d() {
        return new j52("Protocol message contained an invalid tag (zero).");
    }

    public static j52 e() {
        return new j52("Protocol message end-group tag did not match expected tag.");
    }

    public static j52 f() {
        return new j52("Failed to parse the message.");
    }

    public static j52 g() {
        return new j52("Protocol message had invalid UTF-8.");
    }
}
