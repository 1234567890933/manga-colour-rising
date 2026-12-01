package tech.maryandrew.mangacolorizer;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Toast;
import b.b.c.g;
import b.b.c.i;
import b.m.b.m;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import e.a.a.b0;
import e.a.a.c;
import e.a.a.j;
import e.a.a.o;
import e.a.a.t;
import e.a.a.v;
import java.io.File;
import java.io.PrintStream;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends g {
    public static final /* synthetic */ int r = 0;
    public BottomNavigationView p;
    public final Handler o = new Handler(Looper.getMainLooper());
    public boolean q = false;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.q = false;
        }
    }

    public class b implements BottomNavigationView.b {
        public b() {
        }
    }

    static {
        System.loadLibrary("native-lib");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.q) {
            finishAndRemoveTask();
            this.g.a();
        } else {
            this.q = true;
            Toast.makeText(this, R.string.pressBackAgainToExit, 0).show();
            this.o.postDelayed(new a(), 2000L);
        }
    }

    @Override // b.m.b.p, androidx.activity.ComponentActivity, b.i.b.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        b.m.b.a aVar;
        m jVar;
        super.onCreate(bundle);
        setContentView(R.layout.activity_main);
        this.p = (BottomNavigationView) findViewById(R.id.bottomNavigationBar);
        if (b.i.c.a.a(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            System.out.println("permission not granted,asking for permission");
            String[] strArr = {"android.permission.WRITE_EXTERNAL_STORAGE"};
            int i = b.i.b.b.f1359b;
            for (int i2 = 0; i2 < 1; i2++) {
                if (TextUtils.isEmpty(strArr[i2])) {
                    throw new IllegalArgumentException(c.a.a.a.a.f(c.a.a.a.a.j("Permission request for permissions "), Arrays.toString(strArr), " must not contain null or empty values"));
                }
            }
            requestPermissions(strArr, 100);
        }
        y();
        System.out.println(new File(Environment.getDataDirectory(), "Comic").toString());
        try {
            if (Utils.j(this)) {
                i.y(2);
            } else {
                i.y(1);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        Utils.o(this);
        SharedPreferences sharedPreferences = getSharedPreferences("shared preferences", 0);
        c.d.e.i iVar = new c.d.e.i();
        String string = sharedPreferences.getString("favBookNames", null);
        Type type = new v().f10595b;
        Utils.f10967e = new HashSet();
        Utils.f10967e = (Set) iVar.b(string, type);
        ArrayList<c> arrayList = new ArrayList<>();
        Set<String> set = Utils.f10967e;
        if (set != null) {
            for (String str : set) {
                if (Utils.f.containsKey(str)) {
                    arrayList.add(new c(str));
                } else {
                    arrayList.remove(str);
                }
            }
        } else {
            Utils.f10967e = new HashSet();
        }
        Utils.h = arrayList;
        this.p.setSelectedItemId(R.id.home);
        b.m.b.a aVar2 = new b.m.b.a(p());
        aVar2.e(R.id.fragmentLayout, new j());
        aVar2.c();
        Intent intent = getIntent();
        if (intent != null) {
            int intExtra = intent.getIntExtra("fragId", 1);
            if (intExtra != 1) {
                if (intExtra == 2) {
                    this.p.setSelectedItemId(R.id.fav);
                    b.m.b.a aVar3 = new b.m.b.a(p());
                    aVar3.e(R.id.fragmentLayout, new b0());
                    aVar3.c();
                }
                if (intExtra == 1) {
                    this.p.setSelectedItemId(R.id.home);
                    b.m.b.a aVar4 = new b.m.b.a(p());
                    aVar4.e(R.id.fragmentLayout, new j());
                    aVar4.c();
                }
                if (intExtra == 3) {
                    this.p.setSelectedItemId(R.id.search);
                    b.m.b.a aVar5 = new b.m.b.a(p());
                    aVar5.e(R.id.fragmentLayout, new t());
                    aVar5.c();
                }
                if (intExtra == 4) {
                    this.p.setSelectedItemId(R.id.options);
                    aVar = new b.m.b.a(p());
                    jVar = new o();
                }
            }
            this.p.setOnNavigationItemSelectedListener(new b());
        }
        this.p.setSelectedItemId(R.id.home);
        aVar = new b.m.b.a(p());
        jVar = new j();
        aVar.e(R.id.fragmentLayout, jVar);
        aVar.c();
        this.p.setOnNavigationItemSelectedListener(new b());
    }

    @Override // b.m.b.p, android.app.Activity
    public void onResume() {
        System.out.println("onResumeCalled");
        super.onResume();
        if (this.p.getSelectedItemId() == R.id.options) {
            b.m.b.a aVar = new b.m.b.a(p());
            aVar.e(R.id.fragmentLayout, new o());
            aVar.c();
        } else {
            if (this.p.getSelectedItemId() == R.id.home) {
                return;
            }
            z(this.p.getSelectedItemId());
        }
    }

    public final void y() {
        File file = new File(Utils.e(this) + "/Comic/");
        System.out.println(file.getAbsolutePath());
        if (file.exists()) {
            PrintStream printStream = System.out;
            StringBuilder sbJ = c.a.a.a.a.j("already exists in ");
            sbJ.append(file.getAbsolutePath());
            printStream.println(sbJ.toString());
            return;
        }
        file.mkdirs();
        if (file.isDirectory()) {
            System.out.println("dir created");
        }
    }

    public final void z(int i) {
        m b0Var;
        switch (i) {
            case R.id.fav /* 2131362023 */:
                b0Var = new b0();
                break;
            case R.id.home /* 2131362056 */:
                b0Var = new j();
                break;
            case R.id.options /* 2131362172 */:
                b0Var = new o();
                break;
            case R.id.search /* 2131362235 */:
                b0Var = new t();
                break;
            default:
                b0Var = null;
                break;
        }
        b.m.b.a aVar = new b.m.b.a(p());
        aVar.e(R.id.fragmentLayout, b0Var);
        aVar.c();
    }
}
