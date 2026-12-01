package c.d.b.a.e.a;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class w4 extends RelativeLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float[] f8086c = {5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AnimationDrawable f8087b;

    public w4(Context context, v4 v4Var, RelativeLayout.LayoutParams layoutParams) {
        super(context);
        Objects.requireNonNull(v4Var, "null reference");
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(f8086c, null, null));
        shapeDrawable.getPaint().setColor(v4Var.f7855e);
        setLayoutParams(layoutParams);
        c.d.b.a.a.v.b.d dVar = c.d.b.a.a.v.u.B.f3186e;
        setBackground(shapeDrawable);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        if (!TextUtils.isEmpty(v4Var.f7852b)) {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            TextView textView = new TextView(context);
            textView.setLayoutParams(layoutParams3);
            textView.setId(1195835393);
            textView.setTypeface(Typeface.DEFAULT);
            textView.setText(v4Var.f7852b);
            textView.setTextColor(v4Var.f);
            textView.setTextSize(v4Var.g);
            im imVar = ct2.j.f3976a;
            textView.setPadding(im.d(context.getResources().getDisplayMetrics(), 4), 0, im.d(context.getResources().getDisplayMetrics(), 4), 0);
            addView(textView);
            layoutParams2.addRule(1, textView.getId());
        }
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(layoutParams2);
        imageView.setId(1195835394);
        List<y4> list = v4Var.f7853c;
        if (list != null && list.size() > 1) {
            this.f8087b = new AnimationDrawable();
            Iterator<y4> it = list.iterator();
            while (it.hasNext()) {
                try {
                    this.f8087b.addFrame((Drawable) c.d.b.a.c.b.J1(it.next().a()), v4Var.h);
                } catch (Exception e2) {
                    b.v.c.p1("Error while getting drawable.", e2);
                }
            }
            c.d.b.a.a.v.b.d dVar2 = c.d.b.a.a.v.u.B.f3186e;
            imageView.setBackground(this.f8087b);
        } else if (list.size() == 1) {
            try {
                imageView.setImageDrawable((Drawable) c.d.b.a.c.b.J1(list.get(0).a()));
            } catch (Exception e3) {
                b.v.c.p1("Error while getting drawable.", e3);
            }
        }
        addView(imageView);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        AnimationDrawable animationDrawable = this.f8087b;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
        super.onAttachedToWindow();
    }
}
