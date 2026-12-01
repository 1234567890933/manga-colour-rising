package b.g.c;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f1306d = {0, 4, 8};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static SparseIntArray f1307e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap<String, b.g.c.a> f1308a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1309b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap<Integer, a> f1310c = new HashMap<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C0022d f1312b = new C0022d();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c f1313c = new c();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f1314d = new b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final e f1315e = new e();
        public HashMap<String, b.g.c.a> f = new HashMap<>();

        public void a(ConstraintLayout.a aVar) {
            b bVar = this.f1314d;
            aVar.f123d = bVar.h;
            aVar.f124e = bVar.i;
            aVar.f = bVar.j;
            aVar.g = bVar.k;
            aVar.h = bVar.l;
            aVar.i = bVar.m;
            aVar.j = bVar.n;
            aVar.k = bVar.o;
            aVar.l = bVar.p;
            aVar.p = bVar.q;
            aVar.q = bVar.r;
            aVar.r = bVar.s;
            aVar.s = bVar.t;
            ((ViewGroup.MarginLayoutParams) aVar).leftMargin = bVar.D;
            ((ViewGroup.MarginLayoutParams) aVar).rightMargin = bVar.E;
            ((ViewGroup.MarginLayoutParams) aVar).topMargin = bVar.F;
            ((ViewGroup.MarginLayoutParams) aVar).bottomMargin = bVar.G;
            aVar.x = bVar.O;
            aVar.y = bVar.N;
            aVar.u = bVar.K;
            aVar.w = bVar.M;
            aVar.z = bVar.u;
            aVar.A = bVar.v;
            aVar.m = bVar.x;
            aVar.n = bVar.y;
            b bVar2 = this.f1314d;
            aVar.o = bVar2.z;
            aVar.B = bVar2.w;
            aVar.P = bVar2.A;
            aVar.Q = bVar2.B;
            aVar.E = bVar2.P;
            aVar.D = bVar2.Q;
            aVar.G = bVar2.S;
            aVar.F = bVar2.R;
            aVar.S = bVar2.h0;
            aVar.T = bVar2.i0;
            aVar.H = bVar2.T;
            aVar.I = bVar2.U;
            aVar.L = bVar2.V;
            aVar.M = bVar2.W;
            aVar.J = bVar2.X;
            aVar.K = bVar2.Y;
            aVar.N = bVar2.Z;
            aVar.O = bVar2.a0;
            aVar.R = bVar2.C;
            aVar.f122c = bVar2.g;
            aVar.f120a = bVar2.f1320e;
            aVar.f121b = bVar2.f;
            ((ViewGroup.MarginLayoutParams) aVar).width = bVar2.f1318c;
            ((ViewGroup.MarginLayoutParams) aVar).height = bVar2.f1319d;
            String str = bVar2.g0;
            if (str != null) {
                aVar.U = str;
            }
            aVar.setMarginStart(this.f1314d.I);
            aVar.setMarginEnd(this.f1314d.H);
            aVar.a();
        }

        public final void b(int i, ConstraintLayout.a aVar) {
            this.f1311a = i;
            b bVar = this.f1314d;
            bVar.h = aVar.f123d;
            bVar.i = aVar.f124e;
            bVar.j = aVar.f;
            bVar.k = aVar.g;
            bVar.l = aVar.h;
            bVar.m = aVar.i;
            bVar.n = aVar.j;
            bVar.o = aVar.k;
            bVar.p = aVar.l;
            bVar.q = aVar.p;
            bVar.r = aVar.q;
            bVar.s = aVar.r;
            bVar.t = aVar.s;
            bVar.u = aVar.z;
            bVar.v = aVar.A;
            bVar.w = aVar.B;
            bVar.x = aVar.m;
            bVar.y = aVar.n;
            bVar.z = aVar.o;
            bVar.A = aVar.P;
            bVar.B = aVar.Q;
            bVar.C = aVar.R;
            bVar.g = aVar.f122c;
            bVar.f1320e = aVar.f120a;
            bVar.f = aVar.f121b;
            b bVar2 = this.f1314d;
            bVar2.f1318c = ((ViewGroup.MarginLayoutParams) aVar).width;
            bVar2.f1319d = ((ViewGroup.MarginLayoutParams) aVar).height;
            bVar2.D = ((ViewGroup.MarginLayoutParams) aVar).leftMargin;
            bVar2.E = ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
            bVar2.F = ((ViewGroup.MarginLayoutParams) aVar).topMargin;
            bVar2.G = ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
            bVar2.P = aVar.E;
            bVar2.Q = aVar.D;
            bVar2.S = aVar.G;
            bVar2.R = aVar.F;
            bVar2.h0 = aVar.S;
            bVar2.i0 = aVar.T;
            bVar2.T = aVar.H;
            bVar2.U = aVar.I;
            bVar2.V = aVar.L;
            bVar2.W = aVar.M;
            bVar2.X = aVar.J;
            bVar2.Y = aVar.K;
            bVar2.Z = aVar.N;
            bVar2.a0 = aVar.O;
            bVar2.g0 = aVar.U;
            bVar2.K = aVar.u;
            bVar2.M = aVar.w;
            bVar2.J = aVar.t;
            bVar2.L = aVar.v;
            b bVar3 = this.f1314d;
            bVar3.O = aVar.x;
            bVar3.N = aVar.y;
            bVar3.H = aVar.getMarginEnd();
            this.f1314d.I = aVar.getMarginStart();
        }

        public final void c(int i, b.g.c.e.a aVar) {
            b(i, aVar);
            this.f1312b.f1329d = aVar.m0;
            e eVar = this.f1315e;
            eVar.f1332b = aVar.p0;
            eVar.f1333c = aVar.q0;
            eVar.f1334d = aVar.r0;
            eVar.f1335e = aVar.s0;
            eVar.f = aVar.t0;
            eVar.g = aVar.u0;
            eVar.h = aVar.v0;
            eVar.i = aVar.w0;
            eVar.j = aVar.x0;
            eVar.k = aVar.y0;
            eVar.m = aVar.o0;
            eVar.l = aVar.n0;
        }

        public Object clone() {
            a aVar = new a();
            b bVar = aVar.f1314d;
            b bVar2 = this.f1314d;
            Objects.requireNonNull(bVar);
            bVar.f1316a = bVar2.f1316a;
            bVar.f1318c = bVar2.f1318c;
            bVar.f1317b = bVar2.f1317b;
            bVar.f1319d = bVar2.f1319d;
            bVar.f1320e = bVar2.f1320e;
            bVar.f = bVar2.f;
            bVar.g = bVar2.g;
            bVar.h = bVar2.h;
            bVar.i = bVar2.i;
            bVar.j = bVar2.j;
            bVar.k = bVar2.k;
            bVar.l = bVar2.l;
            bVar.m = bVar2.m;
            bVar.n = bVar2.n;
            bVar.o = bVar2.o;
            bVar.p = bVar2.p;
            bVar.q = bVar2.q;
            bVar.r = bVar2.r;
            bVar.s = bVar2.s;
            bVar.t = bVar2.t;
            bVar.u = bVar2.u;
            bVar.v = bVar2.v;
            bVar.w = bVar2.w;
            bVar.x = bVar2.x;
            bVar.y = bVar2.y;
            bVar.z = bVar2.z;
            bVar.A = bVar2.A;
            bVar.B = bVar2.B;
            bVar.C = bVar2.C;
            bVar.D = bVar2.D;
            bVar.E = bVar2.E;
            bVar.F = bVar2.F;
            bVar.G = bVar2.G;
            bVar.H = bVar2.H;
            bVar.I = bVar2.I;
            bVar.J = bVar2.J;
            bVar.K = bVar2.K;
            bVar.L = bVar2.L;
            bVar.M = bVar2.M;
            bVar.N = bVar2.N;
            bVar.O = bVar2.O;
            bVar.P = bVar2.P;
            bVar.Q = bVar2.Q;
            bVar.R = bVar2.R;
            bVar.S = bVar2.S;
            bVar.T = bVar2.T;
            bVar.U = bVar2.U;
            bVar.V = bVar2.V;
            bVar.W = bVar2.W;
            bVar.X = bVar2.X;
            bVar.Y = bVar2.Y;
            bVar.Z = bVar2.Z;
            bVar.a0 = bVar2.a0;
            bVar.b0 = bVar2.b0;
            bVar.c0 = bVar2.c0;
            bVar.d0 = bVar2.d0;
            bVar.g0 = bVar2.g0;
            int[] iArr = bVar2.e0;
            if (iArr != null) {
                bVar.e0 = Arrays.copyOf(iArr, iArr.length);
            } else {
                bVar.e0 = null;
            }
            bVar.f0 = bVar2.f0;
            bVar.h0 = bVar2.h0;
            bVar.i0 = bVar2.i0;
            bVar.j0 = bVar2.j0;
            c cVar = aVar.f1313c;
            c cVar2 = this.f1313c;
            Objects.requireNonNull(cVar);
            cVar.f1321a = cVar2.f1321a;
            cVar.f1322b = cVar2.f1322b;
            cVar.f1323c = cVar2.f1323c;
            cVar.f1324d = cVar2.f1324d;
            cVar.f1325e = cVar2.f1325e;
            cVar.g = cVar2.g;
            cVar.f = cVar2.f;
            C0022d c0022d = aVar.f1312b;
            C0022d c0022d2 = this.f1312b;
            Objects.requireNonNull(c0022d);
            c0022d.f1326a = c0022d2.f1326a;
            c0022d.f1327b = c0022d2.f1327b;
            c0022d.f1329d = c0022d2.f1329d;
            c0022d.f1330e = c0022d2.f1330e;
            c0022d.f1328c = c0022d2.f1328c;
            e eVar = aVar.f1315e;
            e eVar2 = this.f1315e;
            Objects.requireNonNull(eVar);
            eVar.f1331a = eVar2.f1331a;
            eVar.f1332b = eVar2.f1332b;
            eVar.f1333c = eVar2.f1333c;
            eVar.f1334d = eVar2.f1334d;
            eVar.f1335e = eVar2.f1335e;
            eVar.f = eVar2.f;
            eVar.g = eVar2.g;
            eVar.h = eVar2.h;
            eVar.i = eVar2.i;
            eVar.j = eVar2.j;
            eVar.k = eVar2.k;
            eVar.l = eVar2.l;
            eVar.m = eVar2.m;
            aVar.f1311a = this.f1311a;
            return aVar;
        }
    }

    public static class b {
        public static SparseIntArray k0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1318c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1319d;
        public int[] e0;
        public String f0;
        public String g0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1316a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1317b = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1320e = -1;
        public int f = -1;
        public float g = -1.0f;
        public int h = -1;
        public int i = -1;
        public int j = -1;
        public int k = -1;
        public int l = -1;
        public int m = -1;
        public int n = -1;
        public int o = -1;
        public int p = -1;
        public int q = -1;
        public int r = -1;
        public int s = -1;
        public int t = -1;
        public float u = 0.5f;
        public float v = 0.5f;
        public String w = null;
        public int x = -1;
        public int y = 0;
        public float z = 0.0f;
        public int A = -1;
        public int B = -1;
        public int C = -1;
        public int D = -1;
        public int E = -1;
        public int F = -1;
        public int G = -1;
        public int H = -1;
        public int I = -1;
        public int J = -1;
        public int K = -1;
        public int L = -1;
        public int M = -1;
        public int N = -1;
        public int O = -1;
        public float P = -1.0f;
        public float Q = -1.0f;
        public int R = 0;
        public int S = 0;
        public int T = 0;
        public int U = 0;
        public int V = -1;
        public int W = -1;
        public int X = -1;
        public int Y = -1;
        public float Z = 1.0f;
        public float a0 = 1.0f;
        public int b0 = -1;
        public int c0 = 0;
        public int d0 = -1;
        public boolean h0 = false;
        public boolean i0 = false;
        public boolean j0 = true;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            k0 = sparseIntArray;
            sparseIntArray.append(39, 24);
            k0.append(40, 25);
            k0.append(42, 28);
            k0.append(43, 29);
            k0.append(48, 35);
            k0.append(47, 34);
            k0.append(21, 4);
            k0.append(20, 3);
            k0.append(18, 1);
            k0.append(56, 6);
            k0.append(57, 7);
            k0.append(28, 17);
            k0.append(29, 18);
            k0.append(30, 19);
            k0.append(0, 26);
            k0.append(44, 31);
            k0.append(45, 32);
            k0.append(27, 10);
            k0.append(26, 9);
            k0.append(60, 13);
            k0.append(63, 16);
            k0.append(61, 14);
            k0.append(58, 11);
            k0.append(62, 15);
            k0.append(59, 12);
            k0.append(51, 38);
            k0.append(37, 37);
            k0.append(36, 39);
            k0.append(50, 40);
            k0.append(35, 20);
            k0.append(49, 36);
            k0.append(25, 5);
            k0.append(38, 76);
            k0.append(46, 76);
            k0.append(41, 76);
            k0.append(19, 76);
            k0.append(17, 76);
            k0.append(3, 23);
            k0.append(5, 27);
            k0.append(7, 30);
            k0.append(8, 8);
            k0.append(4, 33);
            k0.append(6, 2);
            k0.append(1, 22);
            k0.append(2, 21);
            k0.append(22, 61);
            k0.append(24, 62);
            k0.append(23, 63);
            k0.append(55, 69);
            k0.append(34, 70);
            k0.append(12, 71);
            k0.append(10, 72);
            k0.append(11, 73);
            k0.append(13, 74);
            k0.append(9, 75);
        }

        public void a(Context context, AttributeSet attributeSet) {
            StringBuilder sb;
            String str;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f1344e);
            this.f1317b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                int i2 = k0.get(index);
                if (i2 == 80) {
                    this.h0 = typedArrayObtainStyledAttributes.getBoolean(index, this.h0);
                } else if (i2 != 81) {
                    switch (i2) {
                        case 1:
                            int i3 = this.p;
                            int[] iArr = d.f1306d;
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, i3);
                            if (resourceId == -1) {
                                resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.p = resourceId;
                            break;
                        case 2:
                            this.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.G);
                            break;
                        case 3:
                            int i4 = this.o;
                            int[] iArr2 = d.f1306d;
                            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, i4);
                            if (resourceId2 == -1) {
                                resourceId2 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.o = resourceId2;
                            break;
                        case 4:
                            int i5 = this.n;
                            int[] iArr3 = d.f1306d;
                            int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, i5);
                            if (resourceId3 == -1) {
                                resourceId3 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.n = resourceId3;
                            break;
                        case 5:
                            this.w = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            this.A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.A);
                            break;
                        case 7:
                            this.B = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.B);
                            break;
                        case 8:
                            this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.H);
                            break;
                        case 9:
                            int i6 = this.t;
                            int[] iArr4 = d.f1306d;
                            int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, i6);
                            if (resourceId4 == -1) {
                                resourceId4 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.t = resourceId4;
                            break;
                        case 10:
                            int i7 = this.s;
                            int[] iArr5 = d.f1306d;
                            int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, i7);
                            if (resourceId5 == -1) {
                                resourceId5 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.s = resourceId5;
                            break;
                        case 11:
                            this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                            break;
                        case 12:
                            this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.N);
                            break;
                        case 13:
                            this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                            break;
                        case 14:
                            this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                            break;
                        case 15:
                            this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.O);
                            break;
                        case 16:
                            this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                            break;
                        case 17:
                            this.f1320e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1320e);
                            break;
                        case 18:
                            this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f);
                            break;
                        case 19:
                            this.g = typedArrayObtainStyledAttributes.getFloat(index, this.g);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 20 */:
                            this.u = typedArrayObtainStyledAttributes.getFloat(index, this.u);
                            break;
                        case 21:
                            this.f1319d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f1319d);
                            break;
                        case 22:
                            this.f1318c = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f1318c);
                            break;
                        case 23:
                            this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.D);
                            break;
                        case 24:
                            int i8 = this.h;
                            int[] iArr6 = d.f1306d;
                            int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, i8);
                            if (resourceId6 == -1) {
                                resourceId6 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.h = resourceId6;
                            break;
                        case 25:
                            int i9 = this.i;
                            int[] iArr7 = d.f1306d;
                            int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, i9);
                            if (resourceId7 == -1) {
                                resourceId7 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.i = resourceId7;
                            break;
                        case 26:
                            this.C = typedArrayObtainStyledAttributes.getInt(index, this.C);
                            break;
                        case 27:
                            this.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.E);
                            break;
                        case 28:
                            int i10 = this.j;
                            int[] iArr8 = d.f1306d;
                            int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, i10);
                            if (resourceId8 == -1) {
                                resourceId8 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.j = resourceId8;
                            break;
                        case 29:
                            int i11 = this.k;
                            int[] iArr9 = d.f1306d;
                            int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, i11);
                            if (resourceId9 == -1) {
                                resourceId9 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.k = resourceId9;
                            break;
                        case 30:
                            this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                            break;
                        case 31:
                            int i12 = this.q;
                            int[] iArr10 = d.f1306d;
                            int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, i12);
                            if (resourceId10 == -1) {
                                resourceId10 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.q = resourceId10;
                            break;
                        case 32:
                            int i13 = this.r;
                            int[] iArr11 = d.f1306d;
                            int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, i13);
                            if (resourceId11 == -1) {
                                resourceId11 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.r = resourceId11;
                            break;
                        case 33:
                            this.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.F);
                            break;
                        case 34:
                            int i14 = this.m;
                            int[] iArr12 = d.f1306d;
                            int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, i14);
                            if (resourceId12 == -1) {
                                resourceId12 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.m = resourceId12;
                            break;
                        case 35:
                            int i15 = this.l;
                            int[] iArr13 = d.f1306d;
                            int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, i15);
                            if (resourceId13 == -1) {
                                resourceId13 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.l = resourceId13;
                            break;
                        case 36:
                            this.v = typedArrayObtainStyledAttributes.getFloat(index, this.v);
                            break;
                        case 37:
                            this.Q = typedArrayObtainStyledAttributes.getFloat(index, this.Q);
                            break;
                        case 38:
                            this.P = typedArrayObtainStyledAttributes.getFloat(index, this.P);
                            break;
                        case 39:
                            this.R = typedArrayObtainStyledAttributes.getInt(index, this.R);
                            break;
                        case 40:
                            this.S = typedArrayObtainStyledAttributes.getInt(index, this.S);
                            break;
                        default:
                            switch (i2) {
                                case 54:
                                    this.T = typedArrayObtainStyledAttributes.getInt(index, this.T);
                                    break;
                                case 55:
                                    this.U = typedArrayObtainStyledAttributes.getInt(index, this.U);
                                    break;
                                case 56:
                                    this.V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.V);
                                    break;
                                case 57:
                                    this.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.W);
                                    break;
                                case 58:
                                    this.X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.X);
                                    break;
                                case 59:
                                    this.Y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Y);
                                    break;
                                default:
                                    switch (i2) {
                                        case 61:
                                            int i16 = this.x;
                                            int[] iArr14 = d.f1306d;
                                            int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, i16);
                                            if (resourceId14 == -1) {
                                                resourceId14 = typedArrayObtainStyledAttributes.getInt(index, -1);
                                            }
                                            this.x = resourceId14;
                                            break;
                                        case 62:
                                            this.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.y);
                                            break;
                                        case 63:
                                            this.z = typedArrayObtainStyledAttributes.getFloat(index, this.z);
                                            break;
                                        default:
                                            switch (i2) {
                                                case 69:
                                                    this.Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    continue;
                                                case 70:
                                                    this.a0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    continue;
                                                case 71:
                                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                    continue;
                                                case 72:
                                                    this.b0 = typedArrayObtainStyledAttributes.getInt(index, this.b0);
                                                    continue;
                                                case 73:
                                                    this.c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.c0);
                                                    continue;
                                                case 74:
                                                    this.f0 = typedArrayObtainStyledAttributes.getString(index);
                                                    continue;
                                                case 75:
                                                    this.j0 = typedArrayObtainStyledAttributes.getBoolean(index, this.j0);
                                                    continue;
                                                case 76:
                                                    sb = new StringBuilder();
                                                    str = "unused attribute 0x";
                                                    break;
                                                case 77:
                                                    this.g0 = typedArrayObtainStyledAttributes.getString(index);
                                                    continue;
                                                default:
                                                    sb = new StringBuilder();
                                                    str = "Unknown attribute 0x";
                                                    break;
                                            }
                                            sb.append(str);
                                            sb.append(Integer.toHexString(index));
                                            sb.append("   ");
                                            sb.append(k0.get(index));
                                            Log.w("ConstraintSet", sb.toString());
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    this.i0 = typedArrayObtainStyledAttributes.getBoolean(index, this.i0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class c {
        public static SparseIntArray h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1321a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1322b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f1323c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1324d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1325e = 0;
        public float f = Float.NaN;
        public float g = Float.NaN;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            h = sparseIntArray;
            sparseIntArray.append(2, 1);
            h.append(4, 2);
            h.append(5, 3);
            h.append(1, 4);
            h.append(0, 5);
            h.append(3, 6);
        }

        public void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f);
            this.f1321a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                switch (h.get(index)) {
                    case 1:
                        this.g = typedArrayObtainStyledAttributes.getFloat(index, this.g);
                        break;
                    case 2:
                        this.f1324d = typedArrayObtainStyledAttributes.getInt(index, this.f1324d);
                        break;
                    case 3:
                        this.f1323c = typedArrayObtainStyledAttributes.peekValue(index).type == 3 ? typedArrayObtainStyledAttributes.getString(index) : b.g.a.a.a.f1185a[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        break;
                    case 4:
                        this.f1325e = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        int i2 = this.f1322b;
                        int[] iArr = d.f1306d;
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, i2);
                        if (resourceId == -1) {
                            resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        this.f1322b = resourceId;
                        break;
                    case 6:
                        this.f = typedArrayObtainStyledAttributes.getFloat(index, this.f);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: b.g.c.d$d, reason: collision with other inner class name */
    public static class C0022d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1326a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1327b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1328c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f1329d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f1330e = Float.NaN;

        public void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.g);
            this.f1326a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 1) {
                    this.f1329d = typedArrayObtainStyledAttributes.getFloat(index, this.f1329d);
                } else if (index == 0) {
                    int i2 = typedArrayObtainStyledAttributes.getInt(index, this.f1327b);
                    this.f1327b = i2;
                    int[] iArr = d.f1306d;
                    this.f1327b = d.f1306d[i2];
                } else if (index == 4) {
                    this.f1328c = typedArrayObtainStyledAttributes.getInt(index, this.f1328c);
                } else if (index == 3) {
                    this.f1330e = typedArrayObtainStyledAttributes.getFloat(index, this.f1330e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class e {
        public static SparseIntArray n;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1331a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f1332b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f1333c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f1334d = 0.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f1335e = 1.0f;
        public float f = 1.0f;
        public float g = Float.NaN;
        public float h = Float.NaN;
        public float i = 0.0f;
        public float j = 0.0f;
        public float k = 0.0f;
        public boolean l = false;
        public float m = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            n = sparseIntArray;
            sparseIntArray.append(6, 1);
            n.append(7, 2);
            n.append(8, 3);
            n.append(4, 4);
            n.append(5, 5);
            n.append(0, 6);
            n.append(1, 7);
            n.append(2, 8);
            n.append(3, 9);
            n.append(9, 10);
            n.append(10, 11);
        }

        public void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.i);
            this.f1331a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                switch (n.get(index)) {
                    case 1:
                        this.f1332b = typedArrayObtainStyledAttributes.getFloat(index, this.f1332b);
                        break;
                    case 2:
                        this.f1333c = typedArrayObtainStyledAttributes.getFloat(index, this.f1333c);
                        break;
                    case 3:
                        this.f1334d = typedArrayObtainStyledAttributes.getFloat(index, this.f1334d);
                        break;
                    case 4:
                        this.f1335e = typedArrayObtainStyledAttributes.getFloat(index, this.f1335e);
                        break;
                    case 5:
                        this.f = typedArrayObtainStyledAttributes.getFloat(index, this.f);
                        break;
                    case 6:
                        this.g = typedArrayObtainStyledAttributes.getDimension(index, this.g);
                        break;
                    case 7:
                        this.h = typedArrayObtainStyledAttributes.getDimension(index, this.h);
                        break;
                    case 8:
                        this.i = typedArrayObtainStyledAttributes.getDimension(index, this.i);
                        break;
                    case 9:
                        this.j = typedArrayObtainStyledAttributes.getDimension(index, this.j);
                        break;
                    case 10:
                        this.k = typedArrayObtainStyledAttributes.getDimension(index, this.k);
                        break;
                    case 11:
                        this.l = true;
                        this.m = typedArrayObtainStyledAttributes.getDimension(index, this.m);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1307e = sparseIntArray;
        sparseIntArray.append(77, 25);
        f1307e.append(78, 26);
        f1307e.append(80, 29);
        f1307e.append(81, 30);
        f1307e.append(87, 36);
        f1307e.append(86, 35);
        f1307e.append(59, 4);
        f1307e.append(58, 3);
        f1307e.append(56, 1);
        f1307e.append(95, 6);
        f1307e.append(96, 7);
        f1307e.append(66, 17);
        f1307e.append(67, 18);
        f1307e.append(68, 19);
        f1307e.append(0, 27);
        f1307e.append(82, 32);
        f1307e.append(83, 33);
        f1307e.append(65, 10);
        f1307e.append(64, 9);
        f1307e.append(99, 13);
        f1307e.append(102, 16);
        f1307e.append(100, 14);
        f1307e.append(97, 11);
        f1307e.append(101, 15);
        f1307e.append(98, 12);
        f1307e.append(90, 40);
        f1307e.append(75, 39);
        f1307e.append(74, 41);
        f1307e.append(89, 42);
        f1307e.append(73, 20);
        f1307e.append(88, 37);
        f1307e.append(63, 5);
        f1307e.append(76, 82);
        f1307e.append(85, 82);
        f1307e.append(79, 82);
        f1307e.append(57, 82);
        f1307e.append(55, 82);
        f1307e.append(5, 24);
        f1307e.append(7, 28);
        f1307e.append(23, 31);
        f1307e.append(24, 8);
        f1307e.append(6, 34);
        f1307e.append(8, 2);
        f1307e.append(3, 23);
        f1307e.append(4, 21);
        f1307e.append(2, 22);
        f1307e.append(13, 43);
        f1307e.append(26, 44);
        f1307e.append(21, 45);
        f1307e.append(22, 46);
        f1307e.append(20, 60);
        f1307e.append(18, 47);
        f1307e.append(19, 48);
        f1307e.append(14, 49);
        f1307e.append(15, 50);
        f1307e.append(16, 51);
        f1307e.append(17, 52);
        f1307e.append(25, 53);
        f1307e.append(91, 54);
        f1307e.append(69, 55);
        f1307e.append(92, 56);
        f1307e.append(70, 57);
        f1307e.append(93, 58);
        f1307e.append(71, 59);
        f1307e.append(60, 61);
        f1307e.append(62, 62);
        f1307e.append(61, 63);
        f1307e.append(27, 64);
        f1307e.append(107, 65);
        f1307e.append(34, 66);
        f1307e.append(108, 67);
        f1307e.append(104, 79);
        f1307e.append(1, 38);
        f1307e.append(103, 68);
        f1307e.append(94, 69);
        f1307e.append(72, 70);
        f1307e.append(31, 71);
        f1307e.append(29, 72);
        f1307e.append(30, 73);
        f1307e.append(32, 74);
        f1307e.append(28, 75);
        f1307e.append(105, 76);
        f1307e.append(84, 77);
        f1307e.append(109, 78);
        f1307e.append(54, 80);
        f1307e.append(53, 81);
    }

    public void a(ConstraintLayout constraintLayout, boolean z) {
        int i;
        Iterator<String> it;
        String resourceEntryName;
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.f1310c.keySet());
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = constraintLayout.getChildAt(i2);
            int id = childAt.getId();
            if (!this.f1310c.containsKey(Integer.valueOf(id))) {
                StringBuilder sbJ = c.a.a.a.a.j("id unknown ");
                try {
                    resourceEntryName = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                    resourceEntryName = "UNKNOWN";
                }
                sbJ.append(resourceEntryName);
                Log.w("ConstraintSet", sbJ.toString());
            } else {
                if (this.f1309b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (this.f1310c.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        a aVar = this.f1310c.get(Integer.valueOf(id));
                        if (childAt instanceof Barrier) {
                            aVar.f1314d.d0 = 1;
                        }
                        int i3 = aVar.f1314d.d0;
                        if (i3 != -1 && i3 == 1) {
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id);
                            barrier.setType(aVar.f1314d.b0);
                            barrier.setMargin(aVar.f1314d.c0);
                            barrier.setAllowsGoneWidget(aVar.f1314d.j0);
                            b bVar = aVar.f1314d;
                            int[] iArr = bVar.e0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = bVar.f0;
                                if (str != null) {
                                    bVar.e0 = c(barrier, str);
                                    barrier.setReferencedIds(aVar.f1314d.e0);
                                }
                            }
                        }
                        ConstraintLayout.a aVar2 = (ConstraintLayout.a) childAt.getLayoutParams();
                        aVar2.a();
                        aVar.a(aVar2);
                        if (z) {
                            HashMap<String, b.g.c.a> map = aVar.f;
                            Class<?> cls = childAt.getClass();
                            Iterator<String> it2 = map.keySet().iterator();
                            while (it2.hasNext()) {
                                String next = it2.next();
                                b.g.c.a aVar3 = map.get(next);
                                int i4 = childCount;
                                String strD = c.a.a.a.a.d("set", next);
                                HashMap<String, b.g.c.a> map2 = map;
                                try {
                                    switch (aVar3.f1283b.ordinal()) {
                                        case 0:
                                            it = it2;
                                            cls.getMethod(strD, Integer.TYPE).invoke(childAt, Integer.valueOf(aVar3.f1284c));
                                            break;
                                        case 1:
                                            it = it2;
                                            cls.getMethod(strD, Float.TYPE).invoke(childAt, Float.valueOf(aVar3.f1285d));
                                            break;
                                        case 2:
                                            it = it2;
                                            cls.getMethod(strD, Integer.TYPE).invoke(childAt, Integer.valueOf(aVar3.g));
                                            break;
                                        case 3:
                                            it = it2;
                                            Method method = cls.getMethod(strD, Drawable.class);
                                            ColorDrawable colorDrawable = new ColorDrawable();
                                            colorDrawable.setColor(aVar3.g);
                                            method.invoke(childAt, colorDrawable);
                                            break;
                                        case 4:
                                            it = it2;
                                            cls.getMethod(strD, CharSequence.class).invoke(childAt, aVar3.f1286e);
                                            break;
                                        case 5:
                                            it = it2;
                                            cls.getMethod(strD, Boolean.TYPE).invoke(childAt, Boolean.valueOf(aVar3.f));
                                            break;
                                        case 6:
                                            it = it2;
                                            try {
                                                cls.getMethod(strD, Float.TYPE).invoke(childAt, Float.valueOf(aVar3.f1285d));
                                            } catch (IllegalAccessException e2) {
                                                e = e2;
                                                Log.e("TransitionLayout", " Custom Attribute \"" + next + "\" not found on " + cls.getName());
                                                e.printStackTrace();
                                            } catch (NoSuchMethodException e3) {
                                                e = e3;
                                                Log.e("TransitionLayout", e.getMessage());
                                                Log.e("TransitionLayout", " Custom Attribute \"" + next + "\" not found on " + cls.getName());
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(cls.getName());
                                                sb.append(" must have a method ");
                                                sb.append(strD);
                                                Log.e("TransitionLayout", sb.toString());
                                            } catch (InvocationTargetException e4) {
                                                e = e4;
                                                Log.e("TransitionLayout", " Custom Attribute \"" + next + "\" not found on " + cls.getName());
                                                e.printStackTrace();
                                            }
                                            break;
                                        default:
                                            it = it2;
                                            break;
                                    }
                                } catch (IllegalAccessException e5) {
                                    e = e5;
                                    it = it2;
                                } catch (NoSuchMethodException e6) {
                                    e = e6;
                                    it = it2;
                                } catch (InvocationTargetException e7) {
                                    e = e7;
                                    it = it2;
                                }
                                childCount = i4;
                                map = map2;
                                it2 = it;
                            }
                        }
                        i = childCount;
                        childAt.setLayoutParams(aVar2);
                        C0022d c0022d = aVar.f1312b;
                        if (c0022d.f1328c == 0) {
                            childAt.setVisibility(c0022d.f1327b);
                        }
                        childAt.setAlpha(aVar.f1312b.f1329d);
                        childAt.setRotation(aVar.f1315e.f1332b);
                        childAt.setRotationX(aVar.f1315e.f1333c);
                        childAt.setRotationY(aVar.f1315e.f1334d);
                        childAt.setScaleX(aVar.f1315e.f1335e);
                        childAt.setScaleY(aVar.f1315e.f);
                        if (!Float.isNaN(aVar.f1315e.g)) {
                            childAt.setPivotX(aVar.f1315e.g);
                        }
                        if (!Float.isNaN(aVar.f1315e.h)) {
                            childAt.setPivotY(aVar.f1315e.h);
                        }
                        childAt.setTranslationX(aVar.f1315e.i);
                        childAt.setTranslationY(aVar.f1315e.j);
                        childAt.setTranslationZ(aVar.f1315e.k);
                        e eVar = aVar.f1315e;
                        if (eVar.l) {
                            childAt.setElevation(eVar.m);
                        }
                    } else {
                        i = childCount;
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
                i2++;
                childCount = i;
            }
            i = childCount;
            i2++;
            childCount = i;
        }
        for (Integer num : hashSet) {
            a aVar4 = this.f1310c.get(num);
            int i5 = aVar4.f1314d.d0;
            if (i5 != -1 && i5 == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                b bVar2 = aVar4.f1314d;
                int[] iArr2 = bVar2.e0;
                if (iArr2 != null) {
                    barrier2.setReferencedIds(iArr2);
                } else {
                    String str2 = bVar2.f0;
                    if (str2 != null) {
                        bVar2.e0 = c(barrier2, str2);
                        barrier2.setReferencedIds(aVar4.f1314d.e0);
                    }
                }
                barrier2.setType(aVar4.f1314d.b0);
                barrier2.setMargin(aVar4.f1314d.c0);
                ConstraintLayout.a aVarGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                barrier2.k();
                aVar4.a(aVarGenerateDefaultLayoutParams);
                constraintLayout.addView(barrier2, aVarGenerateDefaultLayoutParams);
            }
            if (aVar4.f1314d.f1316a) {
                View guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                ConstraintLayout.a aVarGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                aVar4.a(aVarGenerateDefaultLayoutParams2);
                constraintLayout.addView(guideline, aVarGenerateDefaultLayoutParams2);
            }
        }
    }

    public void b(ConstraintLayout constraintLayout) {
        b.g.c.a aVar;
        d dVar = this;
        int childCount = constraintLayout.getChildCount();
        dVar.f1310c.clear();
        int i = 0;
        while (i < childCount) {
            View childAt = constraintLayout.getChildAt(i);
            ConstraintLayout.a aVar2 = (ConstraintLayout.a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (dVar.f1309b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!dVar.f1310c.containsKey(Integer.valueOf(id))) {
                dVar.f1310c.put(Integer.valueOf(id), new a());
            }
            a aVar3 = dVar.f1310c.get(Integer.valueOf(id));
            HashMap<String, b.g.c.a> map = dVar.f1308a;
            HashMap<String, b.g.c.a> map2 = new HashMap<>();
            Class<?> cls = childAt.getClass();
            for (String str : map.keySet()) {
                b.g.c.a aVar4 = map.get(str);
                try {
                    if (str.equals("BackgroundColor")) {
                        aVar = new b.g.c.a(aVar4, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor()));
                    } else {
                        aVar = new b.g.c.a(aVar4, cls.getMethod("getMap" + str, new Class[0]).invoke(childAt, new Object[0]));
                    }
                    try {
                        map2.put(str, aVar);
                    } catch (IllegalAccessException e2) {
                        e = e2;
                        e.printStackTrace();
                    } catch (NoSuchMethodException e3) {
                        e = e3;
                        e.printStackTrace();
                    } catch (InvocationTargetException e4) {
                        e = e4;
                        e.printStackTrace();
                    }
                } catch (IllegalAccessException e5) {
                    e = e5;
                } catch (NoSuchMethodException e6) {
                    e = e6;
                } catch (InvocationTargetException e7) {
                    e = e7;
                }
            }
            aVar3.f = map2;
            aVar3.b(id, aVar2);
            aVar3.f1312b.f1327b = childAt.getVisibility();
            aVar3.f1312b.f1329d = childAt.getAlpha();
            aVar3.f1315e.f1332b = childAt.getRotation();
            aVar3.f1315e.f1333c = childAt.getRotationX();
            aVar3.f1315e.f1334d = childAt.getRotationY();
            aVar3.f1315e.f1335e = childAt.getScaleX();
            aVar3.f1315e.f = childAt.getScaleY();
            float pivotX = childAt.getPivotX();
            float pivotY = childAt.getPivotY();
            if (pivotX != 0.0d || pivotY != 0.0d) {
                e eVar = aVar3.f1315e;
                eVar.g = pivotX;
                eVar.h = pivotY;
            }
            aVar3.f1315e.i = childAt.getTranslationX();
            aVar3.f1315e.j = childAt.getTranslationY();
            aVar3.f1315e.k = childAt.getTranslationZ();
            e eVar2 = aVar3.f1315e;
            if (eVar2.l) {
                eVar2.m = childAt.getElevation();
            }
            if (childAt instanceof Barrier) {
                Barrier barrier = (Barrier) childAt;
                b bVar = aVar3.f1314d;
                bVar.j0 = barrier.k.o0;
                bVar.e0 = barrier.getReferencedIds();
                aVar3.f1314d.b0 = barrier.getType();
                aVar3.f1314d.c0 = barrier.getMargin();
            }
            i++;
            dVar = this;
        }
    }

    public final int[] c(View view, String str) {
        int iIntValue;
        Object objC;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            String strTrim = strArrSplit[i].trim();
            try {
                iIntValue = h.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (objC = ((ConstraintLayout) view.getParent()).c(0, strTrim)) != null && (objC instanceof Integer)) {
                iIntValue = ((Integer) objC).intValue();
            }
            iArr[i2] = iIntValue;
            i++;
            i2++;
        }
        return i2 != strArrSplit.length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    public final a d(Context context, AttributeSet attributeSet) {
        c cVar;
        String string;
        StringBuilder sb;
        String str;
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f1340a);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index != 1 && 23 != index && 24 != index) {
                aVar.f1313c.f1321a = true;
                aVar.f1314d.f1317b = true;
                aVar.f1312b.f1326a = true;
                aVar.f1315e.f1331a = true;
            }
            switch (f1307e.get(index)) {
                case 1:
                    b bVar = aVar.f1314d;
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, bVar.p);
                    if (resourceId == -1) {
                        resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    bVar.p = resourceId;
                    continue;
                    break;
                case 2:
                    b bVar2 = aVar.f1314d;
                    bVar2.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar2.G);
                    continue;
                    break;
                case 3:
                    b bVar3 = aVar.f1314d;
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, bVar3.o);
                    if (resourceId2 == -1) {
                        resourceId2 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    bVar3.o = resourceId2;
                    continue;
                    break;
                case 4:
                    b bVar4 = aVar.f1314d;
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, bVar4.n);
                    if (resourceId3 == -1) {
                        resourceId3 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    bVar4.n = resourceId3;
                    continue;
                    break;
                case 5:
                    aVar.f1314d.w = typedArrayObtainStyledAttributes.getString(index);
                    continue;
                    break;
                case 6:
                    b bVar5 = aVar.f1314d;
                    bVar5.A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar5.A);
                    continue;
                    break;
                case 7:
                    b bVar6 = aVar.f1314d;
                    bVar6.B = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar6.B);
                    continue;
                    break;
                case 8:
                    b bVar7 = aVar.f1314d;
                    bVar7.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar7.H);
                    continue;
                    break;
                case 9:
                    b bVar8 = aVar.f1314d;
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, bVar8.t);
                    if (resourceId4 == -1) {
                        resourceId4 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    bVar8.t = resourceId4;
                    continue;
                    break;
                case 10:
                    b bVar9 = aVar.f1314d;
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, bVar9.s);
                    if (resourceId5 == -1) {
                        resourceId5 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    bVar9.s = resourceId5;
                    continue;
                    break;
                case 11:
                    b bVar10 = aVar.f1314d;
                    bVar10.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar10.M);
                    continue;
                    break;
                case 12:
                    b bVar11 = aVar.f1314d;
                    bVar11.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar11.N);
                    continue;
                    break;
                case 13:
                    b bVar12 = aVar.f1314d;
                    bVar12.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar12.J);
                    continue;
                    break;
                case 14:
                    b bVar13 = aVar.f1314d;
                    bVar13.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar13.L);
                    continue;
                    break;
                case 15:
                    b bVar14 = aVar.f1314d;
                    bVar14.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar14.O);
                    continue;
                    break;
                case 16:
                    b bVar15 = aVar.f1314d;
                    bVar15.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar15.K);
                    continue;
                    break;
                case 17:
                    b bVar16 = aVar.f1314d;
                    bVar16.f1320e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar16.f1320e);
                    continue;
                    break;
                case 18:
                    b bVar17 = aVar.f1314d;
                    bVar17.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar17.f);
                    continue;
                    break;
                case 19:
                    b bVar18 = aVar.f1314d;
                    bVar18.g = typedArrayObtainStyledAttributes.getFloat(index, bVar18.g);
                    continue;
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 20 */:
                    b bVar19 = aVar.f1314d;
                    bVar19.u = typedArrayObtainStyledAttributes.getFloat(index, bVar19.u);
                    continue;
                    break;
                case 21:
                    b bVar20 = aVar.f1314d;
                    bVar20.f1319d = typedArrayObtainStyledAttributes.getLayoutDimension(index, bVar20.f1319d);
                    continue;
                    break;
                case 22:
                    C0022d c0022d = aVar.f1312b;
                    c0022d.f1327b = typedArrayObtainStyledAttributes.getInt(index, c0022d.f1327b);
                    C0022d c0022d2 = aVar.f1312b;
                    c0022d2.f1327b = f1306d[c0022d2.f1327b];
                    continue;
                    break;
                case 23:
                    b bVar21 = aVar.f1314d;
                    bVar21.f1318c = typedArrayObtainStyledAttributes.getLayoutDimension(index, bVar21.f1318c);
                    continue;
                    break;
                case 24:
                    b bVar22 = aVar.f1314d;
                    bVar22.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar22.D);
                    continue;
                    break;
                case 25:
                    b bVar23 = aVar.f1314d;
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, bVar23.h);
                    if (resourceId6 == -1) {
                        resourceId6 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    bVar23.h = resourceId6;
                    continue;
                    break;
                case 26:
                    b bVar24 = aVar.f1314d;
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, bVar24.i);
                    if (resourceId7 == -1) {
                        resourceId7 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    bVar24.i = resourceId7;
                    continue;
                    break;
                case 27:
                    b bVar25 = aVar.f1314d;
                    bVar25.C = typedArrayObtainStyledAttributes.getInt(index, bVar25.C);
                    continue;
                    break;
                case 28:
                    b bVar26 = aVar.f1314d;
                    bVar26.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar26.E);
                    continue;
                    break;
                case 29:
                    b bVar27 = aVar.f1314d;
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, bVar27.j);
                    if (resourceId8 == -1) {
                        resourceId8 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    bVar27.j = resourceId8;
                    continue;
                    break;
                case 30:
                    b bVar28 = aVar.f1314d;
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, bVar28.k);
                    if (resourceId9 == -1) {
                        resourceId9 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    bVar28.k = resourceId9;
                    continue;
                    break;
                case 31:
                    b bVar29 = aVar.f1314d;
                    bVar29.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar29.I);
                    continue;
                    break;
                case 32:
                    b bVar30 = aVar.f1314d;
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, bVar30.q);
                    if (resourceId10 == -1) {
                        resourceId10 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    bVar30.q = resourceId10;
                    continue;
                    break;
                case 33:
                    b bVar31 = aVar.f1314d;
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, bVar31.r);
                    if (resourceId11 == -1) {
                        resourceId11 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    bVar31.r = resourceId11;
                    continue;
                    break;
                case 34:
                    b bVar32 = aVar.f1314d;
                    bVar32.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar32.F);
                    continue;
                    break;
                case 35:
                    b bVar33 = aVar.f1314d;
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, bVar33.m);
                    if (resourceId12 == -1) {
                        resourceId12 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    bVar33.m = resourceId12;
                    continue;
                    break;
                case 36:
                    b bVar34 = aVar.f1314d;
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, bVar34.l);
                    if (resourceId13 == -1) {
                        resourceId13 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    bVar34.l = resourceId13;
                    continue;
                    break;
                case 37:
                    b bVar35 = aVar.f1314d;
                    bVar35.v = typedArrayObtainStyledAttributes.getFloat(index, bVar35.v);
                    continue;
                    break;
                case 38:
                    aVar.f1311a = typedArrayObtainStyledAttributes.getResourceId(index, aVar.f1311a);
                    continue;
                    break;
                case 39:
                    b bVar36 = aVar.f1314d;
                    bVar36.Q = typedArrayObtainStyledAttributes.getFloat(index, bVar36.Q);
                    continue;
                    break;
                case 40:
                    b bVar37 = aVar.f1314d;
                    bVar37.P = typedArrayObtainStyledAttributes.getFloat(index, bVar37.P);
                    continue;
                    break;
                case 41:
                    b bVar38 = aVar.f1314d;
                    bVar38.R = typedArrayObtainStyledAttributes.getInt(index, bVar38.R);
                    continue;
                    break;
                case 42:
                    b bVar39 = aVar.f1314d;
                    bVar39.S = typedArrayObtainStyledAttributes.getInt(index, bVar39.S);
                    continue;
                    break;
                case 43:
                    C0022d c0022d3 = aVar.f1312b;
                    c0022d3.f1329d = typedArrayObtainStyledAttributes.getFloat(index, c0022d3.f1329d);
                    continue;
                    break;
                case 44:
                    e eVar = aVar.f1315e;
                    eVar.l = true;
                    eVar.m = typedArrayObtainStyledAttributes.getDimension(index, eVar.m);
                    continue;
                    break;
                case 45:
                    e eVar2 = aVar.f1315e;
                    eVar2.f1333c = typedArrayObtainStyledAttributes.getFloat(index, eVar2.f1333c);
                    continue;
                    break;
                case 46:
                    e eVar3 = aVar.f1315e;
                    eVar3.f1334d = typedArrayObtainStyledAttributes.getFloat(index, eVar3.f1334d);
                    continue;
                    break;
                case 47:
                    e eVar4 = aVar.f1315e;
                    eVar4.f1335e = typedArrayObtainStyledAttributes.getFloat(index, eVar4.f1335e);
                    continue;
                    break;
                case 48:
                    e eVar5 = aVar.f1315e;
                    eVar5.f = typedArrayObtainStyledAttributes.getFloat(index, eVar5.f);
                    continue;
                    break;
                case 49:
                    e eVar6 = aVar.f1315e;
                    eVar6.g = typedArrayObtainStyledAttributes.getDimension(index, eVar6.g);
                    continue;
                    break;
                case 50:
                    e eVar7 = aVar.f1315e;
                    eVar7.h = typedArrayObtainStyledAttributes.getDimension(index, eVar7.h);
                    continue;
                    break;
                case 51:
                    e eVar8 = aVar.f1315e;
                    eVar8.i = typedArrayObtainStyledAttributes.getDimension(index, eVar8.i);
                    continue;
                    break;
                case 52:
                    e eVar9 = aVar.f1315e;
                    eVar9.j = typedArrayObtainStyledAttributes.getDimension(index, eVar9.j);
                    continue;
                    break;
                case 53:
                    e eVar10 = aVar.f1315e;
                    eVar10.k = typedArrayObtainStyledAttributes.getDimension(index, eVar10.k);
                    continue;
                    break;
                case 54:
                    b bVar40 = aVar.f1314d;
                    bVar40.T = typedArrayObtainStyledAttributes.getInt(index, bVar40.T);
                    continue;
                    break;
                case 55:
                    b bVar41 = aVar.f1314d;
                    bVar41.U = typedArrayObtainStyledAttributes.getInt(index, bVar41.U);
                    continue;
                    break;
                case 56:
                    b bVar42 = aVar.f1314d;
                    bVar42.V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar42.V);
                    continue;
                    break;
                case 57:
                    b bVar43 = aVar.f1314d;
                    bVar43.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar43.W);
                    continue;
                    break;
                case 58:
                    b bVar44 = aVar.f1314d;
                    bVar44.X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar44.X);
                    continue;
                    break;
                case 59:
                    b bVar45 = aVar.f1314d;
                    bVar45.Y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar45.Y);
                    continue;
                    break;
                case 60:
                    e eVar11 = aVar.f1315e;
                    eVar11.f1332b = typedArrayObtainStyledAttributes.getFloat(index, eVar11.f1332b);
                    continue;
                    break;
                case 61:
                    b bVar46 = aVar.f1314d;
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, bVar46.x);
                    if (resourceId14 == -1) {
                        resourceId14 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    bVar46.x = resourceId14;
                    continue;
                    break;
                case 62:
                    b bVar47 = aVar.f1314d;
                    bVar47.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar47.y);
                    continue;
                    break;
                case 63:
                    b bVar48 = aVar.f1314d;
                    bVar48.z = typedArrayObtainStyledAttributes.getFloat(index, bVar48.z);
                    continue;
                    break;
                case 64:
                    c cVar2 = aVar.f1313c;
                    int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, cVar2.f1322b);
                    if (resourceId15 == -1) {
                        resourceId15 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    cVar2.f1322b = resourceId15;
                    continue;
                    break;
                case 65:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        cVar = aVar.f1313c;
                        string = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        cVar = aVar.f1313c;
                        string = b.g.a.a.a.f1185a[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    cVar.f1323c = string;
                    continue;
                    break;
                case 66:
                    aVar.f1313c.f1325e = typedArrayObtainStyledAttributes.getInt(index, 0);
                    continue;
                    break;
                case 67:
                    c cVar3 = aVar.f1313c;
                    cVar3.g = typedArrayObtainStyledAttributes.getFloat(index, cVar3.g);
                    continue;
                    break;
                case 68:
                    C0022d c0022d4 = aVar.f1312b;
                    c0022d4.f1330e = typedArrayObtainStyledAttributes.getFloat(index, c0022d4.f1330e);
                    continue;
                    break;
                case 69:
                    aVar.f1314d.Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                    continue;
                    break;
                case 70:
                    aVar.f1314d.a0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                    continue;
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    continue;
                    break;
                case 72:
                    b bVar49 = aVar.f1314d;
                    bVar49.b0 = typedArrayObtainStyledAttributes.getInt(index, bVar49.b0);
                    continue;
                    break;
                case 73:
                    b bVar50 = aVar.f1314d;
                    bVar50.c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar50.c0);
                    continue;
                    break;
                case 74:
                    aVar.f1314d.f0 = typedArrayObtainStyledAttributes.getString(index);
                    continue;
                    break;
                case 75:
                    b bVar51 = aVar.f1314d;
                    bVar51.j0 = typedArrayObtainStyledAttributes.getBoolean(index, bVar51.j0);
                    continue;
                    break;
                case 76:
                    c cVar4 = aVar.f1313c;
                    cVar4.f1324d = typedArrayObtainStyledAttributes.getInt(index, cVar4.f1324d);
                    continue;
                    break;
                case 77:
                    aVar.f1314d.g0 = typedArrayObtainStyledAttributes.getString(index);
                    continue;
                    break;
                case 78:
                    C0022d c0022d5 = aVar.f1312b;
                    c0022d5.f1328c = typedArrayObtainStyledAttributes.getInt(index, c0022d5.f1328c);
                    continue;
                    break;
                case 79:
                    c cVar5 = aVar.f1313c;
                    cVar5.f = typedArrayObtainStyledAttributes.getFloat(index, cVar5.f);
                    continue;
                    break;
                case 80:
                    b bVar52 = aVar.f1314d;
                    bVar52.h0 = typedArrayObtainStyledAttributes.getBoolean(index, bVar52.h0);
                    continue;
                    break;
                case 81:
                    b bVar53 = aVar.f1314d;
                    bVar53.i0 = typedArrayObtainStyledAttributes.getBoolean(index, bVar53.i0);
                    continue;
                    break;
                case 82:
                    sb = new StringBuilder();
                    str = "unused attribute 0x";
                    break;
                default:
                    sb = new StringBuilder();
                    str = "Unknown attribute 0x";
                    break;
            }
            sb.append(str);
            sb.append(Integer.toHexString(index));
            sb.append("   ");
            sb.append(f1307e.get(index));
            Log.w("ConstraintSet", sb.toString());
        }
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    public void e(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a aVarD = d(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarD.f1314d.f1316a = true;
                    }
                    this.f1310c.put(Integer.valueOf(aVarD.f1311a), aVarD);
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        } catch (XmlPullParserException e3) {
            e3.printStackTrace();
        }
    }
}
