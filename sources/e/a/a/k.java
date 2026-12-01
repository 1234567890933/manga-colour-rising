package e.a.a;

import android.view.View;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class k implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f10872b;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            j jVar = k.this.f10872b;
            int i = j.s0;
            jVar.z0();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            j jVar = k.this.f10872b;
            int i = j.s0;
            jVar.A0();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            j jVar = k.this.f10872b;
            int i = j.s0;
            jVar.B0();
        }
    }

    public k(j jVar) {
        this.f10872b = jVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f10872b.W.getVisibility() == 0) {
            this.f10872b.y0();
            return;
        }
        this.f10872b.W.setVisibility(0);
        this.f10872b.m0.setImageResource(R.drawable.ic_round_keyboard_arrow_up_24);
        this.f10872b.n0.setOnClickListener(new a());
        this.f10872b.o0.setOnClickListener(new b());
        this.f10872b.p0.setOnClickListener(new c());
    }
}
