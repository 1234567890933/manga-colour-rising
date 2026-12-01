package c.b.a.l;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class e extends IOException {
    public e(int i) {
        super(c.a.a.a.a.r("Http request failed with status code: ", i), null);
    }

    public e(String str) {
        super(str, null);
    }

    public e(String str, int i) {
        super(str, null);
    }
}
