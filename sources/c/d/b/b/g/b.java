package c.d.b.b.g;

import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes.dex */
public class b extends FloatingActionButton.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f10034b;

    public class a extends FloatingActionButton.a {
        public a() {
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.a
        public void b(FloatingActionButton floatingActionButton) {
            BottomAppBar.w(b.this.f10034b);
        }
    }

    public b(BottomAppBar bottomAppBar, int i) {
        this.f10034b = bottomAppBar;
        this.f10033a = i;
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.a
    public void a(FloatingActionButton floatingActionButton) {
        BottomAppBar bottomAppBar = this.f10034b;
        int i = this.f10033a;
        int i2 = BottomAppBar.a0;
        floatingActionButton.setTranslationX(bottomAppBar.E(i));
        floatingActionButton.o(new a(), true);
    }
}
