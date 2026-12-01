package e.a.a;

import android.util.Log;
import tech.maryandrew.mangacolorizer.ViewPagerActivity;
import tech.maryandrew.mangacolorizer.ViewPagerActivity.h;

/* JADX INFO: loaded from: classes.dex */
public class w extends c.d.b.a.a.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewPagerActivity.b f10896a;

    public w(ViewPagerActivity.b bVar) {
        this.f10896a = bVar;
    }

    @Override // c.d.b.a.a.k
    public void a() {
        Log.d("TAG", "The ad was dismissed.");
    }

    @Override // c.d.b.a.a.k
    public void b(c.d.b.a.a.a aVar) {
        Log.d("TAG", "The ad failed to show.");
    }

    @Override // c.d.b.a.a.k
    public void c() {
        ViewPagerActivity.J.setCurrentItem(ViewPagerActivity.this.r - 1);
        ViewPagerActivity viewPagerActivity = ViewPagerActivity.this;
        viewPagerActivity.x = null;
        ViewPagerActivity.J.setAdapter(viewPagerActivity.new h(ViewPagerActivity.K, false));
        ViewPagerActivity.J.setCurrentItem(ViewPagerActivity.this.r - 1);
        Log.d("TAG", "The ad was shown.");
    }
}
