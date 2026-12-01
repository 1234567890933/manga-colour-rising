package c.d.b.a.e.a;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;

/* JADX INFO: loaded from: classes.dex */
public final class ch2 implements bh2 {
    @Override // c.d.b.a.e.a.bh2
    public final boolean a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "video/avc".equals(str);
    }

    @Override // c.d.b.a.e.a.bh2
    public final boolean b() {
        return false;
    }

    @Override // c.d.b.a.e.a.bh2
    public final MediaCodecInfo c(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override // c.d.b.a.e.a.bh2
    public final int zza() {
        return MediaCodecList.getCodecCount();
    }
}
