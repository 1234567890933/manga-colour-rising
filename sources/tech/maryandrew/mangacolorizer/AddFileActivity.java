package tech.maryandrew.mangacolorizer;

import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertController;
import androidx.cardview.widget.CardView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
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
import e.a.a.q;
import e.a.a.r;
import e.a.a.u;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Type;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Objects;
import org.tensorflow.lite.TensorImpl;

/* JADX INFO: loaded from: classes.dex */
public class AddFileActivity extends b.b.c.g implements e.a.a.n.b {
    public static TextView Y;
    public static FrameLayout Z;
    public static FrameLayout a0;
    public static ImageView b0;
    public static ImageView c0;
    public static ImageView d0;
    public static ImageView e0;
    public static ProgressBar f0;
    public static p h0;
    public static File i0;
    public ImageView A;
    public RelativeLayout B;
    public RelativeLayout C;
    public NestedScrollView D;
    public Bitmap E;
    public ImageView F;
    public ImageView G;
    public RelativeLayout I;
    public FrameLayout J;
    public int[] K;
    public String[] L;
    public RelativeLayout M;
    public ImageView N;
    public r P;
    public String Q;
    public boolean R;
    public int S;
    public int U;
    public TextView W;
    public c.d.b.a.a.y.b X;
    public Button o;
    public Button p;
    public Button q;
    public CardView r;
    public TextView s;
    public TextView t;
    public ProgressBar u;
    public EditText v;
    public RecyclerView w;
    public RecyclerView x;
    public FrameLayout y;
    public TextView z;
    public static int g0 = -1;
    public static ArrayList<Uri> j0 = new ArrayList<>();
    public static boolean k0 = false;
    public boolean H = false;
    public q O = new q(this);
    public int T = 0;
    public ArrayList<String> V = new ArrayList<>();

    public class a implements Comparator<Uri> {
        public a() {
        }

        @Override // java.util.Comparator
        public int compare(Uri uri, Uri uri2) {
            AddFileActivity addFileActivity = AddFileActivity.this;
            String strY = AddFileActivity.y(addFileActivity, addFileActivity.getContentResolver(), uri);
            AddFileActivity addFileActivity2 = AddFileActivity.this;
            return strY.compareTo(AddFileActivity.y(addFileActivity2, addFileActivity2.getContentResolver(), uri2));
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AddFileActivity addFileActivity = AddFileActivity.this;
            addFileActivity.H = false;
            addFileActivity.I.setVisibility(8);
            addFileActivity.A.setVisibility(8);
        }
    }

    public static class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f10917b;

