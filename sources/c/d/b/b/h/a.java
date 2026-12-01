package c.d.b.b.h;

import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class a implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f10051b;

    public a(b bVar) {
        this.f10051b = bVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (this.f10051b.h.getVisibility() == 0) {
            b bVar = this.f10051b;
            ImageView imageView = bVar.h;
            if (bVar.b()) {
                c.d.b.b.e.a aVar = bVar.q;
                Rect rect = new Rect();
                imageView.getDrawingRect(rect);
                aVar.setBounds(rect);
                aVar.f(imageView, null);
            }
        }
    }
}
