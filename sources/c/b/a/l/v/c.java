package c.b.a.l.v;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class c implements c.b.a.l.d<ByteBuffer> {
    @Override // c.b.a.l.d
    public boolean a(ByteBuffer byteBuffer, File file, c.b.a.l.o oVar) throws Throwable {
        try {
            c.b.a.r.a.b(byteBuffer, file);
            return true;
        } catch (IOException e2) {
            if (Log.isLoggable("ByteBufferEncoder", 3)) {
                Log.d("ByteBufferEncoder", "Failed to write data", e2);
            }
            return false;
        }
    }
}
