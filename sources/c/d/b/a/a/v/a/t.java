package c.d.b.a.a.v.a;

import android.R;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.im;

/* JADX INFO: loaded from: classes.dex */
public final class t extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageButton f3038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f3039c;

    public t(Context context, s sVar, b bVar) {
        super(context);
        this.f3039c = bVar;
        setOnClickListener(this);
        ImageButton imageButton = new ImageButton(context);
        this.f3038b = imageButton;
        imageButton.setImageResource(R.drawable.btn_dialog);
        imageButton.setBackgroundColor(0);
        imageButton.setOnClickListener(this);
        im imVar = ct2.j.f3976a;
        imageButton.setPadding(im.d(context.getResources().getDisplayMetrics(), sVar.f3034a), im.d(context.getResources().getDisplayMetrics(), 0), im.d(context.getResources().getDisplayMetrics(), sVar.f3035b), im.d(context.getResources().getDisplayMetrics(), sVar.f3036c));
        imageButton.setContentDescription("Interstitial close button");
        addView(imageButton, new FrameLayout.LayoutParams(im.d(context.getResources().getDisplayMetrics(), sVar.f3037d + sVar.f3034a + sVar.f3035b), im.d(context.getResources().getDisplayMetrics(), sVar.f3037d + sVar.f3036c), 17));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        b bVar = this.f3039c;
        if (bVar != null) {
            bVar.e();
        }
    }
}
