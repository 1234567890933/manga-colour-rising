package c.d.b.a.e.a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class wo0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ApplicationInfo f8207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f8210e = "";

    public wo0(Context context) {
        this.f8206a = context;
        this.f8207b = context.getApplicationInfo();
        o2<Integer> o2Var = w2.t5;
        ct2 ct2Var = ct2.j;
        this.f8208c = ((Integer) ct2Var.f.a(o2Var)).intValue();
        this.f8209d = ((Integer) ct2Var.f.a(w2.u5)).intValue();
    }

    public final JSONObject a() throws JSONException {
        Drawable applicationIcon;
        String strEncodeToString;
        JSONObject jSONObject = new JSONObject();
        try {
            c.d.b.a.b.l.a aVarA = c.d.b.a.b.l.b.a(this.f8206a);
            jSONObject.put("name", aVarA.f3355a.getPackageManager().getApplicationLabel(aVarA.f3355a.getPackageManager().getApplicationInfo(this.f8207b.packageName, 0)));
        } catch (PackageManager.NameNotFoundException unused) {
        }
        jSONObject.put("packageName", this.f8207b.packageName);
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        jSONObject.put("adMobAppId", c.d.b.a.a.v.b.g1.H(this.f8206a));
        if (this.f8210e.isEmpty()) {
            try {
                c.d.b.a.b.l.a aVarA2 = c.d.b.a.b.l.b.a(this.f8206a);
                ApplicationInfo applicationInfo = aVarA2.f3355a.getPackageManager().getApplicationInfo(this.f8207b.packageName, 0);
                aVarA2.f3355a.getPackageManager().getApplicationLabel(applicationInfo);
                applicationIcon = aVarA2.f3355a.getPackageManager().getApplicationIcon(applicationInfo);
            } catch (PackageManager.NameNotFoundException unused2) {
                applicationIcon = null;
            }
            if (applicationIcon == null) {
                strEncodeToString = "";
            } else {
                applicationIcon.setBounds(0, 0, this.f8208c, this.f8209d);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f8208c, this.f8209d, Bitmap.Config.ARGB_8888);
                applicationIcon.draw(new Canvas(bitmapCreateBitmap));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            }
            this.f8210e = strEncodeToString;
        }
        if (!this.f8210e.isEmpty()) {
            jSONObject.put("icon", this.f8210e);
            jSONObject.put("iconWidthPx", this.f8208c);
            jSONObject.put("iconHeightPx", this.f8209d);
        }
        return jSONObject;
    }
}