        public c(Context context) {
            this.f10917b = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i = AddFileActivity.g0 + 1;
            if (i > AddFileActivity.j0.size() - 1) {
                return;
            }
            AddFileActivity.D(this.f10917b, i);
        }
    }

    public static class d implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f10918b;

        public d(Context context) {
            this.f10918b = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i = AddFileActivity.g0 + 1;
            if (i > AddFileActivity.j0.size() - 1) {
                return;
            }
            AddFileActivity.D(this.f10918b, i);
        }
    }

    public static class e implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f10919b;

        public e(Context context) {
            this.f10919b = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i = AddFileActivity.g0 - 1;
            if (i < 0) {
                return;
            }
            AddFileActivity.D(this.f10919b, i);
        }
    }

    public static class f implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AddFileActivity.A();
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AddFileActivity addFileActivity = AddFileActivity.this;
            boolean z = Utils.f10963a;
            SharedPreferences sharedPreferences = addFileActivity.getSharedPreferences("shared preferences", 0);
            c.d.e.i iVar = new c.d.e.i();
            String string = sharedPreferences.getString("showSelectionWarning", null);
            Type type = new u().f10595b;
            boolean zBooleanValue = iVar.b(string, type) == null ? true : ((Boolean) iVar.b(string, type)).booleanValue();
            Utils.f10965c = zBooleanValue;
            if (!zBooleanValue) {
                AddFileActivity addFileActivity2 = AddFileActivity.this;
                TextView textView = AddFileActivity.Y;
                addFileActivity2.B();
            } else {
                AddFileActivity addFileActivity3 = AddFileActivity.this;
                TextView textView2 = AddFileActivity.Y;
                Objects.requireNonNull(addFileActivity3);
                new e.a.a.n().C0(addFileActivity3.p(), "example dialog");
            }
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AddFileActivity addFileActivity = AddFileActivity.this;
            TextView textView = AddFileActivity.Y;
            Objects.requireNonNull(addFileActivity);
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            addFileActivity.startActivityForResult(intent, 4);
        }
    }

    public class i implements View.OnClickListener {

        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AddFileActivity.this.startActivity(new Intent(AddFileActivity.this, (Class<?>) SelectMultipleActivity.class));
                AddFileActivity.k0 = true;
            }
        }

        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toast toastMakeText;
            c.d.b.a.a.d dVar;
            AddFileActivity addFileActivity = AddFileActivity.this;
            addFileActivity.Q = addFileActivity.v.getText().toString();
            try {
                ((InputMethodManager) AddFileActivity.this.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            } catch (Exception unused) {
            }
            AddFileActivity addFileActivity2 = AddFileActivity.this;
            int i = addFileActivity2.P.f10891d;
            Utils.f10964b = i;
            SharedPreferences.Editor editorEdit = addFileActivity2.getSharedPreferences("shared preferences", 0).edit();
            editorEdit.putInt("lastSelectedPellet", i);
            editorEdit.apply();
            if (AddFileActivity.j0.isEmpty() || AddFileActivity.this.B.getVisibility() == 8) {
                toastMakeText = Toast.makeText(AddFileActivity.this, R.string.selectImages, 0);
            } else {
                if (AddFileActivity.this.Q.trim().equals("")) {
                    AddFileActivity.this.v.requestFocus();
                    Toast.makeText(AddFileActivity.this, R.string.addATitle, 0).show();
                    ((InputMethodManager) AddFileActivity.this.getSystemService("input_method")).toggleSoftInput(1, 0);
                    return;
                }
                if (!Utils.f.containsKey(AddFileActivity.this.Q)) {
                    try {
                        AddFileActivity.this.D.scrollTo(0, 0);
                    } catch (Exception unused2) {
                    }
                    AddFileActivity addFileActivity3 = AddFileActivity.this;
                    Objects.requireNonNull(addFileActivity3);
                    b.v.c.h(addFileActivity3, "context cannot be null");
                    at2 at2Var = ct2.j.f3977b;
                    uc ucVar = new uc();
                    Objects.requireNonNull(at2Var);
                    c.d.b.a.e.a.p pVarD = new ys2(at2Var, addFileActivity3, "ca-app-pub-6227804960857241/9114794615", ucVar).d(addFileActivity3, false);
                    try {
                        pVarD.O2(new yf(new e.a.a.a(addFileActivity3)));
                    } catch (RemoteException e2) {
                        b.v.c.w1("Failed to add google native ad listener", e2);
                    }
                    c.d.b.a.a.r.a aVar = new c.d.b.a.a.r.a();
                    aVar.f2985a = true;
                    try {
                        pVarD.r3(new b5(4, false, -1, false, 0, new d2(new c.d.b.a.a.r(aVar)), false, 0));
                    } catch (RemoteException e3) {
                        b.v.c.w1("Failed to specify native ad options", e3);
                    }
                    try {
                        pVarD.C1(new zr2(new e.a.a.b(addFileActivity3)));
                    } catch (RemoteException e4) {
                        b.v.c.w1("Failed to set AdListener.", e4);
                    }
                    gs2 gs2Var = gs2.f4851a;
                    try {
                        dVar = new c.d.b.a.a.d(addFileActivity3, pVarD.c(), gs2Var);
                    } catch (RemoteException e5) {
                        b.v.c.p1("Failed to build AdLoader.", e5);
                        dVar = new c.d.b.a.a.d(addFileActivity3, new s1(new t1()), gs2Var);
                    }
                    g1 g1Var = new g1();
                    g1Var.f4679d.add("B3EEABB8EE11C2BE770B684D95219ECB");
                    try {
                        dVar.f2963c.T(dVar.f2961a.a(dVar.f2962b, new h1(g1Var)));
                    } catch (RemoteException e6) {
                        b.v.c.p1("Failed to load ad.", e6);
                    }
                    AddFileActivity.i0 = new File(Utils.e(AddFileActivity.this) + "/Comic/" + AddFileActivity.this.Q);
                    Utils utilsF = Utils.f();
                    e.a.a.c cVar = new e.a.a.c(AddFileActivity.j0.size(), AddFileActivity.this.Q, AddFileActivity.j0, AddFileActivity.i0);
                    Objects.requireNonNull(utilsF);
                    Utils.i = cVar;
                    Utils.j = true;
                    AddFileActivity addFileActivity4 = AddFileActivity.this;
                    addFileActivity4.O = new q(addFileActivity4);
                    AddFileActivity.this.V = new ArrayList<>();
                    for (int i2 = 0; i2 < AddFileActivity.j0.size(); i2++) {
                        AddFileActivity.this.V.add(null);
                    }
                    AddFileActivity addFileActivity5 = AddFileActivity.this;
                    q qVar = addFileActivity5.O;
                    ArrayList<String> arrayList = addFileActivity5.V;
                    qVar.f10887c = arrayList;
                    q.f = arrayList.size();
                    qVar.f218a.b();
                    AddFileActivity addFileActivity6 = AddFileActivity.this;
                    q qVar2 = addFileActivity6.O;
                    qVar2.f10888d = AddFileActivity.i0;
                    addFileActivity6.x.setAdapter(qVar2);
                    AddFileActivity addFileActivity7 = AddFileActivity.this;
                    addFileActivity7.x.setLayoutManager(new GridLayoutManager(addFileActivity7, 3));
                    AddFileActivity.this.U = AddFileActivity.j0.size();
                    try {
                        AddFileActivity.k0 = false;
                        AddFileActivity addFileActivity8 = AddFileActivity.this;
                        addFileActivity8.C = (RelativeLayout) addFileActivity8.findViewById(R.id.btnSelectMultiple);
                        if (AddFileActivity.j0.size() < 2) {
                            AddFileActivity.this.C.setVisibility(0);
                            AddFileActivity.this.C.setOnClickListener(new a());
                        } else {
                            AddFileActivity.this.C.setVisibility(8);
                        }
                    } catch (Exception e7) {
                        e7.printStackTrace();
                    }
                    AddFileActivity addFileActivity9 = AddFileActivity.this;
                    addFileActivity9.R = false;
                    addFileActivity9.u.setProgress(0);
                    addFileActivity9.s.setText(addFileActivity9.getString(R.string.processing));
                    addFileActivity9.t.setText(Utils.i.f10848a);
                    addFileActivity9.M.setVisibility(8);
                    addFileActivity9.v.setText("");
                    AddFileActivity.Z.setVisibility(0);
                    addFileActivity9.S = 0;
                    AddFileActivity addFileActivity10 = AddFileActivity.this;
                    addFileActivity10.K = Utils.d(addFileActivity10);
                    AddFileActivity.h0 = AddFileActivity.this.new p();
                    new Thread(AddFileActivity.h0).start();
                    return;
                }
                AddFileActivity addFileActivity11 = AddFileActivity.this;
                toastMakeText = Toast.makeText(addFileActivity11, addFileActivity11.getString(R.string.alreadyExists), 0);
            }
            toastMakeText.show();
        }
    }

    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AddFileActivity.this.startActivity(new Intent(AddFileActivity.this, (Class<?>) TrySampleActivity.class));
        }
    }

    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AddFileActivity addFileActivity = AddFileActivity.this;
            TextView textView = AddFileActivity.Y;
            addFileActivity.z();
        }
    }

    public class l implements View.OnClickListener {
        public l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AddFileActivity.this.onBackPressed();
        }
    }

    public class m implements View.OnClickListener {
        public m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AddFileActivity.this.onBackPressed();
        }
    }

    public class n implements DialogInterface.OnClickListener {
        public n(AddFileActivity addFileActivity) {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.cancel();
        }
    }

    public class o implements DialogInterface.OnClickListener {
        public o() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            try {
                Utils.f();
                Utils.f.put(Utils.i.f10848a, Integer.valueOf(AddFileActivity.i0.list().length));
            } catch (NullPointerException unused) {
            }
            AddFileActivity.this.R = true;
            Utils.j = false;
            AddFileActivity.j0 = new ArrayList<>();
            AddFileActivity.this.M.setVisibility(0);
            AddFileActivity addFileActivity = AddFileActivity.this;
            addFileActivity.C(addFileActivity.getString(R.string.myManga));
            AddFileActivity.this.W.setText("");
            AddFileActivity.Z.setVisibility(8);
            AddFileActivity.A();
            AddFileActivity addFileActivity2 = AddFileActivity.this;
            addFileActivity2.O = new q(addFileActivity2);
            AddFileActivity addFileActivity3 = AddFileActivity.this;
            addFileActivity3.x.setAdapter(addFileActivity3.O);
            Toast.makeText(AddFileActivity.this, AddFileActivity.this.getString(R.string.processingStopped) + String.valueOf(AddFileActivity.this.S) + " / " + String.valueOf(AddFileActivity.this.U), 0).show();
        }
    }

    public class p implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AddFileActivity.this.s.setText(AddFileActivity.this.getString(R.string.processing) + "..." + String.valueOf(AddFileActivity.this.S) + "/" + String.valueOf(AddFileActivity.this.U));
                AddFileActivity addFileActivity = AddFileActivity.this;
                addFileActivity.u.setProgress(addFileActivity.T);
                AddFileActivity addFileActivity2 = AddFileActivity.this;
                addFileActivity2.O.f218a.c(addFileActivity2.S - 1, 1);
                int i = AddFileActivity.g0;
                AddFileActivity addFileActivity3 = AddFileActivity.this;
                int i2 = addFileActivity3.S;
                if (i == i2 - 1) {
                    AddFileActivity.D(addFileActivity3, i2 - 1);
                }
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Utils.j = false;
                try {
                    Utils.f();
                    Utils.f.put(Utils.i.f10848a, Integer.valueOf(AddFileActivity.i0.list().length));
                } catch (NullPointerException unused) {
                }
                AddFileActivity.this.t.setText(R.string.myManga);
                AddFileActivity.Z.setVisibility(8);
                AddFileActivity.A();
                AddFileActivity.j0 = new ArrayList<>();
                AddFileActivity.this.W.setText("");
                AddFileActivity.this.M.setVisibility(0);
                AddFileActivity addFileActivity = AddFileActivity.this;
                addFileActivity.C(addFileActivity.getString(R.string.myManga));
                AddFileActivity addFileActivity2 = AddFileActivity.this;
                AddFileActivity addFileActivity3 = AddFileActivity.this;
                if (addFileActivity3.R) {
                    return;
                }
                if (AddFileActivity.k0) {
                    SelectMultipleActivity.o = true;
                    return;
                }
                BookActivity.F = true;
                Toast.makeText(addFileActivity3, addFileActivity3.getString(R.string.processFinished), 0).show();
                Intent intent = new Intent(AddFileActivity.this, (Class<?>) BookActivity.class);
                intent.addFlags(335544320);
                Utils.f();
                intent.putExtra("bookName", Utils.i.f10848a);
                AddFileActivity.this.startActivity(intent);
            }
        }

        public p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.a.a.d dVar;
            boolean z;
            d.a.a.j.b.a aVar;
            d.a.a.j.a.c cVar;
            int i;
            int i2;
            d.a.a.d dVar2;
            AddFileActivity addFileActivity = AddFileActivity.this;
            String str = Utils.i.f10848a;
            Long lValueOf = Long.valueOf(new Date().getTime());
            long jLongValue = lValueOf.longValue();
            HashMap<String, Long> mapH = Utils.h(addFileActivity);
            Utils.n = mapH;
            mapH.put(str, Long.valueOf(jLongValue));
            boolean z2 = false;
            SharedPreferences.Editor editorEdit = addFileActivity.getSharedPreferences("shared preferences", 0).edit();
            editorEdit.putString("name2TimeMap", new c.d.e.i().f(Utils.n));
            editorEdit.apply();
            long jLongValue2 = lValueOf.longValue();
            HashMap<Long, String> mapK = Utils.k(addFileActivity);
            Utils.o = mapK;
            mapK.put(Long.valueOf(jLongValue2), str);
            SharedPreferences.Editor editorEdit2 = addFileActivity.getSharedPreferences("shared preferences", 0).edit();
            editorEdit2.putString("time2NameMap", new c.d.e.i().f(Utils.o));
            editorEdit2.apply();
            Utils.a(AddFileActivity.this, Utils.i.f10848a, Long.valueOf(new Date().getTime()));
            int i3 = 512;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(512, 1280, Bitmap.Config.ARGB_8888);
            AddFileActivity addFileActivity2 = AddFileActivity.this;
            addFileActivity2.S = 0;
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(addFileActivity2.getAssets().open("tflite_model_dir/new_josef.png"));
                Bitmap bitmapCopy = bitmapDecodeStream.copy(bitmapDecodeStream.getConfig(), true);
                int[] iArr = AddFileActivity.this.K;
                bitmapCopy.setPixels(iArr, 0, iArr.length, 0, 0, iArr.length, 1);
                int[] iArr2 = new int[131072];
                bitmapCopy.getPixels(iArr2, 0, 512, 0, 0, 512, 256);
                bitmapCreateBitmap.setPixels(iArr2, 0, 512, 0, 1024, 512, 256);
            } catch (IOException unused) {
            }
            int[] iArrF = new int[262144];
            try {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(BitmapFactory.decodeStream(AddFileActivity.this.getAssets().open("pellets/" + new DecimalFormat("000").format(AddFileActivity.this.P.f10891d) + ".png")), 512, 512, false);
                AddFileActivity addFileActivity3 = AddFileActivity.this;
                if (addFileActivity3.H) {
                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(addFileActivity3.E, 512, 512, false);
                }
                bitmapCreateScaledBitmap.getPixels(iArrF, 0, 512, 0, 0, 512, 512);
                bitmapCreateBitmap.setPixels(iArrF, 0, 512, 0, 512, 512, 512);
            } catch (IOException unused2) {
            }
            try {
                dVar = new d.a.a.d(Utils.n(AddFileActivity.this).asReadOnlyBuffer());
            } catch (IOException unused3) {
                dVar = null;
            }
            d.a.a.d dVar3 = dVar;
            d.a.a.j.a.c cVar2 = new d.a.a.j.a.c(((TensorImpl) dVar3.c(0)).f10908b);
            cVar2.b(bitmapCreateBitmap);
            d.a.a.j.b.a aVarD = d.a.a.j.b.a.d(((TensorImpl) dVar3.d(0)).f10909c, ((TensorImpl) dVar3.d(0)).f10908b);
            for (Uri uri : AddFileActivity.j0) {
                AddFileActivity addFileActivity4 = AddFileActivity.this;
                if (addFileActivity4.R) {
                    return;
                }
                try {
                    Bitmap bitmapCopy2 = BitmapFactory.decodeStream(addFileActivity4.getContentResolver().openInputStream(uri)).copy(Bitmap.Config.ARGB_8888, true);
                    Bitmap bitmapCopy3 = bitmapCopy2.copy(Bitmap.Config.ARGB_8888, true);
                    int height = bitmapCopy2.getHeight();
                    int width = bitmapCopy2.getWidth();
                    if (height > width) {
                        int i4 = (height * 512) / width;
                    } else {
                        int i5 = (width * 512) / height;
                    }
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i3, i3, Bitmap.Config.ARGB_8888);
                    AddFileActivity.this.resize(bitmapCopy3, bitmapCreateBitmap2);
                    bitmapCreateBitmap2.getPixels(iArrF, 0, 512, 0, 0, 512, 512);
                    aVar = aVarD;
                    d.a.a.j.a.c cVar3 = cVar2;
                    d.a.a.d dVar4 = dVar3;
                    try {
                        bitmapCreateBitmap.setPixels(iArrF, 0, 512, 0, 0, 512, 512);
                        File file = new File(AddFileActivity.i0, new DecimalFormat("000").format(AddFileActivity.this.S + 1) + ".jpeg");
                        cVar = cVar3;
                        try {
                            cVar.b(bitmapCreateBitmap);
                            dVar2 = dVar4;
                            try {
                                dVar2.f(cVar.a().rewind(), aVar.f10841a.rewind());
                                iArrF = aVar.f();
                                bitmapCreateBitmap2.setPixels(iArrF, 0, 512, 0, 0, 512, 512);
                                z = false;
                                try {
                                    boolean z3 = AddFileActivity.this.getSharedPreferences("shared preferences", 0).getBoolean("isConvertingToHighRes", false);
                                    Utils.u = z3;
                                    Bitmap bitmapV = z3 ? Utils.v(AddFileActivity.this, bitmapCopy3, bitmapCreateBitmap2) : bitmapCreateBitmap2;
                                    i = 512;
                                    if (bitmapV.getHeight() == 512) {
                                        try {
                                            if (bitmapV.getWidth() == 512) {
                                                Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmapCopy3, bitmapCopy3.getWidth(), bitmapCopy3.getHeight(), true);
                                                AddFileActivity.this.resize(bitmapV, bitmapCreateScaledBitmap2);
                                                bitmapV = bitmapCreateScaledBitmap2;
                                            }
                                        } catch (FileNotFoundException unused4) {
                                            i2 = 100;
                                        }
                                    }
                                    AddFileActivity addFileActivity5 = AddFileActivity.this;
                                    if (addFileActivity5.R) {
                                        return;
                                    }
                                    if (addFileActivity5.S == 0) {
                                        AddFileActivity.i0.mkdirs();
                                        AddFileActivity.i0.isDirectory();
                                    }
                                    i2 = 100;
                                    try {
                                        bitmapV.compress(Bitmap.CompressFormat.JPEG, 100, new FileOutputStream(file));
                                        AddFileActivity addFileActivity6 = AddFileActivity.this;
                                        addFileActivity6.V.set(addFileActivity6.S, file.getAbsolutePath());
                                    } catch (FileNotFoundException unused5) {
                                    }
                                    AddFileActivity addFileActivity7 = AddFileActivity.this;
                                    int i6 = addFileActivity7.S + 1;
                                    addFileActivity7.S = i6;
                                    addFileActivity7.T = (i6 * i2) / addFileActivity7.U;
                                    addFileActivity7.runOnUiThread(new a());
                                    aVarD = aVar;
                                    z2 = z;
                                    dVar3 = dVar2;
                                    i3 = i;
                                    cVar2 = cVar;
                                } catch (FileNotFoundException unused6) {
                                    i = 512;
                                    i2 = 100;
                                    AddFileActivity addFileActivity8 = AddFileActivity.this;
                                    int i7 = addFileActivity8.S + 1;
                                    addFileActivity8.S = i7;
                                    addFileActivity8.T = (i7 * i2) / addFileActivity8.U;
                                    addFileActivity8.runOnUiThread(new a());
                                    aVarD = aVar;
                                    z2 = z;
                                    dVar3 = dVar2;
                                    i3 = i;
                                    cVar2 = cVar;
                                }
                            } catch (FileNotFoundException unused7) {
                                z = false;
                                i = 512;
                                i2 = 100;
                                AddFileActivity addFileActivity9 = AddFileActivity.this;
                                int i8 = addFileActivity9.S + 1;
                                addFileActivity9.S = i8;
                                addFileActivity9.T = (i8 * i2) / addFileActivity9.U;
                                addFileActivity9.runOnUiThread(new a());
                                aVarD = aVar;
                                z2 = z;
                                dVar3 = dVar2;
                                i3 = i;
                                cVar2 = cVar;
                            }
                        } catch (FileNotFoundException unused8) {
                            dVar2 = dVar4;
                            z = false;
                            i = 512;
                            i2 = 100;
                            AddFileActivity addFileActivity10 = AddFileActivity.this;
                            int i9 = addFileActivity10.S + 1;
                            addFileActivity10.S = i9;
                            addFileActivity10.T = (i9 * i2) / addFileActivity10.U;
                            addFileActivity10.runOnUiThread(new a());
                            aVarD = aVar;
                            z2 = z;
                            dVar3 = dVar2;
                            i3 = i;
                            cVar2 = cVar;
                        }
                    } catch (FileNotFoundException unused9) {
                        cVar = cVar3;
                    }
                } catch (FileNotFoundException unused10) {
                    z = z2;
                    aVar = aVarD;
                    cVar = cVar2;
                    i = i3;
                    d.a.a.d dVar5 = dVar3;
                    i2 = 100;
                    dVar2 = dVar5;
                }
            }
            AddFileActivity.this.runOnUiThread(new b());
        }
    }

    static {
        System.loadLibrary("native-lib");
    }

    public static void A() {
        a0.setVisibility(8);
        g0 = -1;
    }

    public static void D(Context context, int i2) {
        g0 = i2;
        a0.setVisibility(0);
        StringBuilder sb = new StringBuilder();
        sb.append(i0.getPath());
        sb.append("/");
        int i3 = i2 + 1;
        sb.append(new DecimalFormat("000").format(i3));
        sb.append(".jpeg");
        File file = new File(sb.toString());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        Y.setText(String.valueOf(i3) + "/" + String.valueOf(j0.size()));
        try {
            try {
                bitmapCreateBitmap = BitmapFactory.decodeStream(context.getContentResolver().openInputStream(Uri.fromFile(file)));
                f0.setVisibility(8);
            } catch (FileNotFoundException unused) {
                bitmapCreateBitmap = BitmapFactory.decodeStream(context.getContentResolver().openInputStream(j0.get(i2)));
                f0.setVisibility(0);
            }
        } catch (FileNotFoundException unused2) {
        }
        b0.setOnClickListener(new c(context));
        d0.setOnClickListener(new d(context));
        c0.setOnClickListener(new e(context));
        e0.setOnClickListener(new f());
        b0.setImageBitmap(bitmapCreateBitmap);
    }

    public static String y(AddFileActivity addFileActivity, ContentResolver contentResolver, Uri uri) {
        Objects.requireNonNull(addFileActivity);
        Cursor cursorQuery = contentResolver.query(uri, null, null, null, null);
        int columnIndex = cursorQuery.getColumnIndex("_display_name");
        cursorQuery.moveToFirst();
        String string = cursorQuery.getString(columnIndex);
        cursorQuery.close();
        return string;
    }

    public final void B() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("image/*");
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        startActivityForResult(intent, 0);
    }

    public final void C(String str) {
        this.v.setText(str);
        HashMap<String, Integer> map = Utils.f;
        if (map != null) {
            int i2 = 0;
            String str2 = str;
            while (map.containsKey(str2)) {
                i2++;
                str2 = str + " (" + String.valueOf(i2) + ")";
            }
            this.v.setText(str2);
        }
    }

    @Override // e.a.a.n.b
    public void g(boolean z) {
        boolean z2 = !z;
        Utils.f10965c = z2;
        SharedPreferences.Editor editorEdit = getSharedPreferences("shared preferences", 0).edit();
        editorEdit.putString("showSelectionWarning", new c.d.e.i().f(Boolean.valueOf(z2)));
        editorEdit.apply();
        B();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00ce  */
    @Override // b.m.b.p, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        TextView textView;
        StringBuilder sb;
        super.onActivityResult(i2, i3, intent);
        if (i3 == -1 && i2 == 0) {
            C(getString(R.string.myManga));
            j0 = new ArrayList<>();
            this.W.setText("");
            try {
                if (intent.getClipData() != null) {
                    int itemCount = intent.getClipData().getItemCount();
                    for (int i4 = 0; i4 < itemCount; i4++) {
                        j0.add(intent.getClipData().getItemAt(i4).getUri());
                    }
                    boolean z = getSharedPreferences("shared preferences", 0).getBoolean("isSortingPages", false);
                    Utils.f10963a = z;
                    if (z) {
                        Collections.sort(j0, new a());
                    }
                    textView = this.W;
                    sb = new StringBuilder();
                } else {
                    if (intent.getData() != null) {
                        j0.add(intent.getData());
                        textView = this.W;
                        sb = new StringBuilder();
                    }
                    C(new File(j0.get(0).getPath()).getParentFile().getName());
                    if (this.v.getText().toString() == "") {
                        C(getString(R.string.myManga));
                    }
                    this.B.setVisibility(0);
                }
                C(new File(j0.get(0).getPath()).getParentFile().getName());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            sb.append(getString(R.string.imagesSelected));
            sb.append(" ");
            sb.append(j0.size());
            textView.setText(String.valueOf(sb.toString()));
            if (this.v.getText().toString() == "") {
                C(getString(R.string.myManga));
            }
            this.B.setVisibility(0);
        }
        if (i3 == -1 && i2 == 4 && intent != null) {
            try {
                this.E = BitmapFactory.decodeStream(getContentResolver().openInputStream(intent.getData()));
            } catch (FileNotFoundException unused) {
            }
            c.b.a.b.e(this).k().t(this.E).k(new c.b.a.q.d(String.valueOf(System.currentTimeMillis()))).s(this.G);
            this.E = Bitmap.createScaledBitmap(this.E, 512, 512, false);
            Utils utilsF = Utils.f();
            Bitmap bitmap = this.E;
            utilsF.blur(bitmap, bitmap, 13.0f);
            this.I.setVisibility(0);
            this.A.setVisibility(0);
            this.F.setOnClickListener(new b());
            this.H = true;
            this.B.setVisibility(0);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (g0 != -1) {
            A();
            return;
        }
        if (Utils.j) {
            z();
            return;
        }
        j0 = new ArrayList<>();
        this.W.setText("");
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.setFlags(268468224);
        startActivity(intent);
    }

    @Override // b.m.b.p, androidx.activity.ComponentActivity, b.i.b.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_add_file);
        getWindow().setNavigationBarColor(getColor(R.color.transparent));
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(getResources().getColor(R.color.grey));
        this.N = (ImageView) findViewById(R.id.addFileBackButton);
        ImageView imageView = (ImageView) findViewById(R.id.addFileBackButton2);
        this.M = (RelativeLayout) findViewById(R.id.addFileRelativeLayout);
        this.v = (EditText) findViewById(R.id.editTitle);
        this.W = (TextView) findViewById(R.id.pageDetails);
        this.o = (Button) findViewById(R.id.multiImageCard);
        this.p = (Button) findViewById(R.id.trySample);
        this.q = (Button) findViewById(R.id.btnColorize);
        this.w = (RecyclerView) findViewById(R.id.pelletRecyclerView);
        this.z = (TextView) findViewById(R.id.btnUploadPellet);
        this.B = (RelativeLayout) findViewById(R.id.colorOptions);
        this.G = (ImageView) findViewById(R.id.imgCustomPellet);
        this.I = (RelativeLayout) findViewById(R.id.layoutCustomPellet);
        this.F = (ImageView) findViewById(R.id.btnRemoveCustomPellet);
        this.A = (ImageView) findViewById(R.id.layoutHidePellet);
        Z = (FrameLayout) findViewById(R.id.processingRelativeLayout);
        a0 = (FrameLayout) findViewById(R.id.previewFrame);
        c0 = (ImageView) findViewById(R.id.btnLeft);
        d0 = (ImageView) findViewById(R.id.btnRight);
        Y = (TextView) findViewById(R.id.txtPageNo);
        e0 = (ImageView) findViewById(R.id.btnClosePreview);
        b0 = (ImageView) findViewById(R.id.previewImage);
        f0 = (ProgressBar) findViewById(R.id.previewProgress);
        this.D = (NestedScrollView) findViewById(R.id.nestedScrollView);
        this.x = (RecyclerView) findViewById(R.id.convertedPagesLayout);
        this.s = (TextView) findViewById(R.id.txtProgress);
        this.t = (TextView) findViewById(R.id.txtBookTitle);
        this.r = (CardView) findViewById(R.id.btnCancel);
        this.u = (ProgressBar) findViewById(R.id.progressOfConversion);
        this.y = (FrameLayout) findViewById(R.id.tipplaceholder);
        this.B.setVisibility(8);
        this.W.setText("");
        if (Utils.j) {
            this.M.setVisibility(8);
            Z.setVisibility(0);
        } else {
            this.M.setVisibility(0);
            C(getString(R.string.myManga));
            Z.setVisibility(8);
            A();
        }
        this.H = false;
        this.I.setVisibility(8);
        this.A.setVisibility(8);
        C(getString(R.string.myManga));
        boolean z = Utils.f10963a;
        int i2 = getSharedPreferences("shared preferences", 0).getInt("lastSelectedPellet", 0);
        Utils.f10964b = i2;
        this.P = new r(this, i2);
        try {
            String[] list = getAssets().list("pellets");
            this.L = list;
            Arrays.sort(list);
            int i3 = 0;
            while (true) {
                String[] strArr = this.L;
                if (i3 >= strArr.length) {
                    break;
                }
                strArr[i3] = "pellets/" + this.L[i3];
                i3++;
            }
        } catch (IOException unused) {
        }
        this.P.e(this.L);
        this.w.setAdapter(this.P);
        this.w.setLayoutManager(new LinearLayoutManager(0, false));
        this.w.i0(this.P.f10891d - 1);
        this.o.setOnClickListener(new g());
        this.z.setOnClickListener(new h());
        this.q.setOnClickListener(new i());
        this.p.setOnClickListener(new j());
        this.r.setOnClickListener(new k());
        this.N.setOnClickListener(new l());
        imageView.setOnClickListener(new m());
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        int i2 = bundle.getInt("progress");
        this.T = i2;
        this.u.setProgress(i2);
    }

    @Override // androidx.activity.ComponentActivity, b.i.b.f, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("progress", this.T);
    }

    public final native void resize(Bitmap bitmap, Bitmap bitmap2);

    public final void z() {
        b.b.c.d.a aVar = new b.b.c.d.a(this);
        aVar.e(R.string.stopTitle);
        AlertController.b bVar = aVar.f712a;
        bVar.g = bVar.f31a.getText(R.string.stopProcessMessage);
        aVar.c(R.string.confirm, new o());
        aVar.b(R.string.goBack, new n(this));
        aVar.f();
    }
}
