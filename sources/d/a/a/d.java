package d.a.a;

import java.nio.ByteBuffer;
import org.tensorflow.lite.NativeInterpreterWrapper;
import org.tensorflow.lite.NativeInterpreterWrapperExperimental;

/* JADX INFO: loaded from: classes.dex */
public final class d extends f implements e {
    public d(ByteBuffer byteBuffer) {
        super(new NativeInterpreterWrapperExperimental(byteBuffer, null));
        a();
        NativeInterpreterWrapper.getSignatureKeys(this.f10831b.f10899c);
    }
}
