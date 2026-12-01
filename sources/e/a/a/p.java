package e.a.a;

import android.content.Intent;
import android.view.View;
import tech.maryandrew.mangacolorizer.AddFileActivity;
import tech.maryandrew.mangacolorizer.Utils;
import tech.maryandrew.mangacolorizer.ViewPagerActivity;

/* JADX INFO: loaded from: classes.dex */
public class p implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f10886c;

    public p(q qVar, int i) {
        this.f10886c = qVar;
        this.f10885b = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (Utils.j) {
            new AddFileActivity();
            AddFileActivity.D(this.f10886c.f10889e, this.f10885b);
            return;
        }
        Intent intent = new Intent(this.f10886c.f10889e, (Class<?>) ViewPagerActivity.class);
        intent.putExtra("pageNo", this.f10885b);
        intent.putExtra("totalPages", q.f);
        System.out.println(this.f10886c.f10887c.size());
        intent.putExtra("parentDir", this.f10886c.f10888d.getAbsolutePath());
        this.f10886c.f10889e.startActivity(intent);
    }
}
