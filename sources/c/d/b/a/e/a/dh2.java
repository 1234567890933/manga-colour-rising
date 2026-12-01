package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(21)
public final class dh2 implements bh2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MediaCodecInfo[] f4111b;

    public dh2(boolean z) {
        this.f4110a = z ? 1 : 0;
    }

    @Override // c.d.b.a.e.a.bh2
    public final boolean a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    @Override // c.d.b.a.e.a.bh2
    public final boolean b() {
        return true;
    }

    @Override // c.d.b.a.e.a.bh2
    public final MediaCodecInfo c(int i) {
        if (this.f4111b == null) {
            this.f4111b = new MediaCodecList(this.f4110a).getCodecInfos();
        }
        return this.f4111b[i];
    }

    @Override // c.d.b.a.e.a.bh2
    public final int zza() {
        if (this.f4111b == null) {
            this.f4111b = new MediaCodecList(this.f4110a).getCodecInfos();
        }
        return this.f4111b.length;
    }
}
