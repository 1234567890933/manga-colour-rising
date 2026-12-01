package e.a.a;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Objects;
import tech.maryandrew.mangacolorizer.R;
import tech.maryandrew.mangacolorizer.Utils;

/* JADX INFO: loaded from: classes.dex */
public class t extends b.m.b.m {
    public static final /* synthetic */ int Y = 0;
    public EditText U;
    public RecyclerView V;
    public ArrayList<c> W;
    public f X;

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            t tVar = t.this;
            String string = editable.toString();
            int i = t.Y;
            Objects.requireNonNull(tVar);
            ArrayList<c> arrayList = new ArrayList<>();
            for (c cVar : tVar.W) {
                if (cVar.f10848a.toLowerCase().contains(string.toLowerCase())) {
                    arrayList.add(cVar);
                }
            }
            f fVar = tVar.X;
            fVar.f10853d = arrayList;
            fVar.f218a.b();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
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
        View viewInflate = layoutInflater.inflate(R.layout.fragment_search, viewGroup, false);
        Window window = g().getWindow();
        window.addFlags(Integer.MIN_VALUE);
        Context contextK = k();
        Object obj = b.i.c.a.f1379a;
        window.setStatusBarColor(b.i.c.a.d.a(contextK, R.color.yellow_color));
        this.U = (EditText) viewInflate.findViewById(R.id.searchText);
        this.V = (RecyclerView) viewInflate.findViewById(R.id.searchRecyclerView);
        this.W = Utils.g;
        f fVar = new f(k(), 3);
        this.X = fVar;
        fVar.e(this.W);
        this.V.setAdapter(this.X);
        this.V.setLayoutManager(new GridLayoutManager(k(), 2));
        this.U.addTextChangedListener(new a());
        return viewInflate;
    }
}
