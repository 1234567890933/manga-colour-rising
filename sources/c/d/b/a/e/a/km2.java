package c.d.b.a.e.a;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class km2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ByteArrayOutputStream f5676a = new ByteArrayOutputStream(4096);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Base64OutputStream f5677b = new Base64OutputStream(this.f5676a, 10);

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        try {
            this.f5677b.close();
        } catch (IOException e2) {
            b.v.c.p1("HashManager: Unable to convert to Base64.", e2);
        }
        try {
            try {
                this.f5676a.close();
                string = this.f5676a.toString();
            } catch (IOException e3) {
                b.v.c.p1("HashManager: Unable to convert to Base64.", e3);
                string = "";
            }
            return string;
        } finally {
            this.f5676a = null;
            this.f5677b = null;
        }
    }
}
