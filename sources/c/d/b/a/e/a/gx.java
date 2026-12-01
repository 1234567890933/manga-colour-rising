package c.d.b.a.e.a;

import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class gx implements tb<jx> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cl2 f4876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PowerManager f4877c;

    public gx(Context context, cl2 cl2Var) {
        this.f4875a = context;
        this.f4876b = cl2Var;
        this.f4877c = (PowerManager) context.getSystemService("power");
    }

    @Override // c.d.b.a.e.a.tb
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final JSONObject b(jx jxVar) throws JSONException {
        JSONObject jSONObject;
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        fl2 fl2Var = jxVar.f5502e;
        if (fl2Var == null) {
            jSONObject = new JSONObject();
        } else {
            if (this.f4876b.f3930b == null) {
                throw new JSONException("Active view Info cannot be null.");
            }
            boolean z = fl2Var.f4586a;
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObjectPut = jSONObject3.put("afmaVersion", this.f4876b.f3932d).put("activeViewJSON", this.f4876b.f3930b).put("timestamp", jxVar.f5500c).put("adFormat", this.f4876b.f3929a).put("hashCode", this.f4876b.f3931c).put("isMraid", false).put("isStopped", false).put("isPaused", jxVar.f5499b).put("isNative", this.f4876b.f3933e).put("isScreenOn", this.f4877c.isInteractive());
            c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
            jSONObjectPut.put("appMuted", uVar.h.b()).put("appVolume", uVar.h.a()).put("deviceVolume", c.d.b.a.a.v.b.e.c(this.f4875a.getApplicationContext()));
            Rect rect = new Rect();
            Display defaultDisplay = ((WindowManager) this.f4875a.getSystemService("window")).getDefaultDisplay();
            rect.right = defaultDisplay.getWidth();
            rect.bottom = defaultDisplay.getHeight();
            jSONObject3.put("windowVisibility", fl2Var.f4587b).put("isAttachedToWindow", z).put("viewBox", new JSONObject().put("top", fl2Var.f4588c.top).put("bottom", fl2Var.f4588c.bottom).put("left", fl2Var.f4588c.left).put("right", fl2Var.f4588c.right)).put("adBox", new JSONObject().put("top", fl2Var.f4589d.top).put("bottom", fl2Var.f4589d.bottom).put("left", fl2Var.f4589d.left).put("right", fl2Var.f4589d.right)).put("globalVisibleBox", new JSONObject().put("top", fl2Var.f4590e.top).put("bottom", fl2Var.f4590e.bottom).put("left", fl2Var.f4590e.left).put("right", fl2Var.f4590e.right)).put("globalVisibleBoxVisible", fl2Var.f).put("localVisibleBox", new JSONObject().put("top", fl2Var.g.top).put("bottom", fl2Var.g.bottom).put("left", fl2Var.g.left).put("right", fl2Var.g.right)).put("localVisibleBoxVisible", fl2Var.h).put("hitBox", new JSONObject().put("top", fl2Var.i.top).put("bottom", fl2Var.i.bottom).put("left", fl2Var.i.left).put("right", fl2Var.i.right)).put("screenDensity", this.f4875a.getResources().getDisplayMetrics().density);
            jSONObject3.put("isVisible", jxVar.f5498a);
            if (((Boolean) ct2.j.f.a(w2.O0)).booleanValue()) {
                JSONArray jSONArray2 = new JSONArray();
                List<Rect> list = fl2Var.k;
                if (list != null) {
                    for (Rect rect2 : list) {
                        jSONArray2.put(new JSONObject().put("top", rect2.top).put("bottom", rect2.bottom).put("left", rect2.left).put("right", rect2.right));
                    }
                }
                jSONObject3.put("scrollableContainerBoxes", jSONArray2);
            }
            if (!TextUtils.isEmpty(jxVar.f5501d)) {
                jSONObject3.put("doneReasonCode", "u");
            }
            jSONObject = jSONObject3;
        }
        jSONArray.put(jSONObject);
        jSONObject2.put("units", jSONArray);
        return jSONObject2;
    }
}
