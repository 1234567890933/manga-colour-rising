package e.a.a;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import tech.maryandrew.mangacolorizer.BookActivity;
import tech.maryandrew.mangacolorizer.R;
import tech.maryandrew.mangacolorizer.Utils;

/* JADX INFO: loaded from: classes.dex */
public class f extends RecyclerView.e<a> {
    public static boolean g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10852c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f10854e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<c> f10853d = new ArrayList<>();
    public HashMap<String, Integer> f = Utils.f;

    public class a extends RecyclerView.a0 {
        public CardView t;
        public ImageView u;
        public TextView v;
        public TextView w;

        /* JADX INFO: renamed from: e.a.a.f$a$a, reason: collision with other inner class name */
        public class ViewOnClickListenerC0110a implements View.OnClickListener {
            public ViewOnClickListenerC0110a(f fVar) {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (f.g) {
                    f.g = false;
                    Intent intent = new Intent(f.this.f10854e, (Class<?>) BookActivity.class);
                    a aVar = a.this;
                    intent.putExtra("bookName", f.this.f10853d.get(aVar.e()).f10848a);
                    intent.putExtra("cameFrom", f.this.f10852c);
                    f.this.f10854e.startActivity(intent);
                }
            }
        }

        public a(View view) {
            super(view);
            this.t = (CardView) view.findViewById(R.id.ParentCard);
            this.u = (ImageView) view.findViewById(R.id.imgbook);
            this.v = (TextView) view.findViewById(R.id.txtBookName);
            this.w = (TextView) view.findViewById(R.id.txtNoOfPages);
            this.t.setOnClickListener(new ViewOnClickListenerC0110a(f.this));
        }
    }

    public f(Context context, int i) {
        this.f10852c = i;
        this.f10854e = context;
        g = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public int a() {
        return this.f10853d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public void c(RecyclerView.a0 a0Var, int i) {
        a aVar = (a) a0Var;
        Log.d("BookRecViewAdapter", "onBindViewHolder:Called");
        aVar.v.setText(this.f10853d.get(i).f10848a);
        aVar.w.setText(this.f10854e.getString(R.string.pages) + " : " + String.valueOf(this.f.get(this.f10853d.get(i).f10848a)));
        File file = new File(Utils.e(this.f10854e) + "/Comic/" + this.f10853d.get(i).f10848a);
        c.b.a.g gVarK = c.b.a.b.d(this.f10854e).k().k(new c.b.a.q.d(String.valueOf(System.currentTimeMillis())));
        gVarK.G = Uri.fromFile(new File(file.getAbsolutePath() + "/001.jpeg"));
        gVarK.J = true;
        gVarK.s(aVar.u);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public RecyclerView.a0 d(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_item_book, viewGroup, false));
    }

    public void e(ArrayList<c> arrayList) {
        this.f10853d = arrayList;
        this.f218a.b();
    }
}
