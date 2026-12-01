package c.d.b.a.e.a;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class fq implements f8<so> {
    @Override // c.d.b.a.e.a.f8
    public final void a(so soVar, Map map) {
        so soVar2 = soVar;
        es esVarF = soVar2.f();
        if (esVarF == null) {
            try {
                es esVar = new es(soVar2, Float.parseFloat((String) map.get("duration")), "1".equals(map.get("customControlsAllowed")), "1".equals(map.get("clickToExpandAllowed")));
                soVar2.w(esVar);
                esVarF = esVar;
            } catch (NullPointerException e2) {
                e = e2;
                b.v.c.p1("Unable to parse videoMeta message.", e);
                am amVar = c.d.b.a.a.v.u.B.g;
                ih.c(amVar.f3527e, amVar.f).a(e, "VideoMetaGmsgHandler.onGmsg");
                return;
            } catch (NumberFormatException e3) {
                e = e3;
                b.v.c.p1("Unable to parse videoMeta message.", e);
                am amVar2 = c.d.b.a.a.v.u.B.g;
                ih.c(amVar2.f3527e, amVar2.f).a(e, "VideoMetaGmsgHandler.onGmsg");
                return;
            }
        }
        float f = Float.parseFloat((String) map.get("duration"));
        boolean zEquals = "1".equals(map.get("muted"));
        float f2 = Float.parseFloat((String) map.get("currentTime"));
        int i = Integer.parseInt((String) map.get("playbackState"));
        int i2 = 0;
        if (i >= 0 && i <= 3) {
            i2 = i;
        }
        String str = (String) map.get("aspectRatio");
        float f3 = TextUtils.isEmpty(str) ? 0.0f : Float.parseFloat(str);
        if (b.v.c.A1(3)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 140);
            sb.append("Video Meta GMSG: currentTime : ");
            sb.append(f2);
            sb.append(" , duration : ");
            sb.append(f);
            sb.append(" , isMuted : ");
            sb.append(zEquals);
            sb.append(" , playbackState : ");
            sb.append(i2);
            sb.append(" , aspectRatio : ");
            sb.append(str);
            b.v.c.h1(sb.toString());
        }
        esVarF.F3(f2, f, i2, zEquals, f3);
    }
}
