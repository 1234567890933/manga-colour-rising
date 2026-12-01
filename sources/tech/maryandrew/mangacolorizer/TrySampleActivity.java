package tech.maryandrew.mangacolorizer;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.cardview.widget.CardView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import e.a.a.r;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.Objects;
import org.tensorflow.lite.TensorImpl;

/* JADX INFO: loaded from: classes.dex */
public class TrySampleActivity extends b.b.c.g {
    public static CardView H;
    public static h I;
    public static ProgressBar J;
    public static ImageView K;
    public static ImageView L;
    public static TextView M;
    public ImageView A;
    public RelativeLayout C;
    public ImageView D;
    public TextView E;
    public int G;
    public RecyclerView o;
    public RecyclerView p;
    public r q;
    public r r;
    public String[] s;
    public String[] t;
    public FrameLayout v;
    public BottomSheetBehavior w;
    public int[] x;
    public Bitmap y;
    public ImageView z;
    public int[] u = new int[262144];
    public boolean B = false;
    public Bitmap F = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888);

    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ImageView f10951b;

        public a(ImageView imageView) {
            this.f10951b = imageView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BottomSheetBehavior bottomSheetBehavior = TrySampleActivity.this.w;
            if (bottomSheetBehavior.y == 4) {
                bottomSheetBehavior.J(3);
                this.f10951b.setImageResource(R.drawable.ic_round_keyboard_arrow_down_24);
            }
            BottomSheetBehavior bottomSheetBehavior2 = TrySampleActivity.this.w;
            if (bottomSheetBehavior2.y == 3) {
                bottomSheetBehavior2.J(4);
                this.f10951b.setImageResource(R.drawable.ic_round_keyboard_arrow_up_24);
            }
        }
    }

    public class b extends BottomSheetBehavior.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ImageView f10953a;

        public b(ImageView imageView) {
            this.f10953a = imageView;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
        public void a(View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
        public void b(View view, int i) {
            if (i == 3) {
                this.f10953a.setImageResource(R.drawable.ic_round_keyboard_arrow_down_24);
                return;
            }
            if (i != 4) {
                if (i != 5) {
                    return;
                } else {
                    TrySampleActivity.this.w.J(4);
                }
            }
            this.f10953a.setImageResource(R.drawable.ic_round_keyboard_arrow_up_24);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrySampleActivity trySampleActivity = TrySampleActivity.this;
            CardView cardView = TrySampleActivity.H;
            Objects.requireNonNull(trySampleActivity);
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            trySampleActivity.startActivityForResult(intent, 4);
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrySampleActivity.this.w.J(4);
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i;
            TrySampleActivity.M.setText(TrySampleActivity.this.getString(R.string.please_wait));
            TrySampleActivity.H.setClickable(false);
            TrySampleActivity trySampleActivity = TrySampleActivity.this;
            if (trySampleActivity.q.f10891d == -1) {
                i = R.string.pickPellet;
            } else {
                if (trySampleActivity.r.f10891d != -1) {
                    try {
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(trySampleActivity.getAssets().open("sample_images/" + new DecimalFormat("00").format(TrySampleActivity.this.r.f10891d) + ".png"));
                        int i2 = TrySampleActivity.this.G;
                        Bitmap.createScaledBitmap(bitmapDecodeStream, i2, i2, true);
                        Objects.requireNonNull(trySampleActivity);
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    TrySampleActivity trySampleActivity2 = TrySampleActivity.this;
                    trySampleActivity2.x = Utils.d(trySampleActivity2);
                    TrySampleActivity trySampleActivity3 = TrySampleActivity.this;
                    trySampleActivity3.w.J(4);
                    TrySampleActivity.I = trySampleActivity3.new h();
                    new Thread(TrySampleActivity.I).start();
                    return;
                }
                i = R.string.pickImage;
            }
            Toast.makeText(trySampleActivity, trySampleActivity.getString(i), 0).show();
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrySampleActivity.this.onBackPressed();
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrySampleActivity trySampleActivity = TrySampleActivity.this;
            trySampleActivity.B = false;
            trySampleActivity.C.setVisibility(8);
            trySampleActivity.D.setVisibility(8);
        }
    }

    public class h implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f10960b = true;

        public class a implements Runnable {
            public a(h hVar) {
            }

            @Override // java.lang.Runnable
            public void run() {
                TrySampleActivity.J.setVisibility(0);
                TrySampleActivity.H.setClickable(false);
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (h.this.f10960b) {
                    TrySampleActivity.M.setText("Colorise");
                    TrySampleActivity.H.setClickable(true);
                    TrySampleActivity.J.setVisibility(8);
                    TrySampleActivity.H.setClickable(true);
                    TrySampleActivity trySampleActivity = TrySampleActivity.this;
                    Bitmap bitmap = trySampleActivity.F;
                    int i = trySampleActivity.G;
                    TrySampleActivity.K.setImageBitmap(Bitmap.createScaledBitmap(bitmap, i, i, true));
                }
            }
        }

        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.a.a.d dVar;
            TrySampleActivity.this.runOnUiThread(new a(this));
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(512, 1280, Bitmap.Config.ARGB_8888);
            Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888);
            try {
                TrySampleActivity trySampleActivity = TrySampleActivity.this;
                Bitmap.createScaledBitmap(trySampleActivity.B ? trySampleActivity.y : BitmapFactory.decodeStream(trySampleActivity.getAssets().open("pellets/" + new DecimalFormat("000").format(TrySampleActivity.this.q.f10891d) + ".png")), 512, 512, false).getPixels(TrySampleActivity.this.u, 0, 512, 0, 0, 512, 512);
                bitmapCreateBitmap.setPixels(TrySampleActivity.this.u, 0, 512, 0, 512, 512, 512);
                Bitmap.createScaledBitmap(BitmapFactory.decodeStream(TrySampleActivity.this.getAssets().open("sample_images/" + new DecimalFormat("00").format(TrySampleActivity.this.r.f10891d) + ".png")), 512, 512, false).getPixels(TrySampleActivity.this.u, 0, 512, 0, 0, 512, 512);
                bitmapCreateBitmap.setPixels(TrySampleActivity.this.u, 0, 512, 0, 0, 512, 512);
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(TrySampleActivity.this.getAssets().open("tflite_model_dir/new_josef.png"));
                Bitmap bitmapCopy = bitmapDecodeStream.copy(bitmapDecodeStream.getConfig(), true);
                TrySampleActivity trySampleActivity2 = TrySampleActivity.this;
                trySampleActivity2.x = Utils.d(trySampleActivity2);
                int[] iArr = TrySampleActivity.this.x;
                bitmapCopy.setPixels(iArr, 0, iArr.length, 0, 0, iArr.length, 1);
                for (int i : TrySampleActivity.this.x) {
                }
                int[] iArr2 = new int[131072];
                bitmapCopy.getPixels(iArr2, 0, 512, 0, 0, 512, 256);
                bitmapCreateBitmap.setPixels(iArr2, 0, 512, 0, 1024, 512, 256);
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            try {
                dVar = new d.a.a.d(Utils.n(TrySampleActivity.this).asReadOnlyBuffer());
            } catch (IOException e4) {
                e4.printStackTrace();
                dVar = null;
            }
            d.a.a.j.a.c cVar = new d.a.a.j.a.c(((TensorImpl) dVar.c(0)).f10908b);
            cVar.b(bitmapCreateBitmap);
            d.a.a.j.b.a aVarD = d.a.a.j.b.a.d(((TensorImpl) dVar.d(0)).f10909c, ((TensorImpl) dVar.d(0)).f10908b);
            cVar.b(bitmapCreateBitmap);
            dVar.f(cVar.a().rewind(), aVarD.f10841a.rewind());
            TrySampleActivity.this.u = aVarD.f();
            TrySampleActivity trySampleActivity3 = TrySampleActivity.this;
            trySampleActivity3.F = trySampleActivity3.F.copy(Bitmap.Config.ARGB_8888, true);
            TrySampleActivity trySampleActivity4 = TrySampleActivity.this;
            trySampleActivity4.F.setPixels(trySampleActivity4.u, 0, 512, 0, 0, 512, 512);
            TrySampleActivity.this.runOnUiThread(new b());
        }
    }

    static {
        System.loadLibrary("native-lib");
    }

    @Override // b.m.b.p, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 4 && intent != null) {
            try {
                this.y = BitmapFactory.decodeStream(getContentResolver().openInputStream(intent.getData()));
            } catch (FileNotFoundException e2) {
                e2.printStackTrace();
            }
            c.b.a.b.e(this).k().t(this.y).s(this.A);
            this.C.setVisibility(0);
            this.D.setVisibility(0);
            this.z.setOnClickListener(new g());
            this.B = true;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        BottomSheetBehavior bottomSheetBehavior = this.w;
        if (bottomSheetBehavior.y == 3) {
            bottomSheetBehavior.J(4);
        } else {
            this.g.a();
        }
    }

    @Override // b.m.b.p, androidx.activity.ComponentActivity, b.i.b.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        setContentView(R.layout.activity_add_file);
        getWindow().setNavigationBarColor(getColor(R.color.black));
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(getResources().getColor(R.color.grey));
        this.G = Math.min(Resources.getSystem().getDisplayMetrics().widthPixels, Resources.getSystem().getDisplayMetrics().heightPixels);
        setContentView(R.layout.activity_try_sample);
        this.o = (RecyclerView) findViewById(R.id.samplePellets);
        this.p = (RecyclerView) findViewById(R.id.sampleImages);
        H = (CardView) findViewById(R.id.btnColorizeSample);
        L = (ImageView) findViewById(R.id.trySampleBackButton);
        K = (ImageView) findViewById(R.id.samplePhoto);
        J = (ProgressBar) findViewById(R.id.progress_bar_sample);
        this.v = (FrameLayout) findViewById(R.id.fragmentLayoutSample);
        M = (TextView) findViewById(R.id.txtColorizeSample);
        View viewFindViewById = findViewById(R.id.bottom_sheet);
        ImageView imageView = (ImageView) findViewById(R.id.arrow);
        this.A = (ImageView) findViewById(R.id.imgCustomPellet);
        this.C = (RelativeLayout) findViewById(R.id.layoutCustomPellet);
        this.z = (ImageView) findViewById(R.id.btnRemoveCustomPellet);
        this.D = (ImageView) findViewById(R.id.layoutHidePellet);
        this.E = (TextView) findViewById(R.id.btnUploadPellet);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.f)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.c cVar = ((CoordinatorLayout.f) layoutParams).f137a;
        if (!(cVar instanceof BottomSheetBehavior)) {
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
        }
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) cVar;
        this.w = bottomSheetBehavior;
        bottomSheetBehavior.J(3);
        imageView.setImageResource(R.drawable.ic_round_keyboard_arrow_down_24);
        imageView.setOnClickListener(new a(imageView));
        BottomSheetBehavior bottomSheetBehavior2 = this.w;
        b bVar = new b(imageView);
        if (!bottomSheetBehavior2.I.contains(bVar)) {
            bottomSheetBehavior2.I.add(bVar);
        }
        this.E.setOnClickListener(new c());
        H.setClickable(true);
        J.setVisibility(8);
        this.r = new r((Context) this, true);
        try {
            try {
                this.t = getAssets().list("sample_images");
                int i2 = 0;
                while (true) {
                    String[] strArr = this.t;
                    if (i2 >= strArr.length) {
                        break;
                    }
                    strArr[i2] = "sample_images/" + this.t[i2];
                    i2++;
                }
                while (true) {
                    String[] strArr2 = this.s;
                    if (i >= strArr2.length) {
                        break;
                    }
                    strArr2[i] = "pellets/" + this.s[i];
                    i++;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            this.s = getAssets().list("pellets");
            i = 0;
        } catch (IOException e3) {
            e3.printStackTrace();
        }
        this.r.e(this.t);
        this.p.setAdapter(this.r);
        this.p.setLayoutManager(new LinearLayoutManager(0, false));
        this.q = new r(this);
        this.q.e(this.s);
        this.o.setAdapter(this.q);
        this.o.setLayoutManager(new LinearLayoutManager(0, false));
        this.B = false;
        this.C.setVisibility(8);
        this.D.setVisibility(8);
        try {
            this.F = BitmapFactory.decodeStream(getAssets().open("sample_images/" + new DecimalFormat("00").format(this.r.f10891d) + ".png"));
        } catch (IOException e4) {
            e4.printStackTrace();
        }
        K.setOnClickListener(new d());
        K.setImageBitmap(this.F);
        H.setOnClickListener(new e());
        L.setOnClickListener(new f());
    }
}
