package tech.maryandrew.mangacolorizer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertController;
import androidx.cardview.widget.CardView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import c.d.b.a.a.r;
import c.d.b.a.e.a.at2;
import c.d.b.a.e.a.b5;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.d2;
import c.d.b.a.e.a.g1;
import c.d.b.a.e.a.gs2;
import c.d.b.a.e.a.h1;
import c.d.b.a.e.a.s1;
import c.d.b.a.e.a.t1;
import c.d.b.a.e.a.uc;
import c.d.b.a.e.a.yf;
import c.d.b.a.e.a.ys2;
import c.d.b.a.e.a.zr2;
import c.d.b.b.z.o;
import c.d.b.b.z.p;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.snackbar.SnackbarContentLayout;
import e.a.a.q;
import java.io.File;
import java.util.Date;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class BookActivity extends b.b.c.g implements e.a.a.g.c {
    public static boolean F = false;
    public CardView A;
    public FrameLayout B;
    public c.d.b.a.a.y.b C;
    public boolean D = false;
    public TextView E;
    public q o;
    public int p;
    public TextView q;
    public RelativeLayout r;
    public RelativeLayout s;
    public RelativeLayout t;
    public RelativeLayout u;
    public ImageView v;
    public ImageView w;
    public ImageView x;
    public RecyclerView y;
    public e.a.a.c z;

    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ e.a.a.c f10932b;

        /* JADX INFO: renamed from: tech.maryandrew.mangacolorizer.BookActivity$a$a, reason: collision with other inner class name */
        public class ViewOnClickListenerC0112a implements View.OnClickListener {
            public ViewOnClickListenerC0112a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Intent intent = new Intent(BookActivity.this, (Class<?>) MainActivity.class);
                intent.putExtra("fragId", 2);
                intent.setFlags(268468224);
                BookActivity.this.startActivity(intent);
            }
        }

        public a(e.a.a.c cVar) {
            this.f10932b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewGroup viewGroup;
            BookActivity.this.D = true;
            e.a.a.f.g = true;
            Utils.f().b(this.f10932b, BookActivity.this);
            BookActivity.this.y(this.f10932b);
            View rootView = BookActivity.this.getWindow().getDecorView().getRootView();
            int[] iArr = Snackbar.t;
            CharSequence text = rootView.getResources().getText(R.string.addedToFavorites);
            ViewGroup viewGroup2 = null;
            while (true) {
                if (!(rootView instanceof CoordinatorLayout)) {
                    if (rootView instanceof FrameLayout) {
                        if (rootView.getId() != 16908290) {
                            viewGroup2 = (ViewGroup) rootView;
                        }
                    }
                    Object parent = rootView.getParent();
                    rootView = parent instanceof View ? (View) parent : null;
                    if (rootView == null) {
                        viewGroup = viewGroup2;
                        break;
                    }
                }
                viewGroup = (ViewGroup) rootView;
                break;
            }
            if (viewGroup == null) {
                throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
            }
            Context context = viewGroup.getContext();
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Snackbar.t);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            typedArrayObtainStyledAttributes.recycle();
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) layoutInflaterFrom.inflate(resourceId != -1 && resourceId2 != -1 ? R.layout.mtrl_layout_snackbar_include : R.layout.design_layout_snackbar_include, viewGroup, false);
            Snackbar snackbar = new Snackbar(context, viewGroup, snackbarContentLayout, snackbarContentLayout);
            ((SnackbarContentLayout) snackbar.f10762c.getChildAt(0)).getMessageView().setText(text);
            snackbar.f10764e = -1;
            ViewOnClickListenerC0112a viewOnClickListenerC0112a = new ViewOnClickListenerC0112a();
            CharSequence text2 = snackbar.f10761b.getText(R.string.see);
            Button actionView = ((SnackbarContentLayout) snackbar.f10762c.getChildAt(0)).getActionView();
            if (TextUtils.isEmpty(text2)) {
                actionView.setVisibility(8);
                actionView.setOnClickListener(null);
                snackbar.s = false;
            } else {
                snackbar.s = true;
                actionView.setVisibility(0);
                actionView.setText(text2);
                actionView.setOnClickListener(new o(snackbar, viewOnClickListenerC0112a));
            }
            p pVarB = p.b();
            int i = snackbar.i();
            p.b bVar = snackbar.n;
            synchronized (pVarB.f10330a) {
                if (pVarB.c(bVar)) {
                    p.c cVar = pVarB.f10332c;
                    cVar.f10336b = i;
                    pVarB.f10331b.removeCallbacksAndMessages(cVar);
                    pVarB.g(pVarB.f10332c);
                } else {
                    if (pVarB.d(bVar)) {
                        pVarB.f10333d.f10336b = i;
                    } else {
                        pVarB.f10333d = new p.c(i, bVar);
                    }
                    p.c cVar2 = pVarB.f10332c;
                    if (cVar2 == null || !pVarB.a(cVar2, 4)) {
                        pVarB.f10332c = null;
                        pVarB.h();
                    }
                }
            }
        }
    }

    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            BookActivity bookActivity = BookActivity.this;
            boolean z = BookActivity.F;
            bookActivity.z();
            return false;
        }
    }

    public class c implements View.OnLongClickListener {
        public c(BookActivity bookActivity) {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            return false;
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            new e.a.a.g(BookActivity.this.z.f10848a).C0(BookActivity.this.p(), "example dialog");
        }
    }

    public class e implements View.OnClickListener {

        public class a implements DialogInterface.OnClickListener {
            public a(e eVar) {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        }

        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.b.c.d.a aVar = new b.b.c.d.a(BookActivity.this);
            String absolutePath = BookActivity.this.z.f10850c.getAbsolutePath();
            AlertController.b bVar = aVar.f712a;
            bVar.g = absolutePath;
            bVar.f33c = R.drawable.ic_round_folder_24;
            aVar.f712a.f35e = BookActivity.this.getString(R.string.file_location);
            aVar.b(R.string.dismiss, new a(this));
            aVar.f();
        }
    }

    public class f implements View.OnClickListener {

        public class a implements DialogInterface.OnClickListener {
            public a(f fVar) {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        }

        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                BookActivity bookActivity = BookActivity.this;
                e.a.a.c cVar = bookActivity.z;
                boolean z = Utils.f10963a;
                File file = cVar.f10850c;
                if (file.isDirectory()) {
                    for (String str : file.list()) {
                        new File(file, str).delete();
                    }
                }
                file.delete();
                Utils.p(cVar, bookActivity);
                Utils.o(bookActivity);
                if (cVar.f10848a == Utils.l.f10848a) {
                    Utils.s(null, bookActivity);
                }
                BookActivity bookActivity2 = BookActivity.this;
                bookActivity2.D = true;
                e.a.a.f.g = true;
                bookActivity2.z();
                BookActivity.this.onBackPressed();
            }
        }

        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.b.c.d.a aVar = new b.b.c.d.a(BookActivity.this);
            StringBuilder sb = new StringBuilder();
            sb.append(BookActivity.this.getString(R.string.deleteMsg));
            sb.append(" : \"");
            String strF = c.a.a.a.a.f(sb, BookActivity.this.z.f10848a, "\" ?");
            AlertController.b bVar = aVar.f712a;
            bVar.g = strF;
            bVar.f33c = R.drawable.ic_round_delete_24;
            aVar.e(R.string.deleteTitle);
            aVar.c(R.string.yes, new b());
            aVar.b(R.string.no, new a(this));
            aVar.f();
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BookActivity bookActivity = BookActivity.this;
            if (bookActivity.z != null) {
                bookActivity.o = new q(bookActivity);
                BookActivity bookActivity2 = BookActivity.this;
                q qVar = bookActivity2.o;
                String str = bookActivity2.z.f10848a;
                Objects.requireNonNull(qVar);
                File file = new File(Utils.e(qVar.f10889e) + "/Comic/" + str);
                qVar.f10888d = file;
                q.f = file.list().length;
                BookActivity bookActivity3 = BookActivity.this;
                bookActivity3.y.setAdapter(bookActivity3.o);
                BookActivity bookActivity4 = BookActivity.this;
                bookActivity4.y.setLayoutManager(new GridLayoutManager(bookActivity4, 3));
                BookActivity.this.y.setItemViewCacheSize(20);
                BookActivity.this.y.setDrawingCacheEnabled(true);
                BookActivity.this.y.setDrawingCacheQuality(1048576);
            }
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BookActivity.this.onBackPressed();
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BookActivity.this.A.getVisibility() == 0) {
                BookActivity.this.z();
            } else {
                BookActivity.this.A.setVisibility(0);
                BookActivity.this.x.setImageResource(R.drawable.ic_baseline_close_24);
            }
        }
    }

    public class j implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ e.a.a.c f10943b;

        public j(e.a.a.c cVar) {
            this.f10943b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BookActivity.this.D = true;
            e.a.a.f.g = true;
            Utils.f();
            Utils.p(this.f10943b, BookActivity.this);
            Toast.makeText(BookActivity.this, R.string.removeFromFavorites, 0).show();
            BookActivity.this.y(this.f10943b);
        }
    }

    @Override // e.a.a.g.c
    public void c(String str) {
        String strTrim = str.trim();
        String str2 = this.z.f10848a;
        if (Utils.f.containsKey(strTrim)) {
            Toast.makeText(this, getString(R.string.alreadyExists), 0).show();
            return;
        }
        File file = new File(Utils.e(this) + "/Comic/" + this.z.f10848a);
        File file2 = new File(Utils.e(this) + "/Comic/" + strTrim);
        this.z.f10848a = strTrim;
        Utils.o(this);
        if (Utils.f10967e.contains(str2)) {
            Utils.f().b(this.z, this);
        }
        Intent intent = new Intent(this, (Class<?>) BookActivity.class);
        intent.putExtra("bookName", strTrim);
        intent.putExtra("cameFrom", this.p);
        intent.putExtra("isChanged", true);
        intent.setFlags(268468224);
        startActivity(intent);
        if (Utils.g(this).f10848a.equals(str2)) {
            Utils.s(this.z, this);
        }
        file.renameTo(file2);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        e.a.a.f.g = true;
        if (this.A.getVisibility() == 0) {
            z();
            return;
        }
        if (F) {
            F = false;
            Intent intent = new Intent(this, (Class<?>) MainActivity.class);
            intent.putExtra("fragId", this.p);
            intent.setFlags(268468224);
            startActivity(intent);
        }
        if (!this.D) {
            this.g.a();
            return;
        }
        this.D = false;
        Intent intent2 = new Intent(this, (Class<?>) MainActivity.class);
        intent2.putExtra("fragId", this.p);
        intent2.setFlags(268468224);
        startActivity(intent2);
    }

    @Override // b.m.b.p, androidx.activity.ComponentActivity, b.i.b.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        c.d.b.a.a.d dVar;
        super.onCreate(bundle);
        setContentView(R.layout.activity_book);
        this.D = false;
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(getResources().getColor(R.color.semitransparent));
        getWindow().setNavigationBarColor(getColor(R.color.transparent));
        Utils.u(this, this);
        this.E = (TextView) findViewById(R.id.bookActitvityTitle);
        this.v = (ImageView) findViewById(R.id.addToFavoriteIcon);
        this.w = (ImageView) findViewById(R.id.bookActitvityBack);
        this.x = (ImageView) findViewById(R.id.bookOption);
        this.q = (TextView) findViewById(R.id.txtAddOrRemoveFav);
        this.y = (RecyclerView) findViewById(R.id.pageRecyclerView);
        this.A = (CardView) findViewById(R.id.optionsCard);
        this.r = (RelativeLayout) findViewById(R.id.addToFavorite);
        this.s = (RelativeLayout) findViewById(R.id.delete);
        this.t = (RelativeLayout) findViewById(R.id.openFolder);
        this.u = (RelativeLayout) findViewById(R.id.editTitle);
        b.v.c.h(this, "context cannot be null");
        at2 at2Var = ct2.j.f3977b;
        uc ucVar = new uc();
        Objects.requireNonNull(at2Var);
        c.d.b.a.e.a.p pVarD = new ys2(at2Var, this, "ca-app-pub-6227804960857241/6488631279", ucVar).d(this, false);
        try {
            pVarD.O2(new yf(new e.a.a.d(this)));
        } catch (RemoteException e2) {
            b.v.c.w1("Failed to add google native ad listener", e2);
        }
        r.a aVar = new r.a();
        aVar.f2985a = true;
        try {
            pVarD.r3(new b5(4, false, -1, false, 0, new d2(new r(aVar)), false, 0));
        } catch (RemoteException e3) {
            b.v.c.w1("Failed to specify native ad options", e3);
        }
        try {
            pVarD.C1(new zr2(new e.a.a.e(this)));
        } catch (RemoteException e4) {
            b.v.c.w1("Failed to set AdListener.", e4);
        }
        gs2 gs2Var = gs2.f4851a;
        try {
            dVar = new c.d.b.a.a.d(this, pVarD.c(), gs2Var);
        } catch (RemoteException e5) {
            b.v.c.p1("Failed to build AdLoader.", e5);
            dVar = new c.d.b.a.a.d(this, new s1(new t1()), gs2Var);
        }
        g1 g1Var = new g1();
        g1Var.f4679d.add("B3EEABB8EE11C2BE770B684D95219ECB");
        try {
            dVar.f2963c.T(dVar.f2961a.a(dVar.f2962b, new h1(g1Var)));
        } catch (RemoteException e6) {
            b.v.c.p1("Failed to load ad.", e6);
        }
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("bookName");
            this.p = intent.getIntExtra("cameFrom", -1);
            this.D = intent.getBooleanExtra("isChanged", false);
            if (stringExtra != "") {
                this.z = new e.a.a.c(stringExtra);
            }
            e.a.a.c cVar = this.z;
            if (cVar != null) {
                cVar.f10850c = new File(Utils.e(this) + "/Comic/" + this.z.f10848a);
                e.a.a.c cVar2 = this.z;
                int length = cVar2.f10850c.list().length;
                Objects.requireNonNull(cVar2);
                this.E.setText(this.z.f10848a);
                y(this.z);
            }
        }
        Utils.a(this, this.z.f10848a, Long.valueOf(new Date().getTime()));
        this.y.setOnTouchListener(new b());
        this.y.setOnLongClickListener(new c(this));
        this.u.setOnClickListener(new d());
        this.t.setOnClickListener(new e());
        this.s.setOnClickListener(new f());
        new Handler(getMainLooper()).postDelayed(new g(), 100L);
        this.w.setOnClickListener(new h());
        z();
        this.x.setOnClickListener(new i());
    }

    @SuppressLint({"SetTextI18n"})
    public final void y(e.a.a.c cVar) {
        RelativeLayout relativeLayout;
        View.OnClickListener aVar;
        if (Utils.f10967e.contains(cVar.f10848a)) {
            this.v.setImageResource(R.drawable.ic_round_star_rate_24);
            this.q.setText(R.string.Unfavorite);
            relativeLayout = this.r;
            aVar = new j(cVar);
        } else {
            this.q.setText(R.string.Favorite);
            this.v.setImageResource(R.drawable.ic_round_star_outline_24);
            relativeLayout = this.r;
            aVar = new a(cVar);
        }
        relativeLayout.setOnClickListener(aVar);
    }

    public final void z() {
        this.A.setVisibility(8);
        this.x.setImageResource(R.drawable.ic_baseline_more_vert_24);
    }
}
