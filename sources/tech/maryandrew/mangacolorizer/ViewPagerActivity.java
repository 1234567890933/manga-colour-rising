package tech.maryandrew.mangacolorizer;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;
import androidx.viewpager.widget.ViewPager;
import c.d.b.a.a.l;
import e.a.a.s;
import e.a.a.w;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import org.tensorflow.lite.TensorImpl;

/* JADX INFO: loaded from: classes.dex */
public class ViewPagerActivity extends b.b.c.g implements s.c {
    public static View H;
    public static View I;
    public static ViewPager J;
    public static File K;
    public Bitmap A;
    public boolean B;
    public h C;
    public int[] D;
    public g E;
    public boolean F;
    public int G;
    public TextView p;
    public int q;
    public int r;
    public ImageView s;
    public ImageView t;
    public CardView u;
    public TextView v;
    public e.a.a.c w;
    public c.d.b.a.a.w.a x;
    public boolean o = true;
    public boolean y = false;
    public Set<Integer> z = new HashSet();

    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: tech.maryandrew.mangacolorizer.ViewPagerActivity$a$a, reason: collision with other inner class name */
        public class RunnableC0114a implements Runnable {
            public RunnableC0114a(a aVar) {
            }

            @Override // java.lang.Runnable
            public void run() {
                ViewPagerActivity.H.setVisibility(0);
            }
        }

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TextView textView;
            int i;
            new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0114a(this), 5L);
            ViewPagerActivity viewPagerActivity = ViewPagerActivity.this;
            if (viewPagerActivity.y) {
                viewPagerActivity.y = false;
                viewPagerActivity.v.setText(ViewPagerActivity.this.getString(R.string.color) + " | " + ViewPagerActivity.this.getString(R.string.on));
                textView = ViewPagerActivity.this.v;
                i = R.color.yellow_color;
            } else {
                viewPagerActivity.y = true;
                viewPagerActivity.v.setText(ViewPagerActivity.this.getString(R.string.color) + " | " + ViewPagerActivity.this.getString(R.string.off));
                textView = ViewPagerActivity.this.v;
                i = R.color.grey;
            }
            textView.setBackgroundResource(i);
            ViewPagerActivity.this.y();
        }
    }

    public class b extends c.d.b.a.a.w.b {
        public b() {
        }

        @Override // c.d.b.a.a.w.b
        public void a(l lVar) {
            ViewPagerActivity.this.x = null;
        }

        @Override // c.d.b.a.a.w.b
        public void b(Object obj) {
            c.d.b.a.a.w.a aVar = (c.d.b.a.a.w.a) obj;
            ViewPagerActivity.this.x = aVar;
            aVar.b(new w(this));
        }
    }

    public class c implements ViewPager.h {
        public c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void b(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void c(int i) {
            ViewPagerActivity viewPagerActivity = ViewPagerActivity.this;
            if (viewPagerActivity.B) {
                viewPagerActivity.p.setText(String.valueOf(i + 1));
                return;
            }
            TextView textView = viewPagerActivity.p;
            StringBuilder sb = new StringBuilder();
            int i2 = i + 1;
            sb.append(String.valueOf(i2));
            sb.append(" / ");
            sb.append(String.valueOf(ViewPagerActivity.this.r));
            textView.setText(sb.toString());
            if (i2 == ViewPagerActivity.this.r + 1) {
                ViewPagerActivity.J.setCurrentItem(i);
                ViewPagerActivity viewPagerActivity2 = ViewPagerActivity.this;
                c.d.b.a.a.w.a aVar = viewPagerActivity2.x;
                if (aVar != null) {
                    aVar.d(viewPagerActivity2);
                } else {
                    ViewPagerActivity.J.setCurrentItem(i - 1);
                }
            }
            ViewPagerActivity viewPagerActivity3 = ViewPagerActivity.this;
            viewPagerActivity3.w.a(i2, viewPagerActivity3.r);
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPagerActivity.this.onBackPressed();
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPagerActivity viewPagerActivity = ViewPagerActivity.this;
            Objects.requireNonNull(viewPagerActivity);
            new s().C0(viewPagerActivity.p(), "example dialog");
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPagerActivity viewPagerActivity = ViewPagerActivity.this;
            Toast.makeText(viewPagerActivity, viewPagerActivity.getString(R.string.please_wait), 0).show();
            try {
                ViewPagerActivity.this.A = BitmapFactory.decodeStream(ViewPagerActivity.this.getContentResolver().openInputStream(Uri.fromFile(new File(ViewPagerActivity.K.getPath() + "/" + new DecimalFormat("000").format(ViewPagerActivity.J.getCurrentItem() + 1) + ".jpeg"))));
            } catch (FileNotFoundException e2) {
                e2.printStackTrace();
            }
            File file = new File(ViewPagerActivity.this.getExternalFilesDir(Environment.DIRECTORY_PICTURES) + "/Share.png");
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                ViewPagerActivity.this.A.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            Uri.parse("file://" + file.getPath());
            Uri uriB = FileProvider.a(ViewPagerActivity.this, ViewPagerActivity.this.getApplicationContext().getPackageName() + ".provider").b(file);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setFlags(268435456);
            intent.putExtra("android.intent.extra.STREAM", uriB);
            StringBuilder sbJ = c.a.a.a.a.j("Colorized by MangaColorizer \nhttps://play.google.com/store/apps/details?id=");
            sbJ.append(ViewPagerActivity.this.getPackageName());
            intent.putExtra("android.intent.extra.TEXT", sbJ.toString());
            intent.setType("image/png");
            intent.addFlags(1);
            ViewPagerActivity.this.startActivity(Intent.createChooser(intent, "Share with"));
        }
    }

    public class g implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f10975b;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ViewPagerActivity viewPagerActivity = ViewPagerActivity.this;
                viewPagerActivity.z.add(Integer.valueOf(viewPagerActivity.G));
                ViewPagerActivity.this.y();
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ViewPagerActivity viewPagerActivity = ViewPagerActivity.this;
                viewPagerActivity.F = true;
                viewPagerActivity.z.remove(Integer.valueOf(viewPagerActivity.G));
                viewPagerActivity.y();
            }
        }

        public g(int i) {
            this.f10975b = i;
        }

        /* JADX WARN: Code duplicated, block: B:38:0x01d5 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:39:0x01d6 A[Catch: FileNotFoundException -> 0x020e, TRY_LEAVE, TryCatch #1 {FileNotFoundException -> 0x020e, blocks: (B:36:0x01cf, B:39:0x01d6), top: B:47:0x01cf }] */
        /* JADX WARN: Instruction removed from duplicated block: B:39:0x01d6, please report this as an issue */
        @Override // java.lang.Runnable
        public void run() {
            int i;
            int height;
            int width;
            int i2;
            int i3;
            int i4;
            int i5;
            d.a.a.d dVar;
            Bitmap bitmapCreateScaledBitmap;
            ViewPagerActivity.this.runOnUiThread(new a());
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(512, 1280, Bitmap.Config.ARGB_8888);
            Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888);
            int[] iArr = new int[262144];
            try {
                i = 0;
                try {
                    Bitmap.createScaledBitmap(BitmapFactory.decodeStream(ViewPagerActivity.this.getAssets().open("pellets/" + new DecimalFormat("000").format(this.f10975b) + ".png")), 512, 512, false).getPixels(iArr, 0, 512, 0, 0, 512, 512);
                    bitmapCreateBitmap.setPixels(iArr, 0, 512, 0, 512, 512, 512);
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(ViewPagerActivity.this.getContentResolver().openInputStream(Uri.fromFile(new File(ViewPagerActivity.K.getPath() + "/" + new DecimalFormat("000").format(ViewPagerActivity.this.G + 1) + ".jpeg"))));
                    height = bitmapDecodeStream.getHeight();
                    try {
                        width = bitmapDecodeStream.getWidth();
                        try {
                            Bitmap.createScaledBitmap(bitmapDecodeStream, 512, 512, false).getPixels(iArr, 0, 512, 0, 0, 512, 512);
                            bitmapCreateBitmap.setPixels(iArr, 0, 512, 0, 0, 512, 512);
                        } catch (IOException e2) {
                            e = e2;
                            e.printStackTrace();
                        }
                    } catch (IOException e3) {
                        e = e3;
                        width = 512;
                        e.printStackTrace();
                        i2 = height;
                        i3 = width;
                        Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream(ViewPagerActivity.this.getAssets().open("tflite_model_dir/new_josef.png"));
                        Bitmap bitmapCopy = bitmapDecodeStream2.copy(bitmapDecodeStream2.getConfig(), true);
                        int[] iArr2 = ViewPagerActivity.this.D;
                        bitmapCopy.setPixels(iArr2, 0, iArr2.length, 0, 0, iArr2.length, 1);
                        int[] iArr3 = new int[131072];
                        bitmapCopy.getPixels(iArr3, 0, 512, 0, 0, 512, 256);
                        i4 = i3;
                        i5 = i2;
                        bitmapCreateBitmap.setPixels(iArr3, 0, 512, 0, 1024, 512, 256);
                        dVar = new d.a.a.d(Utils.n(ViewPagerActivity.this).asReadOnlyBuffer());
                        d.a.a.j.a.c cVar = new d.a.a.j.a.c(((TensorImpl) dVar.c(i)).f10908b);
                        cVar.b(bitmapCreateBitmap);
                        d.a.a.j.b.a aVarD = d.a.a.j.b.a.d(((TensorImpl) dVar.d(i)).f10909c, ((TensorImpl) dVar.d(i)).f10908b);
                        cVar.b(bitmapCreateBitmap);
                        dVar.f(cVar.a().rewind(), aVarD.f10841a.rewind());
                        int[] iArrF = aVarD.f();
                        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap2.setPixels(iArrF, 0, 512, 0, 0, 512, 512);
                        bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap2, i4, i5, true);
                        if (ViewPagerActivity.this.F) {
                            return;
                        }
                        bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 100, new FileOutputStream(ViewPagerActivity.K.getPath() + "/" + new DecimalFormat("000").format(ViewPagerActivity.this.G + 1) + ".jpeg"));
                        ViewPagerActivity.this.runOnUiThread(new b());
                    }
                } catch (IOException e4) {
                    e = e4;
                    height = 512;
                    width = 512;
                    e.printStackTrace();
                    i2 = height;
                    i3 = width;
                    Bitmap bitmapDecodeStream3 = BitmapFactory.decodeStream(ViewPagerActivity.this.getAssets().open("tflite_model_dir/new_josef.png"));
                    Bitmap bitmapCopy2 = bitmapDecodeStream3.copy(bitmapDecodeStream3.getConfig(), true);
                    int[] iArr4 = ViewPagerActivity.this.D;
                    bitmapCopy2.setPixels(iArr4, 0, iArr4.length, 0, 0, iArr4.length, 1);
                    int[] iArr5 = new int[131072];
                    bitmapCopy2.getPixels(iArr5, 0, 512, 0, 0, 512, 256);
                    i4 = i3;
                    i5 = i2;
                    bitmapCreateBitmap.setPixels(iArr5, 0, 512, 0, 1024, 512, 256);
                    dVar = new d.a.a.d(Utils.n(ViewPagerActivity.this).asReadOnlyBuffer());
                    d.a.a.j.a.c cVar2 = new d.a.a.j.a.c(((TensorImpl) dVar.c(i)).f10908b);
                    cVar2.b(bitmapCreateBitmap);
                    d.a.a.j.b.a aVarD2 = d.a.a.j.b.a.d(((TensorImpl) dVar.d(i)).f10909c, ((TensorImpl) dVar.d(i)).f10908b);
                    cVar2.b(bitmapCreateBitmap);
                    dVar.f(cVar2.a().rewind(), aVarD2.f10841a.rewind());
                    int[] iArrF2 = aVarD2.f();
                    Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap3.setPixels(iArrF2, 0, 512, 0, 0, 512, 512);
                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap3, i4, i5, true);
                    if (ViewPagerActivity.this.F) {
                        return;
                    }
                    bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 100, new FileOutputStream(ViewPagerActivity.K.getPath() + "/" + new DecimalFormat("000").format(ViewPagerActivity.this.G + 1) + ".jpeg"));
                    ViewPagerActivity.this.runOnUiThread(new b());
                }
            } catch (IOException e5) {
                e = e5;
                i = 0;
            }
            i2 = height;
            i3 = width;
            try {
                Bitmap bitmapDecodeStream4 = BitmapFactory.decodeStream(ViewPagerActivity.this.getAssets().open("tflite_model_dir/new_josef.png"));
                Bitmap bitmapCopy3 = bitmapDecodeStream4.copy(bitmapDecodeStream4.getConfig(), true);
                int[] iArr6 = ViewPagerActivity.this.D;
                bitmapCopy3.setPixels(iArr6, 0, iArr6.length, 0, 0, iArr6.length, 1);
                int[] iArr7 = new int[131072];
                bitmapCopy3.getPixels(iArr7, 0, 512, 0, 0, 512, 256);
                i4 = i3;
                i5 = i2;
                try {
                    bitmapCreateBitmap.setPixels(iArr7, 0, 512, 0, 1024, 512, 256);
                } catch (IOException e6) {
                    e = e6;
                    e.printStackTrace();
                }
            } catch (IOException e7) {
                e = e7;
                i4 = i3;
                i5 = i2;
            }
            try {
                dVar = new d.a.a.d(Utils.n(ViewPagerActivity.this).asReadOnlyBuffer());
            } catch (IOException e8) {
                e8.printStackTrace();
                dVar = null;
            }
            d.a.a.j.a.c cVar3 = new d.a.a.j.a.c(((TensorImpl) dVar.c(i)).f10908b);
            cVar3.b(bitmapCreateBitmap);
            d.a.a.j.b.a aVarD3 = d.a.a.j.b.a.d(((TensorImpl) dVar.d(i)).f10909c, ((TensorImpl) dVar.d(i)).f10908b);
            cVar3.b(bitmapCreateBitmap);
            dVar.f(cVar3.a().rewind(), aVarD3.f10841a.rewind());
            int[] iArrF3 = aVarD3.f();
            Bitmap bitmapCreateBitmap4 = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap4.setPixels(iArrF3, 0, 512, 0, 0, 512, 512);
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap4, i4, i5, true);
            try {
                if (ViewPagerActivity.this.F) {
                    return;
                }
                bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 100, new FileOutputStream(ViewPagerActivity.K.getPath() + "/" + new DecimalFormat("000").format(ViewPagerActivity.this.G + 1) + ".jpeg"));
            } catch (FileNotFoundException e9) {
                e9.printStackTrace();
            }
            ViewPagerActivity.this.runOnUiThread(new b());
        }
    }

    public class h extends b.z.a.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f10979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f10980b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public File f10981c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public File f10982d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public LayoutInflater f10983e;
        public InputStream f;

        public h(File file, boolean z) {
            try {
                String name = file.getName();
                Utils.f();
                ViewPagerActivity.this.o = !name.equals(Utils.i.f10848a);
            } catch (NullPointerException unused) {
                ViewPagerActivity.this.o = true;
            }
            this.f10981c = file;
            this.f10979a = z;
            int length = file.list().length;
            this.f10980b = z ? length + 1 : length;
            this.f10983e = (LayoutInflater) ViewPagerActivity.this.getSystemService("layout_inflater");
        }
    }

    static {
        System.loadLibrary("native-lib");
    }

    @Override // e.a.a.s.c
    public void l(int i) {
        Toast.makeText(this, getString(R.string.please_wait), 0).show();
        this.D = Utils.d(this);
        this.F = false;
        this.E = new g(i);
        this.G = J.getCurrentItem();
        this.E.run();
    }

    @Override // b.m.b.p, androidx.activity.ComponentActivity, b.i.b.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        setContentView(R.layout.activity_view_pager);
        getWindow().setNavigationBarColor(getColor(R.color.transparent));
        this.p = (TextView) findViewById(R.id.txtViewpagerTitle);
        H = findViewById(R.id.faddingLayout);
        I = findViewById(R.id.bottomOptions);
        this.B = Utils.j;
        Intent intent = getIntent();
        File file = new File(intent.getStringExtra("parentDir"));
        K = file;
        this.w = new e.a.a.c(file.getName());
        int intExtra = intent.getIntExtra("pageNo", 0);
        this.q = intExtra;
        this.w.a(intExtra + 1, this.r);
        Utils.s(this.w, this);
        this.r = K.list().length;
        this.p.setText(String.valueOf(this.q + 1) + " / " + String.valueOf(this.r));
        J = (ViewPager) findViewById(R.id.viewPager);
        this.s = (ImageView) findViewById(R.id.viewPagerBackButton);
        this.t = (ImageView) findViewById(R.id.btnShare);
        this.v = (TextView) findViewById(R.id.btnToggleGreyScale);
        this.u = (CardView) findViewById(R.id.btnRecolor);
        h hVar = new h(K, true);
        this.C = hVar;
        J.setAdapter(hVar);
        J.setCurrentItem(this.q);
        this.v.setText(getString(R.string.color) + " | " + getString(R.string.on));
        this.v.setOnClickListener(new a());
        c.d.b.a.a.w.a.a(this, "ca-app-pub-6227804960857241/7993284638", new c.d.b.a.a.e(new c.d.b.a.a.e.a()), new b());
        ViewPager viewPager = J;
        c cVar = new c();
        if (viewPager.S == null) {
            viewPager.S = new ArrayList();
        }
        viewPager.S.add(cVar);
        this.s.setOnClickListener(new d());
        this.u.setOnClickListener(new e());
        this.t.setOnClickListener(new f());
    }

    @Override // b.m.b.p, android.app.Activity
    public void onPause() {
        e.a.a.c cVar;
        super.onPause();
        if (!this.o || (cVar = this.w) == null) {
            return;
        }
        Utils.s(cVar, this);
    }

    public void y() {
        int currentItem = J.getCurrentItem();
        J.setAdapter(new h(K, true));
        J.setCurrentItem(currentItem);
    }
}
