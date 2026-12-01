package c.d.b.a.e.a;

import android.media.MediaCodec;

/* JADX INFO: loaded from: classes.dex */
public final class vg2 extends Exception {
    public vg2(nd2 nd2Var, Throwable th, boolean z, int i) {
        String strValueOf = String.valueOf(nd2Var);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 36);
        sb.append("Decoder init failed: [");
        sb.append(i);
        sb.append("], ");
        sb.append(strValueOf);
        super(sb.toString(), th);
        String str = nd2Var.g;
        Math.abs(i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public vg2(nd2 nd2Var, Throwable th, boolean z, String str) {
        String strValueOf = String.valueOf(nd2Var);
        super(c.a.a.a.a.h(new StringBuilder(String.valueOf(str).length() + 23 + strValueOf.length()), "Decoder init failed: ", str, ", ", strValueOf), th);
        String str2 = nd2Var.g;
        if (hk2.f5025a < 21 || !(th instanceof MediaCodec.CodecException)) {
            return;
        }
        ((MediaCodec.CodecException) th).getDiagnosticInfo();
    }
}
