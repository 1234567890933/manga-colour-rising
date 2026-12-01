package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(16)
public final class ug2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f7693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f7694e;
    public final MediaCodecInfo.CodecCapabilities f;

    public ug2(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2) {
        Objects.requireNonNull(str);
        this.f7690a = str;
        this.f7694e = str2;
        this.f = codecCapabilities;
        boolean z3 = true;
        this.f7691b = !z && codecCapabilities != null && hk2.f5025a >= 19 && codecCapabilities.isFeatureSupported("adaptive-playback");
        this.f7692c = codecCapabilities != null && hk2.f5025a >= 21 && codecCapabilities.isFeatureSupported("tunneled-playback");
        if (!z2 && (codecCapabilities == null || hk2.f5025a < 21 || !codecCapabilities.isFeatureSupported("secure-playback"))) {
            z3 = false;
        }
        this.f7693d = z3;
    }

    @TargetApi(21)
    public static boolean c(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d2) {
        return (d2 == -1.0d || d2 <= 0.0d) ? videoCapabilities.isSizeSupported(i, i2) : videoCapabilities.areSizeAndRateSupported(i, i2, d2);
    }

    @TargetApi(21)
    public final boolean a(int i, int i2, double d2) {
        String string;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f;
        if (codecCapabilities == null) {
            string = "sizeAndRate.caps";
        } else {
            MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
            if (videoCapabilities == null) {
                string = "sizeAndRate.vCaps";
            } else {
                if (c(videoCapabilities, i, i2, d2)) {
                    return true;
                }
                if (i < i2 && c(videoCapabilities, i2, i, d2)) {
                    StringBuilder sb = new StringBuilder(69);
                    sb.append("sizeAndRate.rotated, ");
                    sb.append(i);
                    sb.append("x");
                    sb.append(i2);
                    sb.append("x");
                    sb.append(d2);
                    String string2 = sb.toString();
                    String str = this.f7690a;
                    String str2 = this.f7694e;
                    String str3 = hk2.f5029e;
                    int length = String.valueOf(string2).length();
                    int length2 = String.valueOf(str).length();
                    StringBuilder sb2 = new StringBuilder(length + 25 + length2 + String.valueOf(str2).length() + String.valueOf(str3).length());
                    c.a.a.a.a.k(sb2, "AssumedSupport [", string2, "] [", str);
                    c.a.a.a.a.k(sb2, ", ", str2, "] [", str3);
                    sb2.append("]");
                    Log.d("MediaCodecInfo", sb2.toString());
                    return true;
                }
                StringBuilder sb3 = new StringBuilder(69);
                sb3.append("sizeAndRate.support, ");
                sb3.append(i);
                sb3.append("x");
                sb3.append(i2);
                sb3.append("x");
                sb3.append(d2);
                string = sb3.toString();
            }
        }
        b(string);
        return false;
    }

    public final void b(String str) {
        String str2 = this.f7690a;
        String str3 = this.f7694e;
        String str4 = hk2.f5029e;
        int length = String.valueOf(str).length();
        int length2 = String.valueOf(str2).length();
        StringBuilder sb = new StringBuilder(length + 20 + length2 + String.valueOf(str3).length() + String.valueOf(str4).length());
        c.a.a.a.a.k(sb, "NoSupport [", str, "] [", str2);
        c.a.a.a.a.k(sb, ", ", str3, "] [", str4);
        sb.append("]");
        Log.d("MediaCodecInfo", sb.toString());
    }
}
