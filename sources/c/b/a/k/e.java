package c.b.a.k;

import android.graphics.Bitmap;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class e implements a {
    public static final String u = "e";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f2316a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a.InterfaceC0054a f2318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ByteBuffer f2319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f2320e;
    public short[] f;
    public byte[] g;
    public byte[] h;
    public byte[] i;
    public int[] j;
    public int k;
    public c l;
    public Bitmap m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public Boolean s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f2317b = new int[256];
    public Bitmap.Config t = Bitmap.Config.ARGB_8888;

    public e(a.InterfaceC0054a interfaceC0054a, c cVar, ByteBuffer byteBuffer, int i) {
        this.f2318c = interfaceC0054a;
        this.l = new c();
        synchronized (this) {
            try {
                if (i <= 0) {
                    throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
                }
                int iHighestOneBit = Integer.highestOneBit(i);
                this.o = 0;
                this.l = cVar;
                this.k = -1;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.f2319d = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                this.f2319d.order(ByteOrder.LITTLE_ENDIAN);
                this.n = false;
                Iterator<b> it = cVar.f2311e.iterator();
                while (it.hasNext()) {
                    if (it.next().g == 3) {
                        this.n = true;
                        break;
                    }
                }
                this.p = iHighestOneBit;
                int i2 = cVar.f;
                this.r = i2 / iHighestOneBit;
                int i3 = cVar.g;
                this.q = i3 / iHighestOneBit;
                this.i = ((c.b.a.l.w.g.b) this.f2318c).a(i2 * i3);
                a.InterfaceC0054a interfaceC0054a2 = this.f2318c;
                int i4 = this.r * this.q;
                c.b.a.l.u.c0.b bVar = ((c.b.a.l.w.g.b) interfaceC0054a2).f2769b;
                this.j = bVar == null ? new int[i4] : (int[]) bVar.e(i4, int[].class);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // c.b.a.k.a
    public int a() {
        return this.k;
    }

    @Override // c.b.a.k.a
    public synchronized Bitmap b() {
        if (this.l.f2309c <= 0 || this.k < 0) {
            String str = u;
            if (Log.isLoggable(str, 3)) {
                Log.d(str, "Unable to decode frame, frameCount=" + this.l.f2309c + ", framePointer=" + this.k);
            }
            this.o = 1;
        }
        int i = this.o;
        if (i != 1 && i != 2) {
            this.o = 0;
            if (this.f2320e == null) {
                this.f2320e = ((c.b.a.l.w.g.b) this.f2318c).a(255);
            }
            b bVar = this.l.f2311e.get(this.k);
            int i2 = this.k - 1;
            b bVar2 = i2 >= 0 ? this.l.f2311e.get(i2) : null;
            int[] iArr = bVar.k;
            if (iArr == null) {
                iArr = this.l.f2307a;
            }
            this.f2316a = iArr;
            if (iArr == null) {
                String str2 = u;
                if (Log.isLoggable(str2, 3)) {
                    Log.d(str2, "No valid color table found for frame #" + this.k);
                }
                this.o = 1;
                return null;
            }
            if (bVar.f) {
                System.arraycopy(iArr, 0, this.f2317b, 0, iArr.length);
                int[] iArr2 = this.f2317b;
                this.f2316a = iArr2;
                iArr2[bVar.h] = 0;
                if (bVar.g == 2 && this.k == 0) {
                    this.s = Boolean.TRUE;
                }
            }
            return j(bVar, bVar2);
        }
        String str3 = u;
        if (Log.isLoggable(str3, 3)) {
            Log.d(str3, "Unable to decode frame, status=" + this.o);
        }
        return null;
    }

    @Override // c.b.a.k.a
    public void c() {
        this.k = (this.k + 1) % this.l.f2309c;
    }

    @Override // c.b.a.k.a
    public void clear() {
        c.b.a.l.u.c0.b bVar;
        c.b.a.l.u.c0.b bVar2;
        c.b.a.l.u.c0.b bVar3;
        this.l = null;
        byte[] bArr = this.i;
        if (bArr != null && (bVar3 = ((c.b.a.l.w.g.b) this.f2318c).f2769b) != null) {
            bVar3.d(bArr);
        }
        int[] iArr = this.j;
        if (iArr != null && (bVar2 = ((c.b.a.l.w.g.b) this.f2318c).f2769b) != null) {
            bVar2.d(iArr);
        }
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            ((c.b.a.l.w.g.b) this.f2318c).f2768a.e(bitmap);
        }
        this.m = null;
        this.f2319d = null;
        this.s = null;
        byte[] bArr2 = this.f2320e;
        if (bArr2 == null || (bVar = ((c.b.a.l.w.g.b) this.f2318c).f2769b) == null) {
            return;
        }
        bVar.d(bArr2);
    }

    @Override // c.b.a.k.a
    public int d() {
        return this.l.f2309c;
    }

    @Override // c.b.a.k.a
    public int e() {
        int i;
        c cVar = this.l;
        int i2 = cVar.f2309c;
        if (i2 <= 0 || (i = this.k) < 0) {
            return 0;
        }
        if (i < 0 || i >= i2) {
            return -1;
        }
        return cVar.f2311e.get(i).i;
    }

    @Override // c.b.a.k.a
    public int f() {
        return (this.j.length * 4) + this.f2319d.limit() + this.i.length;
    }

    @Override // c.b.a.k.a
    public ByteBuffer g() {
        return this.f2319d;
    }

    public final Bitmap h() {
        Boolean bool = this.s;
        Bitmap.Config config = (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.t;
        Bitmap bitmapC = ((c.b.a.l.w.g.b) this.f2318c).f2768a.c(this.r, this.q, config);
        bitmapC.setHasAlpha(true);
        return bitmapC;
    }

    public void i(Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v23, types: [short] */
    /* JADX WARN: Type inference failed for: r5v25 */
    public final Bitmap j(b bVar, b bVar2) {
        byte b2;
        Boolean bool;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        short s;
        int i10;
        Bitmap bitmap;
        int i11;
        int[] iArr = this.j;
        byte b3 = 0;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.m;
            if (bitmap2 != null) {
                ((c.b.a.l.w.g.b) this.f2318c).f2768a.e(bitmap2);
            }
            this.m = null;
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.g == 3 && this.m == null) {
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && (i10 = bVar2.g) > 0) {
            if (i10 == 2) {
                if (bVar.f) {
                    i11 = 0;
                } else {
                    c cVar = this.l;
                    i11 = cVar.k;
                    if (bVar.k != null && cVar.j == bVar.h) {
                        i11 = 0;
                    }
                }
                int i12 = bVar2.f2305d;
                int i13 = this.p;
                int i14 = i12 / i13;
                int i15 = bVar2.f2303b / i13;
                int i16 = bVar2.f2304c / i13;
                int i17 = bVar2.f2302a / i13;
                int i18 = this.r;
                int i19 = (i15 * i18) + i17;
                int i20 = (i14 * i18) + i19;
                while (i19 < i20) {
                    int i21 = i19 + i16;
                    for (int i22 = i19; i22 < i21; i22++) {
                        iArr[i22] = i11;
                    }
                    i19 += this.r;
                }
            } else if (i10 == 3 && (bitmap = this.m) != null) {
                int i23 = this.r;
                bitmap.getPixels(iArr, 0, i23, 0, 0, i23, this.q);
            }
        }
        this.f2319d.position(bVar.j);
        int i24 = bVar.f2304c * bVar.f2305d;
        byte[] bArr = this.i;
        if (bArr == null || bArr.length < i24) {
            this.i = ((c.b.a.l.w.g.b) this.f2318c).a(i24);
        }
        byte[] bArr2 = this.i;
        if (this.f == null) {
            this.f = new short[4096];
        }
        short[] sArr = this.f;
        if (this.g == null) {
            this.g = new byte[4096];
        }
        byte[] bArr3 = this.g;
        if (this.h == null) {
            this.h = new byte[4097];
        }
        byte[] bArr4 = this.h;
        int i25 = this.f2319d.get() & 255;
        int i26 = 1 << i25;
        int i27 = i26 + 1;
        int i28 = i26 + 2;
        int i29 = i25 + 1;
        int i30 = (1 << i29) - 1;
        for (int i31 = 0; i31 < i26; i31++) {
            sArr[i31] = 0;
            bArr3[i31] = (byte) i31;
        }
        byte[] bArr5 = this.f2320e;
        e eVar = this;
        int i32 = i29;
        int i33 = 0;
        int i34 = 0;
        int i35 = 0;
        int i36 = 0;
        int i37 = 0;
        int i38 = 0;
        int i39 = 0;
        int i40 = 0;
        int i41 = i28;
        int i42 = i30;
        int i43 = -1;
        while (true) {
            if (i33 >= i24) {
                iArr = iArr;
                b2 = b3;
                break;
            }
            if (i35 == 0) {
                int i44 = eVar.f2319d.get() & 255;
                if (i44 > 0) {
                    ByteBuffer byteBuffer = eVar.f2319d;
                    byteBuffer.get(eVar.f2320e, 0, Math.min(i44, byteBuffer.remaining()));
                }
                if (i44 <= 0) {
                    eVar.o = 3;
                    b2 = 0;
                    break;
                }
                i35 = i44;
                i36 = 0;
            } else {
                i29 = i29;
                i33 = i33;
                iArr = iArr;
                i43 = i43;
            }
            i38 += (bArr5[i36] & 255) << i37;
            i36++;
            i35--;
            int i45 = i37 + 8;
            int i46 = i41;
            int i47 = i32;
            i33 = i33;
            i43 = i43;
            byte[] bArr6 = bArr5;
            i39 = i39;
            while (true) {
                if (i45 < i47) {
                    eVar = this;
                    break;
                }
                e eVar2 = eVar;
                int i48 = i38 & i42;
                i38 >>= i47;
                i45 -= i47;
                if (i48 == i26) {
                    i8 = i45;
                    i46 = i28;
                    i42 = i30;
                    eVar = eVar2;
                    i47 = i29;
                    i43 = -1;
                    i9 = i39;
                } else {
                    if (i48 == i27) {
                        eVar = eVar2;
                        break;
                    }
                    i8 = i45;
                    if (i43 == -1) {
                        bArr2[i34] = bArr3[i48];
                        i34++;
                        i33++;
                        i39 = i48;
                        i43 = i39;
                        i45 = i8;
                        eVar = this;
                    } else {
                        if (i48 >= i46) {
                            bArr4[i40] = (byte) i39;
                            i40++;
                            s = i43;
                        } else {
                            s = i48;
                        }
                        while (s >= i26) {
                            bArr4[i40] = bArr3[s];
                            i40++;
                            s = sArr[s];
                        }
                        int i49 = bArr3[s] & 255;
                        byte b4 = (byte) i49;
                        bArr2[i34] = b4;
                        while (true) {
                            i34++;
                            i33++;
                            if (i40 <= 0) {
                                break;
                            }
                            i40--;
                            bArr2[i34] = bArr4[i40];
                        }
                        i9 = i49;
                        if (i46 < 4096) {
                            sArr[i46] = (short) i43;
                            bArr3[i46] = b4;
                            i46++;
                            if ((i46 & i42) == 0 && i46 < 4096) {
                                i47++;
                                i42 += i46;
                            }
                        }
                        i43 = i48;
                        eVar = this;
                    }
                }
                i39 = i9;
                i45 = i8;
            }
            i32 = i47;
            i41 = i46;
            bArr5 = bArr6;
            i29 = i29;
            b3 = 0;
            i37 = i45;
            iArr = iArr;
        }
        Arrays.fill(bArr2, i34, i24, b2);
        if (bVar.f2306e || this.p != 1) {
            Boolean bool2 = Boolean.TRUE;
            int[] iArr2 = this.j;
            int i50 = bVar.f2305d;
            int i51 = this.p;
            int i52 = i50 / i51;
            int i53 = bVar.f2303b / i51;
            int i54 = bVar.f2304c / i51;
            int i55 = bVar.f2302a / i51;
            boolean z = this.k == 0;
            int i56 = this.r;
            int i57 = this.q;
            byte[] bArr7 = this.i;
            int[] iArr3 = this.f2316a;
            Boolean bool3 = this.s;
            int i58 = 8;
            int i59 = 0;
            int i60 = 0;
            int i61 = 1;
            while (true) {
                bool = bool3;
                if (i60 >= i52) {
                    break;
                }
                if (bVar.f2306e) {
                    if (i59 >= i52) {
                        int i62 = i61 + 1;
                        i = i59;
                        if (i62 == 2) {
                            i = 4;
                            i61 = i62;
                        } else if (i62 != 3) {
                            i61 = i62;
                            if (i62 == 4) {
                                i58 = 2;
                                i = 1;
                            }
                        } else {
                            i58 = 4;
                            i61 = i62;
                            i = 2;
                        }
                    } else {
                        i = i59;
                    }
                    i59 = i + i58;
                } else {
                    i = i60;
                }
                int i63 = i + i53;
                int i64 = i59;
                boolean z2 = i51 == 1;
                if (i63 < i57) {
                    int i65 = i63 * i56;
                    int i66 = i65 + i55;
                    i2 = i52;
                    int i67 = i66 + i54;
                    int i68 = i65 + i56;
                    if (i68 < i67) {
                        i67 = i68;
                    }
                    i3 = i53;
                    int i69 = i60 * i51 * bVar.f2304c;
                    if (z2) {
                        int i70 = i69;
                        bool3 = bool;
                        int i71 = i66;
                        while (true) {
                            i54 = i54;
                            if (i71 >= i67) {
                                break;
                            }
                            int i72 = iArr3[bArr7[i70] & 255];
                            if (i72 != 0) {
                                iArr2[i71] = i72;
                            } else if (z && bool3 == null) {
                                bool3 = bool2;
                            }
                            i70 += i51;
                            i71++;
                            i54 = i54;
                        }
                        i4 = i55;
                        i5 = i56;
                    } else {
                        int i73 = ((i67 - i66) * i51) + i69;
                        int i74 = i66;
                        while (i74 < i67) {
                            int i75 = bVar.f2304c;
                            int i76 = i67;
                            int i77 = i55;
                            int i78 = i69;
                            int i79 = 0;
                            int i80 = 0;
                            int i81 = 0;
                            int i82 = 0;
                            int i83 = 0;
                            while (true) {
                                if (i78 >= this.p + i69) {
                                    i6 = i56;
                                    break;
                                }
                                byte[] bArr8 = this.i;
                                i6 = i56;
                                if (i78 >= bArr8.length || i78 >= i73) {
                                    break;
                                }
                                int i84 = this.f2316a[bArr8[i78] & 255];
                                if (i84 != 0) {
                                    i79 += (i84 >> 24) & 255;
                                    i80 += (i84 >> 16) & 255;
                                    i81 += (i84 >> 8) & 255;
                                    i82 += i84 & 255;
                                    i83++;
                                }
                                i78++;
                                i56 = i6;
                            }
                            int i85 = i75 + i69;
                            for (int i86 = i85; i86 < this.p + i85; i86++) {
                                byte[] bArr9 = this.i;
                                if (i86 >= bArr9.length || i86 >= i73) {
                                    break;
                                }
                                int i87 = this.f2316a[bArr9[i86] & 255];
                                if (i87 != 0) {
                                    i79 += (i87 >> 24) & 255;
                                    i80 += (i87 >> 16) & 255;
                                    i81 += (i87 >> 8) & 255;
                                    i82 += i87 & 255;
                                    i83++;
                                }
                            }
                            int i88 = i83 == 0 ? 0 : ((i79 / i83) << 24) | ((i80 / i83) << 16) | ((i81 / i83) << 8) | (i82 / i83);
                            if (i88 != 0) {
                                iArr2[i74] = i88;
                            } else if (z && bool == null) {
                                bool = bool2;
                            }
                            i69 += i51;
                            i74++;
                            i67 = i76;
                            i55 = i77;
                            i56 = i6;
                        }
                    }
                    i60++;
                    i59 = i64;
                    i52 = i2;
                    i53 = i3;
                    i54 = i54;
                    i55 = i4;
                    i56 = i5;
                } else {
                    i2 = i52;
                    i3 = i53;
                }
                i4 = i55;
                i5 = i56;
                bool3 = bool;
                i60++;
                i59 = i64;
                i52 = i2;
                i53 = i3;
                i54 = i54;
                i55 = i4;
                i56 = i5;
            }
            if (this.s == null) {
                this.s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
            }
        } else {
            int[] iArr4 = this.j;
            int i89 = bVar.f2305d;
            int i90 = bVar.f2303b;
            int i91 = bVar.f2304c;
            int i92 = bVar.f2302a;
            byte b5 = this.k == 0 ? (byte) 1 : b2;
            int i93 = this.r;
            byte[] bArr10 = this.i;
            int[] iArr5 = this.f2316a;
            byte b6 = -1;
            for (int i94 = b2; i94 < i89; i94++) {
                int i95 = (i94 + i90) * i93;
                int i96 = i95 + i92;
                int i97 = i96 + i91;
                int i98 = i95 + i93;
                if (i98 < i97) {
                    i97 = i98;
                }
                int i99 = bVar.f2304c * i94;
                while (true) {
                    int i100 = i89;
                    if (i96 < i97) {
                        byte b7 = bArr10[i99];
                        int i101 = i90;
                        int i102 = b7 & 255;
                        if (i102 != b6) {
                            int i103 = iArr5[i102];
                            if (i103 != 0) {
                                iArr4[i96] = i103;
                            } else {
                                b6 = b7;
                            }
                        }
                        i99++;
                        i96++;
                        i89 = i100;
                        i90 = i101;
                    }
                }
            }
            Boolean bool4 = this.s;
            this.s = Boolean.valueOf((bool4 != null && bool4.booleanValue()) || !(this.s != null || b5 == 0 || b6 == -1));
        }
        if (this.n && ((i7 = bVar.g) == 0 || i7 == 1)) {
            if (this.m == null) {
                this.m = h();
            }
            Bitmap bitmap3 = this.m;
            int i104 = this.r;
            bitmap3.setPixels(iArr, 0, i104, 0, 0, i104, this.q);
        }
        Bitmap bitmapH = h();
        int i105 = this.r;
        bitmapH.setPixels(iArr, 0, i105, 0, 0, i105, this.q);
        return bitmapH;
    }
}
