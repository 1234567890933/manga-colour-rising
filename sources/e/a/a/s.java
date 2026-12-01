package e.a.a;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.util.Arrays;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class s extends b.b.c.p {
    public c k0;
    public RecyclerView l0;
    public r m0;
    public String[] n0;

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            s sVar = s.this;
            sVar.k0.l(sVar.m0.f10891d);
            dialogInterface.dismiss();
        }
    }

    public class b implements DialogInterface.OnClickListener {
        public b(s sVar) {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.cancel();
        }
    }

    public interface c {
        void l(int i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b.m.b.l, b.m.b.m
    public void J(Context context) {
        super.J(context);
        try {
            this.k0 = (c) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + "must implement ExampleDialogListener");
        }
    }

    @Override // b.b.c.p, b.m.b.l
    public Dialog z0(Bundle bundle) {
        b.b.c.d.a aVar = new b.b.c.d.a(g());
        View viewInflate = g().getLayoutInflater().inflate(R.layout.layout_dailog, (ViewGroup) null);
        this.l0 = (RecyclerView) viewInflate.findViewById(R.id.pelletRecyclerView);
        this.m0 = new r(k());
        try {
            String[] list = k().getAssets().list("pellets");
            this.n0 = list;
            Arrays.sort(list);
            int i = 0;
            while (true) {
                String[] strArr = this.n0;
                if (i >= strArr.length) {
                    break;
                }
                strArr[i] = "pellets/" + this.n0[i];
                i++;
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        this.m0.e(this.n0);
        this.l0.setAdapter(this.m0);
        RecyclerView recyclerView = this.l0;
        k();
        recyclerView.setLayoutManager(new LinearLayoutManager(0, false));
        aVar.f712a.p = viewInflate;
        aVar.f712a.f35e = C(R.string.recolor);
        String strC = C(R.string.cancel);
        b bVar = new b(this);
        AlertController.b bVar2 = aVar.f712a;
        bVar2.j = strC;
        bVar2.k = bVar;
        aVar.d(C(R.string.Continue), new a());
        return aVar.a();
    }
}
