package c.d.b.a.e.a;

import android.media.MediaCodec;

/* JADX INFO: loaded from: classes.dex */
public final class ze2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f8739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f8740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f8742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f8743e;
    public int f;
    public final MediaCodec.CryptoInfo g;
    public final ye2 h;

    public ze2() {
        int i = hk2.f5025a;
        MediaCodec.CryptoInfo cryptoInfo = i >= 16 ? new MediaCodec.CryptoInfo() : null;
        this.g = cryptoInfo;
        this.h = i >= 24 ? new ye2(cryptoInfo) : null;
    }
}
