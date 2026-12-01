package c.d.b.a.e.d;

import c.d.b.a.e.a.wh1;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class g6<T> implements s6<T> {
    public static final int[] p = new int[0];
    public static final Unsafe q = l7.k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f8978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f8979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e6 f8982e;
    public final boolean f;
    public final boolean g;
    public final int[] h;
    public final int i;
    public final int j;
    public final k6 k;
    public final o5 l;
    public final f7<?, ?> m;
    public final j4<?> n;
    public final x5 o;

    public g6(int[] iArr, Object[] objArr, int i, int i2, e6 e6Var, boolean z, int[] iArr2, int i3, int i4, k6 k6Var, o5 o5Var, f7 f7Var, j4 j4Var, x5 x5Var) {
        this.f8978a = iArr;
        this.f8979b = objArr;
        this.f8980c = i;
        this.f8981d = i2;
        boolean z2 = e6Var instanceof u4;
        this.g = z;
        this.f = j4Var != null && j4Var.e(e6Var);
        this.h = iArr2;
        this.i = i3;
        this.j = i4;
        this.k = k6Var;
        this.l = o5Var;
        this.m = f7Var;
        this.n = j4Var;
        this.f8982e = e6Var;
        this.o = x5Var;
    }

    public static <T> float E(T t, long j) {
        return ((Float) l7.r(t, j)).floatValue();
    }

    public static <T> int I(T t, long j) {
        return ((Integer) l7.r(t, j)).intValue();
    }

    public static <T> long K(T t, long j) {
        return ((Long) l7.r(t, j)).longValue();
    }

    public static e7 L(Object obj) {
        u4 u4Var = (u4) obj;
        e7 e7Var = u4Var.zzb;
        if (e7Var != e7.f) {
            return e7Var;
        }
        e7 e7VarC = e7.c();
        u4Var.zzb = e7VarC;
        return e7VarC;
    }

    public static <T> boolean M(T t, long j) {
        return ((Boolean) l7.r(t, j)).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:182:0x03a6  */
    public static g6 m(c6 c6Var, k6 k6Var, o5 o5Var, f7 f7Var, j4 j4Var, x5 x5Var) {
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int i2;
        int i3;
        int[] iArr;
        int i4;
        char cCharAt;
        int i5;
        char cCharAt2;
        int i6;
        char cCharAt3;
        int i7;
        char cCharAt4;
        int i8;
        char cCharAt5;
        int i9;
        char cCharAt6;
        int i10;
        char cCharAt7;
        int i11;
        char cCharAt8;
        int i12;
        int i13;
        int i14;
        int i15;
        q6 q6Var;
        int i16;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i17;
        Field fieldO;
        int i18;
        char cCharAt9;
        int i19;
        int i20;
        Field fieldO2;
        Field fieldO3;
        int i21;
        char cCharAt10;
        int i22;
        char cCharAt11;
        int i23;
        char cCharAt12;
        int i24;
        char cCharAt13;
        if (!(c6Var instanceof q6)) {
            throw new NoSuchMethodError();
        }
        q6 q6Var2 = (q6) c6Var;
        int i25 = 0;
        boolean z = ((q6Var2.f9130d & 1) == 1 ? (char) 1 : (char) 2) == 2;
        String str = q6Var2.f9128b;
        int length = str.length();
        if (str.charAt(0) >= 55296) {
            int i26 = 1;
            while (true) {
                i = i26 + 1;
                if (str.charAt(i26) < 55296) {
                    break;
                }
                i26 = i;
            }
        } else {
            i = 1;
        }
        int i27 = i + 1;
        int iCharAt5 = str.charAt(i);
        if (iCharAt5 >= 55296) {
            int i28 = iCharAt5 & 8191;
            int i29 = 13;
            while (true) {
                i24 = i27 + 1;
                cCharAt13 = str.charAt(i27);
                if (cCharAt13 < 55296) {
                    break;
                }
                i28 |= (cCharAt13 & 8191) << i29;
                i29 += 13;
                i27 = i24;
            }
            iCharAt5 = i28 | (cCharAt13 << i29);
            i27 = i24;
        }
        if (iCharAt5 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            iCharAt3 = 0;
            i2 = 0;
            iCharAt4 = 0;
            iArr = p;
            i3 = 0;
        } else {
            int i30 = i27 + 1;
            int iCharAt6 = str.charAt(i27);
            if (iCharAt6 >= 55296) {
                int i31 = iCharAt6 & 8191;
                int i32 = 13;
                while (true) {
                    i11 = i30 + 1;
                    cCharAt8 = str.charAt(i30);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i31 |= (cCharAt8 & 8191) << i32;
                    i32 += 13;
                    i30 = i11;
                }
                iCharAt6 = i31 | (cCharAt8 << i32);
                i30 = i11;
            }
            int i33 = i30 + 1;
            int iCharAt7 = str.charAt(i30);
            if (iCharAt7 >= 55296) {
                int i34 = iCharAt7 & 8191;
                int i35 = 13;
                while (true) {
                    i10 = i33 + 1;
                    cCharAt7 = str.charAt(i33);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i34 |= (cCharAt7 & 8191) << i35;
                    i35 += 13;
                    i33 = i10;
                }
                iCharAt7 = i34 | (cCharAt7 << i35);
                i33 = i10;
            }
            int i36 = i33 + 1;
            iCharAt = str.charAt(i33);
            if (iCharAt >= 55296) {
                int i37 = iCharAt & 8191;
                int i38 = 13;
                while (true) {
                    i9 = i36 + 1;
                    cCharAt6 = str.charAt(i36);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i37 |= (cCharAt6 & 8191) << i38;
                    i38 += 13;
                    i36 = i9;
                }
                iCharAt = i37 | (cCharAt6 << i38);
                i36 = i9;
            }
            int i39 = i36 + 1;
            iCharAt2 = str.charAt(i36);
            if (iCharAt2 >= 55296) {
                int i40 = iCharAt2 & 8191;
                int i41 = 13;
                while (true) {
                    i8 = i39 + 1;
                    cCharAt5 = str.charAt(i39);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt5 & 8191) << i41;
                    i41 += 13;
                    i39 = i8;
                }
                iCharAt2 = i40 | (cCharAt5 << i41);
                i39 = i8;
            }
            int i42 = i39 + 1;
            iCharAt3 = str.charAt(i39);
            if (iCharAt3 >= 55296) {
                int i43 = iCharAt3 & 8191;
                int i44 = 13;
                while (true) {
                    i7 = i42 + 1;
                    cCharAt4 = str.charAt(i42);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt4 & 8191) << i44;
                    i44 += 13;
                    i42 = i7;
                }
                iCharAt3 = i43 | (cCharAt4 << i44);
                i42 = i7;
            }
            int i45 = i42 + 1;
            int iCharAt8 = str.charAt(i42);
            if (iCharAt8 >= 55296) {
                int i46 = iCharAt8 & 8191;
                int i47 = 13;
                while (true) {
                    i6 = i45 + 1;
                    cCharAt3 = str.charAt(i45);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt3 & 8191) << i47;
                    i47 += 13;
                    i45 = i6;
                }
                iCharAt8 = i46 | (cCharAt3 << i47);
                i45 = i6;
            }
            int i48 = i45 + 1;
            int iCharAt9 = str.charAt(i45);
            if (iCharAt9 >= 55296) {
                int i49 = iCharAt9 & 8191;
                int i50 = 13;
                while (true) {
                    i5 = i48 + 1;
                    cCharAt2 = str.charAt(i48);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt2 & 8191) << i50;
                    i50 += 13;
                    i48 = i5;
                }
                iCharAt9 = i49 | (cCharAt2 << i50);
                i48 = i5;
            }
            int i51 = i48 + 1;
            iCharAt4 = str.charAt(i48);
            if (iCharAt4 >= 55296) {
                int i52 = iCharAt4 & 8191;
                int i53 = i51;
                int i54 = 13;
                while (true) {
                    i4 = i53 + 1;
                    cCharAt = str.charAt(i53);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i52 |= (cCharAt & 8191) << i54;
                    i54 += 13;
                    i53 = i4;
                }
                iCharAt4 = i52 | (cCharAt << i54);
                i51 = i4;
            }
            int[] iArr2 = new int[iCharAt4 + iCharAt8 + iCharAt9];
            i2 = (iCharAt6 << 1) + iCharAt7;
            i3 = iCharAt8;
            iArr = iArr2;
            i25 = iCharAt6;
            i27 = i51;
        }
        Unsafe unsafe = q;
        Object[] objArr = q6Var2.f9129c;
        Class<?> cls = q6Var2.f9127a.getClass();
        int i55 = i27;
        int[] iArr3 = new int[iCharAt3 * 3];
        Object[] objArr2 = new Object[iCharAt3 << 1];
        int i56 = iCharAt4 + i3;
        int i57 = iCharAt4;
        int i58 = i55;
        int i59 = i56;
        int i60 = 0;
        int i61 = 0;
        while (i58 < length) {
            int i62 = i58 + 1;
            int iCharAt10 = str.charAt(i58);
            int i63 = length;
            if (iCharAt10 >= 55296) {
                int i64 = iCharAt10 & 8191;
                int i65 = i62;
                int i66 = 13;
                while (true) {
                    i23 = i65 + 1;
                    cCharAt12 = str.charAt(i65);
                    i12 = iCharAt4;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i64 |= (cCharAt12 & 8191) << i66;
                    i66 += 13;
                    i65 = i23;
                    iCharAt4 = i12;
                }
                iCharAt10 = i64 | (cCharAt12 << i66);
                i13 = i23;
            } else {
                i12 = iCharAt4;
                i13 = i62;
            }
            int i67 = i13 + 1;
            int iCharAt11 = str.charAt(i13);
            if (iCharAt11 >= 55296) {
                int i68 = iCharAt11 & 8191;
                int i69 = i67;
                int i70 = 13;
                while (true) {
                    i22 = i69 + 1;
                    cCharAt11 = str.charAt(i69);
                    i14 = iCharAt2;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i68 |= (cCharAt11 & 8191) << i70;
                    i70 += 13;
                    i69 = i22;
                    iCharAt2 = i14;
                }
                iCharAt11 = i68 | (cCharAt11 << i70);
                i15 = i22;
            } else {
                i14 = iCharAt2;
                i15 = i67;
            }
            int i71 = iCharAt11 & 255;
            int i72 = iCharAt;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i60] = i61;
                i60++;
            }
            if (i71 >= 51) {
                int i73 = i15 + 1;
                int iCharAt12 = str.charAt(i15);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i74 = 13;
                    int i75 = iCharAt12 & 8191;
                    int i76 = i73;
                    while (true) {
                        i21 = i76 + 1;
                        cCharAt10 = str.charAt(i76);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i75 |= (cCharAt10 & 8191) << i74;
                        i74 += 13;
                        i76 = i21;
                        c2 = 55296;
                    }
                    iCharAt12 = i75 | (cCharAt10 << i74);
                    i20 = i21;
                } else {
                    i20 = i73;
                }
                int i77 = i20;
                int i78 = i71 - 51;
                q6Var = q6Var2;
                if (i78 == 9 || i78 == 17) {
                    objArr2[((i61 / 3) << 1) + 1] = objArr[i2];
                    i2++;
                } else if (i78 == 12 && !z) {
                    objArr2[((i61 / 3) << 1) + 1] = objArr[i2];
                    i2++;
                }
                int i79 = iCharAt12 << 1;
                Object obj = objArr[i79];
                if (obj instanceof Field) {
                    fieldO2 = (Field) obj;
                } else {
                    fieldO2 = o(cls, (String) obj);
                    objArr[i79] = fieldO2;
                }
                int i80 = i2;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO2);
                int i81 = i79 + 1;
                Object obj2 = objArr[i81];
                if (obj2 instanceof Field) {
                    fieldO3 = (Field) obj2;
                } else {
                    fieldO3 = o(cls, (String) obj2);
                    objArr[i81] = fieldO3;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldO3);
                str = str;
                z = z;
                i15 = i77;
                i16 = i80;
                iObjectFieldOffset2 = iObjectFieldOffset3;
                objArr2 = objArr2;
                i17 = 0;
            } else {
                q6Var = q6Var2;
                i16 = i2 + 1;
                Field fieldO4 = o(cls, (String) objArr[i2]);
                if (i71 == 9 || i71 == 17) {
                    objArr2[((i61 / 3) << 1) + 1] = fieldO4.getType();
                } else {
                    if (i71 == 27 || i71 == 49) {
                        i19 = i16 + 1;
                        objArr2[((i61 / 3) << 1) + 1] = objArr[i16];
                    } else {
                        if (i71 == 12 || i71 == 30 || i71 == 44) {
                            if (!z) {
                                i19 = i16 + 1;
                                objArr2[((i61 / 3) << 1) + 1] = objArr[i16];
                            }
                        } else if (i71 == 50) {
                            int i82 = i57 + 1;
                            iArr[i57] = i61;
                            int i83 = (i61 / 3) << 1;
                            i19 = i16 + 1;
                            objArr2[i83] = objArr[i16];
                            if ((iCharAt11 & 2048) != 0) {
                                i16 = i19 + 1;
                                objArr2[i83 + 1] = objArr[i19];
                                i57 = i82;
                            } else {
                                i57 = i82;
                            }
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                        if ((iCharAt11 & 4096) == 4096 || i71 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i17 = 0;
                        } else {
                            int i84 = i15 + 1;
                            int iCharAt13 = str.charAt(i15);
                            if (iCharAt13 >= 55296) {
                                int i85 = iCharAt13 & 8191;
                                int i86 = 13;
                                while (true) {
                                    i18 = i84 + 1;
                                    cCharAt9 = str.charAt(i84);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i85 |= (cCharAt9 & 8191) << i86;
                                    i86 += 13;
                                    i84 = i18;
                                }
                                iCharAt13 = i85 | (cCharAt9 << i86);
                                i84 = i18;
                            }
                            int i87 = (iCharAt13 / 32) + (i25 << 1);
                            Object obj3 = objArr[i87];
                            if (obj3 instanceof Field) {
                                fieldO = (Field) obj3;
                            } else {
                                fieldO = o(cls, (String) obj3);
                                objArr[i87] = fieldO;
                            }
                            i17 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO);
                            i15 = i84;
                        }
                        if (i71 >= 18 && i71 <= 49) {
                            iArr[i59] = iObjectFieldOffset;
                            i59++;
                        }
                    }
                    i16 = i19;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                if ((iCharAt11 & 4096) == 4096) {
                    iObjectFieldOffset2 = 1048575;
                    i17 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i17 = 0;
                }
                if (i71 >= 18) {
                    iArr[i59] = iObjectFieldOffset;
                    i59++;
                }
            }
            int i88 = i61 + 1;
            iArr3[i61] = iCharAt10;
            int i89 = i88 + 1;
            iArr3[i88] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i71 << 20) | iObjectFieldOffset;
            i61 = i89 + 1;
            iArr3[i89] = (i17 << 20) | iObjectFieldOffset2;
            z = z;
            i58 = i15;
            iCharAt = i72;
            length = i63;
            iCharAt4 = i12;
            iCharAt2 = i14;
            objArr2 = objArr2;
            str = str;
            i2 = i16;
            q6Var2 = q6Var;
        }
        return new g6(iArr3, objArr2, iCharAt, iCharAt2, q6Var2.f9127a, z, iArr, iCharAt4, i56, k6Var, o5Var, f7Var, j4Var, x5Var);
    }

    public static Field o(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(string).length() + name.length() + String.valueOf(str).length() + 40);
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            throw new RuntimeException(c.a.a.a.a.f(sb, " not found. Known fields are ", string));
        }
    }

    public static List<?> p(Object obj, long j) {
        return (List) l7.r(obj, j);
    }

    public static void q(int i, Object obj, x7 x7Var) {
        if (obj instanceof String) {
            ((g4) x7Var).f8973a.k(i, (String) obj);
        } else {
            ((g4) x7Var).f8973a.h(i, (t3) obj);
        }
    }

    public static <UT, UB> void r(f7<UT, UB> f7Var, T t, x7 x7Var) {
        f7Var.c(f7Var.e(t), x7Var);
    }

    public static <T> double x(T t, long j) {
        return ((Double) l7.r(t, j)).doubleValue();
    }

    public final void A(T t, int i) {
        int i2 = this.f8978a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        l7.f9053e.e(t, j, (1 << (i2 >>> 20)) | l7.b(t, j));
    }

    public final void B(T t, int i, int i2) {
        l7.f9053e.e(t, this.f8978a[i2 + 2] & 1048575, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    public final void C(T t, x7 x7Var) {
        Iterator itL;
        Map.Entry<?, ?> entry;
        int i;
        boolean z;
        if (this.f) {
            n4<T> n4VarB = this.n.b(t);
            if (n4VarB.f9078a.isEmpty()) {
                itL = null;
                entry = null;
            } else {
                itL = n4VarB.l();
                entry = (Map.Entry) itL.next();
            }
        } else {
            itL = null;
            entry = null;
        }
        int length = this.f8978a.length;
        Unsafe unsafe = q;
        int i2 = 1048575;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iH = H(i4);
            int[] iArr = this.f8978a;
            int i5 = iArr[i4];
            int i6 = (iH & 267386880) >>> 20;
            if (i6 <= 17) {
                int i7 = iArr[i4 + 2];
                int i8 = i7 & 1048575;
                if (i8 != i2) {
                    i3 = unsafe.getInt(t, i8);
                    i2 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            while (entry != null && this.n.a(entry) <= i5) {
                this.n.d(x7Var, entry);
                entry = itL.hasNext() ? (Map.Entry) itL.next() : null;
            }
            long j = iH & 1048575;
            switch (i6) {
                case 0:
                    if ((i & i3) != 0) {
                        ((g4) x7Var).a(i5, l7.q(t, j));
                    }
                    break;
                case 1:
                    if ((i & i3) != 0) {
                        ((g4) x7Var).b(i5, l7.n(t, j));
                    }
                    break;
                case 2:
                    if ((i & i3) != 0) {
                        ((g4) x7Var).f8973a.g(i5, unsafe.getLong(t, j));
                    }
                    break;
                case 3:
                    if ((i & i3) != 0) {
                        ((g4) x7Var).f8973a.g(i5, unsafe.getLong(t, j));
                    }
                    break;
                case 4:
                    if ((i & i3) != 0) {
                        ((g4) x7Var).f8973a.s(i5, unsafe.getInt(t, j));
                    }
                    break;
                case 5:
                    if ((i & i3) != 0) {
                        ((g4) x7Var).f8973a.z(i5, unsafe.getLong(t, j));
                    }
                    break;
                case 6:
                    if ((i & i3) != 0) {
                        ((g4) x7Var).f8973a.G(i5, unsafe.getInt(t, j));
                    }
                    break;
                case 7:
                    if ((i & i3) != 0) {
                        ((g4) x7Var).f8973a.l(i5, l7.m(t, j));
                    }
                    break;
                case 8:
                    if ((i & i3) != 0) {
                        q(i5, unsafe.getObject(t, j), x7Var);
                    }
                    break;
                case 9:
                    if ((i & i3) != 0) {
                        ((g4) x7Var).d(i5, unsafe.getObject(t, j), n(i4));
                    }
                    break;
                case 10:
                    if ((i & i3) != 0) {
                        ((g4) x7Var).f8973a.h(i5, (t3) unsafe.getObject(t, j));
                    }
                    break;
                case 11:
                    if ((i & i3) != 0) {
                        ((g4) x7Var).f8973a.y(i5, unsafe.getInt(t, j));
                    }
                    break;
                case 12:
                    if ((i & i3) != 0) {
                        ((g4) x7Var).f8973a.s(i5, unsafe.getInt(t, j));
                    }
                    break;
                case 13:
                    if ((i & i3) != 0) {
                        ((g4) x7Var).f8973a.G(i5, unsafe.getInt(t, j));
                    }
                    break;
                case 14:
                    if ((i & i3) != 0) {
                        ((g4) x7Var).f8973a.z(i5, unsafe.getLong(t, j));
                    }
                    break;
                case 15:
                    if ((i & i3) != 0) {
                        ((g4) x7Var).g(i5, unsafe.getInt(t, j));
                    }
                    break;
                case 16:
                    if ((i & i3) != 0) {
                        ((g4) x7Var).f(i5, unsafe.getLong(t, j));
                    }
                    break;
                case 17:
                    if ((i & i3) != 0) {
                        ((g4) x7Var).e(i5, unsafe.getObject(t, j), n(i4));
                    }
                    break;
                case 18:
                    z = false;
                    u6.h(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, false);
                    break;
                case 19:
                    z = false;
                    u6.q(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, false);
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 20 */:
                    z = false;
                    u6.u(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, false);
                    break;
                case 21:
                    z = false;
                    u6.x(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, false);
                    break;
                case 22:
                    z = false;
                    u6.J(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, false);
                    break;
                case 23:
                    z = false;
                    u6.D(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, false);
                    break;
                case 24:
                    z = false;
                    u6.O(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, false);
                    break;
                case 25:
                    z = false;
                    u6.R(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, false);
                    break;
                case 26:
                    u6.f(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var);
                    break;
                case 27:
                    u6.g(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, n(i4));
                    break;
                case 28:
                    u6.o(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var);
                    break;
                case 29:
                    z = false;
                    u6.M(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, false);
                    break;
                case 30:
                    z = false;
                    u6.Q(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, false);
                    break;
                case 31:
                    z = false;
                    u6.P(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, false);
                    break;
                case 32:
                    z = false;
                    u6.G(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, false);
                    break;
                case 33:
                    z = false;
                    u6.N(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, false);
                    break;
                case 34:
                    z = false;
                    u6.A(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, false);
                    break;
                case 35:
                    u6.h(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, true);
                    break;
                case 36:
                    u6.q(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, true);
                    break;
                case 37:
                    u6.u(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, true);
                    break;
                case 38:
                    u6.x(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, true);
                    break;
                case 39:
                    u6.J(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, true);
                    break;
                case 40:
                    u6.D(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, true);
                    break;
                case 41:
                    u6.O(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, true);
                    break;
                case 42:
                    u6.R(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, true);
                    break;
                case 43:
                    u6.M(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, true);
                    break;
                case 44:
                    u6.Q(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, true);
                    break;
                case 45:
                    u6.P(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, true);
                    break;
                case 46:
                    u6.G(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, true);
                    break;
                case 47:
                    u6.N(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, true);
                    break;
                case 48:
                    u6.A(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, true);
                    break;
                case 49:
                    u6.p(this.f8978a[i4], (List) unsafe.getObject(t, j), x7Var, n(i4));
                    break;
                case 50:
                    s(x7Var, i5, unsafe.getObject(t, j), i4);
                    break;
                case 51:
                    if (v(t, i5, i4)) {
                        ((g4) x7Var).a(i5, x(t, j));
                    }
                    break;
                case 52:
                    if (v(t, i5, i4)) {
                        ((g4) x7Var).b(i5, E(t, j));
                    }
                    break;
                case 53:
                    if (v(t, i5, i4)) {
                        ((g4) x7Var).f8973a.g(i5, K(t, j));
                    }
                    break;
                case 54:
                    if (v(t, i5, i4)) {
                        ((g4) x7Var).f8973a.g(i5, K(t, j));
                    }
                    break;
                case 55:
                    if (v(t, i5, i4)) {
                        ((g4) x7Var).f8973a.s(i5, I(t, j));
                    }
                    break;
                case 56:
                    if (v(t, i5, i4)) {
                        ((g4) x7Var).f8973a.z(i5, K(t, j));
                    }
                    break;
                case 57:
                    if (v(t, i5, i4)) {
                        ((g4) x7Var).f8973a.G(i5, I(t, j));
                    }
                    break;
                case 58:
                    if (v(t, i5, i4)) {
                        ((g4) x7Var).f8973a.l(i5, M(t, j));
                    }
                    break;
                case 59:
                    if (v(t, i5, i4)) {
                        q(i5, unsafe.getObject(t, j), x7Var);
                    }
                    break;
                case 60:
                    if (v(t, i5, i4)) {
                        ((g4) x7Var).d(i5, unsafe.getObject(t, j), n(i4));
                    }
                    break;
                case 61:
                    if (v(t, i5, i4)) {
                        ((g4) x7Var).f8973a.h(i5, (t3) unsafe.getObject(t, j));
                    }
                    break;
                case 62:
                    if (v(t, i5, i4)) {
                        ((g4) x7Var).f8973a.y(i5, I(t, j));
                    }
                    break;
                case 63:
                    if (v(t, i5, i4)) {
                        ((g4) x7Var).f8973a.s(i5, I(t, j));
                    }
                    break;
                case 64:
                    if (v(t, i5, i4)) {
                        ((g4) x7Var).f8973a.G(i5, I(t, j));
                    }
                    break;
                case 65:
                    if (v(t, i5, i4)) {
                        ((g4) x7Var).f8973a.z(i5, K(t, j));
                    }
                    break;
                case 66:
                    if (v(t, i5, i4)) {
                        ((g4) x7Var).g(i5, I(t, j));
                    }
                    break;
                case 67:
                    if (v(t, i5, i4)) {
                        ((g4) x7Var).f(i5, K(t, j));
                    }
                    break;
                case 68:
                    if (v(t, i5, i4)) {
                        ((g4) x7Var).e(i5, unsafe.getObject(t, j), n(i4));
                    }
                    break;
                default:
                    break;
            }
        }
        while (entry != null) {
            this.n.d(x7Var, entry);
            entry = itL.hasNext() ? (Map.Entry) itL.next() : null;
        }
        r(this.m, t, x7Var);
    }

    public final void D(T t, T t2, int i) {
        int[] iArr = this.f8978a;
        int i2 = iArr[i + 1];
        int i3 = iArr[i];
        long j = i2 & 1048575;
        if (v(t2, i3, i)) {
            Object objR = v(t, i3, i) ? l7.r(t, j) : null;
            Object objR2 = l7.r(t2, j);
            if (objR != null && objR2 != null) {
                l7.f(t, j, w4.c(objR, objR2));
                B(t, i3, i);
            } else if (objR2 != null) {
                l7.f(t, j, objR2);
                B(t, i3, i);
            }
        }
    }

    public final a5 F(int i) {
        return (a5) this.f8979b[((i / 3) << 1) + 1];
    }

    public final boolean G(T t, T t2, int i) {
        return u(t, i) == u(t2, i);
    }

    public final int H(int i) {
        return this.f8978a[i + 1];
    }

    public final int J(int i) {
        return this.f8978a[i + 2];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e2 A[PHI: r3
      0x00e2: PHI (r3v13 java.lang.Object) = (r3v11 java.lang.Object), (r3v14 java.lang.Object) binds: [B:67:0x00e0, B:62:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ea  */
    @Override // c.d.b.a.e.d.s6
    public final int a(T t) {
        int i;
        double dQ;
        float fN;
        long jI;
        int iB;
        boolean zM;
        Object objR;
        Object objR2;
        int length = this.f8978a.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iH = H(i3);
            int i4 = this.f8978a[i3];
            long j = 1048575 & iH;
            int iHashCode = 37;
            switch ((iH & 267386880) >>> 20) {
                case 0:
                    i = i2 * 53;
                    dQ = l7.q(t, j);
                    jI = Double.doubleToLongBits(dQ);
                    iB = w4.a(jI);
                    i2 = iB + i;
                    break;
                case 1:
                    i = i2 * 53;
                    fN = l7.n(t, j);
                    iB = Float.floatToIntBits(fN);
                    i2 = iB + i;
                    break;
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    i = i2 * 53;
                    jI = l7.i(t, j);
                    iB = w4.a(jI);
                    i2 = iB + i;
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    i = i2 * 53;
                    iB = l7.b(t, j);
                    i2 = iB + i;
                    break;
                case 7:
                    i = i2 * 53;
                    zM = l7.m(t, j);
                    iB = w4.b(zM);
                    i2 = iB + i;
                    break;
                case 8:
                    i = i2 * 53;
                    iB = ((String) l7.r(t, j)).hashCode();
                    i2 = iB + i;
                    break;
                case 9:
                    objR = l7.r(t, j);
                    if (objR != null) {
                        iHashCode = objR.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                case 18:
                case 19:
                case ModuleDescriptor.MODULE_VERSION /* 20 */:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                case 50:
                    i = i2 * 53;
                    objR2 = l7.r(t, j);
                    iB = objR2.hashCode();
                    i2 = iB + i;
                    break;
                case 17:
                    objR = l7.r(t, j);
                    if (objR != null) {
                        iHashCode = objR.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 51:
                    if (v(t, i4, i3)) {
                        i = i2 * 53;
                        dQ = x(t, j);
                        jI = Double.doubleToLongBits(dQ);
                        iB = w4.a(jI);
                        i2 = iB + i;
                    }
                    break;
                case 52:
                    if (v(t, i4, i3)) {
                        i = i2 * 53;
                        fN = E(t, j);
                        iB = Float.floatToIntBits(fN);
                        i2 = iB + i;
                    }
                    break;
                case 53:
                    if (v(t, i4, i3)) {
                        i = i2 * 53;
                        jI = K(t, j);
                        iB = w4.a(jI);
                        i2 = iB + i;
                    }
                    break;
                case 54:
                    if (v(t, i4, i3)) {
                        i = i2 * 53;
                        jI = K(t, j);
                        iB = w4.a(jI);
                        i2 = iB + i;
                    }
                    break;
                case 55:
                    if (v(t, i4, i3)) {
                        i = i2 * 53;
                        iB = I(t, j);
                        i2 = iB + i;
                    }
                    break;
                case 56:
                    if (v(t, i4, i3)) {
                        i = i2 * 53;
                        jI = K(t, j);
                        iB = w4.a(jI);
                        i2 = iB + i;
                    }
                    break;
                case 57:
                    if (v(t, i4, i3)) {
                        i = i2 * 53;
                        iB = I(t, j);
                        i2 = iB + i;
                    }
                    break;
                case 58:
                    if (v(t, i4, i3)) {
                        i = i2 * 53;
                        zM = M(t, j);
                        iB = w4.b(zM);
                        i2 = iB + i;
                    }
                    break;
                case 59:
                    if (v(t, i4, i3)) {
                        i = i2 * 53;
                        iB = ((String) l7.r(t, j)).hashCode();
                        i2 = iB + i;
                    }
                    break;
                case 60:
                    if (v(t, i4, i3)) {
                        objR2 = l7.r(t, j);
                        i = i2 * 53;
                        iB = objR2.hashCode();
                        i2 = iB + i;
                    }
                    break;
                case 61:
                    if (v(t, i4, i3)) {
                        i = i2 * 53;
                        objR2 = l7.r(t, j);
                        iB = objR2.hashCode();
                        i2 = iB + i;
                    }
                    break;
                case 62:
                    if (v(t, i4, i3)) {
                        i = i2 * 53;
                        iB = I(t, j);
                        i2 = iB + i;
                    }
                    break;
                case 63:
                    if (v(t, i4, i3)) {
                        i = i2 * 53;
                        iB = I(t, j);
                        i2 = iB + i;
                    }
                    break;
                case 64:
                    if (v(t, i4, i3)) {
                        i = i2 * 53;
                        iB = I(t, j);
                        i2 = iB + i;
                    }
                    break;
                case 65:
                    if (v(t, i4, i3)) {
                        i = i2 * 53;
                        jI = K(t, j);
                        iB = w4.a(jI);
                        i2 = iB + i;
                    }
                    break;
                case 66:
                    if (v(t, i4, i3)) {
                        i = i2 * 53;
                        iB = I(t, j);
                        i2 = iB + i;
                    }
                    break;
                case 67:
                    if (v(t, i4, i3)) {
                        i = i2 * 53;
                        jI = K(t, j);
                        iB = w4.a(jI);
                        i2 = iB + i;
                    }
                    break;
                case 68:
                    if (v(t, i4, i3)) {
                        objR2 = l7.r(t, j);
                        i = i2 * 53;
                        iB = objR2.hashCode();
                        i2 = iB + i;
                    }
                    break;
            }
        }
        int iHashCode2 = this.m.e(t).hashCode() + (i2 * 53);
        return this.f ? (iHashCode2 * 53) + this.n.b(t).hashCode() : iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01c5 A[PHI: r6
      0x01c5: PHI (r6v102 int) = 
      (r6v65 int)
      (r6v68 int)
      (r6v71 int)
      (r6v74 int)
      (r6v77 int)
      (r6v80 int)
      (r6v83 int)
      (r6v86 int)
      (r6v89 int)
      (r6v92 int)
      (r6v95 int)
      (r6v98 int)
      (r6v101 int)
      (r6v105 int)
     binds: [B:112:0x01c3, B:109:0x01b6, B:106:0x01a9, B:103:0x019c, B:100:0x018f, B:97:0x0182, B:94:0x0175, B:91:0x0168, B:88:0x0158, B:85:0x014a, B:82:0x013c, B:79:0x012e, B:76:0x0120, B:73:0x0112] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:133:0x026a  */
    /* JADX WARN: Code duplicated, block: B:144:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:147:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:158:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:161:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:166:0x02ff A[PHI: r6
      0x02ff: PHI (r6v140 java.lang.Object) = (r6v23 java.lang.Object), (r6v136 java.lang.Object), (r6v143 java.lang.Object) binds: [B:165:0x02fd, B:44:0x009a, B:158:0x02d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:167:0x0307 A[PHI: r6
      0x0307: PHI (r6v132 java.lang.Object) = (r6v23 java.lang.Object), (r6v136 java.lang.Object) binds: [B:165:0x02fd, B:44:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:170:0x0314  */
    /* JADX WARN: Code duplicated, block: B:173:0x031f  */
    /* JADX WARN: Code duplicated, block: B:176:0x032a  */
    /* JADX WARN: Code duplicated, block: B:191:0x0362  */
    /* JADX WARN: Code duplicated, block: B:194:0x036d  */
    /* JADX WARN: Code duplicated, block: B:310:0x054a A[PHI: r8
      0x054a: PHI (r8v108 int) = 
      (r8v71 int)
      (r8v74 int)
      (r8v77 int)
      (r8v80 int)
      (r8v83 int)
      (r8v86 int)
      (r8v89 int)
      (r8v92 int)
      (r8v95 int)
      (r8v98 int)
      (r8v101 int)
      (r8v104 int)
      (r8v107 int)
      (r8v111 int)
     binds: [B:309:0x0548, B:306:0x053b, B:303:0x052e, B:300:0x0521, B:297:0x0514, B:294:0x0507, B:291:0x04fa, B:288:0x04ed, B:285:0x04dd, B:282:0x04cf, B:279:0x04c1, B:276:0x04b3, B:273:0x04a5, B:270:0x0497] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:330:0x0607  */
    /* JADX WARN: Code duplicated, block: B:341:0x0637  */
    /* JADX WARN: Code duplicated, block: B:344:0x0641  */
    /* JADX WARN: Code duplicated, block: B:355:0x0667  */
    /* JADX WARN: Code duplicated, block: B:358:0x0670  */
    /* JADX WARN: Code duplicated, block: B:363:0x068a A[PHI: r8
      0x068a: PHI (r8v147 java.lang.Object) = (r8v16 java.lang.Object), (r8v143 java.lang.Object), (r8v150 java.lang.Object) binds: [B:362:0x0688, B:241:0x041d, B:355:0x0667] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:364:0x0691 A[PHI: r8
      0x0691: PHI (r8v139 java.lang.Object) = (r8v16 java.lang.Object), (r8v143 java.lang.Object) binds: [B:362:0x0688, B:241:0x041d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:367:0x069c  */
    /* JADX WARN: Code duplicated, block: B:370:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:373:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:388:0x06de  */
    /* JADX WARN: Code duplicated, block: B:391:0x06e7  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // c.d.b.a.e.d.s6
    public final int b(T t) {
        int i;
        long jK;
        long jK2;
        int I;
        Object object;
        int I2;
        int I3;
        int I4;
        long jK3;
        int iK;
        int iL;
        long jI;
        long jI2;
        int iB;
        Object objR;
        int iB2;
        int iB3;
        int iB4;
        long jI3;
        int iK2;
        int iL2;
        if (this.g) {
            Unsafe unsafe = q;
            int iV = 0;
            for (int i2 = 0; i2 < this.f8978a.length; i2 += 3) {
                int iH = H(i2);
                int i3 = (iH & 267386880) >>> 20;
                int[] iArr = this.f8978a;
                int i4 = iArr[i2];
                long j = iH & 1048575;
                if (i3 >= o4.L.f9092b && i3 <= o4.Y.f9092b) {
                    int i5 = iArr[i2 + 2];
                }
                switch (i3) {
                    case 0:
                        if (u(t, i2)) {
                            iK2 = e4.u(i4);
                            iV += iK2;
                        }
                        break;
                    case 1:
                        if (u(t, i2)) {
                            iK2 = e4.n(i4);
                            iV += iK2;
                        }
                        break;
                    case 2:
                        if (u(t, i2)) {
                            jI = l7.i(t, j);
                            iK2 = e4.B(i4, jI);
                            iV += iK2;
                        }
                        break;
                    case 3:
                        if (u(t, i2)) {
                            jI2 = l7.i(t, j);
                            iK2 = e4.E(i4, jI2);
                            iV += iK2;
                        }
                        break;
                    case 4:
                        if (u(t, i2)) {
                            iB = l7.b(t, j);
                            iK2 = e4.I(i4, iB);
                            iV += iK2;
                        }
                        break;
                    case 5:
                        if (u(t, i2)) {
                            iK2 = e4.N(i4);
                            iV += iK2;
                        }
                        break;
                    case 6:
                        if (u(t, i2)) {
                            iK2 = e4.S(i4);
                            iV += iK2;
                        }
                        break;
                    case 7:
                        if (u(t, i2)) {
                            iK2 = e4.v(i4);
                            iV += iK2;
                        }
                        break;
                    case 8:
                        if (u(t, i2)) {
                            objR = l7.r(t, j);
                            if (objR instanceof t3) {
                                iK2 = e4.w(i4, (t3) objR);
                            } else {
                                iK2 = e4.o(i4, (String) objR);
                            }
                            iV += iK2;
                        }
                        break;
                    case 9:
                        if (u(t, i2)) {
                            iK2 = u6.a(i4, l7.r(t, j), n(i2));
                            iV += iK2;
                        }
                        break;
                    case 10:
                        if (u(t, i2)) {
                            objR = l7.r(t, j);
                            iK2 = e4.w(i4, (t3) objR);
                            iV += iK2;
                        }
                        break;
                    case 11:
                        if (u(t, i2)) {
                            iB2 = l7.b(t, j);
                            iK2 = e4.M(i4, iB2);
                            iV += iK2;
                        }
                        break;
                    case 12:
                        if (u(t, i2)) {
                            iB3 = l7.b(t, j);
                            iK2 = e4.U(i4, iB3);
                            iV += iK2;
                        }
                        break;
                    case 13:
                        if (u(t, i2)) {
                            iK2 = e4.T(i4);
                            iV += iK2;
                        }
                        break;
                    case 14:
                        if (u(t, i2)) {
                            iK2 = e4.Q(i4);
                            iV += iK2;
                        }
                        break;
                    case 15:
                        if (u(t, i2)) {
                            iB4 = l7.b(t, j);
                            iK2 = e4.P(i4, iB4);
                            iV += iK2;
                        }
                        break;
                    case 16:
                        if (u(t, i2)) {
                            jI3 = l7.i(t, j);
                            iK2 = e4.J(i4, jI3);
                            iV += iK2;
                        }
                        break;
                    case 17:
                        if (u(t, i2)) {
                            iK2 = e4.x(i4, (e6) l7.r(t, j), n(i2));
                            iV += iK2;
                        }
                        break;
                    case 18:
                    case 23:
                    case 32:
                        iK2 = u6.K(i4, p(t, j));
                        iV += iK2;
                        break;
                    case 19:
                    case 24:
                    case 31:
                        iK2 = u6.H(i4, p(t, j));
                        iV += iK2;
                        break;
                    case ModuleDescriptor.MODULE_VERSION /* 20 */:
                        iK2 = u6.k(i4, p(t, j));
                        iV += iK2;
                        break;
                    case 21:
                        iK2 = u6.r(i4, p(t, j));
                        iV += iK2;
                        break;
                    case 22:
                        iK2 = u6.y(i4, p(t, j));
                        iV += iK2;
                        break;
                    case 25:
                        List<?> listP = p(t, j);
                        Class<?> cls = u6.f9199a;
                        int size = listP.size();
                        iV += size == 0 ? 0 : e4.v(i4) * size;
                        break;
                    case 26:
                        iK2 = u6.b(i4, p(t, j));
                        iV += iK2;
                        break;
                    case 27:
                        iK2 = u6.c(i4, p(t, j), n(i2));
                        iV += iK2;
                        break;
                    case 28:
                        iK2 = u6.l(i4, p(t, j));
                        iV += iK2;
                        break;
                    case 29:
                        iK2 = u6.B(i4, p(t, j));
                        iV += iK2;
                        break;
                    case 30:
                        iK2 = u6.v(i4, p(t, j));
                        iV += iK2;
                        break;
                    case 33:
                        iK2 = u6.E(i4, p(t, j));
                        iV += iK2;
                        break;
                    case 34:
                        iK2 = u6.s(i4, p(t, j));
                        iV += iK2;
                        break;
                    case 35:
                        iL2 = u6.L((List) unsafe.getObject(t, j));
                        if (iL2 > 0) {
                            iV += e4.L(iL2) + e4.D(i4) + iL2;
                        }
                        break;
                    case 36:
                        iL2 = u6.I((List) unsafe.getObject(t, j));
                        if (iL2 > 0) {
                            iV += e4.L(iL2) + e4.D(i4) + iL2;
                        }
                        break;
                    case 37:
                        iL2 = u6.d((List) unsafe.getObject(t, j));
                        if (iL2 > 0) {
                            iV += e4.L(iL2) + e4.D(i4) + iL2;
                        }
                        break;
                    case 38:
                        iL2 = u6.n((List) unsafe.getObject(t, j));
                        if (iL2 > 0) {
                            iV += e4.L(iL2) + e4.D(i4) + iL2;
                        }
                        break;
                    case 39:
                        iL2 = u6.z((List) unsafe.getObject(t, j));
                        if (iL2 > 0) {
                            iV += e4.L(iL2) + e4.D(i4) + iL2;
                        }
                        break;
                    case 40:
                        iL2 = u6.L((List) unsafe.getObject(t, j));
                        if (iL2 > 0) {
                            iV += e4.L(iL2) + e4.D(i4) + iL2;
                        }
                        break;
                    case 41:
                        iL2 = u6.I((List) unsafe.getObject(t, j));
                        if (iL2 > 0) {
                            iV += e4.L(iL2) + e4.D(i4) + iL2;
                        }
                        break;
                    case 42:
                        List list = (List) unsafe.getObject(t, j);
                        Class<?> cls2 = u6.f9199a;
                        iL2 = list.size();
                        if (iL2 > 0) {
                            iV += e4.L(iL2) + e4.D(i4) + iL2;
                        }
                        break;
                    case 43:
                        iL2 = u6.C((List) unsafe.getObject(t, j));
                        if (iL2 > 0) {
                            iV += e4.L(iL2) + e4.D(i4) + iL2;
                        }
                        break;
                    case 44:
                        iL2 = u6.w((List) unsafe.getObject(t, j));
                        if (iL2 > 0) {
                            iV += e4.L(iL2) + e4.D(i4) + iL2;
                        }
                        break;
                    case 45:
                        iL2 = u6.I((List) unsafe.getObject(t, j));
                        if (iL2 > 0) {
                            iV += e4.L(iL2) + e4.D(i4) + iL2;
                        }
                        break;
                    case 46:
                        iL2 = u6.L((List) unsafe.getObject(t, j));
                        if (iL2 > 0) {
                            iV += e4.L(iL2) + e4.D(i4) + iL2;
                        }
                        break;
                    case 47:
                        iL2 = u6.F((List) unsafe.getObject(t, j));
                        if (iL2 > 0) {
                            iV += e4.L(iL2) + e4.D(i4) + iL2;
                        }
                        break;
                    case 48:
                        iL2 = u6.t((List) unsafe.getObject(t, j));
                        if (iL2 > 0) {
                            iV += e4.L(iL2) + e4.D(i4) + iL2;
                        }
                        break;
                    case 49:
                        iK2 = u6.m(i4, p(t, j), n(i2));
                        iV += iK2;
                        break;
                    case 50:
                        iK2 = this.o.h(i4, l7.r(t, j), z(i2));
                        iV += iK2;
                        break;
                    case 51:
                        if (v(t, i4, i2)) {
                            iK2 = e4.u(i4);
                            iV += iK2;
                        }
                        break;
                    case 52:
                        if (v(t, i4, i2)) {
                            iK2 = e4.n(i4);
                            iV += iK2;
                        }
                        break;
                    case 53:
                        if (v(t, i4, i2)) {
                            jI = K(t, j);
                            iK2 = e4.B(i4, jI);
                            iV += iK2;
                        }
                        break;
                    case 54:
                        if (v(t, i4, i2)) {
                            jI2 = K(t, j);
                            iK2 = e4.E(i4, jI2);
                            iV += iK2;
                        }
                        break;
                    case 55:
                        if (v(t, i4, i2)) {
                            iB = I(t, j);
                            iK2 = e4.I(i4, iB);
                            iV += iK2;
                        }
                        break;
                    case 56:
                        if (v(t, i4, i2)) {
                            iK2 = e4.N(i4);
                            iV += iK2;
                        }
                        break;
                    case 57:
                        if (v(t, i4, i2)) {
                            iK2 = e4.S(i4);
                            iV += iK2;
                        }
                        break;
                    case 58:
                        if (v(t, i4, i2)) {
                            iK2 = e4.v(i4);
                            iV += iK2;
                        }
                        break;
                    case 59:
                        if (v(t, i4, i2)) {
                            objR = l7.r(t, j);
                            if (objR instanceof t3) {
                                iK2 = e4.w(i4, (t3) objR);
                            } else {
                                iK2 = e4.o(i4, (String) objR);
                            }
                            iV += iK2;
                        }
                        break;
                    case 60:
                        if (v(t, i4, i2)) {
                            iK2 = u6.a(i4, l7.r(t, j), n(i2));
                            iV += iK2;
                        }
                        break;
                    case 61:
                        if (v(t, i4, i2)) {
                            objR = l7.r(t, j);
                            iK2 = e4.w(i4, (t3) objR);
                            iV += iK2;
                        }
                        break;
                    case 62:
                        if (v(t, i4, i2)) {
                            iB2 = I(t, j);
                            iK2 = e4.M(i4, iB2);
                            iV += iK2;
                        }
                        break;
                    case 63:
                        if (v(t, i4, i2)) {
                            iB3 = I(t, j);
                            iK2 = e4.U(i4, iB3);
                            iV += iK2;
                        }
                        break;
                    case 64:
                        if (v(t, i4, i2)) {
                            iK2 = e4.T(i4);
                            iV += iK2;
                        }
                        break;
                    case 65:
                        if (v(t, i4, i2)) {
                            iK2 = e4.Q(i4);
                            iV += iK2;
                        }
                        break;
                    case 66:
                        if (v(t, i4, i2)) {
                            iB4 = I(t, j);
                            iK2 = e4.P(i4, iB4);
                            iV += iK2;
                        }
                        break;
                    case 67:
                        if (v(t, i4, i2)) {
                            jI3 = K(t, j);
                            iK2 = e4.J(i4, jI3);
                            iV += iK2;
                        }
                        break;
                    case 68:
                        if (v(t, i4, i2)) {
                            iK2 = e4.x(i4, (e6) l7.r(t, j), n(i2));
                            iV += iK2;
                        }
                        break;
                }
            }
            f7<?, ?> f7Var = this.m;
            return f7Var.j(f7Var.e(t)) + iV;
        }
        Unsafe unsafe2 = q;
        int i6 = 1048575;
        int iV2 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < this.f8978a.length; i8 += 3) {
            int iH2 = H(i8);
            int[] iArr2 = this.f8978a;
            int i9 = iArr2[i8];
            int i10 = (iH2 & 267386880) >>> 20;
            if (i10 <= 17) {
                int i11 = iArr2[i8 + 2];
                int i12 = i11 & 1048575;
                i = 1 << (i11 >>> 20);
                if (i12 != i6) {
                    i7 = unsafe2.getInt(t, i12);
                    i6 = i12;
                }
            } else {
                i = 0;
            }
            long j2 = iH2 & 1048575;
            switch (i10) {
                case 0:
                    if ((i7 & i) != 0) {
                        iK = e4.u(i9);
                        iV2 += iK;
                    }
                    break;
                case 1:
                    if ((i7 & i) != 0) {
                        iK = e4.n(i9);
                        iV2 += iK;
                    }
                    break;
                case 2:
                    if ((i7 & i) != 0) {
                        jK = unsafe2.getLong(t, j2);
                        iK = e4.B(i9, jK);
                        iV2 += iK;
                    }
                    break;
                case 3:
                    if ((i7 & i) != 0) {
                        jK2 = unsafe2.getLong(t, j2);
                        iK = e4.E(i9, jK2);
                        iV2 += iK;
                    }
                    break;
                case 4:
                    if ((i7 & i) != 0) {
                        I = unsafe2.getInt(t, j2);
                        iK = e4.I(i9, I);
                        iV2 += iK;
                    }
                    break;
                case 5:
                    if ((i7 & i) != 0) {
                        iK = e4.N(i9);
                        iV2 += iK;
                    }
                    break;
                case 6:
                    if ((i7 & i) != 0) {
                        iK = e4.S(i9);
                        iV2 += iK;
                    }
                    break;
                case 7:
                    if ((i7 & i) != 0) {
                        iK = e4.v(i9);
                        iV2 += iK;
                    }
                    break;
                case 8:
                    if ((i7 & i) != 0) {
                        object = unsafe2.getObject(t, j2);
                        if (object instanceof t3) {
                            iK = e4.w(i9, (t3) object);
                        } else {
                            iK = e4.o(i9, (String) object);
                        }
                        iV2 += iK;
                    }
                    break;
                case 9:
                    if ((i7 & i) != 0) {
                        iK = u6.a(i9, unsafe2.getObject(t, j2), n(i8));
                        iV2 += iK;
                    }
                    break;
                case 10:
                    if ((i7 & i) != 0) {
                        object = unsafe2.getObject(t, j2);
                        iK = e4.w(i9, (t3) object);
                        iV2 += iK;
                    }
                    break;
                case 11:
                    if ((i7 & i) != 0) {
                        I2 = unsafe2.getInt(t, j2);
                        iK = e4.M(i9, I2);
                        iV2 += iK;
                    }
                    break;
                case 12:
                    if ((i7 & i) != 0) {
                        I3 = unsafe2.getInt(t, j2);
                        iK = e4.U(i9, I3);
                        iV2 += iK;
                    }
                    break;
                case 13:
                    if ((i7 & i) != 0) {
                        iK = e4.T(i9);
                        iV2 += iK;
                    }
                    break;
                case 14:
                    if ((i7 & i) != 0) {
                        iK = e4.Q(i9);
                        iV2 += iK;
                    }
                    break;
                case 15:
                    if ((i7 & i) != 0) {
                        I4 = unsafe2.getInt(t, j2);
                        iK = e4.P(i9, I4);
                        iV2 += iK;
                    }
                    break;
                case 16:
                    if ((i7 & i) != 0) {
                        jK3 = unsafe2.getLong(t, j2);
                        iK = e4.J(i9, jK3);
                        iV2 += iK;
                    }
                    break;
                case 17:
                    if ((i7 & i) != 0) {
                        iK = e4.x(i9, (e6) unsafe2.getObject(t, j2), n(i8));
                        iV2 += iK;
                    }
                    break;
                case 18:
                case 23:
                case 32:
                    iK = u6.K(i9, (List) unsafe2.getObject(t, j2));
                    iV2 += iK;
                    break;
                case 19:
                case 24:
                case 31:
                    iK = u6.H(i9, (List) unsafe2.getObject(t, j2));
                    iV2 += iK;
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 20 */:
                    iK = u6.k(i9, (List) unsafe2.getObject(t, j2));
                    iV2 += iK;
                    break;
                case 21:
                    iK = u6.r(i9, (List) unsafe2.getObject(t, j2));
                    iV2 += iK;
                    break;
                case 22:
                    iK = u6.y(i9, (List) unsafe2.getObject(t, j2));
                    iV2 += iK;
                    break;
                case 25:
                    List list2 = (List) unsafe2.getObject(t, j2);
                    Class<?> cls3 = u6.f9199a;
                    int size2 = list2.size();
                    iV2 += size2 == 0 ? 0 : e4.v(i9) * size2;
                    break;
                case 26:
                    iK = u6.b(i9, (List) unsafe2.getObject(t, j2));
                    iV2 += iK;
                    break;
                case 27:
                    iK = u6.c(i9, (List) unsafe2.getObject(t, j2), n(i8));
                    iV2 += iK;
                    break;
                case 28:
                    iK = u6.l(i9, (List) unsafe2.getObject(t, j2));
                    iV2 += iK;
                    break;
                case 29:
                    iK = u6.B(i9, (List) unsafe2.getObject(t, j2));
                    iV2 += iK;
                    break;
                case 30:
                    iK = u6.v(i9, (List) unsafe2.getObject(t, j2));
                    iV2 += iK;
                    break;
                case 33:
                    iK = u6.E(i9, (List) unsafe2.getObject(t, j2));
                    iV2 += iK;
                    break;
                case 34:
                    iK = u6.s(i9, (List) unsafe2.getObject(t, j2));
                    iV2 += iK;
                    break;
                case 35:
                    iL = u6.L((List) unsafe2.getObject(t, j2));
                    if (iL > 0) {
                        iV2 += e4.L(iL) + e4.D(i9) + iL;
                    }
                    break;
                case 36:
                    iL = u6.I((List) unsafe2.getObject(t, j2));
                    if (iL > 0) {
                        iV2 += e4.L(iL) + e4.D(i9) + iL;
                    }
                    break;
                case 37:
                    iL = u6.d((List) unsafe2.getObject(t, j2));
                    if (iL > 0) {
                        iV2 += e4.L(iL) + e4.D(i9) + iL;
                    }
                    break;
                case 38:
                    iL = u6.n((List) unsafe2.getObject(t, j2));
                    if (iL > 0) {
                        iV2 += e4.L(iL) + e4.D(i9) + iL;
                    }
                    break;
                case 39:
                    iL = u6.z((List) unsafe2.getObject(t, j2));
                    if (iL > 0) {
                        iV2 += e4.L(iL) + e4.D(i9) + iL;
                    }
                    break;
                case 40:
                    iL = u6.L((List) unsafe2.getObject(t, j2));
                    if (iL > 0) {
                        iV2 += e4.L(iL) + e4.D(i9) + iL;
                    }
                    break;
                case 41:
                    iL = u6.I((List) unsafe2.getObject(t, j2));
                    if (iL > 0) {
                        iV2 += e4.L(iL) + e4.D(i9) + iL;
                    }
                    break;
                case 42:
                    List list3 = (List) unsafe2.getObject(t, j2);
                    Class<?> cls4 = u6.f9199a;
                    iL = list3.size();
                    if (iL > 0) {
                        iV2 += e4.L(iL) + e4.D(i9) + iL;
                    }
                    break;
                case 43:
                    iL = u6.C((List) unsafe2.getObject(t, j2));
                    if (iL > 0) {
                        iV2 += e4.L(iL) + e4.D(i9) + iL;
                    }
                    break;
                case 44:
                    iL = u6.w((List) unsafe2.getObject(t, j2));
                    if (iL > 0) {
                        iV2 += e4.L(iL) + e4.D(i9) + iL;
                    }
                    break;
                case 45:
                    iL = u6.I((List) unsafe2.getObject(t, j2));
                    if (iL > 0) {
                        iV2 += e4.L(iL) + e4.D(i9) + iL;
                    }
                    break;
                case 46:
                    iL = u6.L((List) unsafe2.getObject(t, j2));
                    if (iL > 0) {
                        iV2 += e4.L(iL) + e4.D(i9) + iL;
                    }
                    break;
                case 47:
                    iL = u6.F((List) unsafe2.getObject(t, j2));
                    if (iL > 0) {
                        iV2 += e4.L(iL) + e4.D(i9) + iL;
                    }
                    break;
                case 48:
                    iL = u6.t((List) unsafe2.getObject(t, j2));
                    if (iL > 0) {
                        iV2 += e4.L(iL) + e4.D(i9) + iL;
                    }
                    break;
                case 49:
                    iK = u6.m(i9, (List) unsafe2.getObject(t, j2), n(i8));
                    iV2 += iK;
                    break;
                case 50:
                    iK = this.o.h(i9, unsafe2.getObject(t, j2), z(i8));
                    iV2 += iK;
                    break;
                case 51:
                    if (v(t, i9, i8)) {
                        iK = e4.u(i9);
                        iV2 += iK;
                    }
                    break;
                case 52:
                    if (v(t, i9, i8)) {
                        iK = e4.n(i9);
                        iV2 += iK;
                    }
                    break;
                case 53:
                    if (v(t, i9, i8)) {
                        jK = K(t, j2);
                        iK = e4.B(i9, jK);
                        iV2 += iK;
                    }
                    break;
                case 54:
                    if (v(t, i9, i8)) {
                        jK2 = K(t, j2);
                        iK = e4.E(i9, jK2);
                        iV2 += iK;
                    }
                    break;
                case 55:
                    if (v(t, i9, i8)) {
                        I = I(t, j2);
                        iK = e4.I(i9, I);
                        iV2 += iK;
                    }
                    break;
                case 56:
                    if (v(t, i9, i8)) {
                        iK = e4.N(i9);
                        iV2 += iK;
                    }
                    break;
                case 57:
                    if (v(t, i9, i8)) {
                        iK = e4.S(i9);
                        iV2 += iK;
                    }
                    break;
                case 58:
                    if (v(t, i9, i8)) {
                        iK = e4.v(i9);
                        iV2 += iK;
                    }
                    break;
                case 59:
                    if (v(t, i9, i8)) {
                        object = unsafe2.getObject(t, j2);
                        if (object instanceof t3) {
                            iK = e4.w(i9, (t3) object);
                        } else {
                            iK = e4.o(i9, (String) object);
                        }
                        iV2 += iK;
                    }
                    break;
                case 60:
                    if (v(t, i9, i8)) {
                        iK = u6.a(i9, unsafe2.getObject(t, j2), n(i8));
                        iV2 += iK;
                    }
                    break;
                case 61:
                    if (v(t, i9, i8)) {
                        object = unsafe2.getObject(t, j2);
                        iK = e4.w(i9, (t3) object);
                        iV2 += iK;
                    }
                    break;
                case 62:
                    if (v(t, i9, i8)) {
                        I2 = I(t, j2);
                        iK = e4.M(i9, I2);
                        iV2 += iK;
                    }
                    break;
                case 63:
                    if (v(t, i9, i8)) {
                        I3 = I(t, j2);
                        iK = e4.U(i9, I3);
                        iV2 += iK;
                    }
                    break;
                case 64:
                    if (v(t, i9, i8)) {
                        iK = e4.T(i9);
                        iV2 += iK;
                    }
                    break;
                case 65:
                    if (v(t, i9, i8)) {
                        iK = e4.Q(i9);
                        iV2 += iK;
                    }
                    break;
                case 66:
                    if (v(t, i9, i8)) {
                        I4 = I(t, j2);
                        iK = e4.P(i9, I4);
                        iV2 += iK;
                    }
                    break;
                case 67:
                    if (v(t, i9, i8)) {
                        jK3 = K(t, j2);
                        iK = e4.J(i9, jK3);
                        iV2 += iK;
                    }
                    break;
                case 68:
                    if (v(t, i9, i8)) {
                        iK = e4.x(i9, (e6) unsafe2.getObject(t, j2), n(i8));
                        iV2 += iK;
                    }
                    break;
            }
        }
        f7<?, ?> f7Var2 = this.m;
        int iJ = f7Var2.j(f7Var2.e(t)) + iV2;
        if (!this.f) {
            return iJ;
        }
        n4<T> n4VarB = this.n.b(t);
        int iA = 0;
        for (int i13 = 0; i13 < n4VarB.f9078a.e(); i13++) {
            Map.Entry entryD = n4VarB.f9078a.d(i13);
            iA += n4.a((p4) entryD.getKey(), entryD.getValue());
        }
        for (Map.Entry entry : n4VarB.f9078a.g()) {
            iA += n4.a((p4) entry.getKey(), entry.getValue());
        }
        return iJ + iA;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d8 A[LOOP:1: B:47:0x00c6->B:52:0x00d8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.d.s6
    public final boolean c(T t) {
        int i;
        int i2;
        List list;
        s6 s6VarN;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            boolean z = true;
            if (i6 >= this.i) {
                return !this.f || this.n.b(t).m();
            }
            int i7 = this.h[i6];
            int i8 = this.f8978a[i7];
            int iH = H(i7);
            int i9 = this.f8978a[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = q.getInt(t, i10);
                }
                i2 = i5;
                i = i10;
            } else {
                i = i4;
                i2 = i5;
            }
            if (((268435456 & iH) != 0) && !w(t, i7, i, i2, i11)) {
                return false;
            }
            int i12 = (267386880 & iH) >>> 20;
            if (i12 == 9 || i12 == 17) {
                if (w(t, i7, i, i2, i11) && !n(i7).c(l7.r(t, iH & 1048575))) {
                    return false;
                }
            } else if (i12 == 27) {
                list = (List) l7.r(t, iH & 1048575);
                if (!list.isEmpty()) {
                    s6VarN = n(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!s6VarN.c(list.get(i3))) {
                            z = false;
                            break;
                        }
                    }
                }
                if (!z) {
                    return false;
                }
            } else if (i12 == 60 || i12 == 68) {
                if (v(t, i8, i7) && !n(i7).c(l7.r(t, iH & 1048575))) {
                    return false;
                }
            } else if (i12 == 49) {
                list = (List) l7.r(t, iH & 1048575);
                if (!list.isEmpty()) {
                    s6VarN = n(i7);
                    while (i3 < list.size()) {
                        if (!s6VarN.c(list.get(i3))) {
                            z = false;
                            break;
                        }
                    }
                }
                if (!z) {
                    return false;
                }
            } else if (i12 == 50 && !this.o.b(l7.r(t, iH & 1048575)).isEmpty()) {
                this.o.g(z(i7));
                throw null;
            }
            i6++;
            i4 = i;
            i5 = i2;
        }
    }

    @Override // c.d.b.a.e.d.s6
    public final void d(T t) {
        int i;
        int i2 = this.i;
        while (true) {
            i = this.j;
            if (i2 >= i) {
                break;
            }
            long jH = H(this.h[i2]) & 1048575;
            Object objR = l7.r(t, jH);
            if (objR != null) {
                l7.f(t, jH, this.o.c(objR));
            }
            i2++;
        }
        int length = this.h.length;
        while (i < length) {
            this.l.b(t, this.h[i]);
            i++;
        }
        this.m.h(t);
        if (this.f) {
            this.n.g(t);
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x037f  */
    /* JADX WARN: Code duplicated, block: B:139:0x0417  */
    /* JADX WARN: Code duplicated, block: B:142:0x042f  */
    /* JADX WARN: Code duplicated, block: B:145:0x0447  */
    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    @Override // c.d.b.a.e.d.s6
    public final void e(T t, x7 x7Var) {
        Iterator itL;
        Map.Entry<?, ?> entry;
        double dQ;
        float fN;
        long jI;
        long jI2;
        int iB;
        long jI3;
        int iB2;
        boolean zM;
        int iB3;
        int iB4;
        int iB5;
        long jI4;
        int iB6;
        long jI5;
        Objects.requireNonNull(x7Var);
        if (!this.g) {
            C(t, x7Var);
            return;
        }
        if (this.f) {
            n4<T> n4VarB = this.n.b(t);
            if (n4VarB.f9078a.isEmpty()) {
                itL = null;
                entry = null;
            } else {
                itL = n4VarB.l();
                entry = (Map.Entry) itL.next();
            }
        } else {
            itL = null;
            entry = null;
        }
        int length = this.f8978a.length;
        for (int i = 0; i < length; i += 3) {
            int iH = H(i);
            int i2 = this.f8978a[i];
            while (entry != null && this.n.a(entry) <= i2) {
                this.n.d(x7Var, entry);
                entry = itL.hasNext() ? (Map.Entry) itL.next() : null;
            }
            switch ((267386880 & iH) >>> 20) {
                case 0:
                    if (u(t, i)) {
                        dQ = l7.q(t, iH & 1048575);
                        ((g4) x7Var).a(i2, dQ);
                    }
                    break;
                case 1:
                    if (u(t, i)) {
                        fN = l7.n(t, iH & 1048575);
                        ((g4) x7Var).b(i2, fN);
                    }
                    break;
                case 2:
                    if (u(t, i)) {
                        jI = l7.i(t, iH & 1048575);
                        ((g4) x7Var).f8973a.g(i2, jI);
                    }
                    break;
                case 3:
                    if (u(t, i)) {
                        jI2 = l7.i(t, iH & 1048575);
                        ((g4) x7Var).f8973a.g(i2, jI2);
                    }
                    break;
                case 4:
                    if (u(t, i)) {
                        iB = l7.b(t, iH & 1048575);
                        ((g4) x7Var).f8973a.s(i2, iB);
                    }
                    break;
                case 5:
                    if (u(t, i)) {
                        jI3 = l7.i(t, iH & 1048575);
                        ((g4) x7Var).f8973a.z(i2, jI3);
                    }
                    break;
                case 6:
                    if (u(t, i)) {
                        iB2 = l7.b(t, iH & 1048575);
                        ((g4) x7Var).f8973a.G(i2, iB2);
                    }
                    break;
                case 7:
                    if (u(t, i)) {
                        zM = l7.m(t, iH & 1048575);
                        ((g4) x7Var).f8973a.l(i2, zM);
                    }
                    break;
                case 8:
                    if (u(t, i)) {
                        q(i2, l7.r(t, iH & 1048575), x7Var);
                    }
                    break;
                case 9:
                    if (u(t, i)) {
                        ((g4) x7Var).d(i2, l7.r(t, iH & 1048575), n(i));
                    }
                    break;
                case 10:
                    if (u(t, i)) {
                        ((g4) x7Var).f8973a.h(i2, (t3) l7.r(t, iH & 1048575));
                    }
                    break;
                case 11:
                    if (u(t, i)) {
                        iB3 = l7.b(t, iH & 1048575);
                        ((g4) x7Var).f8973a.y(i2, iB3);
                    }
                    break;
                case 12:
                    if (u(t, i)) {
                        iB4 = l7.b(t, iH & 1048575);
                        ((g4) x7Var).f8973a.s(i2, iB4);
                    }
                    break;
                case 13:
                    if (u(t, i)) {
                        iB5 = l7.b(t, iH & 1048575);
                        ((g4) x7Var).f8973a.G(i2, iB5);
                    }
                    break;
                case 14:
                    if (u(t, i)) {
                        jI4 = l7.i(t, iH & 1048575);
                        ((g4) x7Var).f8973a.z(i2, jI4);
                    }
                    break;
                case 15:
                    if (u(t, i)) {
                        iB6 = l7.b(t, iH & 1048575);
                        ((g4) x7Var).g(i2, iB6);
                    }
                    break;
                case 16:
                    if (u(t, i)) {
                        jI5 = l7.i(t, iH & 1048575);
                        ((g4) x7Var).f(i2, jI5);
                    }
                    break;
                case 17:
                    if (u(t, i)) {
                        ((g4) x7Var).e(i2, l7.r(t, iH & 1048575), n(i));
                    }
                    break;
                case 18:
                    u6.h(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, false);
                    break;
                case 19:
                    u6.q(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, false);
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 20 */:
                    u6.u(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, false);
                    break;
                case 21:
                    u6.x(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, false);
                    break;
                case 22:
                    u6.J(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, false);
                    break;
                case 23:
                    u6.D(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, false);
                    break;
                case 24:
                    u6.O(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, false);
                    break;
                case 25:
                    u6.R(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, false);
                    break;
                case 26:
                    u6.f(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var);
                    break;
                case 27:
                    u6.g(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, n(i));
                    break;
                case 28:
                    u6.o(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var);
                    break;
                case 29:
                    u6.M(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, false);
                    break;
                case 30:
                    u6.Q(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, false);
                    break;
                case 31:
                    u6.P(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, false);
                    break;
                case 32:
                    u6.G(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, false);
                    break;
                case 33:
                    u6.N(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, false);
                    break;
                case 34:
                    u6.A(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, false);
                    break;
                case 35:
                    u6.h(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, true);
                    break;
                case 36:
                    u6.q(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, true);
                    break;
                case 37:
                    u6.u(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, true);
                    break;
                case 38:
                    u6.x(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, true);
                    break;
                case 39:
                    u6.J(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, true);
                    break;
                case 40:
                    u6.D(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, true);
                    break;
                case 41:
                    u6.O(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, true);
                    break;
                case 42:
                    u6.R(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, true);
                    break;
                case 43:
                    u6.M(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, true);
                    break;
                case 44:
                    u6.Q(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, true);
                    break;
                case 45:
                    u6.P(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, true);
                    break;
                case 46:
                    u6.G(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, true);
                    break;
                case 47:
                    u6.N(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, true);
                    break;
                case 48:
                    u6.A(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, true);
                    break;
                case 49:
                    u6.p(this.f8978a[i], (List) l7.r(t, iH & 1048575), x7Var, n(i));
                    break;
                case 50:
                    s(x7Var, i2, l7.r(t, iH & 1048575), i);
                    break;
                case 51:
                    if (v(t, i2, i)) {
                        dQ = x(t, iH & 1048575);
                        ((g4) x7Var).a(i2, dQ);
                    }
                    break;
                case 52:
                    if (v(t, i2, i)) {
                        fN = E(t, iH & 1048575);
                        ((g4) x7Var).b(i2, fN);
                    }
                    break;
                case 53:
                    if (v(t, i2, i)) {
                        jI = K(t, iH & 1048575);
                        ((g4) x7Var).f8973a.g(i2, jI);
                    }
                    break;
                case 54:
                    if (v(t, i2, i)) {
                        jI2 = K(t, iH & 1048575);
                        ((g4) x7Var).f8973a.g(i2, jI2);
                    }
                    break;
                case 55:
                    if (v(t, i2, i)) {
                        iB = I(t, iH & 1048575);
                        ((g4) x7Var).f8973a.s(i2, iB);
                    }
                    break;
                case 56:
                    if (v(t, i2, i)) {
                        jI3 = K(t, iH & 1048575);
                        ((g4) x7Var).f8973a.z(i2, jI3);
                    }
                    break;
                case 57:
                    if (v(t, i2, i)) {
                        iB2 = I(t, iH & 1048575);
                        ((g4) x7Var).f8973a.G(i2, iB2);
                    }
                    break;
                case 58:
                    if (v(t, i2, i)) {
                        zM = M(t, iH & 1048575);
                        ((g4) x7Var).f8973a.l(i2, zM);
                    }
                    break;
                case 59:
                    if (v(t, i2, i)) {
                        q(i2, l7.r(t, iH & 1048575), x7Var);
                    }
                    break;
                case 60:
                    if (v(t, i2, i)) {
                        ((g4) x7Var).d(i2, l7.r(t, iH & 1048575), n(i));
                    }
                    break;
                case 61:
                    if (v(t, i2, i)) {
                        ((g4) x7Var).f8973a.h(i2, (t3) l7.r(t, iH & 1048575));
                    }
                    break;
                case 62:
                    if (v(t, i2, i)) {
                        iB3 = I(t, iH & 1048575);
                        ((g4) x7Var).f8973a.y(i2, iB3);
                    }
                    break;
                case 63:
                    if (v(t, i2, i)) {
                        iB4 = I(t, iH & 1048575);
                        ((g4) x7Var).f8973a.s(i2, iB4);
                    }
                    break;
                case 64:
                    if (v(t, i2, i)) {
                        iB5 = I(t, iH & 1048575);
                        ((g4) x7Var).f8973a.G(i2, iB5);
                    }
                    break;
                case 65:
                    if (v(t, i2, i)) {
                        jI4 = K(t, iH & 1048575);
                        ((g4) x7Var).f8973a.z(i2, jI4);
                    }
                    break;
                case 66:
                    if (v(t, i2, i)) {
                        iB6 = I(t, iH & 1048575);
                        ((g4) x7Var).g(i2, iB6);
                    }
                    break;
                case 67:
                    if (v(t, i2, i)) {
                        jI5 = K(t, iH & 1048575);
                        ((g4) x7Var).f(i2, jI5);
                    }
                    break;
                case 68:
                    if (v(t, i2, i)) {
                        ((g4) x7Var).e(i2, l7.r(t, iH & 1048575), n(i));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.n.d(x7Var, entry);
            entry = itL.hasNext() ? (Map.Entry) itL.next() : null;
        }
        r(this.m, t, x7Var);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01b3  */
    @Override // c.d.b.a.e.d.s6
    public final boolean f(T t, T t2) {
        int length = this.f8978a.length;
        int i = 0;
        while (true) {
            boolean zJ = true;
            if (i >= length) {
                if (!this.m.e(t).equals(this.m.e(t2))) {
                    return false;
                }
                if (this.f) {
                    return this.n.b(t).equals(this.n.b(t2));
                }
                return true;
            }
            int iH = H(i);
            long j = iH & 1048575;
            switch ((iH & 267386880) >>> 20) {
                case 0:
                    if (!G(t, t2, i) || Double.doubleToLongBits(l7.q(t, j)) != Double.doubleToLongBits(l7.q(t2, j))) {
                        zJ = false;
                    }
                    break;
                case 1:
                    if (!G(t, t2, i) || Float.floatToIntBits(l7.n(t, j)) != Float.floatToIntBits(l7.n(t2, j))) {
                        zJ = false;
                    }
                    break;
                case 2:
                    if (!G(t, t2, i) || l7.i(t, j) != l7.i(t2, j)) {
                        zJ = false;
                    }
                    break;
                case 3:
                    if (!G(t, t2, i) || l7.i(t, j) != l7.i(t2, j)) {
                        zJ = false;
                    }
                    break;
                case 4:
                    if (!G(t, t2, i) || l7.b(t, j) != l7.b(t2, j)) {
                        zJ = false;
                    }
                    break;
                case 5:
                    if (!G(t, t2, i) || l7.i(t, j) != l7.i(t2, j)) {
                        zJ = false;
                    }
                    break;
                case 6:
                    if (!G(t, t2, i) || l7.b(t, j) != l7.b(t2, j)) {
                        zJ = false;
                    }
                    break;
                case 7:
                    if (!G(t, t2, i) || l7.m(t, j) != l7.m(t2, j)) {
                        zJ = false;
                    }
                    break;
                case 8:
                    if (!G(t, t2, i) || !u6.j(l7.r(t, j), l7.r(t2, j))) {
                        zJ = false;
                    }
                    break;
                case 9:
                    if (!G(t, t2, i) || !u6.j(l7.r(t, j), l7.r(t2, j))) {
                        zJ = false;
                    }
                    break;
                case 10:
                    if (!G(t, t2, i) || !u6.j(l7.r(t, j), l7.r(t2, j))) {
                        zJ = false;
                    }
                    break;
                case 11:
                    if (!G(t, t2, i) || l7.b(t, j) != l7.b(t2, j)) {
                        zJ = false;
                    }
                    break;
                case 12:
                    if (!G(t, t2, i) || l7.b(t, j) != l7.b(t2, j)) {
                        zJ = false;
                    }
                    break;
                case 13:
                    if (!G(t, t2, i) || l7.b(t, j) != l7.b(t2, j)) {
                        zJ = false;
                    }
                    break;
                case 14:
                    if (!G(t, t2, i) || l7.i(t, j) != l7.i(t2, j)) {
                        zJ = false;
                    }
                    break;
                case 15:
                    if (!G(t, t2, i) || l7.b(t, j) != l7.b(t2, j)) {
                        zJ = false;
                    }
                    break;
                case 16:
                    if (!G(t, t2, i) || l7.i(t, j) != l7.i(t2, j)) {
                        zJ = false;
                    }
                    break;
                case 17:
                    if (!G(t, t2, i) || !u6.j(l7.r(t, j), l7.r(t2, j))) {
                        zJ = false;
                    }
                    break;
                case 18:
                case 19:
                case ModuleDescriptor.MODULE_VERSION /* 20 */:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                case 50:
                    zJ = u6.j(l7.r(t, j), l7.r(t2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long J = J(i) & 1048575;
                    if (l7.b(t, J) != l7.b(t2, J) || !u6.j(l7.r(t, j), l7.r(t2, j))) {
                        zJ = false;
                    }
                    break;
            }
            if (!zJ) {
                return false;
            }
            i += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0032  */
    /* JADX WARN: Code duplicated, block: B:41:0x0098  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00db  */
    @Override // c.d.b.a.e.d.s6
    public final void g(T t, T t2) {
        Objects.requireNonNull(t2);
        for (int i = 0; i < this.f8978a.length; i += 3) {
            int iH = H(i);
            long j = 1048575 & iH;
            int i2 = this.f8978a[i];
            switch ((iH & 267386880) >>> 20) {
                case 0:
                    if (u(t2, i)) {
                        l7.d(t, j, l7.q(t2, j));
                        A(t, i);
                    }
                    break;
                case 1:
                    if (u(t2, i)) {
                        l7.f9053e.d(t, j, l7.n(t2, j));
                        A(t, i);
                    }
                    break;
                case 2:
                    if (u(t2, i)) {
                        l7.e(t, j, l7.i(t2, j));
                        A(t, i);
                    }
                    break;
                case 3:
                    if (u(t2, i)) {
                        l7.e(t, j, l7.i(t2, j));
                        A(t, i);
                    }
                    break;
                case 4:
                    if (u(t2, i)) {
                        l7.f9053e.e(t, j, l7.b(t2, j));
                        A(t, i);
                    }
                    break;
                case 5:
                    if (u(t2, i)) {
                        l7.e(t, j, l7.i(t2, j));
                        A(t, i);
                    }
                    break;
                case 6:
                    if (u(t2, i)) {
                        l7.f9053e.e(t, j, l7.b(t2, j));
                        A(t, i);
                    }
                    break;
                case 7:
                    if (u(t2, i)) {
                        l7.f9053e.g(t, j, l7.m(t2, j));
                        A(t, i);
                    }
                    break;
                case 8:
                    if (u(t2, i)) {
                        l7.f(t, j, l7.r(t2, j));
                        A(t, i);
                    }
                    break;
                case 9:
                case 17:
                    t(t, t2, i);
                    break;
                case 10:
                    if (u(t2, i)) {
                        l7.f(t, j, l7.r(t2, j));
                        A(t, i);
                    }
                    break;
                case 11:
                    if (u(t2, i)) {
                        l7.f9053e.e(t, j, l7.b(t2, j));
                        A(t, i);
                    }
                    break;
                case 12:
                    if (u(t2, i)) {
                        l7.f9053e.e(t, j, l7.b(t2, j));
                        A(t, i);
                    }
                    break;
                case 13:
                    if (u(t2, i)) {
                        l7.f9053e.e(t, j, l7.b(t2, j));
                        A(t, i);
                    }
                    break;
                case 14:
                    if (u(t2, i)) {
                        l7.e(t, j, l7.i(t2, j));
                        A(t, i);
                    }
                    break;
                case 15:
                    if (u(t2, i)) {
                        l7.f9053e.e(t, j, l7.b(t2, j));
                        A(t, i);
                    }
                    break;
                case 16:
                    if (u(t2, i)) {
                        l7.e(t, j, l7.i(t2, j));
                        A(t, i);
                    }
                    break;
                case 18:
                case 19:
                case ModuleDescriptor.MODULE_VERSION /* 20 */:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.l.a(t, t2, j);
                    break;
                case 50:
                    x5 x5Var = this.o;
                    Class<?> cls = u6.f9199a;
                    l7.f(t, j, x5Var.f(l7.r(t, j), l7.r(t2, j)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (v(t2, i2, i)) {
                        l7.f(t, j, l7.r(t2, j));
                        B(t, i2, i);
                    }
                    break;
                case 60:
                case 68:
                    D(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (v(t2, i2, i)) {
                        l7.f(t, j, l7.r(t2, j));
                        B(t, i2, i);
                    }
                    break;
            }
        }
        f7<?, ?> f7Var = this.m;
        Class<?> cls2 = u6.f9199a;
        f7Var.d(t, f7Var.g(f7Var.e(t), f7Var.e(t2)));
        if (this.f) {
            u6.i(this.n, t, t2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:129:0x0343 A[PHI: r0 r15 r18 r21 r27 r28
      0x0343: PHI (r0v16 int) = (r0v13 int), (r0v19 int) binds: [B:128:0x0341, B:119:0x02f4] A[DONT_GENERATE, DONT_INLINE]
      0x0343: PHI (r15v8 int) = (r15v7 int), (r15v12 int) binds: [B:128:0x0341, B:119:0x02f4] A[DONT_GENERATE, DONT_INLINE]
      0x0343: PHI (r18v4 int) = (r18v3 int), (r18v6 int) binds: [B:128:0x0341, B:119:0x02f4] A[DONT_GENERATE, DONT_INLINE]
      0x0343: PHI (r21v3 int) = (r21v2 int), (r21v5 int) binds: [B:128:0x0341, B:119:0x02f4] A[DONT_GENERATE, DONT_INLINE]
      0x0343: PHI (r27v5 sun.misc.Unsafe) = (r27v4 sun.misc.Unsafe), (r27v7 sun.misc.Unsafe) binds: [B:128:0x0341, B:119:0x02f4] A[DONT_GENERATE, DONT_INLINE]
      0x0343: PHI (r28v4 int) = (r28v3 int), (r28v6 int) binds: [B:128:0x0341, B:119:0x02f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:132:0x035c A[PHI: r0 r15 r18 r21 r27 r28
      0x035c: PHI (r0v17 int) = (r0v13 int), (r0v19 int) binds: [B:128:0x0341, B:119:0x02f4] A[DONT_GENERATE, DONT_INLINE]
      0x035c: PHI (r15v9 int) = (r15v7 int), (r15v12 int) binds: [B:128:0x0341, B:119:0x02f4] A[DONT_GENERATE, DONT_INLINE]
      0x035c: PHI (r18v5 int) = (r18v3 int), (r18v6 int) binds: [B:128:0x0341, B:119:0x02f4] A[DONT_GENERATE, DONT_INLINE]
      0x035c: PHI (r21v4 int) = (r21v2 int), (r21v5 int) binds: [B:128:0x0341, B:119:0x02f4] A[DONT_GENERATE, DONT_INLINE]
      0x035c: PHI (r27v6 sun.misc.Unsafe) = (r27v4 sun.misc.Unsafe), (r27v7 sun.misc.Unsafe) binds: [B:128:0x0341, B:119:0x02f4] A[DONT_GENERATE, DONT_INLINE]
      0x035c: PHI (r28v5 int) = (r28v3 int), (r28v6 int) binds: [B:128:0x0341, B:119:0x02f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x0053  */
    /* JADX WARN: Failed to find 'out' block for switch in B:37:0x00a3. Please report as an issue. */
    @Override // c.d.b.a.e.d.s6
    public final void h(T t, byte[] bArr, int i, int i2, s3 s3Var) throws e5 {
        int i3;
        int iF;
        int iY;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Unsafe unsafe;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int iL1;
        int iB;
        int iO0;
        int i20;
        int i21;
        int i22;
        int i23;
        int iN;
        int iO1;
        int i24;
        int i25;
        int i26;
        g6<T> g6Var = this;
        T t2 = t;
        byte[] bArr2 = bArr;
        int i27 = i2;
        s3 s3Var2 = s3Var;
        if (!g6Var.g) {
            l(t, bArr, i, i2, 0, s3Var);
            return;
        }
        Unsafe unsafe2 = q;
        int i28 = -1;
        int i29 = 0;
        int i30 = 1048575;
        int iE = i;
        int i31 = 1048575;
        int i32 = 0;
        int i33 = 0;
        int i34 = -1;
        while (iE < i27) {
            int i35 = iE + 1;
            byte b2 = bArr2[iE];
            if (b2 < 0) {
                iF = wh1.f(b2, bArr2, i35, s3Var2);
                i3 = s3Var2.f9162a;
            } else {
                i3 = b2;
                iF = i35;
            }
            int i36 = i3 >>> 3;
            int i37 = i3 & 7;
            if (i36 > i34) {
                int i38 = i32 / 3;
                if (i36 < g6Var.f8980c || i36 > g6Var.f8981d) {
                    i4 = i28;
                } else {
                    iY = g6Var.y(i36, i38);
                    i4 = iY;
                }
            } else if (i36 < g6Var.f8980c || i36 > g6Var.f8981d) {
                i4 = i28;
            } else {
                iY = g6Var.y(i36, i29);
                i4 = iY;
            }
            if (i4 == i28) {
                i5 = i36;
                i6 = iF;
                i7 = i31;
                i8 = i29;
                unsafe = unsafe2;
                i9 = i28;
            } else {
                int[] iArr = g6Var.f8978a;
                int i39 = iArr[i4 + 1];
                int i40 = (i39 & 267386880) >>> 20;
                long j = i39 & i30;
                if (i40 <= 17) {
                    int i41 = iArr[i4 + 2];
                    int i42 = 1 << (i41 >>> 20);
                    i10 = 1048575;
                    int i43 = i41 & 1048575;
                    int i44 = iF;
                    if (i43 != i31) {
                        if (i31 != 1048575) {
                            unsafe2.putInt(t2, i31, i33);
                            i10 = 1048575;
                        }
                        if (i43 != i10) {
                            i33 = unsafe2.getInt(t2, i43);
                        }
                        i16 = i33;
                        i17 = i43;
                    } else {
                        i16 = i33;
                        i17 = i31;
                    }
                    switch (i40) {
                        case 0:
                            i2 = i2;
                            i21 = i4;
                            i10 = i10;
                            i20 = i44;
                            i5 = i36;
                            if (i37 != 1) {
                                i6 = i20;
                                i29 = i21;
                                i7 = i17;
                                unsafe = unsafe2;
                                i33 = i16;
                                i8 = 0;
                                i9 = -1;
                            } else {
                                l7.d(t2, j, Double.longBitsToDouble(wh1.G0(bArr2, i20)));
                                iE = i20 + 8;
                                i22 = i16 | i42;
                                i32 = i21;
                                i31 = i17;
                                i27 = i2;
                                i30 = i10;
                                i29 = 0;
                                i28 = -1;
                                i33 = i22;
                                i34 = i5;
                            }
                            break;
                        case 1:
                            i2 = i2;
                            i21 = i4;
                            i10 = i10;
                            i23 = i44;
                            i5 = i36;
                            if (i37 != 5) {
                                i20 = i23;
                                i6 = i20;
                                i29 = i21;
                                i7 = i17;
                                unsafe = unsafe2;
                                i33 = i16;
                                i8 = 0;
                                i9 = -1;
                            } else {
                                l7.f9053e.d(t2, j, Float.intBitsToFloat(wh1.l(bArr2, i23)));
                                iN = i23 + 4;
                                iO1 = iN;
                                i24 = i16 | i42;
                                i22 = i24;
                                iE = iO1;
                                i32 = i21;
                                i31 = i17;
                                i27 = i2;
                                i30 = i10;
                                i29 = 0;
                                i28 = -1;
                                i33 = i22;
                                i34 = i5;
                            }
                            break;
                        case 2:
                        case 3:
                            i2 = i2;
                            i21 = i4;
                            i10 = i10;
                            i23 = i44;
                            i5 = i36;
                            if (i37 != 0) {
                                i20 = i23;
                                i6 = i20;
                                i29 = i21;
                                i7 = i17;
                                unsafe = unsafe2;
                                i33 = i16;
                                i8 = 0;
                                i9 = -1;
                            } else {
                                iO1 = wh1.o0(bArr2, i23, s3Var2);
                                unsafe2.putLong(t, j, s3Var2.f9163b);
                                i24 = i16 | i42;
                                i21 = i21;
                                i22 = i24;
                                iE = iO1;
                                i32 = i21;
                                i31 = i17;
                                i27 = i2;
                                i30 = i10;
                                i29 = 0;
                                i28 = -1;
                                i33 = i22;
                                i34 = i5;
                            }
                            break;
                        case 4:
                        case 11:
                            i2 = i2;
                            i21 = i4;
                            i10 = i10;
                            i23 = i44;
                            i5 = i36;
                            if (i37 != 0) {
                                i20 = i23;
                                i6 = i20;
                                i29 = i21;
                                i7 = i17;
                                unsafe = unsafe2;
                                i33 = i16;
                                i8 = 0;
                                i9 = -1;
                            } else {
                                iN = wh1.n(bArr2, i23, s3Var2);
                                unsafe2.putInt(t2, j, s3Var2.f9162a);
                                iO1 = iN;
                                i24 = i16 | i42;
                                i22 = i24;
                                iE = iO1;
                                i32 = i21;
                                i31 = i17;
                                i27 = i2;
                                i30 = i10;
                                i29 = 0;
                                i28 = -1;
                                i33 = i22;
                                i34 = i5;
                            }
                            break;
                        case 5:
                        case 14:
                            i2 = i2;
                            i25 = i4;
                            i10 = i10;
                            i26 = i44;
                            i5 = i36;
                            if (i37 != 1) {
                                i23 = i26;
                                i21 = i25;
                                i20 = i23;
                                i6 = i20;
                                i29 = i21;
                                i7 = i17;
                                unsafe = unsafe2;
                                i33 = i16;
                                i8 = 0;
                                i9 = -1;
                            } else {
                                unsafe2.putLong(t, j, wh1.G0(bArr2, i26));
                                iN = i26 + 8;
                                i21 = i25;
                                iO1 = iN;
                                i24 = i16 | i42;
                                i22 = i24;
                                iE = iO1;
                                i32 = i21;
                                i31 = i17;
                                i27 = i2;
                                i30 = i10;
                                i29 = 0;
                                i28 = -1;
                                i33 = i22;
                                i34 = i5;
                            }
                            break;
                        case 6:
                        case 13:
                            i25 = i4;
                            i26 = i44;
                            i5 = i36;
                            if (i37 != 5) {
                                i23 = i26;
                                i21 = i25;
                                i20 = i23;
                                i6 = i20;
                                i29 = i21;
                                i7 = i17;
                                unsafe = unsafe2;
                                i33 = i16;
                                i8 = 0;
                                i9 = -1;
                            } else {
                                unsafe2.putInt(t2, j, wh1.l(bArr2, i26));
                                iE = i26 + 4;
                                i22 = i16 | i42;
                                i32 = i25;
                                i31 = i17;
                                i27 = i2;
                                i30 = i10;
                                i29 = 0;
                                i28 = -1;
                                i33 = i22;
                                i34 = i5;
                            }
                            break;
                        case 7:
                            i25 = i4;
                            i26 = i44;
                            i5 = i36;
                            if (i37 != 0) {
                                i23 = i26;
                                i21 = i25;
                                i20 = i23;
                                i6 = i20;
                                i29 = i21;
                                i7 = i17;
                                unsafe = unsafe2;
                                i33 = i16;
                                i8 = 0;
                                i9 = -1;
                            } else {
                                iE = wh1.o0(bArr2, i26, s3Var2);
                                l7.f9053e.g(t2, j, s3Var2.f9163b != 0);
                                i22 = i16 | i42;
                                i32 = i25;
                                i31 = i17;
                                i27 = i2;
                                i30 = i10;
                                i29 = 0;
                                i28 = -1;
                                i33 = i22;
                                i34 = i5;
                            }
                            break;
                        case 8:
                            i2 = i2;
                            i18 = i4;
                            i10 = i10;
                            i19 = i44;
                            i5 = i36;
                            if (i37 != 2) {
                                int i45 = i18;
                                i23 = i19;
                                i21 = i45;
                                i20 = i23;
                                i6 = i20;
                                i29 = i21;
                                i7 = i17;
                                unsafe = unsafe2;
                                i33 = i16;
                                i8 = 0;
                                i9 = -1;
                            } else {
                                iN = (i39 & 536870912) == 0 ? wh1.L0(bArr2, i19, s3Var2) : wh1.b1(bArr2, i19, s3Var2);
                                unsafe2.putObject(t2, j, objC);
                                i21 = i18;
                                iO1 = iN;
                                i24 = i16 | i42;
                                i22 = i24;
                                iE = iO1;
                                i32 = i21;
                                i31 = i17;
                                i27 = i2;
                                i30 = i10;
                                i29 = 0;
                                i28 = -1;
                                i33 = i22;
                                i34 = i5;
                            }
                            break;
                        case 9:
                            i18 = i4;
                            i10 = i10;
                            i19 = i44;
                            i5 = i36;
                            if (i37 != 2) {
                                int i46 = i18;
                                i23 = i19;
                                i21 = i46;
                                i20 = i23;
                                i6 = i20;
                                i29 = i21;
                                i7 = i17;
                                unsafe = unsafe2;
                                i33 = i16;
                                i8 = 0;
                                i9 = -1;
                            } else {
                                i2 = i2;
                                iN = wh1.i(g6Var.n(i18), bArr2, i19, i2, s3Var2);
                                Object object = unsafe2.getObject(t2, j);
                                Object objC = object == null ? s3Var2.f9164c : w4.c(object, s3Var2.f9164c);
                                unsafe2.putObject(t2, j, objC);
                                i21 = i18;
                                iO1 = iN;
                                i24 = i16 | i42;
                                i22 = i24;
                                iE = iO1;
                                i32 = i21;
                                i31 = i17;
                                i27 = i2;
                                i30 = i10;
                                i29 = 0;
                                i28 = -1;
                                i33 = i22;
                                i34 = i5;
                            }
                            break;
                        case 10:
                            i18 = i4;
                            i10 = i10;
                            i19 = i44;
                            i5 = i36;
                            if (i37 != 2) {
                                int i47 = i18;
                                i23 = i19;
                                i21 = i47;
                                i20 = i23;
                                i6 = i20;
                                i29 = i21;
                                i7 = i17;
                                unsafe = unsafe2;
                                i33 = i16;
                                i8 = 0;
                                i9 = -1;
                            } else {
                                iL1 = wh1.l1(bArr2, i19, s3Var2);
                                unsafe2.putObject(t2, j, s3Var2.f9164c);
                                iO0 = iL1;
                                int i48 = i16 | i42;
                                i31 = i17;
                                i15 = i18;
                                i33 = i48;
                                iE = iO0;
                                i27 = i2;
                                i34 = i5;
                                i30 = i10;
                                i32 = i15;
                                i29 = 0;
                                i28 = -1;
                            }
                            break;
                        case 12:
                            i18 = i4;
                            i19 = i44;
                            i5 = i36;
                            if (i37 != 0) {
                                int i49 = i18;
                                i23 = i19;
                                i21 = i49;
                                i20 = i23;
                                i6 = i20;
                                i29 = i21;
                                i7 = i17;
                                unsafe = unsafe2;
                                i33 = i16;
                                i8 = 0;
                                i9 = -1;
                            } else {
                                iL1 = wh1.n(bArr2, i19, s3Var2);
                                iB = s3Var2.f9162a;
                                unsafe2.putInt(t2, j, iB);
                                iO0 = iL1;
                                int i410 = i16 | i42;
                                i31 = i17;
                                i15 = i18;
                                i33 = i410;
                                iE = iO0;
                                i27 = i2;
                                i34 = i5;
                                i30 = i10;
                                i32 = i15;
                                i29 = 0;
                                i28 = -1;
                            }
                            break;
                        case 15:
                            i18 = i4;
                            i19 = i44;
                            i5 = i36;
                            if (i37 != 0) {
                                int i411 = i18;
                                i23 = i19;
                                i21 = i411;
                                i20 = i23;
                                i6 = i20;
                                i29 = i21;
                                i7 = i17;
                                unsafe = unsafe2;
                                i33 = i16;
                                i8 = 0;
                                i9 = -1;
                            } else {
                                iL1 = wh1.n(bArr2, i19, s3Var2);
                                iB = c4.b(s3Var2.f9162a);
                                unsafe2.putInt(t2, j, iB);
                                iO0 = iL1;
                                int i412 = i16 | i42;
                                i31 = i17;
                                i15 = i18;
                                i33 = i412;
                                iE = iO0;
                                i27 = i2;
                                i34 = i5;
                                i30 = i10;
                                i32 = i15;
                                i29 = 0;
                                i28 = -1;
                            }
                            break;
                        case 16:
                            if (i37 != 0) {
                                i5 = i36;
                                i20 = i44;
                                i21 = i4;
                                i6 = i20;
                                i29 = i21;
                                i7 = i17;
                                unsafe = unsafe2;
                                i33 = i16;
                                i8 = 0;
                                i9 = -1;
                            } else {
                                iO0 = wh1.o0(bArr2, i44, s3Var2);
                                i5 = i36;
                                i18 = i4;
                                i10 = i10;
                                unsafe2.putLong(t, j, c4.a(s3Var2.f9163b));
                                int i413 = i16 | i42;
                                i31 = i17;
                                i15 = i18;
                                i33 = i413;
                                iE = iO0;
                                i27 = i2;
                                i34 = i5;
                                i30 = i10;
                                i32 = i15;
                                i29 = 0;
                                i28 = -1;
                            }
                            break;
                        default:
                            i21 = i4;
                            i20 = i44;
                            i5 = i36;
                            i6 = i20;
                            i29 = i21;
                            i7 = i17;
                            unsafe = unsafe2;
                            i33 = i16;
                            i8 = 0;
                            i9 = -1;
                            break;
                    }
                } else {
                    i5 = i36;
                    int i50 = iF;
                    i10 = 1048575;
                    int i51 = i4;
                    if (i40 != 27) {
                        i11 = i51;
                        int i52 = i31;
                        if (i40 <= 49) {
                            i13 = i33;
                            i8 = 0;
                            unsafe = unsafe2;
                            i9 = -1;
                            i7 = i52;
                            iE = j(t, bArr, i50, i2, i3, i5, i37, i11, i39, i40, j, s3Var);
                            if (iE == i50) {
                                i14 = iE;
                                i6 = i14;
                                i33 = i13;
                                i29 = i11;
                            } else {
                                i31 = i7;
                                i33 = i13;
                                i32 = i11;
                            }
                        } else {
                            i12 = i50;
                            i13 = i33;
                            unsafe = unsafe2;
                            i7 = i52;
                            i8 = 0;
                            i9 = -1;
                            if (i40 != 50) {
                                iE = i(t, bArr, i12, i2, i3, i5, i37, i39, i40, j, i11, s3Var);
                                if (iE == i12) {
                                    i14 = iE;
                                    i6 = i14;
                                    i33 = i13;
                                    i29 = i11;
                                } else {
                                    i31 = i7;
                                    i33 = i13;
                                    i32 = i11;
                                }
                            } else if (i37 == 2) {
                                k(t, bArr, i12, i2, i11, j, s3Var);
                                throw null;
                            }
                        }
                        g6Var = this;
                        t2 = t;
                        bArr2 = bArr;
                        i27 = i2;
                        s3Var2 = s3Var;
                        i34 = i5;
                        i29 = i8;
                        unsafe2 = unsafe;
                        i28 = i9;
                        i30 = 1048575;
                    } else if (i37 == 2) {
                        b5 b5VarB = (b5) unsafe2.getObject(t2, j);
                        if (!b5VarB.zza()) {
                            int size = b5VarB.size();
                            b5VarB = b5VarB.b(size == 0 ? 10 : size << 1);
                            unsafe2.putObject(t2, j, b5VarB);
                        }
                        i15 = i51;
                        iE = wh1.g(g6Var.n(i51), i3, bArr, i50, i2, b5VarB, s3Var);
                        i33 = i33;
                        i31 = i31;
                        i27 = i2;
                        i34 = i5;
                        i30 = i10;
                        i32 = i15;
                        i29 = 0;
                        i28 = -1;
                    } else {
                        i11 = i51;
                        i12 = i50;
                        i7 = i31;
                        i13 = i33;
                        unsafe = unsafe2;
                        i8 = 0;
                        i9 = -1;
                    }
                    i14 = i12;
                    i6 = i14;
                    i33 = i13;
                    i29 = i11;
                }
            }
            iE = wh1.e(i3, bArr, i6, i2, L(t), s3Var);
            i32 = i29;
            i31 = i7;
            g6Var = this;
            t2 = t;
            bArr2 = bArr;
            i27 = i2;
            s3Var2 = s3Var;
            i34 = i5;
            i29 = i8;
            unsafe2 = unsafe;
            i28 = i9;
            i30 = 1048575;
        }
        int i53 = i31;
        int i54 = i33;
        Unsafe unsafe3 = unsafe2;
        if (i53 != i30) {
            unsafe3.putInt(t, i53, i54);
        }
        if (iE != i2) {
            throw e5.d();
        }
    }

    public final int i(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, s3 s3Var) throws e5 {
        Object objValueOf;
        Object objValueOf2;
        int iO0;
        long jA;
        int iB;
        Object objValueOf3;
        Unsafe unsafe = q;
        long j2 = this.f8978a[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                objValueOf = Double.valueOf(Double.longBitsToDouble(wh1.G0(bArr, i)));
                unsafe.putObject(t, j, objValueOf);
                iO0 = i + 8;
                unsafe.putInt(t, j2, i4);
                return iO0;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                objValueOf2 = Float.valueOf(Float.intBitsToFloat(wh1.l(bArr, i)));
                unsafe.putObject(t, j, objValueOf2);
                iO0 = i + 4;
                unsafe.putInt(t, j2, i4);
                return iO0;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                iO0 = wh1.o0(bArr, i, s3Var);
                jA = s3Var.f9163b;
                objValueOf3 = Long.valueOf(jA);
                unsafe.putObject(t, j, objValueOf3);
                unsafe.putInt(t, j2, i4);
                return iO0;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                iO0 = wh1.n(bArr, i, s3Var);
                iB = s3Var.f9162a;
                objValueOf3 = Integer.valueOf(iB);
                unsafe.putObject(t, j, objValueOf3);
                unsafe.putInt(t, j2, i4);
                return iO0;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                objValueOf = Long.valueOf(wh1.G0(bArr, i));
                unsafe.putObject(t, j, objValueOf);
                iO0 = i + 8;
                unsafe.putInt(t, j2, i4);
                return iO0;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                objValueOf2 = Integer.valueOf(wh1.l(bArr, i));
                unsafe.putObject(t, j, objValueOf2);
                iO0 = i + 4;
                unsafe.putInt(t, j2, i4);
                return iO0;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                iO0 = wh1.o0(bArr, i, s3Var);
                objValueOf3 = Boolean.valueOf(s3Var.f9163b != 0);
                unsafe.putObject(t, j, objValueOf3);
                unsafe.putInt(t, j2, i4);
                return iO0;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                iO0 = wh1.n(bArr, i, s3Var);
                int i9 = s3Var.f9162a;
                if (i9 == 0) {
                    objValueOf3 = "";
                    unsafe.putObject(t, j, objValueOf3);
                } else {
                    if ((i6 & 536870912) != 0 && !m7.b(bArr, iO0, iO0 + i9)) {
                        throw e5.e();
                    }
                    unsafe.putObject(t, j, new String(bArr, iO0, i9, w4.f9221a));
                    iO0 += i9;
                }
                unsafe.putInt(t, j2, i4);
                return iO0;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                iO0 = wh1.i(n(i8), bArr, i, i2, s3Var);
                Object object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                objValueOf3 = s3Var.f9164c;
                if (object != null) {
                    objValueOf3 = w4.c(object, objValueOf3);
                }
                unsafe.putObject(t, j, objValueOf3);
                unsafe.putInt(t, j2, i4);
                return iO0;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                iO0 = wh1.l1(bArr, i, s3Var);
                objValueOf3 = s3Var.f9164c;
                unsafe.putObject(t, j, objValueOf3);
                unsafe.putInt(t, j2, i4);
                return iO0;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iN = wh1.n(bArr, i, s3Var);
                int i10 = s3Var.f9162a;
                a5 a5Var = (a5) this.f8979b[((i8 / 3) << 1) + 1];
                if (a5Var != null && !a5Var.b(i10)) {
                    L(t).a(i3, Long.valueOf(i10));
                    return iN;
                }
                unsafe.putObject(t, j, Integer.valueOf(i10));
                iO0 = iN;
                unsafe.putInt(t, j2, i4);
                return iO0;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                iO0 = wh1.n(bArr, i, s3Var);
                iB = c4.b(s3Var.f9162a);
                objValueOf3 = Integer.valueOf(iB);
                unsafe.putObject(t, j, objValueOf3);
                unsafe.putInt(t, j2, i4);
                return iO0;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                iO0 = wh1.o0(bArr, i, s3Var);
                jA = c4.a(s3Var.f9163b);
                objValueOf3 = Long.valueOf(jA);
                unsafe.putObject(t, j, objValueOf3);
                unsafe.putInt(t, j2, i4);
                return iO0;
            case 68:
                if (i5 != 3) {
                    return i;
                }
                iO0 = wh1.h(n(i8), bArr, i, i2, (i3 & (-8)) | 4, s3Var);
                Object object2 = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                objValueOf3 = s3Var.f9164c;
                if (object2 != null) {
                    objValueOf3 = w4.c(object2, objValueOf3);
                }
                unsafe.putObject(t, j, objValueOf3);
                unsafe.putInt(t, j2, i4);
                return iO0;
            default:
                return i;
        }
    }

    /* JADX WARN: Code duplicated, block: B:179:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:181:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:183:0x02f6 A[LOOP:11: B:177:0x02df->B:183:0x02f6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:308:0x02de A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x01cb -> B:93:0x01ad). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:129:0x023c -> B:121:0x0220). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:151:0x028c -> B:141:0x0268). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:182:0x02f4 -> B:176:0x02de). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final int j(T r19, byte[] r20, int r21, int r22, int r23, int r24, int r25, int r26, long r27, int r29, long r30, c.d.b.a.e.d.s3 r32) throws c.d.b.a.e.d.e5 {
        /*
            Method dump skipped, instruction units count: 1166
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.d.g6.j(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, c.d.b.a.e.d.s3):int");
    }

    public final <K, V> int k(T t, byte[] bArr, int i, int i2, int i3, long j, s3 s3Var) throws e5 {
        Unsafe unsafe = q;
        Object obj = this.f8979b[(i3 / 3) << 1];
        Object object = unsafe.getObject(t, j);
        if (this.o.d(object)) {
            Object objE = this.o.e(obj);
            this.o.f(objE, object);
            unsafe.putObject(t, j, objE);
            object = objE;
        }
        this.o.g(obj);
        this.o.a(object);
        int iN = wh1.n(bArr, i, s3Var);
        int i4 = s3Var.f9162a;
        if (i4 < 0 || i4 > i2 - iN) {
            throw e5.a();
        }
        throw null;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 15201. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int l(T r30, byte[] r31, int r32, int r33, int r34, c.d.b.a.e.d.s3 r35) {
        /*
            Method dump skipped, instruction units count: 1520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.d.g6.l(java.lang.Object, byte[], int, int, int, c.d.b.a.e.d.s3):int");
    }

    public final s6 n(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.f8979b;
        s6 s6Var = (s6) objArr[i2];
        if (s6Var != null) {
            return s6Var;
        }
        s6<T> s6VarA = p6.f9106c.a((Class) objArr[i2 + 1]);
        this.f8979b[i2] = s6VarA;
        return s6VarA;
    }

    public final <K, V> void s(x7 x7Var, int i, Object obj, int i2) {
        if (obj != null) {
            this.o.g(this.f8979b[(i2 / 3) << 1]);
            Map<?, ?> mapB = this.o.b(obj);
            g4 g4Var = (g4) x7Var;
            Objects.requireNonNull(g4Var);
            Iterator<Map.Entry<?, ?>> it = mapB.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry<?, ?> next = it.next();
                g4Var.f8973a.f(i, 2);
                next.getKey();
                next.getValue();
                throw null;
            }
        }
    }

    public final void t(T t, T t2, int i) {
        long j = this.f8978a[i + 1] & 1048575;
        if (u(t2, i)) {
            Object objR = l7.r(t, j);
            Object objR2 = l7.r(t2, j);
            if (objR != null && objR2 != null) {
                l7.f(t, j, w4.c(objR, objR2));
                A(t, i);
            } else if (objR2 != null) {
                l7.f(t, j, objR2);
                A(t, i);
            }
        }
    }

    public final boolean u(T t, int i) {
        int[] iArr = this.f8978a;
        int i2 = iArr[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            return (l7.b(t, j) & (1 << (i2 >>> 20))) != 0;
        }
        int i3 = iArr[i + 1];
        long j2 = i3 & 1048575;
        switch ((i3 & 267386880) >>> 20) {
            case 0:
                return l7.q(t, j2) != 0.0d;
            case 1:
                return l7.n(t, j2) != 0.0f;
            case 2:
                return l7.i(t, j2) != 0;
            case 3:
                return l7.i(t, j2) != 0;
            case 4:
                return l7.b(t, j2) != 0;
            case 5:
                return l7.i(t, j2) != 0;
            case 6:
                return l7.b(t, j2) != 0;
            case 7:
                return l7.m(t, j2);
            case 8:
                Object objR = l7.r(t, j2);
                if (objR instanceof String) {
                    return !((String) objR).isEmpty();
                }
                if (objR instanceof t3) {
                    return !t3.f9176c.equals(objR);
                }
                throw new IllegalArgumentException();
            case 9:
                return l7.r(t, j2) != null;
            case 10:
                return !t3.f9176c.equals(l7.r(t, j2));
            case 11:
                return l7.b(t, j2) != 0;
            case 12:
                return l7.b(t, j2) != 0;
            case 13:
                return l7.b(t, j2) != 0;
            case 14:
                return l7.i(t, j2) != 0;
            case 15:
                return l7.b(t, j2) != 0;
            case 16:
                return l7.i(t, j2) != 0;
            case 17:
                return l7.r(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final boolean v(T t, int i, int i2) {
        return l7.b(t, (long) (this.f8978a[i2 + 2] & 1048575)) == i;
    }

    public final boolean w(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return u(t, i);
        }
        return (i3 & i4) != 0;
    }

    public final int y(int i, int i2) {
        int length = (this.f8978a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.f8978a[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final Object z(int i) {
        return this.f8979b[(i / 3) << 1];
    }

    @Override // c.d.b.a.e.d.s6
    public final T zza() {
        return (T) this.k.a(this.f8982e);
    }
}
