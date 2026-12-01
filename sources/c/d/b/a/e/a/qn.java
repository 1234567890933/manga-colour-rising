package c.d.b.a.e.a;

import android.media.MediaFormat;
import android.media.MediaPlayer;
import android.os.Build;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class qn implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaPlayer f6916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ yn f6917c;

    public qn(yn ynVar, MediaPlayer mediaPlayer) {
        this.f6917c = ynVar;
        this.f6916b = mediaPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaPlayer.TrackInfo[] trackInfo;
        String string;
        String str;
        MediaFormat format;
        yn ynVar = this.f6917c;
        MediaPlayer mediaPlayer = this.f6916b;
        int i = Build.VERSION.SDK_INT;
        if (((Boolean) ct2.j.f.a(w2.d1)).booleanValue() && ynVar.f8584d != null && mediaPlayer != null && (trackInfo = mediaPlayer.getTrackInfo()) != null) {
            HashMap map = new HashMap();
            for (MediaPlayer.TrackInfo trackInfo2 : trackInfo) {
                if (trackInfo2 != null) {
                    int trackType = trackInfo2.getTrackType();
                    if (trackType == 1) {
                        MediaFormat format2 = trackInfo2.getFormat();
                        if (format2 != null) {
                            if (format2.containsKey("frame-rate")) {
                                try {
                                    map.put("frameRate", String.valueOf(format2.getFloat("frame-rate")));
                                } catch (ClassCastException unused) {
                                    map.put("frameRate", String.valueOf(format2.getInteger("frame-rate")));
                                }
                            }
                            if (format2.containsKey("bitrate")) {
                                Integer numValueOf = Integer.valueOf(format2.getInteger("bitrate"));
                                ynVar.r = numValueOf;
                                map.put("bitRate", String.valueOf(numValueOf));
                            }
                            if (format2.containsKey("width") && format2.containsKey("height")) {
                                int integer = format2.getInteger("width");
                                int integer2 = format2.getInteger("height");
                                StringBuilder sb = new StringBuilder(23);
                                sb.append(integer);
                                sb.append("x");
                                sb.append(integer2);
                                map.put("resolution", sb.toString());
                            }
                            if (format2.containsKey("mime")) {
                                map.put("videoMime", format2.getString("mime"));
                            }
                            if (i >= 30 && format2.containsKey("codecs-string")) {
                                string = format2.getString("codecs-string");
                                str = "videoCodec";
                                map.put(str, string);
                            }
                        }
                    } else if (trackType == 2 && (format = trackInfo2.getFormat()) != null) {
                        if (format.containsKey("mime")) {
                            map.put("audioMime", format.getString("mime"));
                        }
                        if (i >= 30 && format.containsKey("codecs-string")) {
                            string = format.getString("codecs-string");
                            str = "audioCodec";
                            map.put(str, string);
                        }
                    }
                }
            }
            if (!map.isEmpty()) {
                ynVar.f8584d.c("onMetadataEvent", map);
            }
        }
        zn znVar = this.f6917c.q;
        if (znVar != null) {
            ((io) znVar).e();
        }
    }
}
