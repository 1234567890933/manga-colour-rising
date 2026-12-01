package e.a.a;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.io.FileNotFoundException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class q extends RecyclerView.e<a> {
    public static int f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList<String> f10887c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public File f10888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f10889e;

    public class a extends RecyclerView.a0 {
        public CardView t;
        public ImageView u;
        public ProgressBar v;

        public a(q qVar, View view) {
            super(view);
            this.v = (ProgressBar) view.findViewById(R.id.progressPageAdapter);
            this.t = (CardView) view.findViewById(R.id.ParentPageCard);
            this.u = (ImageView) view.findViewById(R.id.imgPage);
        }
    }

    public q(Context context) {
        this.f10889e = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public int a() {
        return f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public void c(RecyclerView.a0 a0Var, int i) {
        a aVar = (a) a0Var;
        Log.d("PageRecViewAdapter", "onBindViewHolder:Called");
        File file = new File(this.f10888d.getPath() + "/" + new DecimalFormat("000").format(i + 1) + ".jpeg");
        aVar.t.setClickable(false);
        try {
            this.f10889e.getContentResolver().openInputStream(Uri.fromFile(file));
            c.b.a.g gVarK = c.b.a.b.d(this.f10889e).k().k(new c.b.a.q.d(String.valueOf(System.currentTimeMillis())));
            gVarK.G = file;
            gVarK.J = true;
            gVarK.s(aVar.u);
            aVar.u.setVisibility(0);
            aVar.t.setClickable(true);
            aVar.t.setOnClickListener(new p(this, i));
        } catch (FileNotFoundException e2) {
            aVar.v.setProgress((i * 100) / f);
            e2.printStackTrace();
            aVar.u.setVisibility(8);
        }
        int iMin = Math.min(Resources.getSystem().getDisplayMetrics().widthPixels, Resources.getSystem().getDisplayMetrics().heightPixels) / 3;
        aVar.t.setLayoutParams(new ViewGroup.LayoutParams(iMin, iMin));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public RecyclerView.a0 d(ViewGroup viewGroup, int i) {
        return new a(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_item_page, viewGroup, false));
    }
}
