package e.a.a;

import android.view.View;
import tech.maryandrew.mangacolorizer.ViewPagerActivity;

/* JADX INFO: loaded from: classes.dex */
public class x implements View.OnClickListener {
    public x(ViewPagerActivity.h hVar) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View view2;
        int i;
        if (ViewPagerActivity.H.getVisibility() == 0) {
            view2 = ViewPagerActivity.H;
            i = 8;
        } else {
            view2 = ViewPagerActivity.H;
            i = 0;
        }
        view2.setVisibility(i);
    }
}
