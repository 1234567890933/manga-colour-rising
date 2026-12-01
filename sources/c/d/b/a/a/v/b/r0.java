package c.d.b.a.a.v.b;

import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.util.Range;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class r0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static List<MediaCodecInfo> f3116b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map<String, List<Map<String, Object>>> f3115a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f3117c = new Object();

    @TargetApi(16)
    public static List<Map<String, Object>> a(String str) {
        ArrayList arrayList;
        Object obj = f3117c;
        synchronized (obj) {
            Map<String, List<Map<String, Object>>> map = f3115a;
            if (map.containsKey(str)) {
                return map.get(str);
            }
            try {
                synchronized (obj) {
                    if (f3116b == null) {
                        f3116b = Arrays.asList(new MediaCodecList(0).getCodecInfos());
                    }
                    arrayList = new ArrayList();
                    for (MediaCodecInfo mediaCodecInfo : f3116b) {
                        if (!mediaCodecInfo.isEncoder() && Arrays.asList(mediaCodecInfo.getSupportedTypes()).contains(str)) {
                            HashMap map2 = new HashMap();
                            map2.put("codecName", mediaCodecInfo.getName());
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
                            ArrayList arrayList2 = new ArrayList();
                            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : capabilitiesForType.profileLevels) {
                                arrayList2.add(new Integer[]{Integer.valueOf(codecProfileLevel.profile), Integer.valueOf(codecProfileLevel.level)});
                            }
                            map2.put("profileLevels", arrayList2);
                            MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
                            map2.put("bitRatesBps", b(videoCapabilities.getBitrateRange()));
                            map2.put("widthAlignment", Integer.valueOf(videoCapabilities.getWidthAlignment()));
                            map2.put("heightAlignment", Integer.valueOf(videoCapabilities.getHeightAlignment()));
                            map2.put("frameRates", b(videoCapabilities.getSupportedFrameRates()));
                            map2.put("widths", b(videoCapabilities.getSupportedWidths()));
                            map2.put("heights", b(videoCapabilities.getSupportedHeights()));
                            map2.put("instancesLimit", Integer.valueOf(capabilitiesForType.getMaxSupportedInstances()));
                            arrayList.add(map2);
                        }
                    }
                    f3115a.put(str, arrayList);
                }
                return arrayList;
            } catch (LinkageError | RuntimeException e2) {
                HashMap map3 = new HashMap();
                map3.put("error", e2.getClass().getSimpleName());
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(map3);
                f3115a.put(str, arrayList3);
                return arrayList3;
            }
        }
    }

    @TargetApi(21)
    public static Integer[] b(Range<Integer> range) {
        return new Integer[]{(Integer) range.getLower(), (Integer) range.getUpper()};
    }
}
