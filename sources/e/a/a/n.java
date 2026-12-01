package e.a.a;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import androidx.appcompat.app.AlertController;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class n extends b.b.c.p {
    public CheckBox k0;
    public ImageView l0;
    public ImageView m0;
    public b n0;

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            n nVar = n.this;
            nVar.n0.g(nVar.k0.isChecked());
        }
    }

    public interface b {
        void g(boolean z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b.m.b.l, b.m.b.m
    public void J(Context context) {
        super.J(context);
        try {
            this.n0 = (b) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + "must implement ExampleDialogListener");
        }
    }

    @Override // b.b.c.p, b.m.b.l
    public Dialog z0(Bundle bundle) {
        b.b.c.d.a aVar = new b.b.c.d.a(g());
        View viewInflate = g().getLayoutInflater().inflate(R.layout.fragment_image_selecting_warning, (ViewGroup) null);
        this.k0 = (CheckBox) viewInflate.findViewById(R.id.checkbox);
        this.l0 = (ImageView) viewInflate.findViewById(R.id.gifDragSelect);
        this.m0 = (ImageView) viewInflate.findViewById(R.id.gifClickSelect);
        k().getAssets();
        c.b.a.b.d(k()).l().u(Integer.valueOf(R.raw.click_select)).s(this.m0);
        c.b.a.b.d(k()).l().u(Integer.valueOf(R.raw.drag_select)).s(this.l0);
        AlertController.b bVar = aVar.f712a;
        bVar.p = viewInflate;
        a aVar2 = new a();
        bVar.h = "continue";
        bVar.i = aVar2;
        return aVar.a();
    }
}
