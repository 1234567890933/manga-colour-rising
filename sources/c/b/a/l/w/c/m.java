package c.b.a.l.w.c;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    public static final c.b.a.l.n<c.b.a.l.b> f = c.b.a.l.n.a("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", c.b.a.l.b.PREFER_ARGB_8888);
    public static final c.b.a.l.n<c.b.a.l.p> g = c.b.a.l.n.a("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", c.b.a.l.p.SRGB);
    public static final c.b.a.l.n<Boolean> h;
    public static final c.b.a.l.n<Boolean> i;
    public static final Set<String> j;
    public static final b k;
    public static final Set<ImageHeaderParser.ImageType> l;
    public static final Queue<BitmapFactory.Options> m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.b.a.l.u.c0.d f2718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DisplayMetrics f2719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.b.a.l.u.c0.b f2720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<ImageHeaderParser> f2721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f2722e = r.a();

    public class a implements b {
        @Override // c.b.a.l.w.c.m.b
        public void a(c.b.a.l.u.c0.d dVar, Bitmap bitmap) {
        }

        @Override // c.b.a.l.w.c.m.b
        public void b() {
        }
    }

    public interface b {
        void a(c.b.a.l.u.c0.d dVar, Bitmap bitmap);

        void b();
    }

    static {
        c.b.a.l.n<l> nVar = l.f;
        Boolean bool = Boolean.FALSE;
        h = c.b.a.l.n.a("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        i = c.b.a.l.n.a("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        j = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        k = new a();
        l = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        char[] cArr = c.b.a.r.j.f2894a;
        m = new ArrayDeque(0);
    }

    public m(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, c.b.a.l.u.c0.d dVar, c.b.a.l.u.c0.b bVar) {
        this.f2721d = list;
        Objects.requireNonNull(displayMetrics, "Argument must not be null");
        this.f2719b = displayMetrics;
        Objects.requireNonNull(dVar, "Argument must not be null");
        this.f2718a = dVar;
        Objects.requireNonNull(bVar, "Argument must not be null");
        this.f2720c = bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        throw r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap d(s sVar, BitmapFactory.Options options, b bVar, c.b.a.l.u.c0.d dVar) {
        if (!options.inJustDecodeBounds) {
            bVar.b();
            sVar.b();
        }
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        String str = options.outMimeType;
        Lock lock = z.f2755d;
        lock.lock();
        try {
            try {
                Bitmap bitmapA = sVar.a(options);
                lock.unlock();
                return bitmapA;
            } catch (IllegalArgumentException e2) {
                IOException iOExceptionI = i(e2, i2, i3, str, options);
                if (Log.isLoggable("Downsampler", 3)) {
                    Log.d("Downsampler", "Failed to decode with inBitmap, trying again without Bitmap re-use", iOExceptionI);
                }
                Bitmap bitmap = options.inBitmap;
                if (bitmap == null) {
                    throw iOExceptionI;
                }
                try {
                    dVar.e(bitmap);
                    options.inBitmap = null;
                    Bitmap bitmapD = d(sVar, options, bVar, dVar);
                    z.f2755d.unlock();
                    return bitmapD;
                } catch (IOException unused) {
                    throw iOExceptionI;
                }
            }
        } catch (Throwable th) {
            z.f2755d.unlock();
            throw th;
        }
    }

    @TargetApi(19)
    public static String e(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        StringBuilder sbJ = c.a.a.a.a.j(" (");
        sbJ.append(bitmap.getAllocationByteCount());
        sbJ.append(")");
        String string = sbJ.toString();
        StringBuilder sbJ2 = c.a.a.a.a.j("[");
        sbJ2.append(bitmap.getWidth());
        sbJ2.append("x");
        sbJ2.append(bitmap.getHeight());
        sbJ2.append("] ");
        sbJ2.append(bitmap.getConfig());
        sbJ2.append(string);
        return sbJ2.toString();
    }

    public static int f(double d2) {
        if (d2 > 1.0d) {
            d2 = 1.0d / d2;
        }
        return (int) Math.round(d2 * 2.147483647E9d);
    }

    public static int[] g(s sVar, BitmapFactory.Options options, b bVar, c.b.a.l.u.c0.d dVar) {
        options.inJustDecodeBounds = true;
        d(sVar, options, bVar, dVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    public static boolean h(int i2) {
        return i2 == 90 || i2 == 270;
    }

    public static IOException i(IllegalArgumentException illegalArgumentException, int i2, int i3, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i2 + ", outHeight: " + i3 + ", outMimeType: " + str + ", inBitmap: " + e(options.inBitmap), illegalArgumentException);
    }

    public static void j(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public static int k(double d2) {
        return (int) (d2 + 0.5d);
    }

    public final c.b.a.l.u.w<Bitmap> a(s sVar, int i2, int i3, c.b.a.l.o oVar, b bVar) {
        Queue<BitmapFactory.Options> queue;
        BitmapFactory.Options optionsPoll;
        BitmapFactory.Options options;
        byte[] bArr = (byte[]) this.f2720c.e(65536, byte[].class);
        synchronized (m.class) {
            queue = m;
            synchronized (queue) {
                optionsPoll = queue.poll();
            }
            if (optionsPoll == null) {
                optionsPoll = new BitmapFactory.Options();
                j(optionsPoll);
            }
            options = optionsPoll;
        }
        options.inTempStorage = bArr;
        c.b.a.l.b bVar2 = (c.b.a.l.b) oVar.c(f);
        c.b.a.l.p pVar = (c.b.a.l.p) oVar.c(g);
        l lVar = (l) oVar.c(l.f);
        boolean zBooleanValue = ((Boolean) oVar.c(h)).booleanValue();
        c.b.a.l.n<Boolean> nVar = i;
        try {
            e eVarE = e.e(c(sVar, options, lVar, bVar2, pVar, oVar.c(nVar) != null && ((Boolean) oVar.c(nVar)).booleanValue(), i2, i3, zBooleanValue, bVar), this.f2718a);
            j(options);
            synchronized (queue) {
                queue.offer(options);
            }
            return eVarE;
        } finally {
            j(options);
            Queue<BitmapFactory.Options> queue2 = m;
            synchronized (queue2) {
                queue2.offer(options);
                this.f2720c.d(bArr);
            }
        }
    }

    public c.b.a.l.u.w<Bitmap> b(InputStream inputStream, int i2, int i3, c.b.a.l.o oVar, b bVar) {
        return a(new s.a(inputStream, this.f2721d, this.f2720c), i2, i3, oVar, bVar);
    }

    /* JADX WARN: Code duplicated, block: B:132:0x032f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0333  */
    /* JADX WARN: Code duplicated, block: B:138:0x033a  */
    /* JADX WARN: Code duplicated, block: B:140:0x033d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0343  */
    /* JADX WARN: Code duplicated, block: B:144:0x036b  */
    /* JADX WARN: Code duplicated, block: B:159:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:162:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:169:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:171:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:172:0x03fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:177:0x0418  */
    /* JADX WARN: Code duplicated, block: B:179:0x049e  */
    /* JADX WARN: Code duplicated, block: B:182:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:184:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:185:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:188:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:189:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:190:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:191:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:192:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:194:0x04db  */
    /* JADX WARN: Code duplicated, block: B:195:0x04df  */
    /* JADX WARN: Code duplicated, block: B:199:0x0528  */
    /* JADX WARN: Code duplicated, block: B:200:0x052e A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:204:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0167  */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x03fa, code lost:
    
        if (r11 >= 26) goto L173;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:144:0x036b, please report this as an issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap c(s sVar, BitmapFactory.Options options, l lVar, c.b.a.l.b bVar, c.b.a.l.p pVar, boolean z, int i2, int i3, boolean z2, b bVar2) {
        int i4;
        int i5;
        int i6;
        boolean z3;
        String str;
        boolean zHasAlpha;
        boolean z4;
        int i7;
        int i8;
        float f2;
        int iRound;
        int iRound2;
        int i9;
        int i10;
        int i11;
        int i12;
        ColorSpace.Named named;
        Bitmap bitmapD;
        c.b.a.l.u.c0.d dVar;
        Matrix matrix;
        Bitmap bitmap;
        boolean z5;
        ColorSpace colorSpace;
        Bitmap.Config config;
        int i13;
        int i14;
        int iMax;
        int iFloor;
        int iFloor2;
        int i15 = Build.VERSION.SDK_INT;
        int i16 = c.b.a.r.f.f2886b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        int[] iArrG = g(sVar, options, bVar2, this.f2718a);
        int i17 = iArrG[0];
        boolean z6 = true;
        int i18 = iArrG[1];
        String str2 = options.outMimeType;
        boolean z7 = (i17 == -1 || i18 == -1) ? false : z;
        int iC = sVar.c();
        switch (iC) {
            case 3:
            case 4:
                i4 = 180;
                break;
            case 5:
            case 6:
                i4 = 90;
                break;
            case 7:
            case 8:
                i4 = 270;
                break;
            default:
                i4 = 0;
                break;
        }
        int i19 = i4;
        switch (iC) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                break;
            default:
                z6 = false;
                break;
        }
        if (i2 == Integer.MIN_VALUE) {
            i5 = h(i19) ? i18 : i17;
        } else {
            i5 = i2;
        }
        if (i3 == Integer.MIN_VALUE) {
            i6 = h(i19) ? i17 : i18;
        } else {
            i6 = i3;
        }
        ImageHeaderParser.ImageType imageTypeD = sVar.d();
        c.b.a.l.u.c0.d dVar2 = this.f2718a;
        String str3 = ", target density: ";
        boolean z8 = z6;
        String str4 = ", density: ";
        boolean z9 = z7;
        String str5 = "x";
        String str6 = "Downsampler";
        if (i17 <= 0 || i18 <= 0) {
            int i20 = 3;
            if (Log.isLoggable(str6, i20)) {
                Log.d(str6, "Unable to determine dimensions for: " + imageTypeD + " with target [" + i5 + str5 + i6 + "]");
            }
        } else {
            if (h(i19)) {
                i14 = i18;
                i13 = i17;
            } else {
                i13 = i18;
                i14 = i17;
            }
            float fB = lVar.b(i14, i13, i5, i6);
            if (fB <= 0.0f) {
                throw new IllegalArgumentException("Cannot scale with factor: " + fB + " from: " + lVar + ", source: [" + i17 + "x" + i18 + "], target: [" + i5 + "x" + i6 + "]");
            }
            l.e eVarA = lVar.a(i14, i13, i5, i6);
            if (eVarA == null) {
                throw new IllegalArgumentException("Cannot round with null rounding");
            }
            float f3 = i14;
            float f4 = i13;
            int i21 = i6;
            int i22 = i5;
            int iK = i14 / k(fB * f3);
            int iK2 = i13 / k(fB * f4);
            l.e eVar = l.e.MEMORY;
            int iMax2 = eVarA == eVar ? Math.max(iK, iK2) : Math.min(iK, iK2);
            if (i15 > 23 || !j.contains(options.outMimeType)) {
                iMax = Math.max(1, Integer.highestOneBit(iMax2));
                if (eVarA == eVar && iMax < 1.0f / fB) {
                    iMax <<= 1;
                }
            } else {
                iMax = 1;
            }
            options.inSampleSize = iMax;
            if (imageTypeD == ImageHeaderParser.ImageType.JPEG) {
                float fMin = Math.min(iMax, 8);
                iFloor = (int) Math.ceil(f3 / fMin);
                iFloor2 = (int) Math.ceil(f4 / fMin);
                int i23 = iMax / 8;
                if (i23 > 0) {
                    iFloor /= i23;
                    iFloor2 /= i23;
                }
            } else if (imageTypeD == ImageHeaderParser.ImageType.PNG || imageTypeD == ImageHeaderParser.ImageType.PNG_A) {
                float f5 = iMax;
                iFloor = (int) Math.floor(f3 / f5);
                iFloor2 = (int) Math.floor(f4 / f5);
            } else if (imageTypeD == ImageHeaderParser.ImageType.WEBP || imageTypeD == ImageHeaderParser.ImageType.WEBP_A) {
                if (i15 >= 24) {
                    float f6 = iMax;
                    iFloor = Math.round(f3 / f6);
                    iFloor2 = Math.round(f4 / f6);
                } else {
                    float f7 = iMax;
                    iFloor = (int) Math.floor(f3 / f7);
                    iFloor2 = (int) Math.floor(f4 / f7);
                }
            } else if (i14 % iMax == 0 && i13 % iMax == 0) {
                iFloor = i14 / iMax;
                iFloor2 = i13 / iMax;
            } else {
                int[] iArrG2 = g(sVar, options, bVar2, dVar2);
                iFloor = iArrG2[0];
                iFloor2 = iArrG2[1];
            }
            i5 = i22;
            i6 = i21;
            double dB = lVar.b(iFloor, iFloor2, i5, i6);
            int iF = f(dB);
            int iK3 = k(((double) iF) * dB);
            i15 = i15;
            options.inTargetDensity = k((dB / ((double) (iK3 / iF))) * ((double) iK3));
            int iF2 = f(dB);
            options.inDensity = iF2;
            int i24 = options.inTargetDensity;
            if (i24 > 0 && iF2 > 0 && i24 != iF2) {
                options.inScaled = true;
            } else {
                options.inTargetDensity = 0;
                options.inDensity = 0;
            }
            str6 = "Downsampler";
            if (Log.isLoggable(str6, 2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Calculate scaling, source: [");
                i17 = i17;
                sb.append(i17);
                str5 = "x";
                sb.append(str5);
                i18 = i18;
                sb.append(i18);
                sb.append("], degreesToRotate: ");
                sb.append(i19);
                sb.append(", target: [");
                sb.append(i5);
                sb.append(str5);
                sb.append(i6);
                sb.append("], power of two scaled: [");
                sb.append(iFloor);
                sb.append(str5);
                sb.append(iFloor2);
                sb.append("], exact scale factor: ");
                sb.append(fB);
                sb.append(", power of 2 sample size: ");
                sb.append(iMax);
                sb.append(", adjusted scale factor: ");
                sb.append(dB);
                str3 = ", target density: ";
                sb.append(str3);
                sb.append(options.inTargetDensity);
                str4 = ", density: ";
                sb.append(str4);
                sb.append(options.inDensity);
                Log.v(str6, sb.toString());
            } else {
                str4 = ", density: ";
                str3 = ", target density: ";
                i18 = i18;
                str5 = "x";
                i17 = i17;
            }
        }
        String str7 = str6;
        boolean zB = this.f2722e.b(i5, i6, z9, z8);
        if (zB) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            z3 = false;
            options.inMutable = false;
        } else {
            z3 = false;
        }
        if (!zB) {
            str = str3;
            if (bVar != c.b.a.l.b.PREFER_ARGB_8888) {
                try {
                    zHasAlpha = sVar.d().hasAlpha();
                } catch (IOException e2) {
                    if (Log.isLoggable(str7, 3)) {
                        Log.d(str7, "Cannot determine whether the image has alpha or not from header, format " + bVar, e2);
                    }
                    zHasAlpha = z3;
                }
                Bitmap.Config config2 = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
                options.inPreferredConfig = config2;
                if (config2 == Bitmap.Config.RGB_565) {
                    z4 = true;
                    options.inDither = true;
                }
            } else {
                z4 = true;
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            }
            i7 = options.inSampleSize;
            if (i17 >= 0 || i18 < 0 || !z2) {
                i8 = options.inTargetDensity;
                if (i8 > 0 || (i11 = options.inDensity) <= 0 || i8 == i11) {
                    z4 = z3;
                }
                if (z4) {
                    f2 = i8 / options.inDensity;
                } else {
                    f2 = 1.0f;
                }
                float f8 = i7;
                int iCeil = (int) Math.ceil(i17 / f8);
                int iCeil2 = (int) Math.ceil(i18 / f8);
                iRound = Math.round(iCeil * f2);
                iRound2 = Math.round(iCeil2 * f2);
                if (Log.isLoggable(str7, 2)) {
                    Log.v(str7, "Calculated target [" + iRound + str5 + iRound2 + "] for source [" + i17 + str5 + i18 + "], sampleSize: " + i7 + ", targetDensity: " + options.inTargetDensity + str4 + options.inDensity + ", density multiplier: " + f2);
                }
                i9 = iRound;
                i10 = iRound2;
            } else {
                i9 = i5;
                i10 = i6;
            }
            if (i9 > 0 || i10 <= 0) {
                i12 = i15;
            } else {
                c.b.a.l.u.c0.d dVar3 = this.f2718a;
                i12 = i15;
                if (i12 >= 26) {
                    config = options.inPreferredConfig != Bitmap.Config.HARDWARE ? options.outConfig : null;
                }
                if (config == null) {
                    config = options.inPreferredConfig;
                }
                options.inBitmap = dVar3.c(i9, i10, config);
            }
            if (i12 >= 28) {
                if (pVar == c.b.a.l.p.DISPLAY_P3 || (colorSpace = options.outColorSpace) == null || !colorSpace.isWideGamut()) {
                    z5 = z3;
                } else {
                    z5 = true;
                }
                if (z5) {
                    named = ColorSpace.Named.DISPLAY_P3;
                }
                options.inPreferredColorSpace = ColorSpace.get(named);
                bitmapD = d(sVar, options, bVar2, this.f2718a);
                bVar2.a(this.f2718a, bitmapD);
                if (Log.isLoggable(str7, 2)) {
                    StringBuilder sbJ = c.a.a.a.a.j("Decoded ");
                    sbJ.append(e(bitmapD));
                    sbJ.append(" from [");
                    sbJ.append(i17);
                    sbJ.append(str5);
                    sbJ.append(i18);
                    sbJ.append("] ");
                    sbJ.append(str2);
                    sbJ.append(" with inBitmap ");
                    sbJ.append(e(options.inBitmap));
                    sbJ.append(" for [");
                    sbJ.append(i2);
                    sbJ.append(str5);
                    sbJ.append(i3);
                    sbJ.append("], sample size: ");
                    sbJ.append(options.inSampleSize);
                    sbJ.append(str4);
                    sbJ.append(options.inDensity);
                    sbJ.append(str);
                    sbJ.append(options.inTargetDensity);
                    sbJ.append(", thread: ");
                    sbJ.append(Thread.currentThread().getName());
                    sbJ.append(", duration: ");
                    sbJ.append(c.b.a.r.f.a(jElapsedRealtimeNanos));
                    Log.v(str7, sbJ.toString());
                }
                if (bitmapD != null) {
                    return null;
                }
                bitmapD.setDensity(this.f2719b.densityDpi);
                dVar = this.f2718a;
                switch (iC) {
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        z3 = true;
                        break;
                }
                if (z3) {
                    matrix = new Matrix();
                    switch (iC) {
                        case 2:
                            matrix.setScale(-1.0f, 1.0f);
                            break;
                        case 3:
                            matrix.setRotate(180.0f);
                            break;
                        case 4:
                            matrix.setRotate(180.0f);
                            matrix.postScale(-1.0f, 1.0f);
                            break;
                        case 5:
                            matrix.setRotate(90.0f);
                            matrix.postScale(-1.0f, 1.0f);
                            break;
                        case 6:
                            matrix.setRotate(90.0f);
                            break;
                        case 7:
                            matrix.setRotate(-90.0f);
                            matrix.postScale(-1.0f, 1.0f);
                            break;
                        case 8:
                            matrix.setRotate(-90.0f);
                            break;
                    }
                    RectF rectF = new RectF(0.0f, 0.0f, bitmapD.getWidth(), bitmapD.getHeight());
                    matrix.mapRect(rectF);
                    Bitmap bitmapD2 = dVar.d(Math.round(rectF.width()), Math.round(rectF.height()), z.c(bitmapD));
                    matrix.postTranslate(-rectF.left, -rectF.top);
                    bitmapD2.setHasAlpha(bitmapD.hasAlpha());
                    z.a(bitmapD, bitmapD2, matrix);
                    bitmap = bitmapD2;
                } else {
                    bitmap = bitmapD;
                }
                if (!bitmapD.equals(bitmap)) {
                    return bitmap;
                }
                this.f2718a.e(bitmapD);
                return bitmap;
            }
            named = ColorSpace.Named.SRGB;
            options.inPreferredColorSpace = ColorSpace.get(named);
            bitmapD = d(sVar, options, bVar2, this.f2718a);
            bVar2.a(this.f2718a, bitmapD);
            if (Log.isLoggable(str7, 2)) {
                StringBuilder sbJ2 = c.a.a.a.a.j("Decoded ");
                sbJ2.append(e(bitmapD));
                sbJ2.append(" from [");
                sbJ2.append(i17);
                sbJ2.append(str5);
                sbJ2.append(i18);
                sbJ2.append("] ");
                sbJ2.append(str2);
                sbJ2.append(" with inBitmap ");
                sbJ2.append(e(options.inBitmap));
                sbJ2.append(" for [");
                sbJ2.append(i2);
                sbJ2.append(str5);
                sbJ2.append(i3);
                sbJ2.append("], sample size: ");
                sbJ2.append(options.inSampleSize);
                sbJ2.append(str4);
                sbJ2.append(options.inDensity);
                sbJ2.append(str);
                sbJ2.append(options.inTargetDensity);
                sbJ2.append(", thread: ");
                sbJ2.append(Thread.currentThread().getName());
                sbJ2.append(", duration: ");
                sbJ2.append(c.b.a.r.f.a(jElapsedRealtimeNanos));
                Log.v(str7, sbJ2.toString());
            }
            if (bitmapD != null) {
                return null;
            }
            bitmapD.setDensity(this.f2719b.densityDpi);
            dVar = this.f2718a;
            switch (iC) {
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    z3 = true;
                    break;
            }
            if (z3) {
                bitmap = bitmapD;
            } else {
                matrix = new Matrix();
                switch (iC) {
                    case 2:
                        matrix.setScale(-1.0f, 1.0f);
                        break;
                    case 3:
                        matrix.setRotate(180.0f);
                        break;
                    case 4:
                        matrix.setRotate(180.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 5:
                        matrix.setRotate(90.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 6:
                        matrix.setRotate(90.0f);
                        break;
                    case 7:
                        matrix.setRotate(-90.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 8:
                        matrix.setRotate(-90.0f);
                        break;
                }
                RectF rectF2 = new RectF(0.0f, 0.0f, bitmapD.getWidth(), bitmapD.getHeight());
                matrix.mapRect(rectF2);
                Bitmap bitmapD3 = dVar.d(Math.round(rectF2.width()), Math.round(rectF2.height()), z.c(bitmapD));
                matrix.postTranslate(-rectF2.left, -rectF2.top);
                bitmapD3.setHasAlpha(bitmapD.hasAlpha());
                z.a(bitmapD, bitmapD3, matrix);
                bitmap = bitmapD3;
            }
            if (!bitmapD.equals(bitmap)) {
                return bitmap;
            }
            this.f2718a.e(bitmapD);
            return bitmap;
        }
        str = str3;
        z4 = true;
        i7 = options.inSampleSize;
        if (i17 >= 0) {
            i8 = options.inTargetDensity;
            if (i8 > 0) {
                z4 = z3;
            } else {
                z4 = z3;
            }
            if (z4) {
                f2 = i8 / options.inDensity;
            } else {
                f2 = 1.0f;
            }
            float f9 = i7;
            int iCeil3 = (int) Math.ceil(i17 / f9);
            int iCeil4 = (int) Math.ceil(i18 / f9);
            iRound = Math.round(iCeil3 * f2);
            iRound2 = Math.round(iCeil4 * f2);
            if (Log.isLoggable(str7, 2)) {
                Log.v(str7, "Calculated target [" + iRound + str5 + iRound2 + "] for source [" + i17 + str5 + i18 + "], sampleSize: " + i7 + ", targetDensity: " + options.inTargetDensity + str4 + options.inDensity + ", density multiplier: " + f2);
            }
            i9 = iRound;
            i10 = iRound2;
        } else {
            i8 = options.inTargetDensity;
            if (i8 > 0) {
                z4 = z3;
            } else {
                z4 = z3;
            }
            if (z4) {
                f2 = i8 / options.inDensity;
            } else {
                f2 = 1.0f;
            }
            float f10 = i7;
            int iCeil5 = (int) Math.ceil(i17 / f10);
            int iCeil6 = (int) Math.ceil(i18 / f10);
            iRound = Math.round(iCeil5 * f2);
            iRound2 = Math.round(iCeil6 * f2);
            if (Log.isLoggable(str7, 2)) {
                Log.v(str7, "Calculated target [" + iRound + str5 + iRound2 + "] for source [" + i17 + str5 + i18 + "], sampleSize: " + i7 + ", targetDensity: " + options.inTargetDensity + str4 + options.inDensity + ", density multiplier: " + f2);
            }
            i9 = iRound;
            i10 = iRound2;
        }
        if (i9 > 0) {
            i12 = i15;
        } else {
            i12 = i15;
        }
        if (i12 >= 28) {
            if (pVar == c.b.a.l.p.DISPLAY_P3) {
                z5 = z3;
            } else {
                z5 = z3;
            }
            if (z5) {
                named = ColorSpace.Named.DISPLAY_P3;
            }
            options.inPreferredColorSpace = ColorSpace.get(named);
            bitmapD = d(sVar, options, bVar2, this.f2718a);
            bVar2.a(this.f2718a, bitmapD);
            if (Log.isLoggable(str7, 2)) {
                StringBuilder sbJ3 = c.a.a.a.a.j("Decoded ");
                sbJ3.append(e(bitmapD));
                sbJ3.append(" from [");
                sbJ3.append(i17);
                sbJ3.append(str5);
                sbJ3.append(i18);
                sbJ3.append("] ");
                sbJ3.append(str2);
                sbJ3.append(" with inBitmap ");
                sbJ3.append(e(options.inBitmap));
                sbJ3.append(" for [");
                sbJ3.append(i2);
                sbJ3.append(str5);
                sbJ3.append(i3);
                sbJ3.append("], sample size: ");
                sbJ3.append(options.inSampleSize);
                sbJ3.append(str4);
                sbJ3.append(options.inDensity);
                sbJ3.append(str);
                sbJ3.append(options.inTargetDensity);
                sbJ3.append(", thread: ");
                sbJ3.append(Thread.currentThread().getName());
                sbJ3.append(", duration: ");
                sbJ3.append(c.b.a.r.f.a(jElapsedRealtimeNanos));
                Log.v(str7, sbJ3.toString());
            }
            if (bitmapD != null) {
                return null;
            }
            bitmapD.setDensity(this.f2719b.densityDpi);
            dVar = this.f2718a;
            switch (iC) {
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    z3 = true;
                    break;
            }
            if (z3) {
                bitmap = bitmapD;
            } else {
                matrix = new Matrix();
                switch (iC) {
                    case 2:
                        matrix.setScale(-1.0f, 1.0f);
                        break;
                    case 3:
                        matrix.setRotate(180.0f);
                        break;
                    case 4:
                        matrix.setRotate(180.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 5:
                        matrix.setRotate(90.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 6:
                        matrix.setRotate(90.0f);
                        break;
                    case 7:
                        matrix.setRotate(-90.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 8:
                        matrix.setRotate(-90.0f);
                        break;
                }
                RectF rectF3 = new RectF(0.0f, 0.0f, bitmapD.getWidth(), bitmapD.getHeight());
                matrix.mapRect(rectF3);
                Bitmap bitmapD4 = dVar.d(Math.round(rectF3.width()), Math.round(rectF3.height()), z.c(bitmapD));
                matrix.postTranslate(-rectF3.left, -rectF3.top);
                bitmapD4.setHasAlpha(bitmapD.hasAlpha());
                z.a(bitmapD, bitmapD4, matrix);
                bitmap = bitmapD4;
            }
            if (!bitmapD.equals(bitmap)) {
                return bitmap;
            }
            this.f2718a.e(bitmapD);
            return bitmap;
        }
        named = ColorSpace.Named.SRGB;
        options.inPreferredColorSpace = ColorSpace.get(named);
        bitmapD = d(sVar, options, bVar2, this.f2718a);
        bVar2.a(this.f2718a, bitmapD);
        if (Log.isLoggable(str7, 2)) {
            StringBuilder sbJ4 = c.a.a.a.a.j("Decoded ");
            sbJ4.append(e(bitmapD));
            sbJ4.append(" from [");
            sbJ4.append(i17);
            sbJ4.append(str5);
            sbJ4.append(i18);
            sbJ4.append("] ");
            sbJ4.append(str2);
            sbJ4.append(" with inBitmap ");
            sbJ4.append(e(options.inBitmap));
            sbJ4.append(" for [");
            sbJ4.append(i2);
            sbJ4.append(str5);
            sbJ4.append(i3);
            sbJ4.append("], sample size: ");
            sbJ4.append(options.inSampleSize);
            sbJ4.append(str4);
            sbJ4.append(options.inDensity);
            sbJ4.append(str);
            sbJ4.append(options.inTargetDensity);
            sbJ4.append(", thread: ");
            sbJ4.append(Thread.currentThread().getName());
            sbJ4.append(", duration: ");
            sbJ4.append(c.b.a.r.f.a(jElapsedRealtimeNanos));
            Log.v(str7, sbJ4.toString());
        }
        if (bitmapD != null) {
            return null;
        }
        bitmapD.setDensity(this.f2719b.densityDpi);
        dVar = this.f2718a;
        switch (iC) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                z3 = true;
                break;
        }
        if (z3) {
            bitmap = bitmapD;
        } else {
            matrix = new Matrix();
            switch (iC) {
                case 2:
                    matrix.setScale(-1.0f, 1.0f);
                    break;
                case 3:
                    matrix.setRotate(180.0f);
                    break;
                case 4:
                    matrix.setRotate(180.0f);
                    matrix.postScale(-1.0f, 1.0f);
                    break;
                case 5:
                    matrix.setRotate(90.0f);
                    matrix.postScale(-1.0f, 1.0f);
                    break;
                case 6:
                    matrix.setRotate(90.0f);
                    break;
                case 7:
                    matrix.setRotate(-90.0f);
                    matrix.postScale(-1.0f, 1.0f);
                    break;
                case 8:
                    matrix.setRotate(-90.0f);
                    break;
            }
            RectF rectF4 = new RectF(0.0f, 0.0f, bitmapD.getWidth(), bitmapD.getHeight());
            matrix.mapRect(rectF4);
            Bitmap bitmapD5 = dVar.d(Math.round(rectF4.width()), Math.round(rectF4.height()), z.c(bitmapD));
            matrix.postTranslate(-rectF4.left, -rectF4.top);
            bitmapD5.setHasAlpha(bitmapD.hasAlpha());
            z.a(bitmapD, bitmapD5, matrix);
            bitmap = bitmapD5;
        }
        if (!bitmapD.equals(bitmap)) {
            return bitmap;
        }
        this.f2718a.e(bitmapD);
        return bitmap;
    }
}
