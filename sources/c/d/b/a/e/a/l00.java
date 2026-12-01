package c.d.b.a.e.a;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class l00 extends FrameLayout implements ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f5755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f5756c;

    public l00(Context context) {
        super(context);
        this.f5755b = context;
    }

    public static l00 a(Context context, View view, wf1 wf1Var) {
        Resources resources;
        DisplayMetrics displayMetrics;
        l00 l00Var = new l00(context);
        if (!wf1Var.t.isEmpty() && (resources = l00Var.f5755b.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            xf1 xf1Var = wf1Var.t.get(0);
            float f = xf1Var.f8362a;
            float f2 = displayMetrics.density;
            l00Var.setLayoutParams(new FrameLayout.LayoutParams((int) (f * f2), (int) (xf1Var.f8363b * f2)));
        }
        l00Var.f5756c = view;
        l00Var.addView(view);
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        ln lnVar = uVar.A;
        ln.b(l00Var, l00Var);
        ln lnVar2 = uVar.A;
        ln.a(l00Var, l00Var);
        JSONObject jSONObject = wf1Var.c0;
        RelativeLayout relativeLayout = new RelativeLayout(l00Var.f5755b);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header");
        if (jSONObjectOptJSONObject != null) {
            l00Var.b(jSONObjectOptJSONObject, relativeLayout, 10);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("footer");
        if (jSONObjectOptJSONObject2 != null) {
            l00Var.b(jSONObjectOptJSONObject2, relativeLayout, 12);
        }
        l00Var.addView(relativeLayout);
        return l00Var;
    }

    public final void b(JSONObject jSONObject, RelativeLayout relativeLayout, int i) {
        TextView textView = new TextView(this.f5755b);
        textView.setTextColor(-1);
        textView.setBackgroundColor(-16777216);
        textView.setGravity(17);
        textView.setText(jSONObject.optString("text", ""));
        textView.setTextSize((float) jSONObject.optDouble("text_size", 11.0d));
        double dOptDouble = jSONObject.optDouble("padding", 0.0d);
        im imVar = ct2.j.f3976a;
        int iK = im.k(this.f5755b, (int) dOptDouble);
        textView.setPadding(0, iK, 0, iK);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, im.k(this.f5755b, (int) jSONObject.optDouble("height", 15.0d)));
        layoutParams.addRule(i);
        relativeLayout.addView(textView, layoutParams);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        this.f5756c.setY(-iArr[1]);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        this.f5756c.setY(-iArr[1]);
    }
}
