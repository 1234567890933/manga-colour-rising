package e.a.a;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AlertController;
import com.google.android.material.switchmaterial.SwitchMaterial;
import tech.maryandrew.mangacolorizer.MainActivity2;
import tech.maryandrew.mangacolorizer.R;
import tech.maryandrew.mangacolorizer.Utils;

/* JADX INFO: loaded from: classes.dex */
public class o extends b.m.b.m {
    public SwitchMaterial U;
    public SwitchMaterial V;
    public SwitchMaterial W;
    public RelativeLayout X;
    public RelativeLayout Y;
    public RelativeLayout Z;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            o.this.w0(new Intent("android.intent.action.VIEW", Uri.parse("https://www.instagram.com/mangacolorizer/")));
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            o.this.w0(new Intent("android.intent.action.VIEW", Uri.parse("http://www.maryandrew.tech")));
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            o.this.w0(new Intent(o.this.k(), (Class<?>) MainActivity2.class));
        }
    }

    public class d implements CompoundButton.OnCheckedChangeListener {

        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                Utils.r(o.this.k(), false);
                o.this.y0();
                dialogInterface.dismiss();
            }
        }

        public class b implements DialogInterface.OnClickListener {
            public b(d dVar) {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        }

        public d() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            Utils.r(o.this.k(), z);
            if (z) {
                b.b.c.d.a aVar = new b.b.c.d.a(o.this.k());
                aVar.f712a.g = o.this.C(R.string.high_res_warning) + "\n\n" + o.this.C(R.string.do_you);
                aVar.c(R.string.yes, new b(this));
                String strC = o.this.C(R.string.no);
                a aVar2 = new a();
                AlertController.b bVar = aVar.f712a;
                bVar.j = strC;
                bVar.k = aVar2;
                bVar.l = false;
                aVar.f();
            }
        }
    }

    public class e implements CompoundButton.OnCheckedChangeListener {
        public e() {
        }

        /* JADX INFO: Removed unreachable split cross block B:17:0x0042 */
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            try {
                Context contextK = o.this.k();
                boolean z2 = Utils.f10963a;
                SharedPreferences.Editor editorEdit = contextK.getSharedPreferences("shared preferences", 0).edit();
                editorEdit.putString("nightMode", new c.d.e.i().f(Boolean.valueOf(z)));
                editorEdit.apply();
                o.this.g();
                try {
                    if (z) {
                        b.b.c.i.y(2);
                    } else {
                        b.b.c.i.y(1);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    public class f implements CompoundButton.OnCheckedChangeListener {

        public class a implements DialogInterface.OnClickListener {
            public a(f fVar) {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        }

        public f() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            Context contextK = o.this.k();
            Utils.f10963a = z;
            SharedPreferences.Editor editorEdit = contextK.getSharedPreferences("shared preferences", 0).edit();
            editorEdit.putBoolean("isSortingPages", z);
            editorEdit.apply();
            if (z) {
                b.b.c.d.a aVar = new b.b.c.d.a(o.this.k());
                aVar.f712a.g = o.this.C(R.string.pages_will_be_arranged);
                aVar.d(o.this.C(R.string.ok), new a(this));
                aVar.f();
            }
        }
    }

    @Override // b.m.b.m
    public void M(Bundle bundle) {
        super.M(bundle);
        Bundle bundle2 = this.g;
        if (bundle2 != null) {
            bundle2.getString("param1");
            this.g.getString("param2");
        }
    }

    @Override // b.m.b.m
    public View P(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_options, viewGroup, false);
        Utils.u(g(), k());
        this.U = (SwitchMaterial) viewInflate.findViewById(R.id.switchTheme);
        this.V = (SwitchMaterial) viewInflate.findViewById(R.id.switchSort);
        this.W = (SwitchMaterial) viewInflate.findViewById(R.id.switchToggleHighRes);
        this.X = (RelativeLayout) viewInflate.findViewById(R.id.btnWebsite);
        this.Z = (RelativeLayout) viewInflate.findViewById(R.id.btnInstagram);
        this.Y = (RelativeLayout) viewInflate.findViewById(R.id.btnHelp);
        this.Z.setOnClickListener(new a());
        this.X.setOnClickListener(new b());
        this.Y.setOnClickListener(new c());
        y0();
        this.W.setOnCheckedChangeListener(new d());
        this.U.setOnCheckedChangeListener(new e());
        this.V.setOnCheckedChangeListener(new f());
        return viewInflate;
    }

    public final void y0() {
        int i = k().getResources().getConfiguration().uiMode & 48;
        if (i == 0 || i == 16) {
            this.U.setChecked(false);
        } else if (i == 32) {
            this.U.setChecked(true);
        }
        SwitchMaterial switchMaterial = this.V;
        Context contextK = k();
        boolean z = Utils.f10963a;
        boolean z2 = contextK.getSharedPreferences("shared preferences", 0).getBoolean("isSortingPages", false);
        Utils.f10963a = z2;
        switchMaterial.setChecked(z2);
        SwitchMaterial switchMaterial2 = this.W;
        boolean z3 = k().getSharedPreferences("shared preferences", 0).getBoolean("isConvertingToHighRes", false);
        Utils.u = z3;
        switchMaterial2.setChecked(z3);
    }
}
