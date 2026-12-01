package tech.maryandrew.mangacolorizer;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import android.view.Window;
import androidx.appcompat.app.AlertController;
import b.b.c.g;
import b.m.b.p;
import c.d.e.i;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Set;
import org.tensorflow.lite.TensorImpl;

/* JADX INFO: loaded from: classes.dex */
public class Utils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f10963a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f10964b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f10965c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Utils f10966d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Set<String> f10967e = null;
    public static HashMap<String, Integer> f = null;
    public static ArrayList<e.a.a.c> g = null;
    public static ArrayList<e.a.a.c> h = null;
    public static e.a.a.c i = null;
    public static boolean j = false;
    public static String[] k;
    public static e.a.a.c l;
    public static int m;
    public static HashMap<String, Long> n;
    public static HashMap<Long, String> o;
    public static HashMap<String, Long> p;
    public static HashMap<Long, String> q;
    public static ArrayList<e.a.a.c> r;
    public static ArrayList<e.a.a.c> s;
    public static String t;
    public static boolean u;

    public static class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ g f10968b;

        /* JADX INFO: renamed from: tech.maryandrew.mangacolorizer.Utils$a$a, reason: collision with other inner class name */
        public class DialogInterfaceOnClickListenerC0113a implements DialogInterface.OnClickListener {
            public DialogInterfaceOnClickListenerC0113a(a aVar) {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }

        public a(g gVar) {
            this.f10968b = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.b.c.d.a aVar = new b.b.c.d.a(this.f10968b);
            aVar.e(R.string.cant_get_high_res);
            AlertController.b bVar = aVar.f712a;
            bVar.g = bVar.f31a.getText(R.string.switch_to_standard_resolution);
            aVar.c(R.string.ok, new DialogInterfaceOnClickListenerC0113a(this));
            aVar.a().show();
        }
    }

    public static class b extends c.d.e.b0.a<HashMap<String, Long>> {
    }

    public static class c extends c.d.e.b0.a<HashMap<Long, String>> {
    }

    public static class d extends c.d.e.b0.a<e.a.a.c> {
    }

    public static class e extends c.d.e.b0.a<HashMap<String, Long>> {
    }

    public static class f extends c.d.e.b0.a<HashMap<Long, String>> {
    }

    static {
        System.loadLibrary("native-lib");
    }

    public Utils() {
        if (g == null) {
            g = new ArrayList<>();
            g = new ArrayList<>();
        }
        if (h == null) {
            h = new ArrayList<>();
        }
    }

    public static void a(Context context, String str, Long l2) {
        long jLongValue = l2.longValue();
        HashMap<String, Long> mapI = i(context);
        p = mapI;
        mapI.put(str, Long.valueOf(jLongValue));
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("shared preferences", 0).edit();
        editorEdit.putString("name2TimeMapOP", new i().f(p));
        editorEdit.apply();
        long jLongValue2 = l2.longValue();
        HashMap<Long, String> mapL = l(context);
        q = mapL;
        mapL.put(Long.valueOf(jLongValue2), str);
        SharedPreferences.Editor editorEdit2 = context.getSharedPreferences("shared preferences", 0).edit();
        editorEdit2.putString("time2NameMapOP", new i().f(q));
        editorEdit2.apply();
    }

    public static String c(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b2)));
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007f  */
    public static int[] d(Context context) {
        String string;
        String str;
        String upperCase;
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Signature[] apkContentsSigners = context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728).signingInfo.getApkContentsSigners();
                if (apkContentsSigners.length > 0) {
                    Signature signature = apkContentsSigners[0];
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                    messageDigest.update(signature.toByteArray());
                    upperCase = c(messageDigest.digest()).toUpperCase();
                } else {
                    upperCase = "";
                }
            } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException unused) {
            }
        } else {
            try {
                Signature[] signatureArr = context.getPackageManager().getPackageInfo("tech.maryandrew.mangacolorizer", 64).signatures;
                if (signatureArr.length > 0) {
                    Signature signature2 = signatureArr[0];
                    MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-1");
                    messageDigest2.update(signature2.toByteArray());
                    upperCase = c(messageDigest2.digest()).toUpperCase();
                } else {
                    upperCase = "";
                }
            } catch (PackageManager.NameNotFoundException e2) {
                string = e2.toString();
                str = "name not found";
                Log.e(str, string);
            } catch (NoSuchAlgorithmException e3) {
                string = e3.toString();
                str = "no such an algorithm";
                Log.e(str, string);
            } catch (Exception e4) {
                string = e4.toString();
                str = "exception";
                Log.e(str, string);
            }
        }
        int[] iArr = {5697301, 999993069, -5049, 6203856, 7413545, 3394969, 3035961, 6950836, 8748693, 4771177, 5123430, 10537828, 5733333, 3772584, 7343096, 8516460, 7617736, 8794320, 7724297, -4950};
        if (upperCase.charAt(0) == '4') {
            int[] iArr2 = {5698687, 999993069, -5643, 6202371, 7412258, 3395167, 3036258, 6950737, 8749881, 4771969, 5125014, 10536541, 5733234, 3770703, 7341512, 8518638, 7619419, 8794419, 7724297, -6435};
            for (int i2 = 0; i2 < 20; i2++) {
                iArr[i2] = iArr2[i2];
            }
        }
        if (upperCase.charAt(0) == 'B' && upperCase.charAt(1) == '9') {
            int[] iArr3 = {-5710369, -1000005642, -6831, -6215934, -7425920, -3407245, -3046851, -6960637, -8762454, -4783453, -5134716, -10550104, -5743035, -3783969, -7353095, -8529924, -7629517, -8806200, -7734593, -4851};
            for (int i3 = 0; i3 < 20; i3++) {
                iArr[i3] = iArr3[i3];
            }
        }
        int[] iArr4 = new int[20];
        for (int i4 = 0; i4 < 20; i4++) {
            iArr4[i4] = ((upperCase.charAt(i4) * 'c') + iArr[i4]) * (-1);
        }
        return iArr4;
    }

    public static String e(Context context) {
        String path = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES).getPath();
        t = path;
        return path;
    }

    public static Utils f() {
        Utils utils = f10966d;
        if (utils != null) {
            return utils;
        }
        Utils utils2 = new Utils();
        f10966d = utils2;
        return utils2;
    }

    public static e.a.a.c g(Context context) {
        e.a.a.c cVar = l;
        if (cVar != null) {
            return cVar;
        }
        e.a.a.c cVar2 = (e.a.a.c) new i().b(context.getSharedPreferences("shared preferences", 0).getString("lastReadBook", null), new d().f10595b);
        l = cVar2;
        return cVar2;
    }

    public static HashMap<String, Long> h(Context context) {
        if (n == null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("shared preferences", 0);
            i iVar = new i();
            String string = sharedPreferences.getString("name2TimeMap", null);
            Type type = new e().f10595b;
            n = new HashMap<>();
            n = (HashMap) iVar.b(string, type);
        }
        if (n == null) {
            n = new HashMap<>();
        }
        return n;
    }

    public static HashMap<String, Long> i(Context context) {
        if (p == null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("shared preferences", 0);
            i iVar = new i();
            String string = sharedPreferences.getString("name2TimeMapOP", null);
            Type type = new b().f10595b;
            p = new HashMap<>();
            p = (HashMap) iVar.b(string, type);
        }
        if (p == null) {
            p = new HashMap<>();
        }
        return p;
    }

    public static boolean j(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("shared preferences", 0);
        i iVar = new i();
        String string = sharedPreferences.getString("nightMode", null);
        Class cls = Boolean.TYPE;
        if (iVar.b(string, cls) == null) {
            context.getTheme();
            int i2 = context.getResources().getConfiguration().uiMode & 48;
            if (i2 == 0 || i2 == 16) {
                return false;
            }
            if (i2 == 32) {
                return true;
            }
        }
        return ((Boolean) iVar.b(string, cls)).booleanValue();
    }

    public static HashMap<Long, String> k(Context context) {
        if (o == null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("shared preferences", 0);
            i iVar = new i();
            String string = sharedPreferences.getString("time2NameMap", null);
            Type type = new f().f10595b;
            o = new HashMap<>();
            HashMap<Long, String> map = (HashMap) iVar.b(string, type);
            o = map;
            if (map == null) {
                o = new HashMap<>();
            }
        }
        return o;
    }

    public static HashMap<Long, String> l(Context context) {
        if (q == null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("shared preferences", 0);
            i iVar = new i();
            String string = sharedPreferences.getString("time2NameMapOP", null);
            Type type = new c().f10595b;
            q = new HashMap<>();
            HashMap<Long, String> map = (HashMap) iVar.b(string, type);
            q = map;
            if (map == null) {
                q = new HashMap<>();
            }
        }
        return q;
    }

    public static MappedByteBuffer m(Context context) throws IOException {
        AssetFileDescriptor assetFileDescriptorOpenFd = context.getAssets().openFd("tflite_model_dir/increaseRes.tflite");
        return new FileInputStream(assetFileDescriptorOpenFd.getFileDescriptor()).getChannel().map(FileChannel.MapMode.READ_ONLY, assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getDeclaredLength());
    }

    public static MappedByteBuffer n(Context context) throws IOException {
        AssetFileDescriptor assetFileDescriptorOpenFd = context.getAssets().openFd("tflite_model_dir/model.tflite");
        return new FileInputStream(assetFileDescriptorOpenFd.getFileDescriptor()).getChannel().map(FileChannel.MapMode.READ_ONLY, assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getDeclaredLength());
    }

    public static void o(Context context) {
        String[] strArr;
        File file = new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES).getPath() + "/Comic/");
        f = new HashMap<>();
        g = new ArrayList<>();
        if (f == null) {
            f = new HashMap<>();
        }
        if (file.list().length > 0) {
            k = file.list();
            HashMap map = new HashMap();
            int i2 = 0;
            while (true) {
                strArr = k;
                if (i2 >= strArr.length) {
                    break;
                }
                String lowerCase = strArr[i2].toLowerCase();
                map.put(lowerCase.toLowerCase(), k[i2]);
                k[i2] = lowerCase;
                i2++;
            }
            Arrays.sort(strArr);
            int length = k.length;
            for (int i3 = 0; i3 < length; i3++) {
                String str = (String) map.get(k[i3]);
                if (f.containsKey(str)) {
                    e.a.a.c cVar = new e.a.a.c(str);
                    f.get(str).intValue();
                    g.add(cVar);
                } else {
                    if (new File(file.getAbsolutePath() + "/" + str).list() != null) {
                        f.put(str, Integer.valueOf(new File(file.getAbsolutePath() + "/" + str).list().length));
                        e.a.a.c cVar2 = new e.a.a.c(str);
                        f.get(str).intValue();
                        g.add(cVar2);
                    }
                }
            }
        }
    }

    public static boolean p(e.a.a.c cVar, Context context) {
        h.remove(cVar);
        f10967e.remove(cVar.f10848a);
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("shared preferences", 0).edit();
        editorEdit.putString("favBookNames", new i().f(f10967e));
        editorEdit.apply();
        return true;
    }

    public static Bitmap q(Bitmap bitmap, Bitmap bitmap2) {
        return Bitmap.createScaledBitmap(bitmap, bitmap2.getWidth(), bitmap2.getHeight(), true);
    }

    public static void r(Context context, boolean z) {
        u = z;
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("shared preferences", 0).edit();
        editorEdit.putBoolean("isConvertingToHighRes", z);
        editorEdit.apply();
    }

    public static void s(e.a.a.c cVar, Context context) {
        l = cVar;
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("shared preferences", 0).edit();
        editorEdit.putString("lastReadBook", new i().f(l));
        editorEdit.apply();
    }

    public static void t(int i2, Context context) {
        m = i2;
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("shared preferences", 0).edit();
        editorEdit.putInt("lastSorted", i2);
        editorEdit.apply();
    }

    public static void u(p pVar, Context context) {
        int i2 = Build.VERSION.SDK_INT;
        try {
            if (j(context)) {
                if (i2 < 30) {
                    pVar.getWindow().getDecorView().setSystemUiVisibility(0);
                }
                Window window = pVar.getWindow();
                window.addFlags(Integer.MIN_VALUE);
                window.setStatusBarColor(pVar.getResources().getColor(R.color.transparent));
                pVar.getWindow().getDecorView().getWindowInsetsController().setSystemBarsAppearance(0, 8);
                return;
            }
            if (i2 < 30) {
                pVar.getWindow().getDecorView().setSystemUiVisibility(8192);
            }
            Window window2 = pVar.getWindow();
            window2.addFlags(Integer.MIN_VALUE);
            window2.setStatusBarColor(pVar.getResources().getColor(R.color.transparent));
            pVar.getWindow().getDecorView().getWindowInsetsController().setSystemBarsAppearance(8, 8);
        } catch (NoSuchMethodError unused) {
        }
    }

    public static Bitmap v(g gVar, Bitmap bitmap, Bitmap bitmap2) {
        int[] iArr = new int[3000000];
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        Bitmap bitmapCopy = bitmap2.copy(Bitmap.Config.ARGB_8888, true);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1500, 2000, Bitmap.Config.ARGB_8888);
        Bitmap bitmapQ = q(bitmap2, bitmapCreateBitmap);
        Bitmap bitmapQ2 = q(bitmap, bitmapCreateBitmap);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(1500, 4200, Bitmap.Config.ARGB_8888);
        bitmapQ.getPixels(iArr, 0, 1500, 0, 0, 1500, 2000);
        bitmapCreateBitmap2.setPixels(iArr, 0, 1500, 0, 2000, 1500, 2000);
        bitmapQ2.getPixels(iArr, 0, 1500, 0, 0, 1500, 2000);
        bitmapCreateBitmap2.setPixels(iArr, 0, 1500, 0, 0, 1500, 2000);
        try {
            int[] iArr2 = new int[300000];
            BitmapFactory.decodeStream(gVar.getAssets().open("tflite_model_dir/highResWaterMark.png")).getPixels(iArr2, 0, 1500, 0, 0, 1500, 200);
            bitmapCreateBitmap2.setPixels(iArr2, 0, 1500, 0, 4000, 1500, 200);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        try {
            d.a.a.d dVar = new d.a.a.d(m(gVar).asReadOnlyBuffer());
            d.a.a.j.a.c cVar = new d.a.a.j.a.c(((TensorImpl) dVar.c(0)).f10908b);
            cVar.b(bitmapCreateBitmap2);
            d.a.a.j.b.a aVarD = d.a.a.j.b.a.d(((TensorImpl) dVar.d(0)).f10909c, ((TensorImpl) dVar.d(0)).f10908b);
            dVar.f(cVar.a().rewind(), aVarD.f10841a.rewind());
            bitmapQ.setPixels(aVarD.f(), 0, 1500, 0, 0, 1500, 2000);
            return q(bitmapQ, Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888));
        } catch (Exception | OutOfMemoryError e3) {
            e3.printStackTrace();
            r(gVar, false);
            gVar.runOnUiThread(new a(gVar));
            return bitmapCopy;
        }
    }

    public boolean b(e.a.a.c cVar, Context context) {
        h.add(cVar);
        f10967e.add(cVar.f10848a);
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("shared preferences", 0).edit();
        editorEdit.putString("favBookNames", new i().f(f10967e));
        editorEdit.apply();
        return true;
    }

    public native void blur(Bitmap bitmap, Bitmap bitmap2, float f2);
}
