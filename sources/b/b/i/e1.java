package b.b.i;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WindowManager.LayoutParams f970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f971e;
    public final int[] f;
    public final int[] g;

    public e1(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f970d = layoutParams;
        this.f971e = new Rect();
        this.f = new int[2];
        this.g = new int[2];
        this.f967a = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
        this.f968b = viewInflate;
        this.f969c = (TextView) viewInflate.findViewById(R.id.message);
        layoutParams.setTitle(e1.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
        layoutParams.flags = 24;
    }

    public void a() {
        if (this.f968b.getParent() != null) {
            ((WindowManager) this.f967a.getSystemService("window")).removeView(this.f968b);
        }
    }
}
