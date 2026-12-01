package e.a.a;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.BitmapFactory;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.io.InputStream;
import tech.maryandrew.mangacolorizer.R;
import tech.maryandrew.mangacolorizer.TrySampleActivity;

/* JADX INFO: loaded from: classes.dex */
public class r extends RecyclerView.e<a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f10890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f10892e;
    public AssetManager f;
    public boolean g;

    public class a extends RecyclerView.a0 {
        public CardView t;
        public ImageView u;

        /* JADX INFO: renamed from: e.a.a.r$a$a, reason: collision with other inner class name */
        public class ViewOnClickListenerC0111a implements View.OnClickListener {
            public ViewOnClickListenerC0111a(r rVar) {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a aVar = a.this;
                if (r.this.f10891d != aVar.e()) {
                    r rVar = r.this;
                    int i = rVar.f10891d;
                    if (i != -1) {
                        rVar.f218a.c(i, 1);
                    }
                    a aVar2 = a.this;
                    r.this.f10891d = aVar2.e();
                    a.this.t.setBackgroundResource(R.color.yellow_color);
                }
                a aVar3 = a.this;
                r rVar2 = r.this;
                if (rVar2.g) {
                    InputStream inputStreamOpen = null;
                    try {
                        inputStreamOpen = rVar2.f.open(rVar2.f10890c[aVar3.e()]);
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    c.b.a.b.d(r.this.f10892e).k().t(BitmapFactory.decodeStream(inputStreamOpen)).s(TrySampleActivity.K);
                    TrySampleActivity.M.setText("Colorise");
                    TrySampleActivity.H.setClickable(true);
                    TrySampleActivity.h hVar = TrySampleActivity.I;
                    if (hVar != null) {
                        hVar.f10960b = false;
                    }
                    TrySampleActivity.J.setVisibility(8);
                    TrySampleActivity.H.setClickable(true);
                }
            }
        }

        public a(View view) {
            super(view);
            this.t = (CardView) view.findViewById(R.id.parentPelletCard);
            this.u = (ImageView) view.findViewById(R.id.imgPellet);
            this.t.setOnClickListener(new ViewOnClickListenerC0111a(r.this));
        }
    }

    public r(Context context) {
        this.g = false;
        this.f10892e = context;
        this.f10891d = 0;
    }

    public r(Context context, int i) {
        this.g = false;
        this.f10891d = i;
        this.f10892e = context;
    }

    public r(Context context, boolean z) {
        this.g = false;
        this.f10892e = context;
        this.g = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public int a() {
        return this.f10890c.length;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public void c(RecyclerView.a0 a0Var, int i) {
        CardView cardView;
        int i2;
        a aVar = (a) a0Var;
        Log.d("PelletRecViewAdapter", "onBindViewHolder:Called");
        try {
            aVar.u.setImageBitmap(BitmapFactory.decodeStream(this.f.open(this.f10890c[i])));
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        if (this.f10891d != i) {
            cardView = aVar.t;
            i2 = R.color.white;
        } else {
            cardView = aVar.t;
            i2 = R.color.yellow_color;
        }
        cardView.setBackgroundResource(i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.e
    public RecyclerView.a0 d(ViewGroup viewGroup, int i) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_item_pellet, viewGroup, false);
        this.f = viewGroup.getContext().getAssets();
        return new a(viewInflate);
    }

    public void e(String[] strArr) {
        this.f10890c = strArr;
        this.f218a.b();
    }
}
