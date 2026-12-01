package c.d.b.a.e.a;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class e62<T> implements r62<T> {
    public static final int[] p = new int[0];
    public static final Unsafe q = q72.t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f4258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f4259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b62 f4262e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final int[] i;
    public final int j;
    public final int k;
    public final q52 l;
    public final f72<?, ?> m;
    public final l42<?> n;
    public final x52 o;

    public e62(int[] iArr, Object[] objArr, int i, int i2, b62 b62Var, boolean z, int[] iArr2, int i3, int i4, g62 g62Var, q52 q52Var, f72 f72Var, l42 l42Var, x52 x52Var) {
        this.f4258a = iArr;
        this.f4259b = objArr;
        this.f4260c = i;
        this.f4261d = i2;
        this.g = b62Var instanceof x42;
        this.h = z;
        this.f = l42Var != null && l42Var.a(b62Var);
        this.i = iArr2;
        this.j = i3;
        this.k = i4;
        this.l = q52Var;
        this.m = f72Var;
        this.n = l42Var;
        this.f4262e = b62Var;
        this.o = x52Var;
    }

    public static final void B(int i, Object obj, g42 g42Var) {
        if (obj instanceof String) {
            g42Var.f4699a.k(i, (String) obj);
        } else {
            g42Var.f4699a.l(i, (x32) obj);
        }
    }

    public static g72 C(Object obj) {
        x42 x42Var = (x42) obj;
        g72 g72Var = x42Var.zzc;
        if (g72Var != g72.f) {
            return g72Var;
        }
        g72 g72VarA = g72.a();
        x42Var.zzc = g72VarA;
        return g72VarA;
    }

    public static e62 E(z52 z52Var, g62 g62Var, q52 q52Var, f72 f72Var, l42 l42Var, x52 x52Var) {
        if (z52Var instanceof l62) {
            return F((l62) z52Var, g62Var, q52Var, f72Var, l42Var, x52Var);
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0275  */
    /* JADX WARN: Code duplicated, block: B:128:0x0278  */
    /* JADX WARN: Code duplicated, block: B:131:0x0290  */
    /* JADX WARN: Code duplicated, block: B:132:0x0293  */
    /* JADX WARN: Code duplicated, block: B:180:0x0395  */
    public static <T> e62<T> F(l62 l62Var, g62 g62Var, q52 q52Var, f72<?, ?> f72Var, l42<?> l42Var, x52 x52Var) {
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
        int i16;
        int[] iArr2;
        int i17;
        int iObjectFieldOffset;
        int i18;
        int iObjectFieldOffset2;
        int i19;
        Field fieldG;
        char cCharAt9;
        int i20;
        int i21;
        int i22;
        int i23;
        Object obj;
        Field fieldG2;
        int i24;
        Object obj2;
        Field fieldG3;
        int i25;
        char cCharAt10;
        int i26;
        char cCharAt11;
        int i27;
        char cCharAt12;
        int i28;
        char cCharAt13;
        int i29 = 0;
        boolean z = ((l62Var.f5782d & 1) == 1 ? (char) 1 : (char) 2) == 2;
        String str = l62Var.f5780b;
        int length = str.length();
        if (str.charAt(0) >= 55296) {
            int i30 = 1;
            while (true) {
                i = i30 + 1;
                if (str.charAt(i30) < 55296) {
                    break;
                }
                i30 = i;
            }
        } else {
            i = 1;
        }
        int i31 = i + 1;
        int iCharAt5 = str.charAt(i);
        if (iCharAt5 >= 55296) {
            int i32 = iCharAt5 & 8191;
            int i33 = 13;
            while (true) {
                i28 = i31 + 1;
                cCharAt13 = str.charAt(i31);
                if (cCharAt13 < 55296) {
                    break;
                }
                i32 |= (cCharAt13 & 8191) << i33;
                i33 += 13;
                i31 = i28;
            }
            iCharAt5 = i32 | (cCharAt13 << i33);
            i31 = i28;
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
            int i34 = i31 + 1;
            int iCharAt6 = str.charAt(i31);
            if (iCharAt6 >= 55296) {
                int i35 = iCharAt6 & 8191;
                int i36 = 13;
                while (true) {
                    i11 = i34 + 1;
                    cCharAt8 = str.charAt(i34);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i35 |= (cCharAt8 & 8191) << i36;
                    i36 += 13;
                    i34 = i11;
                }
                iCharAt6 = i35 | (cCharAt8 << i36);
                i34 = i11;
            }
            int i37 = i34 + 1;
            int iCharAt7 = str.charAt(i34);
            if (iCharAt7 >= 55296) {
                int i38 = iCharAt7 & 8191;
                int i39 = 13;
                while (true) {
                    i10 = i37 + 1;
                    cCharAt7 = str.charAt(i37);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt7 & 8191) << i39;
                    i39 += 13;
                    i37 = i10;
                }
                iCharAt7 = i38 | (cCharAt7 << i39);
                i37 = i10;
            }
            int i40 = i37 + 1;
            iCharAt = str.charAt(i37);
            if (iCharAt >= 55296) {
                int i41 = iCharAt & 8191;
                int i42 = 13;
                while (true) {
                    i9 = i40 + 1;
                    cCharAt6 = str.charAt(i40);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt6 & 8191) << i42;
                    i42 += 13;
                    i40 = i9;
                }
                iCharAt = i41 | (cCharAt6 << i42);
                i40 = i9;
            }
            int i43 = i40 + 1;
            iCharAt2 = str.charAt(i40);
            if (iCharAt2 >= 55296) {
                int i44 = iCharAt2 & 8191;
                int i45 = 13;
                while (true) {
                    i8 = i43 + 1;
                    cCharAt5 = str.charAt(i43);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt5 & 8191) << i45;
                    i45 += 13;
                    i43 = i8;
                }
                iCharAt2 = i44 | (cCharAt5 << i45);
                i43 = i8;
            }
            int i46 = i43 + 1;
            iCharAt3 = str.charAt(i43);
            if (iCharAt3 >= 55296) {
                int i47 = iCharAt3 & 8191;
                int i48 = 13;
                while (true) {
                    i7 = i46 + 1;
                    cCharAt4 = str.charAt(i46);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt4 & 8191) << i48;
                    i48 += 13;
                    i46 = i7;
                }
                iCharAt3 = i47 | (cCharAt4 << i48);
                i46 = i7;
            }
            int i49 = i46 + 1;
            int iCharAt8 = str.charAt(i46);
            if (iCharAt8 >= 55296) {
                int i50 = iCharAt8 & 8191;
                int i51 = 13;
                while (true) {
                    i6 = i49 + 1;
                    cCharAt3 = str.charAt(i49);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt3 & 8191) << i51;
                    i51 += 13;
                    i49 = i6;
                }
                iCharAt8 = i50 | (cCharAt3 << i51);
                i49 = i6;
            }
            int i52 = i49 + 1;
            int iCharAt9 = str.charAt(i49);
            if (iCharAt9 >= 55296) {
                int i53 = iCharAt9 & 8191;
                int i54 = 13;
                while (true) {
                    i5 = i52 + 1;
                    cCharAt2 = str.charAt(i52);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt2 & 8191) << i54;
                    i54 += 13;
                    i52 = i5;
                }
                iCharAt9 = i53 | (cCharAt2 << i54);
                i52 = i5;
            }
            int i55 = i52 + 1;
            iCharAt4 = str.charAt(i52);
            if (iCharAt4 >= 55296) {
                int i56 = iCharAt4 & 8191;
                int i57 = i55;
                int i58 = 13;
                while (true) {
                    i4 = i57 + 1;
                    cCharAt = str.charAt(i57);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i56 |= (cCharAt & 8191) << i58;
                    i58 += 13;
                    i57 = i4;
                }
                iCharAt4 = i56 | (cCharAt << i58);
                i55 = i4;
            }
            int[] iArr3 = new int[iCharAt4 + iCharAt8 + iCharAt9];
            i2 = iCharAt6 + iCharAt6 + iCharAt7;
            i3 = iCharAt8;
            iArr = iArr3;
            i29 = iCharAt6;
            i31 = i55;
        }
        Unsafe unsafe = q;
        Object[] objArr = l62Var.f5781c;
        Class<?> cls = l62Var.f5779a.getClass();
        int i59 = i31;
        int[] iArr4 = new int[iCharAt3 * 3];
        Object[] objArr2 = new Object[iCharAt3 + iCharAt3];
        int i60 = iCharAt4 + i3;
        int i61 = iCharAt4;
        int i62 = i59;
        int i63 = i60;
        int i64 = 0;
        int i65 = 0;
        while (i62 < length) {
            int i66 = i62 + 1;
            int iCharAt10 = str.charAt(i62);
            int i67 = length;
            if (iCharAt10 >= 55296) {
                int i68 = iCharAt10 & 8191;
                int i69 = i66;
                int i70 = 13;
                while (true) {
                    i27 = i69 + 1;
                    cCharAt12 = str.charAt(i69);
                    i12 = iCharAt4;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i68 |= (cCharAt12 & 8191) << i70;
                    i70 += 13;
                    i69 = i27;
                    iCharAt4 = i12;
                }
                iCharAt10 = i68 | (cCharAt12 << i70);
                i13 = i27;
            } else {
                i12 = iCharAt4;
                i13 = i66;
            }
            int i71 = i13 + 1;
            int iCharAt11 = str.charAt(i13);
            if (iCharAt11 >= 55296) {
                int i72 = iCharAt11 & 8191;
                int i73 = i71;
                int i74 = 13;
                while (true) {
                    i26 = i73 + 1;
                    cCharAt11 = str.charAt(i73);
                    i14 = iCharAt2;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i72 |= (cCharAt11 & 8191) << i74;
                    i74 += 13;
                    i73 = i26;
                    iCharAt2 = i14;
                }
                iCharAt11 = i72 | (cCharAt11 << i74);
                i15 = i26;
            } else {
                i14 = iCharAt2;
                i15 = i71;
            }
            int i75 = iCharAt11 & 255;
            int i76 = iCharAt;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i65] = i64;
                i65++;
            }
            if (i75 >= 51) {
                int i77 = i15 + 1;
                int iCharAt12 = str.charAt(i15);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i78 = 13;
                    int i79 = iCharAt12 & 8191;
                    int i80 = i77;
                    while (true) {
                        i25 = i80 + 1;
                        cCharAt10 = str.charAt(i80);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i79 |= (cCharAt10 & 8191) << i78;
                        i78 += 13;
                        i80 = i25;
                        c2 = 55296;
                    }
                    iCharAt12 = i79 | (cCharAt10 << i78);
                    i21 = i25;
                } else {
                    i21 = i77;
                }
                int i81 = i21;
                int i82 = i75 - 51;
                if (i82 == 9 || i82 == 17) {
                    int i83 = i64 / 3;
                    i22 = i2 + 1;
                    objArr2[i83 + i83 + 1] = objArr[i2];
                } else {
                    if (i82 == 12 && !z) {
                        int i84 = i64 / 3;
                        i22 = i2 + 1;
                        objArr2[i84 + i84 + 1] = objArr[i2];
                    }
                    i23 = iCharAt12 + iCharAt12;
                    obj = objArr[i23];
                    if (obj instanceof Field) {
                        fieldG2 = (Field) obj;
                    } else {
                        fieldG2 = G(cls, (String) obj);
                        objArr[i23] = fieldG2;
                    }
                    i16 = i29;
                    iArr2 = iArr4;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldG2);
                    i24 = i23 + 1;
                    obj2 = objArr[i24];
                    if (obj2 instanceof Field) {
                        fieldG3 = (Field) obj2;
                    } else {
                        fieldG3 = G(cls, (String) obj2);
                        objArr[i24] = fieldG3;
                    }
                    str = str;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldG3);
                    i17 = i2;
                    i15 = i81;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    cls = cls;
                    i18 = 0;
                }
                i2 = i22;
                i23 = iCharAt12 + iCharAt12;
                obj = objArr[i23];
                if (obj instanceof Field) {
                    fieldG2 = (Field) obj;
                } else {
                    fieldG2 = G(cls, (String) obj);
                    objArr[i23] = fieldG2;
                }
                i16 = i29;
                iArr2 = iArr4;
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldG2);
                i24 = i23 + 1;
                obj2 = objArr[i24];
                if (obj2 instanceof Field) {
                    fieldG3 = (Field) obj2;
                } else {
                    fieldG3 = G(cls, (String) obj2);
                    objArr[i24] = fieldG3;
                }
                str = str;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldG3);
                i17 = i2;
                i15 = i81;
                iObjectFieldOffset = iObjectFieldOffset4;
                cls = cls;
                i18 = 0;
            } else {
                i16 = i29;
                iArr2 = iArr4;
                i17 = i2 + 1;
                Field fieldG4 = G(cls, (String) objArr[i2]);
                if (i75 == 9 || i75 == 17) {
                    int i85 = i64 / 3;
                    objArr2[i85 + i85 + 1] = fieldG4.getType();
                } else {
                    if (i75 == 27 || i75 == 49) {
                        int i86 = i64 / 3;
                        i20 = i17 + 1;
                        objArr2[i86 + i86 + 1] = objArr[i17];
                    } else if (i75 == 12 || i75 == 30 || i75 == 44) {
                        if (!z) {
                            int i87 = i64 / 3;
                            i20 = i17 + 1;
                            objArr2[i87 + i87 + 1] = objArr[i17];
                        }
                    } else if (i75 == 50) {
                        int i88 = i61 + 1;
                        iArr[i61] = i64;
                        int i89 = i64 / 3;
                        int i90 = i89 + i89;
                        int i91 = i17 + 1;
                        objArr2[i90] = objArr[i17];
                        if ((iCharAt11 & 2048) != 0) {
                            i17 = i91 + 1;
                            objArr2[i90 + 1] = objArr[i91];
                            i61 = i88;
                        } else {
                            i61 = i88;
                            i17 = i91;
                        }
                    }
                    i17 = i20;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldG4);
                    if ((iCharAt11 & 4096) == 4096 || i75 > 17) {
                        i18 = 0;
                        iObjectFieldOffset2 = 1048575;
                    } else {
                        int i92 = i15 + 1;
                        int iCharAt13 = str.charAt(i15);
                        if (iCharAt13 >= 55296) {
                            int i93 = iCharAt13 & 8191;
                            int i94 = 13;
                            while (true) {
                                i19 = i92 + 1;
                                cCharAt9 = str.charAt(i92);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i93 |= (cCharAt9 & 8191) << i94;
                                i94 += 13;
                                i92 = i19;
                            }
                            iCharAt13 = i93 | (cCharAt9 << i94);
                        } else {
                            i19 = i92;
                        }
                        int i95 = (iCharAt13 / 32) + i16 + i16;
                        Object obj3 = objArr[i95];
                        if (obj3 instanceof Field) {
                            fieldG = (Field) obj3;
                        } else {
                            fieldG = G(cls, (String) obj3);
                            objArr[i95] = fieldG;
                        }
                        i18 = iCharAt13 % 32;
                        i15 = i19;
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldG);
                    }
                    if (i75 >= 18 && i75 <= 49) {
                        iArr[i63] = iObjectFieldOffset;
                        i63++;
                    }
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldG4);
                if ((iCharAt11 & 4096) == 4096) {
                    i18 = 0;
                    iObjectFieldOffset2 = 1048575;
                } else {
                    i18 = 0;
                    iObjectFieldOffset2 = 1048575;
                }
                if (i75 >= 18) {
                    iArr[i63] = iObjectFieldOffset;
                    i63++;
                }
            }
            int i96 = i64 + 1;
            iArr2[i64] = iCharAt10;
            int i97 = i96 + 1;
            iArr2[i96] = ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | (i75 << 20) | iObjectFieldOffset;
            i64 = i97 + 1;
            iArr2[i97] = (i18 << 20) | iObjectFieldOffset2;
            i29 = i16;
            cls = cls;
            i62 = i15;
            str = str;
            iCharAt = i76;
            length = i67;
            iCharAt4 = i12;
            iCharAt2 = i14;
            i2 = i17;
            iArr4 = iArr2;
        }
        return new e62<>(iArr4, objArr2, iCharAt, iCharAt2, l62Var.f5779a, z, iArr, iCharAt4, i60, g62Var, q52Var, f72Var, l42Var, x52Var);
    }

    public static Field G(Class<?> cls, String str) {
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
            StringBuilder sb = new StringBuilder(c.a.a.a.a.b(String.valueOf(str).length(), 40, name.length(), String.valueOf(string).length()));
            c.a.a.a.a.k(sb, "Field ", str, " for ", name);
            throw new RuntimeException(c.a.a.a.a.f(sb, " not found. Known fields are ", string));
        }
    }

    public static <T> double n(T t, long j) {
        return ((Double) q72.q(t, j)).doubleValue();
    }

    public static <T> float o(T t, long j) {
        return ((Float) q72.q(t, j)).floatValue();
    }

    public static <T> int p(T t, long j) {
        return ((Integer) q72.q(t, j)).intValue();
    }

    public static <T> long q(T t, long j) {
        return ((Long) q72.q(t, j)).longValue();
    }

    public static <T> boolean r(T t, long j) {
        return ((Boolean) q72.q(t, j)).booleanValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void A(T t, g42 g42Var) throws e42 {
        int i;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        boolean z5;
        int i6;
        int i7;
        List list;
        boolean z6;
        if (this.f) {
            this.n.b(t);
            throw null;
        }
        int length = this.f4258a.length;
        Unsafe unsafe = q;
        int i8 = 1048575;
        int i9 = 1048575;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int iC = c(i10);
            int[] iArr = this.f4258a;
            int i12 = iArr[i10];
            int i13 = (iC >>> 20) & 255;
            if (i13 <= 17) {
                int i14 = iArr[i10 + 2];
                int i15 = i14 & i8;
                if (i15 != i9) {
                    i11 = unsafe.getInt(t, i15);
                    i9 = i15;
                }
                i = 1 << (i14 >>> 20);
            } else {
                i = 0;
            }
            long j = iC & i8;
            switch (i13) {
                case 0:
                    if ((i11 & i) != 0) {
                        g42Var.b(i12, q72.o(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 1:
                    if ((i11 & i) != 0) {
                        g42Var.a(i12, q72.n(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 2:
                    if ((i11 & i) != 0) {
                        g42Var.f4699a.h(i12, unsafe.getLong(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 3:
                    if ((i11 & i) != 0) {
                        g42Var.f4699a.h(i12, unsafe.getLong(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 4:
                    if ((i11 & i) != 0) {
                        g42Var.f4699a.e(i12, unsafe.getInt(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 5:
                    if ((i11 & i) != 0) {
                        g42Var.f4699a.i(i12, unsafe.getLong(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 6:
                    if ((i11 & i) != 0) {
                        g42Var.f4699a.g(i12, unsafe.getInt(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 7:
                    if ((i11 & i) != 0) {
                        g42Var.f4699a.j(i12, q72.m(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 8:
                    if ((i11 & i) != 0) {
                        B(i12, unsafe.getObject(t, j), g42Var);
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 9:
                    if ((i11 & i) != 0) {
                        g42Var.e(i12, unsafe.getObject(t, j), O(i10));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 10:
                    if ((i11 & i) != 0) {
                        g42Var.f4699a.l(i12, (x32) unsafe.getObject(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 11:
                    if ((i11 & i) != 0) {
                        g42Var.f4699a.f(i12, unsafe.getInt(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 12:
                    if ((i11 & i) != 0) {
                        g42Var.f4699a.e(i12, unsafe.getInt(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 13:
                    if ((i11 & i) != 0) {
                        g42Var.f4699a.g(i12, unsafe.getInt(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 14:
                    if ((i11 & i) != 0) {
                        g42Var.f4699a.i(i12, unsafe.getLong(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 15:
                    if ((i11 & i) != 0) {
                        g42Var.c(i12, unsafe.getInt(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 16:
                    if ((i11 & i) != 0) {
                        g42Var.d(i12, unsafe.getLong(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 17:
                    if ((i11 & i) != 0) {
                        g42Var.f(i12, unsafe.getObject(t, j), O(i10));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 18:
                    t62.d(this.f4258a[i10], (List) unsafe.getObject(t, j), g42Var, false);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 19:
                    t62.e(this.f4258a[i10], (List) unsafe.getObject(t, j), g42Var, false);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 20 */:
                    t62.f(this.f4258a[i10], (List) unsafe.getObject(t, j), g42Var, false);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 21:
                    t62.g(this.f4258a[i10], (List) unsafe.getObject(t, j), g42Var, false);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 22:
                    t62.k(this.f4258a[i10], (List) unsafe.getObject(t, j), g42Var, false);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 23:
                    t62.i(this.f4258a[i10], (List) unsafe.getObject(t, j), g42Var, false);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 24:
                    t62.n(this.f4258a[i10], (List) unsafe.getObject(t, j), g42Var, false);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 25:
                    t62.q(this.f4258a[i10], (List) unsafe.getObject(t, j), g42Var, false);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 26:
                    t62.r(this.f4258a[i10], (List) unsafe.getObject(t, j), g42Var);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 27:
                    t62.t(this.f4258a[i10], (List) unsafe.getObject(t, j), g42Var, O(i10));
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 28:
                    t62.s(this.f4258a[i10], (List) unsafe.getObject(t, j), g42Var);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 29:
                    z = false;
                    i2 = this.f4258a[i10];
                    t62.l(i2, (List) unsafe.getObject(t, j), g42Var, z);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 30:
                    z2 = false;
                    i3 = this.f4258a[i10];
                    t62.p(i3, (List) unsafe.getObject(t, j), g42Var, z2);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 31:
                    z3 = false;
                    i4 = this.f4258a[i10];
                    t62.o(i4, (List) unsafe.getObject(t, j), g42Var, z3);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 32:
                    z4 = false;
                    i5 = this.f4258a[i10];
                    t62.j(i5, (List) unsafe.getObject(t, j), g42Var, z4);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 33:
                    z5 = false;
                    i6 = this.f4258a[i10];
                    t62.m(i6, (List) unsafe.getObject(t, j), g42Var, z5);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 34:
                    i7 = this.f4258a[i10];
                    list = (List) unsafe.getObject(t, j);
                    z6 = false;
                    t62.h(i7, list, g42Var, z6);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 35:
                    t62.d(this.f4258a[i10], (List) unsafe.getObject(t, j), g42Var, true);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 36:
                    t62.e(this.f4258a[i10], (List) unsafe.getObject(t, j), g42Var, true);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 37:
                    t62.f(this.f4258a[i10], (List) unsafe.getObject(t, j), g42Var, true);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 38:
                    t62.g(this.f4258a[i10], (List) unsafe.getObject(t, j), g42Var, true);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 39:
                    t62.k(this.f4258a[i10], (List) unsafe.getObject(t, j), g42Var, true);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 40:
                    t62.i(this.f4258a[i10], (List) unsafe.getObject(t, j), g42Var, true);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 41:
                    t62.n(this.f4258a[i10], (List) unsafe.getObject(t, j), g42Var, true);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 42:
                    t62.q(this.f4258a[i10], (List) unsafe.getObject(t, j), g42Var, true);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 43:
                    z = true;
                    i2 = this.f4258a[i10];
                    t62.l(i2, (List) unsafe.getObject(t, j), g42Var, z);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 44:
                    z2 = true;
                    i3 = this.f4258a[i10];
                    t62.p(i3, (List) unsafe.getObject(t, j), g42Var, z2);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 45:
                    z3 = true;
                    i4 = this.f4258a[i10];
                    t62.o(i4, (List) unsafe.getObject(t, j), g42Var, z3);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 46:
                    z4 = true;
                    i5 = this.f4258a[i10];
                    t62.j(i5, (List) unsafe.getObject(t, j), g42Var, z4);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 47:
                    z5 = true;
                    i6 = this.f4258a[i10];
                    t62.m(i6, (List) unsafe.getObject(t, j), g42Var, z5);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 48:
                    i7 = this.f4258a[i10];
                    list = (List) unsafe.getObject(t, j);
                    z6 = true;
                    t62.h(i7, list, g42Var, z6);
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 49:
                    t62.u(this.f4258a[i10], (List) unsafe.getObject(t, j), g42Var, O(i10));
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 50:
                    if (unsafe.getObject(t, j) != null) {
                        throw null;
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 51:
                    if (w(t, i12, i10)) {
                        g42Var.b(i12, n(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 52:
                    if (w(t, i12, i10)) {
                        g42Var.a(i12, o(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 53:
                    if (w(t, i12, i10)) {
                        g42Var.f4699a.h(i12, q(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 54:
                    if (w(t, i12, i10)) {
                        g42Var.f4699a.h(i12, q(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 55:
                    if (w(t, i12, i10)) {
                        g42Var.f4699a.e(i12, p(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 56:
                    if (w(t, i12, i10)) {
                        g42Var.f4699a.i(i12, q(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 57:
                    if (w(t, i12, i10)) {
                        g42Var.f4699a.g(i12, p(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 58:
                    if (w(t, i12, i10)) {
                        g42Var.f4699a.j(i12, r(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 59:
                    if (w(t, i12, i10)) {
                        B(i12, unsafe.getObject(t, j), g42Var);
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 60:
                    if (w(t, i12, i10)) {
                        g42Var.e(i12, unsafe.getObject(t, j), O(i10));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 61:
                    if (w(t, i12, i10)) {
                        g42Var.f4699a.l(i12, (x32) unsafe.getObject(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 62:
                    if (w(t, i12, i10)) {
                        g42Var.f4699a.f(i12, p(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 63:
                    if (w(t, i12, i10)) {
                        g42Var.f4699a.e(i12, p(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 64:
                    if (w(t, i12, i10)) {
                        g42Var.f4699a.g(i12, p(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 65:
                    if (w(t, i12, i10)) {
                        g42Var.f4699a.i(i12, q(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 66:
                    if (w(t, i12, i10)) {
                        g42Var.c(i12, p(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 67:
                    if (w(t, i12, i10)) {
                        g42Var.d(i12, q(t, j));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 68:
                    if (w(t, i12, i10)) {
                        g42Var.f(i12, unsafe.getObject(t, j), O(i10));
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                default:
                    i10 += 3;
                    i8 = 1048575;
                    break;
            }
        }
        f72<?, ?> f72Var = this.m;
        f72Var.r(f72Var.j(t), g42Var);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11781. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int D(T r30, byte[] r31, int r32, int r33, int r34, c.d.b.a.e.a.k32 r35) {
        /*
            Method dump skipped, instruction units count: 1178
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.e62.D(java.lang.Object, byte[], int, int, int, c.d.b.a.e.a.k32):int");
    }

    public final void H(T t, T t2, int i) {
        long j = this.f4258a[i + 1] & 1048575;
        if (u(t2, i)) {
            Object objQ = q72.q(t, j);
            Object objQ2 = q72.q(t2, j);
            if (objQ != null && objQ2 != null) {
                q72.f6830e.s(t, j, h52.c(objQ, objQ2));
                v(t, i);
            } else if (objQ2 != null) {
                q72.f6830e.s(t, j, objQ2);
                v(t, i);
            }
        }
    }

    public final void I(T t, T t2, int i) {
        int[] iArr = this.f4258a;
        int i2 = iArr[i + 1];
        int i3 = iArr[i];
        long j = i2 & 1048575;
        if (w(t2, i3, i)) {
            Object objQ = w(t, i3, i) ? q72.q(t, j) : null;
            Object objQ2 = q72.q(t2, j);
            if (objQ != null && objQ2 != null) {
                q72.f6830e.s(t, j, h52.c(objQ, objQ2));
                x(t, i3, i);
            } else if (objQ2 != null) {
                q72.f6830e.s(t, j, objQ2);
                x(t, i3, i);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0248 A[PHI: r1
      0x0248: PHI (r1v126 int) = 
      (r1v89 int)
      (r1v92 int)
      (r1v95 int)
      (r1v98 int)
      (r1v101 int)
      (r1v104 int)
      (r1v107 int)
      (r1v110 int)
      (r1v113 int)
      (r1v116 int)
      (r1v119 int)
      (r1v122 int)
      (r1v125 int)
      (r1v129 int)
     binds: [B:114:0x0246, B:111:0x0239, B:108:0x022c, B:105:0x021f, B:102:0x0212, B:99:0x0205, B:96:0x01f8, B:93:0x01eb, B:90:0x01db, B:87:0x01cd, B:84:0x01bf, B:81:0x01b1, B:78:0x01a3, B:75:0x0195] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:177:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:184:0x03df  */
    /* JADX WARN: Code duplicated, block: B:188:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:192:0x0400  */
    /* JADX WARN: Code duplicated, block: B:59:0x0125  */
    /* JADX WARN: Code duplicated, block: B:65:0x0142  */
    /* JADX WARN: Code duplicated, block: B:68:0x0158  */
    /* JADX WARN: Code duplicated, block: B:71:0x0166  */
    public final int J(T t) {
        int i;
        int iU;
        int iV;
        int iU2;
        Object object;
        int iU3;
        int iW;
        int iQ;
        int i2;
        int iU4;
        int iU5;
        int iU6;
        int iV2;
        int iM;
        int iU7;
        Object object2;
        int iP;
        Unsafe unsafe = q;
        int i3 = 1048575;
        int i4 = 0;
        int iU8 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.f4258a.length) {
            int iC = c(i5);
            int[] iArr = this.f4258a;
            int i7 = iArr[i5];
            int i8 = (iC >>> 20) & 255;
            if (i8 <= 17) {
                int i9 = iArr[i5 + 2];
                int i10 = i9 & i3;
                i = 1 << (i9 >>> 20);
                if (i10 != i6) {
                    i4 = unsafe.getInt(t, i10);
                    i6 = i10;
                }
            } else {
                i = 0;
            }
            long j = i3 & iC;
            switch (i8) {
                case 0:
                    if ((i4 & i) != 0) {
                        iU5 = f42.u(i7 << 3);
                        iQ = iU5 + 8;
                        iU8 += iQ;
                    }
                    break;
                case 1:
                    if ((i4 & i) != 0) {
                        iU4 = f42.u(i7 << 3);
                        iQ = iU4 + 4;
                        iU8 += iQ;
                    }
                    break;
                case 2:
                    if ((i4 & i) != 0) {
                        long j2 = unsafe.getLong(t, j);
                        iU = f42.u(i7 << 3);
                        iV = f42.v(j2);
                        iQ = iU + iV;
                        iU8 += iQ;
                    }
                    break;
                case 3:
                    if ((i4 & i) != 0) {
                        long j3 = unsafe.getLong(t, j);
                        iU = f42.u(i7 << 3);
                        iV = f42.v(j3);
                        iQ = iU + iV;
                        iU8 += iQ;
                    }
                    break;
                case 4:
                    if ((i4 & i) != 0) {
                        int i11 = unsafe.getInt(t, j);
                        iU3 = f42.u(i7 << 3);
                        iW = f42.t(i11);
                        iQ = iW + iU3;
                        iU8 += iQ;
                    }
                    break;
                case 5:
                    if ((i4 & i) != 0) {
                        iU5 = f42.u(i7 << 3);
                        iQ = iU5 + 8;
                        iU8 += iQ;
                    }
                    break;
                case 6:
                    if ((i4 & i) != 0) {
                        iU4 = f42.u(i7 << 3);
                        iQ = iU4 + 4;
                        iU8 += iQ;
                    }
                    break;
                case 7:
                    if ((i4 & i) != 0) {
                        iU2 = f42.u(i7 << 3);
                        iQ = iU2 + 1;
                        iU8 += iQ;
                    }
                    break;
                case 8:
                    if ((i4 & i) != 0) {
                        object = unsafe.getObject(t, j);
                        if (!(object instanceof x32)) {
                            iU3 = f42.u(i7 << 3);
                            iW = f42.w((String) object);
                            iQ = iW + iU3;
                            iU8 += iQ;
                        } else {
                            int iU9 = f42.u(i7 << 3);
                            int iM2 = ((x32) object).m();
                            iU8 = f42.u(iM2) + iM2 + iU9 + iU8;
                        }
                    }
                    break;
                case 9:
                    if ((i4 & i) != 0) {
                        iQ = t62.Q(i7, unsafe.getObject(t, j), O(i5));
                        iU8 += iQ;
                    }
                    break;
                case 10:
                    if ((i4 & i) != 0) {
                        object = unsafe.getObject(t, j);
                        int iU10 = f42.u(i7 << 3);
                        int iM3 = ((x32) object).m();
                        iU8 = f42.u(iM3) + iM3 + iU10 + iU8;
                    }
                    break;
                case 11:
                    if ((i4 & i) != 0) {
                        i2 = unsafe.getInt(t, j);
                        iU3 = f42.u(i7 << 3);
                        iW = f42.u(i2);
                        iQ = iW + iU3;
                        iU8 += iQ;
                    }
                    break;
                case 12:
                    if ((i4 & i) != 0) {
                        int i12 = unsafe.getInt(t, j);
                        iU3 = f42.u(i7 << 3);
                        iW = f42.t(i12);
                        iQ = iW + iU3;
                        iU8 += iQ;
                    }
                    break;
                case 13:
                    if ((i4 & i) != 0) {
                        iU4 = f42.u(i7 << 3);
                        iQ = iU4 + 4;
                        iU8 += iQ;
                    }
                    break;
                case 14:
                    if ((i4 & i) != 0) {
                        iU5 = f42.u(i7 << 3);
                        iQ = iU5 + 8;
                        iU8 += iQ;
                    }
                    break;
                case 15:
                    if ((i4 & i) != 0) {
                        int i13 = unsafe.getInt(t, j);
                        iU3 = f42.u(i7 << 3);
                        i2 = (i13 >> 31) ^ (i13 + i13);
                        iW = f42.u(i2);
                        iQ = iW + iU3;
                        iU8 += iQ;
                    }
                    break;
                case 16:
                    if ((i & i4) != 0) {
                        long j4 = unsafe.getLong(t, j);
                        iU6 = f42.u(i7 << 3);
                        iV2 = f42.v((j4 >> 63) ^ (j4 + j4));
                        iQ = iV2 + iU6;
                        iU8 += iQ;
                    }
                    break;
                case 17:
                    if ((i4 & i) != 0) {
                        iQ = f42.c(i7, (b62) unsafe.getObject(t, j), O(i5));
                        iU8 += iQ;
                    }
                    break;
                case 18:
                case 23:
                case 32:
                    iQ = t62.N(i7, (List) unsafe.getObject(t, j));
                    iU8 += iQ;
                    break;
                case 19:
                case 24:
                case 31:
                    iQ = t62.L(i7, (List) unsafe.getObject(t, j));
                    iU8 += iQ;
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 20 */:
                    iQ = t62.x(i7, (List) unsafe.getObject(t, j));
                    iU8 += iQ;
                    break;
                case 21:
                    iQ = t62.z(i7, (List) unsafe.getObject(t, j), false);
                    iU8 += iQ;
                    break;
                case 22:
                    iQ = t62.F(i7, (List) unsafe.getObject(t, j), false);
                    iU8 += iQ;
                    break;
                case 25:
                    iQ = t62.O(i7, (List) unsafe.getObject(t, j));
                    iU8 += iQ;
                    break;
                case 26:
                    iQ = t62.P(i7, (List) unsafe.getObject(t, j));
                    iU8 += iQ;
                    break;
                case 27:
                    iQ = t62.R(i7, (List) unsafe.getObject(t, j), O(i5));
                    iU8 += iQ;
                    break;
                case 28:
                    iQ = t62.S(i7, (List) unsafe.getObject(t, j));
                    iU8 += iQ;
                    break;
                case 29:
                    iQ = t62.H(i7, (List) unsafe.getObject(t, j), false);
                    iU8 += iQ;
                    break;
                case 30:
                    iQ = t62.D(i7, (List) unsafe.getObject(t, j), false);
                    iU8 += iQ;
                    break;
                case 33:
                    iQ = t62.J(i7, (List) unsafe.getObject(t, j), false);
                    iU8 += iQ;
                    break;
                case 34:
                    iQ = t62.B(i7, (List) unsafe.getObject(t, j), false);
                    iU8 += iQ;
                    break;
                case 35:
                    iM = t62.M((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU7 = f42.u(iM) + f42.s(i7) + iM;
                        iU8 += iU7;
                    }
                    break;
                case 36:
                    iM = t62.K((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU7 = f42.u(iM) + f42.s(i7) + iM;
                        iU8 += iU7;
                    }
                    break;
                case 37:
                    iM = t62.w((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU7 = f42.u(iM) + f42.s(i7) + iM;
                        iU8 += iU7;
                    }
                    break;
                case 38:
                    iM = t62.y((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU7 = f42.u(iM) + f42.s(i7) + iM;
                        iU8 += iU7;
                    }
                    break;
                case 39:
                    iM = t62.E((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU7 = f42.u(iM) + f42.s(i7) + iM;
                        iU8 += iU7;
                    }
                    break;
                case 40:
                    iM = t62.M((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU7 = f42.u(iM) + f42.s(i7) + iM;
                        iU8 += iU7;
                    }
                    break;
                case 41:
                    iM = t62.K((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU7 = f42.u(iM) + f42.s(i7) + iM;
                        iU8 += iU7;
                    }
                    break;
                case 42:
                    List list = (List) unsafe.getObject(t, j);
                    Class<?> cls = t62.f7418a;
                    iM = list.size();
                    if (iM > 0) {
                        iU7 = f42.u(iM) + f42.s(i7) + iM;
                        iU8 += iU7;
                    }
                    break;
                case 43:
                    iM = t62.G((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU7 = f42.u(iM) + f42.s(i7) + iM;
                        iU8 += iU7;
                    }
                    break;
                case 44:
                    iM = t62.C((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU7 = f42.u(iM) + f42.s(i7) + iM;
                        iU8 += iU7;
                    }
                    break;
                case 45:
                    iM = t62.K((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU7 = f42.u(iM) + f42.s(i7) + iM;
                        iU8 += iU7;
                    }
                    break;
                case 46:
                    iM = t62.M((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU7 = f42.u(iM) + f42.s(i7) + iM;
                        iU8 += iU7;
                    }
                    break;
                case 47:
                    iM = t62.I((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU7 = f42.u(iM) + f42.s(i7) + iM;
                        iU8 += iU7;
                    }
                    break;
                case 48:
                    iM = t62.A((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU7 = f42.u(iM) + f42.s(i7) + iM;
                        iU8 += iU7;
                    }
                    break;
                case 49:
                    iQ = t62.T(i7, (List) unsafe.getObject(t, j), O(i5));
                    iU8 += iQ;
                    break;
                case 50:
                    x52.a(i7, unsafe.getObject(t, j), P(i5));
                    break;
                case 51:
                    if (w(t, i7, i5)) {
                        iU5 = f42.u(i7 << 3);
                        iQ = iU5 + 8;
                        iU8 += iQ;
                    }
                    break;
                case 52:
                    if (w(t, i7, i5)) {
                        iU4 = f42.u(i7 << 3);
                        iQ = iU4 + 4;
                        iU8 += iQ;
                    }
                    break;
                case 53:
                    if (w(t, i7, i5)) {
                        long jQ = q(t, j);
                        iU = f42.u(i7 << 3);
                        iV = f42.v(jQ);
                        iQ = iU + iV;
                        iU8 += iQ;
                    }
                    break;
                case 54:
                    if (w(t, i7, i5)) {
                        long jQ2 = q(t, j);
                        iU = f42.u(i7 << 3);
                        iV = f42.v(jQ2);
                        iQ = iU + iV;
                        iU8 += iQ;
                    }
                    break;
                case 55:
                    if (w(t, i7, i5)) {
                        int iP2 = p(t, j);
                        iU3 = f42.u(i7 << 3);
                        iW = f42.t(iP2);
                        iQ = iW + iU3;
                        iU8 += iQ;
                    }
                    break;
                case 56:
                    if (w(t, i7, i5)) {
                        iU5 = f42.u(i7 << 3);
                        iQ = iU5 + 8;
                        iU8 += iQ;
                    }
                    break;
                case 57:
                    if (w(t, i7, i5)) {
                        iU4 = f42.u(i7 << 3);
                        iQ = iU4 + 4;
                        iU8 += iQ;
                    }
                    break;
                case 58:
                    if (w(t, i7, i5)) {
                        iU2 = f42.u(i7 << 3);
                        iQ = iU2 + 1;
                        iU8 += iQ;
                    }
                    break;
                case 59:
                    if (w(t, i7, i5)) {
                        object2 = unsafe.getObject(t, j);
                        if (!(object2 instanceof x32)) {
                            iU3 = f42.u(i7 << 3);
                            iW = f42.w((String) object2);
                            iQ = iW + iU3;
                            iU8 += iQ;
                        }
                        int iU11 = f42.u(i7 << 3);
                        int iM4 = ((x32) object2).m();
                        iU7 = f42.u(iM4) + iM4 + iU11;
                        iU8 += iU7;
                        break;
                    }
                    break;
                case 60:
                    if (w(t, i7, i5)) {
                        iQ = t62.Q(i7, unsafe.getObject(t, j), O(i5));
                        iU8 += iQ;
                    }
                    break;
                case 61:
                    if (w(t, i7, i5)) {
                        object2 = unsafe.getObject(t, j);
                        int iU12 = f42.u(i7 << 3);
                        int iM5 = ((x32) object2).m();
                        iU7 = f42.u(iM5) + iM5 + iU12;
                        iU8 += iU7;
                    }
                    break;
                case 62:
                    if (w(t, i7, i5)) {
                        iP = p(t, j);
                        iU3 = f42.u(i7 << 3);
                        iW = f42.u(iP);
                        iQ = iW + iU3;
                        iU8 += iQ;
                    }
                    break;
                case 63:
                    if (w(t, i7, i5)) {
                        int iP3 = p(t, j);
                        iU3 = f42.u(i7 << 3);
                        iW = f42.t(iP3);
                        iQ = iW + iU3;
                        iU8 += iQ;
                    }
                    break;
                case 64:
                    if (w(t, i7, i5)) {
                        iU4 = f42.u(i7 << 3);
                        iQ = iU4 + 4;
                        iU8 += iQ;
                    }
                    break;
                case 65:
                    if (w(t, i7, i5)) {
                        iU5 = f42.u(i7 << 3);
                        iQ = iU5 + 8;
                        iU8 += iQ;
                    }
                    break;
                case 66:
                    if (w(t, i7, i5)) {
                        int iP4 = p(t, j);
                        iU3 = f42.u(i7 << 3);
                        iP = (iP4 >> 31) ^ (iP4 + iP4);
                        iW = f42.u(iP);
                        iQ = iW + iU3;
                        iU8 += iQ;
                    }
                    break;
                case 67:
                    if (w(t, i7, i5)) {
                        long jQ3 = q(t, j);
                        iU6 = f42.u(i7 << 3);
                        iV2 = f42.v((jQ3 >> 63) ^ (jQ3 + jQ3));
                        iQ = iV2 + iU6;
                        iU8 += iQ;
                    }
                    break;
                case 68:
                    if (w(t, i7, i5)) {
                        iQ = f42.c(i7, (b62) unsafe.getObject(t, j), O(i5));
                        iU8 += iQ;
                    }
                    break;
            }
            i5 += 3;
            i3 = 1048575;
        }
        f72<?, ?> f72Var = this.m;
        int iQ2 = f72Var.q(f72Var.j(t)) + iU8;
        if (!this.f) {
            return iQ2;
        }
        this.n.b(t);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01b6 A[PHI: r4
      0x01b6: PHI (r4v107 int) = 
      (r4v70 int)
      (r4v73 int)
      (r4v76 int)
      (r4v79 int)
      (r4v82 int)
      (r4v85 int)
      (r4v88 int)
      (r4v91 int)
      (r4v94 int)
      (r4v97 int)
      (r4v100 int)
      (r4v103 int)
      (r4v106 int)
      (r4v110 int)
     binds: [B:111:0x01b4, B:108:0x01a7, B:105:0x019a, B:102:0x018d, B:99:0x0180, B:96:0x0173, B:93:0x0166, B:90:0x0159, B:87:0x0149, B:84:0x013b, B:81:0x012d, B:78:0x011f, B:75:0x0111, B:72:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:128:0x0268  */
    /* JADX WARN: Code duplicated, block: B:153:0x02de  */
    /* JADX WARN: Code duplicated, block: B:156:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:166:0x032d  */
    /* JADX WARN: Code duplicated, block: B:175:0x034a  */
    /* JADX WARN: Code duplicated, block: B:183:0x0367  */
    /* JADX WARN: Code duplicated, block: B:187:0x037d  */
    /* JADX WARN: Code duplicated, block: B:190:0x038c  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c6  */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0303, code lost:
    
        if ((r4 instanceof c.d.b.a.e.a.x32) != false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x031a, code lost:
    
        r5 = c.d.b.a.e.a.f42.u(r7 << 3);
        r4 = c.d.b.a.e.a.f42.w((java.lang.String) r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0091, code lost:
    
        if ((r4 instanceof c.d.b.a.e.a.x32) != false) goto L161;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int K(T t) {
        long jK;
        Object objQ;
        int iJ;
        int iJ2;
        int iJ3;
        long jK2;
        int iN;
        int iM;
        int iU;
        int iU2;
        int iW;
        Unsafe unsafe = q;
        int i = 0;
        for (int i2 = 0; i2 < this.f4258a.length; i2 += 3) {
            int iC = c(i2);
            int i3 = (iC >>> 20) & 255;
            int[] iArr = this.f4258a;
            int i4 = iArr[i2];
            long j = iC & 1048575;
            if (i3 >= q42.L.f6814b && i3 <= q42.Y.f6814b) {
                int i5 = iArr[i2 + 2];
            }
            switch (i3) {
                case 0:
                    if (u(t, i2)) {
                        iN = f42.u(i4 << 3) + 8;
                        i += iN;
                    }
                    break;
                case 1:
                    if (u(t, i2)) {
                        iN = f42.u(i4 << 3) + 4;
                        i += iN;
                    }
                    break;
                case 2:
                    if (u(t, i2)) {
                        jK = q72.k(t, j);
                        iN = f42.v(jK) + f42.u(i4 << 3);
                        i += iN;
                    }
                    break;
                case 3:
                    if (u(t, i2)) {
                        jK = q72.k(t, j);
                        iN = f42.v(jK) + f42.u(i4 << 3);
                        i += iN;
                    }
                    break;
                case 4:
                    if (u(t, i2)) {
                        iJ2 = q72.j(t, j);
                        iU2 = f42.u(i4 << 3);
                        iW = f42.t(iJ2);
                        iN = iW + iU2;
                        i += iN;
                    }
                    break;
                case 5:
                    if (u(t, i2)) {
                        iN = f42.u(i4 << 3) + 8;
                        i += iN;
                    }
                    break;
                case 6:
                    if (u(t, i2)) {
                        iN = f42.u(i4 << 3) + 4;
                        i += iN;
                    }
                    break;
                case 7:
                    if (u(t, i2)) {
                        iN = f42.u(i4 << 3) + 1;
                        i += iN;
                    }
                    break;
                case 8:
                    if (u(t, i2)) {
                        objQ = q72.q(t, j);
                    }
                    break;
                case 9:
                    if (u(t, i2)) {
                        iN = t62.Q(i4, q72.q(t, j), O(i2));
                        i += iN;
                    }
                    break;
                case 10:
                    if (u(t, i2)) {
                        objQ = q72.q(t, j);
                        int iU3 = f42.u(i4 << 3);
                        int iM2 = ((x32) objQ).m();
                        iU = f42.u(iM2) + iM2 + iU3;
                        i += iU;
                    }
                    break;
                case 11:
                    if (u(t, i2)) {
                        iJ = q72.j(t, j);
                        iU2 = f42.u(i4 << 3);
                        iW = f42.u(iJ);
                        iN = iW + iU2;
                        i += iN;
                    }
                    break;
                case 12:
                    if (u(t, i2)) {
                        iJ2 = q72.j(t, j);
                        iU2 = f42.u(i4 << 3);
                        iW = f42.t(iJ2);
                        iN = iW + iU2;
                        i += iN;
                    }
                    break;
                case 13:
                    if (u(t, i2)) {
                        iN = f42.u(i4 << 3) + 4;
                        i += iN;
                    }
                    break;
                case 14:
                    if (u(t, i2)) {
                        iN = f42.u(i4 << 3) + 8;
                        i += iN;
                    }
                    break;
                case 15:
                    if (u(t, i2)) {
                        iJ3 = q72.j(t, j);
                        iU2 = f42.u(i4 << 3);
                        iJ = (iJ3 >> 31) ^ (iJ3 + iJ3);
                        iW = f42.u(iJ);
                        iN = iW + iU2;
                        i += iN;
                    }
                    break;
                case 16:
                    if (u(t, i2)) {
                        jK2 = q72.k(t, j);
                        iN = f42.v((jK2 >> 63) ^ (jK2 + jK2)) + f42.u(i4 << 3);
                        i += iN;
                    }
                    break;
                case 17:
                    if (u(t, i2)) {
                        iN = f42.c(i4, (b62) q72.q(t, j), O(i2));
                        i += iN;
                    }
                    break;
                case 18:
                case 23:
                case 32:
                    iN = t62.N(i4, (List) q72.q(t, j));
                    i += iN;
                    break;
                case 19:
                case 24:
                case 31:
                    iN = t62.L(i4, (List) q72.q(t, j));
                    i += iN;
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 20 */:
                    iN = t62.x(i4, (List) q72.q(t, j));
                    i += iN;
                    break;
                case 21:
                    iN = t62.z(i4, (List) q72.q(t, j), false);
                    i += iN;
                    break;
                case 22:
                    iN = t62.F(i4, (List) q72.q(t, j), false);
                    i += iN;
                    break;
                case 25:
                    iN = t62.O(i4, (List) q72.q(t, j));
                    i += iN;
                    break;
                case 26:
                    iN = t62.P(i4, (List) q72.q(t, j));
                    i += iN;
                    break;
                case 27:
                    iN = t62.R(i4, (List) q72.q(t, j), O(i2));
                    i += iN;
                    break;
                case 28:
                    iN = t62.S(i4, (List) q72.q(t, j));
                    i += iN;
                    break;
                case 29:
                    iN = t62.H(i4, (List) q72.q(t, j), false);
                    i += iN;
                    break;
                case 30:
                    iN = t62.D(i4, (List) q72.q(t, j), false);
                    i += iN;
                    break;
                case 33:
                    iN = t62.J(i4, (List) q72.q(t, j), false);
                    i += iN;
                    break;
                case 34:
                    iN = t62.B(i4, (List) q72.q(t, j), false);
                    i += iN;
                    break;
                case 35:
                    iM = t62.M((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU = f42.u(iM) + f42.s(i4) + iM;
                        i += iU;
                    }
                    break;
                case 36:
                    iM = t62.K((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU = f42.u(iM) + f42.s(i4) + iM;
                        i += iU;
                    }
                    break;
                case 37:
                    iM = t62.w((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU = f42.u(iM) + f42.s(i4) + iM;
                        i += iU;
                    }
                    break;
                case 38:
                    iM = t62.y((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU = f42.u(iM) + f42.s(i4) + iM;
                        i += iU;
                    }
                    break;
                case 39:
                    iM = t62.E((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU = f42.u(iM) + f42.s(i4) + iM;
                        i += iU;
                    }
                    break;
                case 40:
                    iM = t62.M((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU = f42.u(iM) + f42.s(i4) + iM;
                        i += iU;
                    }
                    break;
                case 41:
                    iM = t62.K((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU = f42.u(iM) + f42.s(i4) + iM;
                        i += iU;
                    }
                    break;
                case 42:
                    List list = (List) unsafe.getObject(t, j);
                    Class<?> cls = t62.f7418a;
                    iM = list.size();
                    if (iM > 0) {
                        iU = f42.u(iM) + f42.s(i4) + iM;
                        i += iU;
                    }
                    break;
                case 43:
                    iM = t62.G((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU = f42.u(iM) + f42.s(i4) + iM;
                        i += iU;
                    }
                    break;
                case 44:
                    iM = t62.C((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU = f42.u(iM) + f42.s(i4) + iM;
                        i += iU;
                    }
                    break;
                case 45:
                    iM = t62.K((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU = f42.u(iM) + f42.s(i4) + iM;
                        i += iU;
                    }
                    break;
                case 46:
                    iM = t62.M((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU = f42.u(iM) + f42.s(i4) + iM;
                        i += iU;
                    }
                    break;
                case 47:
                    iM = t62.I((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU = f42.u(iM) + f42.s(i4) + iM;
                        i += iU;
                    }
                    break;
                case 48:
                    iM = t62.A((List) unsafe.getObject(t, j));
                    if (iM > 0) {
                        iU = f42.u(iM) + f42.s(i4) + iM;
                        i += iU;
                    }
                    break;
                case 49:
                    iN = t62.T(i4, (List) q72.q(t, j), O(i2));
                    i += iN;
                    break;
                case 50:
                    x52.a(i4, q72.q(t, j), P(i2));
                    break;
                case 51:
                    if (w(t, i4, i2)) {
                        iN = f42.u(i4 << 3) + 8;
                        i += iN;
                    }
                    break;
                case 52:
                    if (w(t, i4, i2)) {
                        iN = f42.u(i4 << 3) + 4;
                        i += iN;
                    }
                    break;
                case 53:
                    if (w(t, i4, i2)) {
                        jK = q(t, j);
                        iN = f42.v(jK) + f42.u(i4 << 3);
                        i += iN;
                    }
                    break;
                case 54:
                    if (w(t, i4, i2)) {
                        jK = q(t, j);
                        iN = f42.v(jK) + f42.u(i4 << 3);
                        i += iN;
                    }
                    break;
                case 55:
                    if (w(t, i4, i2)) {
                        iJ2 = p(t, j);
                        iU2 = f42.u(i4 << 3);
                        iW = f42.t(iJ2);
                        iN = iW + iU2;
                        i += iN;
                    }
                    break;
                case 56:
                    if (w(t, i4, i2)) {
                        iN = f42.u(i4 << 3) + 8;
                        i += iN;
                    }
                    break;
                case 57:
                    if (w(t, i4, i2)) {
                        iN = f42.u(i4 << 3) + 4;
                        i += iN;
                    }
                    break;
                case 58:
                    if (w(t, i4, i2)) {
                        iN = f42.u(i4 << 3) + 1;
                        i += iN;
                    }
                    break;
                case 59:
                    if (w(t, i4, i2)) {
                        objQ = q72.q(t, j);
                    }
                    break;
                case 60:
                    if (w(t, i4, i2)) {
                        iN = t62.Q(i4, q72.q(t, j), O(i2));
                        i += iN;
                    }
                    break;
                case 61:
                    if (w(t, i4, i2)) {
                        objQ = q72.q(t, j);
                        int iU4 = f42.u(i4 << 3);
                        int iM3 = ((x32) objQ).m();
                        iU = f42.u(iM3) + iM3 + iU4;
                        i += iU;
                    }
                    break;
                case 62:
                    if (w(t, i4, i2)) {
                        iJ = p(t, j);
                        iU2 = f42.u(i4 << 3);
                        iW = f42.u(iJ);
                        iN = iW + iU2;
                        i += iN;
                    }
                    break;
                case 63:
                    if (w(t, i4, i2)) {
                        iJ2 = p(t, j);
                        iU2 = f42.u(i4 << 3);
                        iW = f42.t(iJ2);
                        iN = iW + iU2;
                        i += iN;
                    }
                    break;
                case 64:
                    if (w(t, i4, i2)) {
                        iN = f42.u(i4 << 3) + 4;
                        i += iN;
                    }
                    break;
                case 65:
                    if (w(t, i4, i2)) {
                        iN = f42.u(i4 << 3) + 8;
                        i += iN;
                    }
                    break;
                case 66:
                    if (w(t, i4, i2)) {
                        iJ3 = p(t, j);
                        iU2 = f42.u(i4 << 3);
                        iJ = (iJ3 >> 31) ^ (iJ3 + iJ3);
                        iW = f42.u(iJ);
                        iN = iW + iU2;
                        i += iN;
                    }
                    break;
                case 67:
                    if (w(t, i4, i2)) {
                        jK2 = q(t, j);
                        iN = f42.v((jK2 >> 63) ^ (jK2 + jK2)) + f42.u(i4 << 3);
                        i += iN;
                    }
                    break;
                case 68:
                    if (w(t, i4, i2)) {
                        iN = f42.c(i4, (b62) q72.q(t, j), O(i2));
                        i += iN;
                    }
                    break;
            }
        }
        f72<?, ?> f72Var = this.m;
        return f72Var.q(f72Var.j(t)) + i;
    }

    /* JADX WARN: Code duplicated, block: B:156:0x025f  */
    /* JADX WARN: Code duplicated, block: B:159:0x0268  */
    /* JADX WARN: Code duplicated, block: B:161:0x0272 A[LOOP:9: B:154:0x025a->B:161:0x0272, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:295:0x0259 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x0274 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x01b1 -> B:95:0x0195). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:121:0x01f3 -> B:111:0x01cd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:160:0x0270 -> B:153:0x0259). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x013e -> B:63:0x011f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final int L(T r17, byte[] r18, int r19, int r20, int r21, int r22, int r23, int r24, long r25, int r27, long r28, c.d.b.a.e.a.k32 r30) throws c.d.b.a.e.a.j52 {
        /*
            Method dump skipped, instruction units count: 1086
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.e62.L(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, c.d.b.a.e.a.k32):int");
    }

    public final int M(Object obj, byte[] bArr, int i, int i2, int i3, long j) {
        Unsafe unsafe = q;
        Object objP = P(i3);
        Object object = unsafe.getObject(obj, j);
        if (!((w52) object).f8091b) {
            w52<K, V> w52VarA = w52.f8090c.a();
            x52.b(w52VarA, object);
            unsafe.putObject(obj, j, w52VarA);
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ca A[PHI: r2 r3 r15
      0x00ca: PHI (r2v44 int) = (r2v29 int), (r2v48 int) binds: [B:38:0x00c7, B:12:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x00ca: PHI (r3v21 java.lang.Object) = (r3v8 java.lang.Object), (r3v25 java.lang.Object) binds: [B:38:0x00c7, B:12:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x00ca: PHI (r15v7 java.lang.Object) = (r15v5 java.lang.Object), (r15v9 java.lang.Object) binds: [B:38:0x00c7, B:12:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    public final int N(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, k32 k32Var) throws j52 {
        int iK0;
        long jE;
        int iD;
        Object objValueOf;
        int iM;
        Object objC;
        Object object;
        Unsafe unsafe = q;
        long j2 = this.f4258a[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Double.valueOf(Double.longBitsToDouble(wh1.m1(bArr, i))));
                unsafe.putInt(t, j2, i4);
                return i + 8;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Float.valueOf(Float.intBitsToFloat(wh1.a1(bArr, i))));
                unsafe.putInt(t, j2, i4);
                return i + 4;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                iK0 = wh1.K0(bArr, i, k32Var);
                jE = k32Var.f5541b;
                objValueOf = Long.valueOf(jE);
                unsafe.putObject(t, j, objValueOf);
                unsafe.putInt(t, j2, i4);
                return iK0;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                iK0 = wh1.m(bArr, i, k32Var);
                iD = k32Var.f5540a;
                objValueOf = Integer.valueOf(iD);
                unsafe.putObject(t, j, objValueOf);
                unsafe.putInt(t, j2, i4);
                return iK0;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Long.valueOf(wh1.m1(bArr, i)));
                unsafe.putInt(t, j2, i4);
                return i + 8;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Integer.valueOf(wh1.a1(bArr, i)));
                unsafe.putInt(t, j2, i4);
                return i + 4;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                iK0 = wh1.K0(bArr, i, k32Var);
                objValueOf = Boolean.valueOf(k32Var.f5541b != 0);
                unsafe.putObject(t, j, objValueOf);
                unsafe.putInt(t, j2, i4);
                return iK0;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                iM = wh1.m(bArr, i, k32Var);
                int i9 = k32Var.f5540a;
                if (i9 == 0) {
                    objC = "";
                    unsafe.putObject(t, j, objC);
                } else {
                    if ((i6 & 536870912) != 0 && !v72.a(bArr, iM, iM + i9)) {
                        throw j52.g();
                    }
                    unsafe.putObject(t, j, new String(bArr, iM, i9, h52.f4926a));
                    iM += i9;
                }
                unsafe.putInt(t, j2, i4);
                return iM;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                iM = wh1.F1(O(i8), bArr, i, i2, k32Var);
                object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                objC = k32Var.f5542c;
                if (object != null) {
                    objC = h52.c(object, objC);
                }
                unsafe.putObject(t, j, objC);
                unsafe.putInt(t, j2, i4);
                return iM;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                iK0 = wh1.E1(bArr, i, k32Var);
                objValueOf = k32Var.f5542c;
                unsafe.putObject(t, j, objValueOf);
                unsafe.putInt(t, j2, i4);
                return iK0;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iM2 = wh1.m(bArr, i, k32Var);
                int i10 = k32Var.f5540a;
                a52 a52VarQ = Q(i8);
                if (a52VarQ == null || a52VarQ.b(i10)) {
                    unsafe.putObject(t, j, Integer.valueOf(i10));
                    unsafe.putInt(t, j2, i4);
                } else {
                    C(t).c(i3, Long.valueOf(i10));
                }
                return iM2;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                iK0 = wh1.m(bArr, i, k32Var);
                iD = a42.d(k32Var.f5540a);
                objValueOf = Integer.valueOf(iD);
                unsafe.putObject(t, j, objValueOf);
                unsafe.putInt(t, j2, i4);
                return iK0;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                iK0 = wh1.K0(bArr, i, k32Var);
                jE = a42.e(k32Var.f5541b);
                objValueOf = Long.valueOf(jE);
                unsafe.putObject(t, j, objValueOf);
                unsafe.putInt(t, j2, i4);
                return iK0;
            case 68:
                if (i5 != 3) {
                    return i;
                }
                iM = wh1.H1(O(i8), bArr, i, i2, (i3 & (-8)) | 4, k32Var);
                object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                objC = k32Var.f5542c;
                if (object != null) {
                    objC = h52.c(object, objC);
                }
                unsafe.putObject(t, j, objC);
                unsafe.putInt(t, j2, i4);
                return iM;
            default:
                return i;
        }
    }

    public final r62 O(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.f4259b;
        r62 r62Var = (r62) objArr[i3];
        if (r62Var != null) {
            return r62Var;
        }
        r62<T> r62VarA = j62.f5332c.a((Class) objArr[i3 + 1]);
        this.f4259b[i3] = r62VarA;
        return r62VarA;
    }

    public final Object P(int i) {
        int i2 = i / 3;
        return this.f4259b[i2 + i2];
    }

    public final a52 Q(int i) {
        int i2 = i / 3;
        return (a52) this.f4259b[i2 + i2 + 1];
    }

    /* JADX WARN: Code duplicated, block: B:100:0x025c  */
    /* JADX WARN: Code duplicated, block: B:107:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:110:0x02db A[PHI: r0 r19 r26 r27 r28
      0x02db: PHI (r0v19 int) = (r0v14 int), (r0v21 int) binds: [B:119:0x0326, B:108:0x02d8] A[DONT_GENERATE, DONT_INLINE]
      0x02db: PHI (r19v8 int) = (r19v6 int), (r19v9 int) binds: [B:119:0x0326, B:108:0x02d8] A[DONT_GENERATE, DONT_INLINE]
      0x02db: PHI (r26v2 int) = (r26v0 int), (r26v3 int) binds: [B:119:0x0326, B:108:0x02d8] A[DONT_GENERATE, DONT_INLINE]
      0x02db: PHI (r27v3 int) = (r27v1 int), (r27v4 int) binds: [B:119:0x0326, B:108:0x02d8] A[DONT_GENERATE, DONT_INLINE]
      0x02db: PHI (r28v6 sun.misc.Unsafe) = (r28v4 sun.misc.Unsafe), (r28v7 sun.misc.Unsafe) binds: [B:119:0x0326, B:108:0x02d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:111:0x02de  */
    /* JADX WARN: Code duplicated, block: B:113:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:118:0x030e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0328 A[PHI: r0 r19 r26 r27 r28
      0x0328: PHI (r0v18 int) = (r0v14 int), (r0v21 int) binds: [B:119:0x0326, B:108:0x02d8] A[DONT_GENERATE, DONT_INLINE]
      0x0328: PHI (r19v7 int) = (r19v6 int), (r19v9 int) binds: [B:119:0x0326, B:108:0x02d8] A[DONT_GENERATE, DONT_INLINE]
      0x0328: PHI (r26v1 int) = (r26v0 int), (r26v3 int) binds: [B:119:0x0326, B:108:0x02d8] A[DONT_GENERATE, DONT_INLINE]
      0x0328: PHI (r27v2 int) = (r27v1 int), (r27v4 int) binds: [B:119:0x0326, B:108:0x02d8] A[DONT_GENERATE, DONT_INLINE]
      0x0328: PHI (r28v5 sun.misc.Unsafe) = (r28v4 sun.misc.Unsafe), (r28v7 sun.misc.Unsafe) binds: [B:119:0x0326, B:108:0x02d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:133:0x00a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x011f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x0143 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0163 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0184 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x019b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x01bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x01f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x020d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x0247 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x02fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x004c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x01ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x01ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x01ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x01ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x01ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x01ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x01ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x01ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x022a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x022a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x022a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x022a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x0296 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0289 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    /* JADX WARN: Code duplicated, block: B:24:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0081  */
    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    /* JADX WARN: Code duplicated, block: B:28:0x008c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0095  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00da  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:43:0x0102  */
    /* JADX WARN: Code duplicated, block: B:46:0x0113  */
    /* JADX WARN: Code duplicated, block: B:50:0x012d A[PHI: r0 r6 r10 r19 r20 r25
      0x012d: PHI (r0v54 int) = (r0v48 int), (r0v49 int), (r0v52 int), (r0v56 int) binds: [B:57:0x014e, B:56:0x0149, B:49:0x012b, B:45:0x010e] A[DONT_GENERATE, DONT_INLINE]
      0x012d: PHI (r6v27 sun.misc.Unsafe) = (r6v24 sun.misc.Unsafe), (r6v24 sun.misc.Unsafe), (r6v25 sun.misc.Unsafe), (r6v28 sun.misc.Unsafe) binds: [B:57:0x014e, B:56:0x0149, B:49:0x012b, B:45:0x010e] A[DONT_GENERATE, DONT_INLINE]
      0x012d: PHI (r10v22 int) = (r10v19 int), (r10v19 int), (r10v20 int), (r10v23 int) binds: [B:57:0x014e, B:56:0x0149, B:49:0x012b, B:45:0x010e] A[DONT_GENERATE, DONT_INLINE]
      0x012d: PHI (r19v26 int) = (r19v23 int), (r19v23 int), (r19v24 int), (r19v27 int) binds: [B:57:0x014e, B:56:0x0149, B:49:0x012b, B:45:0x010e] A[DONT_GENERATE, DONT_INLINE]
      0x012d: PHI (r20v17 int) = (r20v14 int), (r20v14 int), (r20v15 int), (r20v18 int) binds: [B:57:0x014e, B:56:0x0149, B:49:0x012b, B:45:0x010e] A[DONT_GENERATE, DONT_INLINE]
      0x012d: PHI (r25v13 int) = (r25v10 int), (r25v10 int), (r25v11 int), (r25v14 int) binds: [B:57:0x014e, B:56:0x0149, B:49:0x012b, B:45:0x010e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x0130  */
    /* JADX WARN: Code duplicated, block: B:52:0x0137  */
    /* JADX WARN: Code duplicated, block: B:56:0x0149  */
    /* JADX WARN: Code duplicated, block: B:57:0x014e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0158  */
    /* JADX WARN: Code duplicated, block: B:63:0x016f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0171  */
    /* JADX WARN: Code duplicated, block: B:66:0x0179  */
    /* JADX WARN: Code duplicated, block: B:69:0x018f  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:85:0x0200  */
    /* JADX WARN: Code duplicated, block: B:91:0x0233  */
    /* JADX WARN: Code duplicated, block: B:93:0x0244  */
    /* JADX WARN: Code duplicated, block: B:97:0x0253  */
    /* JADX WARN: Code duplicated, block: B:99:0x0259  */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0098. Please report as an issue. */
    public final int R(T t, byte[] bArr, int i, int i2, k32 k32Var) throws j52 {
        int i3;
        int iN0;
        int iY;
        int i4;
        int i5;
        int i6;
        Unsafe unsafe;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int i10;
        Unsafe unsafe2;
        long j;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        f52 f52VarH;
        int i20;
        Unsafe unsafe3;
        int size;
        int i21;
        int i22;
        int i23;
        int i24;
        Unsafe unsafe4;
        int i25;
        Unsafe unsafe5;
        int i26;
        int i27;
        int iK0;
        int iM;
        boolean z;
        Object object;
        Object objC;
        int iD;
        Unsafe unsafe6;
        e62<T> e62Var = this;
        T t2 = t;
        byte[] bArr2 = bArr;
        int i28 = i2;
        k32 k32Var2 = k32Var;
        Unsafe unsafe7 = q;
        int i29 = -1;
        int i30 = 1048575;
        int iO1 = i;
        int i31 = 1048575;
        int i32 = -1;
        int i33 = 0;
        int i34 = 0;
        while (iO1 < i28) {
            int i35 = iO1 + 1;
            byte b2 = bArr2[iO1];
            if (b2 < 0) {
                iN0 = wh1.n0(b2, bArr2, i35, k32Var2);
                i3 = k32Var2.f5540a;
            } else {
                i3 = b2;
                iN0 = i35;
            }
            int i36 = i3 >>> 3;
            int i37 = i3 & 7;
            if (i36 > i32) {
                int i38 = i33 / 3;
                if (i36 < e62Var.f4260c || i36 > e62Var.f4261d) {
                    i4 = i29;
                } else {
                    iY = e62Var.z(i36, i38);
                }
                if (i4 == i29) {
                    i5 = iN0;
                    i6 = i36;
                    unsafe = unsafe7;
                    i7 = i29;
                    i8 = 0;
                } else {
                    iArr = e62Var.f4258a;
                    i9 = iArr[i4 + 1];
                    i10 = (i9 >>> 20) & 255;
                    unsafe2 = unsafe7;
                    j = i9 & i30;
                    if (i10 <= 17) {
                        int i39 = iArr[i4 + 2];
                        i22 = 1 << (i39 >>> 20);
                        i12 = 1048575;
                        i23 = i39 & 1048575;
                        i24 = i4;
                        if (i23 != i31) {
                            if (i31 != 1048575) {
                                long j2 = i31;
                                unsafe6 = unsafe2;
                                unsafe6.putInt(t2, j2, i34);
                            } else {
                                unsafe6 = unsafe2;
                            }
                            if (i23 != 1048575) {
                                i34 = unsafe6.getInt(t2, i23);
                            }
                            unsafe4 = unsafe6;
                            i31 = i23;
                        } else {
                            unsafe4 = unsafe2;
                        }
                        switch (i10) {
                            case 0:
                                i12 = 1048575;
                                i25 = i31;
                                i8 = i24;
                                i6 = i36;
                                unsafe5 = unsafe4;
                                i26 = iN0;
                                if (i37 == 1) {
                                    i5 = i26;
                                    unsafe = unsafe5;
                                    i31 = i25;
                                    i7 = -1;
                                } else {
                                    q72.p(t2, j, Double.longBitsToDouble(wh1.m1(bArr2, i26)));
                                    i27 = i26 + 8;
                                    i34 |= i22;
                                    iK0 = i27;
                                    i20 = i8;
                                    iO1 = iK0;
                                    int i40 = i25;
                                    unsafe3 = unsafe5;
                                    i31 = i40;
                                    unsafe7 = unsafe3;
                                    i32 = i6;
                                    i33 = i20;
                                    i30 = i12;
                                    i29 = -1;
                                }
                                break;
                            case 1:
                                i12 = 1048575;
                                i25 = i31;
                                i8 = i24;
                                i6 = i36;
                                unsafe5 = unsafe4;
                                i26 = iN0;
                                if (i37 == 5) {
                                    i5 = i26;
                                    unsafe = unsafe5;
                                    i31 = i25;
                                    i7 = -1;
                                } else {
                                    q72.f6830e.f(t2, j, Float.intBitsToFloat(wh1.a1(bArr2, i26)));
                                    i27 = i26 + 4;
                                    i34 |= i22;
                                    iK0 = i27;
                                    i20 = i8;
                                    iO1 = iK0;
                                    int i41 = i25;
                                    unsafe3 = unsafe5;
                                    i31 = i41;
                                    unsafe7 = unsafe3;
                                    i32 = i6;
                                    i33 = i20;
                                    i30 = i12;
                                    i29 = -1;
                                }
                                break;
                            case 2:
                            case 3:
                                i12 = 1048575;
                                i25 = i31;
                                i8 = i24;
                                i6 = i36;
                                unsafe5 = unsafe4;
                                i26 = iN0;
                                if (i37 == 0) {
                                    i5 = i26;
                                    unsafe = unsafe5;
                                    i31 = i25;
                                    i7 = -1;
                                } else {
                                    iK0 = wh1.K0(bArr2, i26, k32Var2);
                                    unsafe5.putLong(t, j, k32Var2.f5541b);
                                    i34 |= i22;
                                    i20 = i8;
                                    iO1 = iK0;
                                    int i42 = i25;
                                    unsafe3 = unsafe5;
                                    i31 = i42;
                                    unsafe7 = unsafe3;
                                    i32 = i6;
                                    i33 = i20;
                                    i30 = i12;
                                    i29 = -1;
                                }
                                break;
                            case 4:
                            case 11:
                                i25 = i31;
                                i8 = i24;
                                i6 = i36;
                                unsafe5 = unsafe4;
                                i26 = iN0;
                                if (i37 == 0) {
                                    i5 = i26;
                                    unsafe = unsafe5;
                                    i31 = i25;
                                    i7 = -1;
                                } else {
                                    iM = wh1.m(bArr2, i26, k32Var2);
                                    iD = k32Var2.f5540a;
                                    unsafe5.putInt(t2, j, iD);
                                    i27 = iM;
                                    i34 |= i22;
                                    iK0 = i27;
                                    i20 = i8;
                                    iO1 = iK0;
                                    int i43 = i25;
                                    unsafe3 = unsafe5;
                                    i31 = i43;
                                    unsafe7 = unsafe3;
                                    i32 = i6;
                                    i33 = i20;
                                    i30 = i12;
                                    i29 = -1;
                                }
                                break;
                            case 5:
                            case 14:
                                i12 = 1048575;
                                i25 = i31;
                                i8 = i24;
                                i6 = i36;
                                unsafe5 = unsafe4;
                                if (i37 == 1) {
                                    i26 = iN0;
                                    i5 = i26;
                                    unsafe = unsafe5;
                                    i31 = i25;
                                    i7 = -1;
                                } else {
                                    unsafe5.putLong(t, j, wh1.m1(bArr2, iN0));
                                    i27 = iN0 + 8;
                                    i34 |= i22;
                                    iK0 = i27;
                                    i20 = i8;
                                    iO1 = iK0;
                                    int i44 = i25;
                                    unsafe3 = unsafe5;
                                    i31 = i44;
                                    unsafe7 = unsafe3;
                                    i32 = i6;
                                    i33 = i20;
                                    i30 = i12;
                                    i29 = -1;
                                }
                                break;
                            case 6:
                            case 13:
                                i12 = 1048575;
                                i25 = i31;
                                i8 = i24;
                                i6 = i36;
                                unsafe5 = unsafe4;
                                if (i37 == 5) {
                                    i26 = iN0;
                                    i5 = i26;
                                    unsafe = unsafe5;
                                    i31 = i25;
                                    i7 = -1;
                                } else {
                                    unsafe5.putInt(t2, j, wh1.a1(bArr2, iN0));
                                    i27 = iN0 + 4;
                                    i34 |= i22;
                                    iK0 = i27;
                                    i20 = i8;
                                    iO1 = iK0;
                                    int i45 = i25;
                                    unsafe3 = unsafe5;
                                    i31 = i45;
                                    unsafe7 = unsafe3;
                                    i32 = i6;
                                    i33 = i20;
                                    i30 = i12;
                                    i29 = -1;
                                }
                                break;
                            case 7:
                                i12 = 1048575;
                                i25 = i31;
                                i8 = i24;
                                i6 = i36;
                                unsafe5 = unsafe4;
                                if (i37 == 0) {
                                    i26 = iN0;
                                    i5 = i26;
                                    unsafe = unsafe5;
                                    i31 = i25;
                                    i7 = -1;
                                } else {
                                    iM = wh1.K0(bArr2, iN0, k32Var2);
                                    if (k32Var2.f5541b != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    q72.f6830e.d(t2, j, z);
                                    i27 = iM;
                                    i34 |= i22;
                                    iK0 = i27;
                                    i20 = i8;
                                    iO1 = iK0;
                                    int i46 = i25;
                                    unsafe3 = unsafe5;
                                    i31 = i46;
                                    unsafe7 = unsafe3;
                                    i32 = i6;
                                    i33 = i20;
                                    i30 = i12;
                                    i29 = -1;
                                }
                                break;
                            case 8:
                                i12 = 1048575;
                                i25 = i31;
                                i8 = i24;
                                i6 = i36;
                                unsafe5 = unsafe4;
                                if (i37 == 2) {
                                    i26 = iN0;
                                    i5 = i26;
                                    unsafe = unsafe5;
                                    i31 = i25;
                                    i7 = -1;
                                } else {
                                    if ((i9 & 536870912) == 0) {
                                        iM = wh1.t1(bArr2, iN0, k32Var2);
                                    } else {
                                        iM = wh1.y1(bArr2, iN0, k32Var2);
                                    }
                                    objC = k32Var2.f5542c;
                                    unsafe5.putObject(t2, j, objC);
                                    i27 = iM;
                                    i34 |= i22;
                                    iK0 = i27;
                                    i20 = i8;
                                    iO1 = iK0;
                                    int i47 = i25;
                                    unsafe3 = unsafe5;
                                    i31 = i47;
                                    unsafe7 = unsafe3;
                                    i32 = i6;
                                    i33 = i20;
                                    i30 = i12;
                                    i29 = -1;
                                }
                                break;
                            case 9:
                                i12 = 1048575;
                                i25 = i31;
                                i8 = i24;
                                i6 = i36;
                                unsafe5 = unsafe4;
                                if (i37 == 2) {
                                    i26 = iN0;
                                    i5 = i26;
                                    unsafe = unsafe5;
                                    i31 = i25;
                                    i7 = -1;
                                } else {
                                    iM = wh1.F1(e62Var.O(i8), bArr2, iN0, i28, k32Var2);
                                    object = unsafe5.getObject(t2, j);
                                    if (object == null) {
                                        objC = k32Var2.f5542c;
                                    } else {
                                        objC = h52.c(object, k32Var2.f5542c);
                                    }
                                    unsafe5.putObject(t2, j, objC);
                                    i27 = iM;
                                    i34 |= i22;
                                    iK0 = i27;
                                    i20 = i8;
                                    iO1 = iK0;
                                    int i48 = i25;
                                    unsafe3 = unsafe5;
                                    i31 = i48;
                                    unsafe7 = unsafe3;
                                    i32 = i6;
                                    i33 = i20;
                                    i30 = i12;
                                    i29 = -1;
                                }
                                break;
                            case 10:
                                i12 = 1048575;
                                i25 = i31;
                                i8 = i24;
                                i6 = i36;
                                unsafe5 = unsafe4;
                                if (i37 == 2) {
                                    i26 = iN0;
                                    i5 = i26;
                                    unsafe = unsafe5;
                                    i31 = i25;
                                    i7 = -1;
                                } else {
                                    iM = wh1.E1(bArr2, iN0, k32Var2);
                                    objC = k32Var2.f5542c;
                                    unsafe5.putObject(t2, j, objC);
                                    i27 = iM;
                                    i34 |= i22;
                                    iK0 = i27;
                                    i20 = i8;
                                    iO1 = iK0;
                                    int i49 = i25;
                                    unsafe3 = unsafe5;
                                    i31 = i49;
                                    unsafe7 = unsafe3;
                                    i32 = i6;
                                    i33 = i20;
                                    i30 = i12;
                                    i29 = -1;
                                }
                                break;
                            case 12:
                                i25 = i31;
                                i8 = i24;
                                i6 = i36;
                                unsafe5 = unsafe4;
                                if (i37 == 0) {
                                    i26 = iN0;
                                    i5 = i26;
                                    unsafe = unsafe5;
                                    i31 = i25;
                                    i7 = -1;
                                } else {
                                    iM = wh1.m(bArr2, iN0, k32Var2);
                                    iD = k32Var2.f5540a;
                                    unsafe5.putInt(t2, j, iD);
                                    i27 = iM;
                                    i34 |= i22;
                                    iK0 = i27;
                                    i20 = i8;
                                    iO1 = iK0;
                                    int i410 = i25;
                                    unsafe3 = unsafe5;
                                    i31 = i410;
                                    unsafe7 = unsafe3;
                                    i32 = i6;
                                    i33 = i20;
                                    i30 = i12;
                                    i29 = -1;
                                }
                                break;
                            case 15:
                                i12 = 1048575;
                                i25 = i31;
                                i8 = i24;
                                i6 = i36;
                                unsafe5 = unsafe4;
                                if (i37 == 0) {
                                    i26 = iN0;
                                    i5 = i26;
                                    unsafe = unsafe5;
                                    i31 = i25;
                                    i7 = -1;
                                } else {
                                    iM = wh1.m(bArr2, iN0, k32Var2);
                                    iD = a42.d(k32Var2.f5540a);
                                    unsafe5.putInt(t2, j, iD);
                                    i27 = iM;
                                    i34 |= i22;
                                    iK0 = i27;
                                    i20 = i8;
                                    iO1 = iK0;
                                    int i411 = i25;
                                    unsafe3 = unsafe5;
                                    i31 = i411;
                                    unsafe7 = unsafe3;
                                    i32 = i6;
                                    i33 = i20;
                                    i30 = i12;
                                    i29 = -1;
                                }
                                break;
                            case 16:
                                if (i37 == 0) {
                                    i25 = i31;
                                    i6 = i36;
                                    unsafe5 = unsafe4;
                                    i26 = iN0;
                                    i8 = i24;
                                    i5 = i26;
                                    unsafe = unsafe5;
                                    i31 = i25;
                                    i7 = -1;
                                } else {
                                    int iK1 = wh1.K0(bArr2, iN0, k32Var2);
                                    i25 = i31;
                                    unsafe5 = unsafe4;
                                    i6 = i36;
                                    i12 = 1048575;
                                    unsafe4.putLong(t, j, a42.e(k32Var2.f5541b));
                                    i34 |= i22;
                                    iK0 = iK1;
                                    i8 = i24;
                                    i20 = i8;
                                    iO1 = iK0;
                                    int i412 = i25;
                                    unsafe3 = unsafe5;
                                    i31 = i412;
                                    unsafe7 = unsafe3;
                                    i32 = i6;
                                    i33 = i20;
                                    i30 = i12;
                                    i29 = -1;
                                }
                                break;
                            default:
                                i25 = i31;
                                i8 = i24;
                                i6 = i36;
                                unsafe5 = unsafe4;
                                i26 = iN0;
                                i5 = i26;
                                unsafe = unsafe5;
                                i31 = i25;
                                i7 = -1;
                                break;
                        }
                    } else {
                        i6 = i36;
                        i11 = iN0;
                        i12 = 1048575;
                        i13 = i4;
                        i14 = i31;
                        if (i10 == 27) {
                            i15 = i13;
                            if (i10 <= 49) {
                                i17 = i14;
                                i18 = i34;
                                unsafe = unsafe2;
                                i7 = -1;
                                iO1 = L(t, bArr, i11, i2, i3, i6, i37, i15, i9, i10, j, k32Var);
                                if (iO1 != i11) {
                                    i33 = i15;
                                    i31 = i17;
                                    i34 = i18;
                                } else {
                                    i19 = iO1;
                                    i5 = i19;
                                    i8 = i15;
                                    i31 = i17;
                                    i34 = i18;
                                }
                            } else {
                                i16 = i11;
                                i17 = i14;
                                i18 = i34;
                                unsafe = unsafe2;
                                i7 = -1;
                                if (i10 == 50) {
                                    iO1 = N(t, bArr, i16, i2, i3, i6, i37, i9, i10, j, i15, k32Var);
                                    if (iO1 != i16) {
                                        i33 = i15;
                                        i31 = i17;
                                        i34 = i18;
                                    } else {
                                        i19 = iO1;
                                        i5 = i19;
                                        i8 = i15;
                                        i31 = i17;
                                        i34 = i18;
                                    }
                                } else if (i37 == 2) {
                                    M(t, bArr, i16, i2, i15, j);
                                    throw null;
                                }
                            }
                            e62Var = this;
                            t2 = t;
                            bArr2 = bArr;
                            i28 = i2;
                            k32Var2 = k32Var;
                            i29 = i7;
                            i32 = i6;
                            unsafe7 = unsafe;
                            i30 = 1048575;
                        } else if (i37 == 2) {
                            f52VarH = (f52) unsafe2.getObject(t2, j);
                            if (!f52VarH.zza()) {
                                size = f52VarH.size();
                                if (size == 0) {
                                    i21 = 10;
                                } else {
                                    i21 = size + size;
                                }
                                f52VarH = f52VarH.h(i21);
                                unsafe2.putObject(t2, j, f52VarH);
                            }
                            i20 = i13;
                            unsafe3 = unsafe2;
                            iO1 = wh1.N1(e62Var.O(i13), i3, bArr, i11, i2, f52VarH, k32Var);
                            i31 = i14;
                            unsafe7 = unsafe3;
                            i32 = i6;
                            i33 = i20;
                            i30 = i12;
                            i29 = -1;
                        } else {
                            i15 = i13;
                            i16 = i11;
                            unsafe = unsafe2;
                            i18 = i34;
                            i17 = i14;
                            i7 = -1;
                        }
                        i19 = i16;
                        i5 = i19;
                        i8 = i15;
                        i31 = i17;
                        i34 = i18;
                    }
                }
                iO1 = wh1.O1(i3, bArr, i5, i2, C(t), k32Var);
                i33 = i8;
                e62Var = this;
                t2 = t;
                bArr2 = bArr;
                i28 = i2;
                k32Var2 = k32Var;
                i29 = i7;
                i32 = i6;
                unsafe7 = unsafe;
                i30 = 1048575;
            } else {
                iY = e62Var.y(i36);
            }
            i4 = iY;
            if (i4 == i29) {
                i5 = iN0;
                i6 = i36;
                unsafe = unsafe7;
                i7 = i29;
                i8 = 0;
            } else {
                iArr = e62Var.f4258a;
                i9 = iArr[i4 + 1];
                i10 = (i9 >>> 20) & 255;
                unsafe2 = unsafe7;
                j = i9 & i30;
                if (i10 <= 17) {
                    int i310 = iArr[i4 + 2];
                    i22 = 1 << (i310 >>> 20);
                    i12 = 1048575;
                    i23 = i310 & 1048575;
                    i24 = i4;
                    if (i23 != i31) {
                        if (i31 != 1048575) {
                            long j3 = i31;
                            unsafe6 = unsafe2;
                            unsafe6.putInt(t2, j3, i34);
                        } else {
                            unsafe6 = unsafe2;
                        }
                        if (i23 != 1048575) {
                            i34 = unsafe6.getInt(t2, i23);
                        }
                        unsafe4 = unsafe6;
                        i31 = i23;
                    } else {
                        unsafe4 = unsafe2;
                    }
                    switch (i10) {
                        case 0:
                            i12 = 1048575;
                            i25 = i31;
                            i8 = i24;
                            i6 = i36;
                            unsafe5 = unsafe4;
                            i26 = iN0;
                            if (i37 == 1) {
                                i5 = i26;
                                unsafe = unsafe5;
                                i31 = i25;
                                i7 = -1;
                            } else {
                                q72.p(t2, j, Double.longBitsToDouble(wh1.m1(bArr2, i26)));
                                i27 = i26 + 8;
                                i34 |= i22;
                                iK0 = i27;
                                i20 = i8;
                                iO1 = iK0;
                                int i413 = i25;
                                unsafe3 = unsafe5;
                                i31 = i413;
                                unsafe7 = unsafe3;
                                i32 = i6;
                                i33 = i20;
                                i30 = i12;
                                i29 = -1;
                            }
                            break;
                        case 1:
                            i12 = 1048575;
                            i25 = i31;
                            i8 = i24;
                            i6 = i36;
                            unsafe5 = unsafe4;
                            i26 = iN0;
                            if (i37 == 5) {
                                i5 = i26;
                                unsafe = unsafe5;
                                i31 = i25;
                                i7 = -1;
                            } else {
                                q72.f6830e.f(t2, j, Float.intBitsToFloat(wh1.a1(bArr2, i26)));
                                i27 = i26 + 4;
                                i34 |= i22;
                                iK0 = i27;
                                i20 = i8;
                                iO1 = iK0;
                                int i414 = i25;
                                unsafe3 = unsafe5;
                                i31 = i414;
                                unsafe7 = unsafe3;
                                i32 = i6;
                                i33 = i20;
                                i30 = i12;
                                i29 = -1;
                            }
                            break;
                        case 2:
                        case 3:
                            i12 = 1048575;
                            i25 = i31;
                            i8 = i24;
                            i6 = i36;
                            unsafe5 = unsafe4;
                            i26 = iN0;
                            if (i37 == 0) {
                                i5 = i26;
                                unsafe = unsafe5;
                                i31 = i25;
                                i7 = -1;
                            } else {
                                iK0 = wh1.K0(bArr2, i26, k32Var2);
                                unsafe5.putLong(t, j, k32Var2.f5541b);
                                i34 |= i22;
                                i20 = i8;
                                iO1 = iK0;
                                int i415 = i25;
                                unsafe3 = unsafe5;
                                i31 = i415;
                                unsafe7 = unsafe3;
                                i32 = i6;
                                i33 = i20;
                                i30 = i12;
                                i29 = -1;
                            }
                            break;
                        case 4:
                        case 11:
                            i25 = i31;
                            i8 = i24;
                            i6 = i36;
                            unsafe5 = unsafe4;
                            i26 = iN0;
                            if (i37 == 0) {
                                i5 = i26;
                                unsafe = unsafe5;
                                i31 = i25;
                                i7 = -1;
                            } else {
                                iM = wh1.m(bArr2, i26, k32Var2);
                                iD = k32Var2.f5540a;
                                unsafe5.putInt(t2, j, iD);
                                i27 = iM;
                                i34 |= i22;
                                iK0 = i27;
                                i20 = i8;
                                iO1 = iK0;
                                int i416 = i25;
                                unsafe3 = unsafe5;
                                i31 = i416;
                                unsafe7 = unsafe3;
                                i32 = i6;
                                i33 = i20;
                                i30 = i12;
                                i29 = -1;
                            }
                            break;
                        case 5:
                        case 14:
                            i12 = 1048575;
                            i25 = i31;
                            i8 = i24;
                            i6 = i36;
                            unsafe5 = unsafe4;
                            if (i37 == 1) {
                                i26 = iN0;
                                i5 = i26;
                                unsafe = unsafe5;
                                i31 = i25;
                                i7 = -1;
                            } else {
                                unsafe5.putLong(t, j, wh1.m1(bArr2, iN0));
                                i27 = iN0 + 8;
                                i34 |= i22;
                                iK0 = i27;
                                i20 = i8;
                                iO1 = iK0;
                                int i417 = i25;
                                unsafe3 = unsafe5;
                                i31 = i417;
                                unsafe7 = unsafe3;
                                i32 = i6;
                                i33 = i20;
                                i30 = i12;
                                i29 = -1;
                            }
                            break;
                        case 6:
                        case 13:
                            i12 = 1048575;
                            i25 = i31;
                            i8 = i24;
                            i6 = i36;
                            unsafe5 = unsafe4;
                            if (i37 == 5) {
                                i26 = iN0;
                                i5 = i26;
                                unsafe = unsafe5;
                                i31 = i25;
                                i7 = -1;
                            } else {
                                unsafe5.putInt(t2, j, wh1.a1(bArr2, iN0));
                                i27 = iN0 + 4;
                                i34 |= i22;
                                iK0 = i27;
                                i20 = i8;
                                iO1 = iK0;
                                int i418 = i25;
                                unsafe3 = unsafe5;
                                i31 = i418;
                                unsafe7 = unsafe3;
                                i32 = i6;
                                i33 = i20;
                                i30 = i12;
                                i29 = -1;
                            }
                            break;
                        case 7:
                            i12 = 1048575;
                            i25 = i31;
                            i8 = i24;
                            i6 = i36;
                            unsafe5 = unsafe4;
                            if (i37 == 0) {
                                i26 = iN0;
                                i5 = i26;
                                unsafe = unsafe5;
                                i31 = i25;
                                i7 = -1;
                            } else {
                                iM = wh1.K0(bArr2, iN0, k32Var2);
                                if (k32Var2.f5541b != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                q72.f6830e.d(t2, j, z);
                                i27 = iM;
                                i34 |= i22;
                                iK0 = i27;
                                i20 = i8;
                                iO1 = iK0;
                                int i419 = i25;
                                unsafe3 = unsafe5;
                                i31 = i419;
                                unsafe7 = unsafe3;
                                i32 = i6;
                                i33 = i20;
                                i30 = i12;
                                i29 = -1;
                            }
                            break;
                        case 8:
                            i12 = 1048575;
                            i25 = i31;
                            i8 = i24;
                            i6 = i36;
                            unsafe5 = unsafe4;
                            if (i37 == 2) {
                                i26 = iN0;
                                i5 = i26;
                                unsafe = unsafe5;
                                i31 = i25;
                                i7 = -1;
                            } else {
                                if ((i9 & 536870912) == 0) {
                                    iM = wh1.t1(bArr2, iN0, k32Var2);
                                } else {
                                    iM = wh1.y1(bArr2, iN0, k32Var2);
                                }
                                objC = k32Var2.f5542c;
                                unsafe5.putObject(t2, j, objC);
                                i27 = iM;
                                i34 |= i22;
                                iK0 = i27;
                                i20 = i8;
                                iO1 = iK0;
                                int i4110 = i25;
                                unsafe3 = unsafe5;
                                i31 = i4110;
                                unsafe7 = unsafe3;
                                i32 = i6;
                                i33 = i20;
                                i30 = i12;
                                i29 = -1;
                            }
                            break;
                        case 9:
                            i12 = 1048575;
                            i25 = i31;
                            i8 = i24;
                            i6 = i36;
                            unsafe5 = unsafe4;
                            if (i37 == 2) {
                                i26 = iN0;
                                i5 = i26;
                                unsafe = unsafe5;
                                i31 = i25;
                                i7 = -1;
                            } else {
                                iM = wh1.F1(e62Var.O(i8), bArr2, iN0, i28, k32Var2);
                                object = unsafe5.getObject(t2, j);
                                if (object == null) {
                                    objC = k32Var2.f5542c;
                                } else {
                                    objC = h52.c(object, k32Var2.f5542c);
                                }
                                unsafe5.putObject(t2, j, objC);
                                i27 = iM;
                                i34 |= i22;
                                iK0 = i27;
                                i20 = i8;
                                iO1 = iK0;
                                int i4111 = i25;
                                unsafe3 = unsafe5;
                                i31 = i4111;
                                unsafe7 = unsafe3;
                                i32 = i6;
                                i33 = i20;
                                i30 = i12;
                                i29 = -1;
                            }
                            break;
                        case 10:
                            i12 = 1048575;
                            i25 = i31;
                            i8 = i24;
                            i6 = i36;
                            unsafe5 = unsafe4;
                            if (i37 == 2) {
                                i26 = iN0;
                                i5 = i26;
                                unsafe = unsafe5;
                                i31 = i25;
                                i7 = -1;
                            } else {
                                iM = wh1.E1(bArr2, iN0, k32Var2);
                                objC = k32Var2.f5542c;
                                unsafe5.putObject(t2, j, objC);
                                i27 = iM;
                                i34 |= i22;
                                iK0 = i27;
                                i20 = i8;
                                iO1 = iK0;
                                int i4112 = i25;
                                unsafe3 = unsafe5;
                                i31 = i4112;
                                unsafe7 = unsafe3;
                                i32 = i6;
                                i33 = i20;
                                i30 = i12;
                                i29 = -1;
                            }
                            break;
                        case 12:
                            i25 = i31;
                            i8 = i24;
                            i6 = i36;
                            unsafe5 = unsafe4;
                            if (i37 == 0) {
                                i26 = iN0;
                                i5 = i26;
                                unsafe = unsafe5;
                                i31 = i25;
                                i7 = -1;
                            } else {
                                iM = wh1.m(bArr2, iN0, k32Var2);
                                iD = k32Var2.f5540a;
                                unsafe5.putInt(t2, j, iD);
                                i27 = iM;
                                i34 |= i22;
                                iK0 = i27;
                                i20 = i8;
                                iO1 = iK0;
                                int i4113 = i25;
                                unsafe3 = unsafe5;
                                i31 = i4113;
                                unsafe7 = unsafe3;
                                i32 = i6;
                                i33 = i20;
                                i30 = i12;
                                i29 = -1;
                            }
                            break;
                        case 15:
                            i12 = 1048575;
                            i25 = i31;
                            i8 = i24;
                            i6 = i36;
                            unsafe5 = unsafe4;
                            if (i37 == 0) {
                                i26 = iN0;
                                i5 = i26;
                                unsafe = unsafe5;
                                i31 = i25;
                                i7 = -1;
                            } else {
                                iM = wh1.m(bArr2, iN0, k32Var2);
                                iD = a42.d(k32Var2.f5540a);
                                unsafe5.putInt(t2, j, iD);
                                i27 = iM;
                                i34 |= i22;
                                iK0 = i27;
                                i20 = i8;
                                iO1 = iK0;
                                int i4114 = i25;
                                unsafe3 = unsafe5;
                                i31 = i4114;
                                unsafe7 = unsafe3;
                                i32 = i6;
                                i33 = i20;
                                i30 = i12;
                                i29 = -1;
                            }
                            break;
                        case 16:
                            if (i37 == 0) {
                                i25 = i31;
                                i6 = i36;
                                unsafe5 = unsafe4;
                                i26 = iN0;
                                i8 = i24;
                                i5 = i26;
                                unsafe = unsafe5;
                                i31 = i25;
                                i7 = -1;
                            } else {
                                int iK2 = wh1.K0(bArr2, iN0, k32Var2);
                                i25 = i31;
                                unsafe5 = unsafe4;
                                i6 = i36;
                                i12 = 1048575;
                                unsafe4.putLong(t, j, a42.e(k32Var2.f5541b));
                                i34 |= i22;
                                iK0 = iK2;
                                i8 = i24;
                                i20 = i8;
                                iO1 = iK0;
                                int i4115 = i25;
                                unsafe3 = unsafe5;
                                i31 = i4115;
                                unsafe7 = unsafe3;
                                i32 = i6;
                                i33 = i20;
                                i30 = i12;
                                i29 = -1;
                            }
                            break;
                        default:
                            i25 = i31;
                            i8 = i24;
                            i6 = i36;
                            unsafe5 = unsafe4;
                            i26 = iN0;
                            i5 = i26;
                            unsafe = unsafe5;
                            i31 = i25;
                            i7 = -1;
                            break;
                    }
                } else {
                    i6 = i36;
                    i11 = iN0;
                    i12 = 1048575;
                    i13 = i4;
                    i14 = i31;
                    if (i10 == 27) {
                        i15 = i13;
                        if (i10 <= 49) {
                            i17 = i14;
                            i18 = i34;
                            unsafe = unsafe2;
                            i7 = -1;
                            iO1 = L(t, bArr, i11, i2, i3, i6, i37, i15, i9, i10, j, k32Var);
                            if (iO1 != i11) {
                                i33 = i15;
                                i31 = i17;
                                i34 = i18;
                            } else {
                                i19 = iO1;
                                i5 = i19;
                                i8 = i15;
                                i31 = i17;
                                i34 = i18;
                            }
                        } else {
                            i16 = i11;
                            i17 = i14;
                            i18 = i34;
                            unsafe = unsafe2;
                            i7 = -1;
                            if (i10 == 50) {
                                iO1 = N(t, bArr, i16, i2, i3, i6, i37, i9, i10, j, i15, k32Var);
                                if (iO1 != i16) {
                                    i33 = i15;
                                    i31 = i17;
                                    i34 = i18;
                                } else {
                                    i19 = iO1;
                                    i5 = i19;
                                    i8 = i15;
                                    i31 = i17;
                                    i34 = i18;
                                }
                            } else if (i37 == 2) {
                                M(t, bArr, i16, i2, i15, j);
                                throw null;
                            }
                        }
                        e62Var = this;
                        t2 = t;
                        bArr2 = bArr;
                        i28 = i2;
                        k32Var2 = k32Var;
                        i29 = i7;
                        i32 = i6;
                        unsafe7 = unsafe;
                        i30 = 1048575;
                    } else if (i37 == 2) {
                        f52VarH = (f52) unsafe2.getObject(t2, j);
                        if (!f52VarH.zza()) {
                            size = f52VarH.size();
                            if (size == 0) {
                                i21 = 10;
                            } else {
                                i21 = size + size;
                            }
                            f52VarH = f52VarH.h(i21);
                            unsafe2.putObject(t2, j, f52VarH);
                        }
                        i20 = i13;
                        unsafe3 = unsafe2;
                        iO1 = wh1.N1(e62Var.O(i13), i3, bArr, i11, i2, f52VarH, k32Var);
                        i31 = i14;
                        unsafe7 = unsafe3;
                        i32 = i6;
                        i33 = i20;
                        i30 = i12;
                        i29 = -1;
                    } else {
                        i15 = i13;
                        i16 = i11;
                        unsafe = unsafe2;
                        i18 = i34;
                        i17 = i14;
                        i7 = -1;
                    }
                    i19 = i16;
                    i5 = i19;
                    i8 = i15;
                    i31 = i17;
                    i34 = i18;
                }
            }
            iO1 = wh1.O1(i3, bArr, i5, i2, C(t), k32Var);
            i33 = i8;
            e62Var = this;
            t2 = t;
            bArr2 = bArr;
            i28 = i2;
            k32Var2 = k32Var;
            i29 = i7;
            i32 = i6;
            unsafe7 = unsafe;
            i30 = 1048575;
        }
        int i50 = i34;
        Unsafe unsafe8 = unsafe7;
        if (i31 != i30) {
            unsafe8.putInt(t, i31, i50);
        }
        if (iO1 == i2) {
            return iO1;
        }
        throw j52.f();
    }

    public final Object a(Object obj, int i, Object obj2) {
        int[] iArr = this.f4258a;
        int i2 = iArr[i];
        Object objQ = q72.q(obj, iArr[i + 1] & 1048575);
        if (objQ == null || Q(i) == null) {
            return obj2;
        }
        throw null;
    }

    public final void b(Object obj, int i, b42 b42Var) throws i52 {
        if ((536870912 & i) != 0) {
            b42Var.p(2);
            q72.f6830e.s(obj, i & 1048575, b42Var.f3631a.r());
            return;
        }
        int i2 = i & 1048575;
        if (!this.g) {
            q72.f6830e.s(obj, i2, b42Var.A());
        } else {
            b42Var.p(2);
            q72.f6830e.s(obj, i2, b42Var.f3631a.q());
        }
    }

    public final int c(int i) {
        return this.f4258a[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00dc A[PHI: r3
      0x00dc: PHI (r3v14 java.lang.Object) = (r3v11 java.lang.Object), (r3v15 java.lang.Object) binds: [B:66:0x00da, B:62:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x00e4  */
    @Override // c.d.b.a.e.a.r62
    public final int d(T t) {
        int i;
        double dO;
        float fN;
        long jK;
        int iJ;
        boolean zM;
        Object objQ;
        int length = this.f4258a.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iC = c(i3);
            int i4 = this.f4258a[i3];
            long j = 1048575 & iC;
            int iHashCode = 37;
            switch ((iC >>> 20) & 255) {
                case 0:
                    i = i2 * 53;
                    dO = q72.o(t, j);
                    jK = Double.doubleToLongBits(dO);
                    iJ = h52.a(jK);
                    i2 = iJ + i;
                    break;
                case 1:
                    i = i2 * 53;
                    fN = q72.n(t, j);
                    iJ = Float.floatToIntBits(fN);
                    i2 = iJ + i;
                    break;
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    i = i2 * 53;
                    jK = q72.k(t, j);
                    iJ = h52.a(jK);
                    i2 = iJ + i;
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    i = i2 * 53;
                    iJ = q72.j(t, j);
                    i2 = iJ + i;
                    break;
                case 7:
                    i = i2 * 53;
                    zM = q72.m(t, j);
                    iJ = h52.b(zM);
                    i2 = iJ + i;
                    break;
                case 8:
                    i = i2 * 53;
                    iJ = ((String) q72.q(t, j)).hashCode();
                    i2 = iJ + i;
                    break;
                case 9:
                    objQ = q72.q(t, j);
                    if (objQ != null) {
                        iHashCode = objQ.hashCode();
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
                    iJ = q72.q(t, j).hashCode();
                    i2 = iJ + i;
                    break;
                case 17:
                    objQ = q72.q(t, j);
                    if (objQ != null) {
                        iHashCode = objQ.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 51:
                    if (w(t, i4, i3)) {
                        i = i2 * 53;
                        dO = n(t, j);
                        jK = Double.doubleToLongBits(dO);
                        iJ = h52.a(jK);
                        i2 = iJ + i;
                    }
                    break;
                case 52:
                    if (w(t, i4, i3)) {
                        i = i2 * 53;
                        fN = o(t, j);
                        iJ = Float.floatToIntBits(fN);
                        i2 = iJ + i;
                    }
                    break;
                case 53:
                    if (w(t, i4, i3)) {
                        i = i2 * 53;
                        jK = q(t, j);
                        iJ = h52.a(jK);
                        i2 = iJ + i;
                    }
                    break;
                case 54:
                    if (w(t, i4, i3)) {
                        i = i2 * 53;
                        jK = q(t, j);
                        iJ = h52.a(jK);
                        i2 = iJ + i;
                    }
                    break;
                case 55:
                    if (w(t, i4, i3)) {
                        i = i2 * 53;
                        iJ = p(t, j);
                        i2 = iJ + i;
                    }
                    break;
                case 56:
                    if (w(t, i4, i3)) {
                        i = i2 * 53;
                        jK = q(t, j);
                        iJ = h52.a(jK);
                        i2 = iJ + i;
                    }
                    break;
                case 57:
                    if (w(t, i4, i3)) {
                        i = i2 * 53;
                        iJ = p(t, j);
                        i2 = iJ + i;
                    }
                    break;
                case 58:
                    if (w(t, i4, i3)) {
                        i = i2 * 53;
                        zM = r(t, j);
                        iJ = h52.b(zM);
                        i2 = iJ + i;
                    }
                    break;
                case 59:
                    if (w(t, i4, i3)) {
                        i = i2 * 53;
                        iJ = ((String) q72.q(t, j)).hashCode();
                        i2 = iJ + i;
                    }
                    break;
                case 60:
                    if (w(t, i4, i3)) {
                        i = i2 * 53;
                        iJ = q72.q(t, j).hashCode();
                        i2 = iJ + i;
                    }
                    break;
                case 61:
                    if (w(t, i4, i3)) {
                        i = i2 * 53;
                        iJ = q72.q(t, j).hashCode();
                        i2 = iJ + i;
                    }
                    break;
                case 62:
                    if (w(t, i4, i3)) {
                        i = i2 * 53;
                        iJ = p(t, j);
                        i2 = iJ + i;
                    }
                    break;
                case 63:
                    if (w(t, i4, i3)) {
                        i = i2 * 53;
                        iJ = p(t, j);
                        i2 = iJ + i;
                    }
                    break;
                case 64:
                    if (w(t, i4, i3)) {
                        i = i2 * 53;
                        iJ = p(t, j);
                        i2 = iJ + i;
                    }
                    break;
                case 65:
                    if (w(t, i4, i3)) {
                        i = i2 * 53;
                        jK = q(t, j);
                        iJ = h52.a(jK);
                        i2 = iJ + i;
                    }
                    break;
                case 66:
                    if (w(t, i4, i3)) {
                        i = i2 * 53;
                        iJ = p(t, j);
                        i2 = iJ + i;
                    }
                    break;
                case 67:
                    if (w(t, i4, i3)) {
                        i = i2 * 53;
                        jK = q(t, j);
                        iJ = h52.a(jK);
                        i2 = iJ + i;
                    }
                    break;
                case 68:
                    if (w(t, i4, i3)) {
                        i = i2 * 53;
                        iJ = q72.q(t, j).hashCode();
                        i2 = iJ + i;
                    }
                    break;
            }
        }
        int iHashCode2 = this.m.j(t).hashCode() + (i2 * 53);
        if (!this.f) {
            return iHashCode2;
        }
        this.n.b(t);
        throw null;
    }

    @Override // c.d.b.a.e.a.r62
    public final int e(T t) {
        return this.h ? K(t) : J(t);
    }

    public final int f(int i) {
        return this.f4258a[i + 2];
    }

    @Override // c.d.b.a.e.a.r62
    public final boolean g(T t, T t2) {
        int length = this.f4258a.length;
        for (int i = 0; i < length; i += 3) {
            int iC = c(i);
            long j = iC & 1048575;
            switch ((iC >>> 20) & 255) {
                case 0:
                    if (!s(t, t2, i) || Double.doubleToLongBits(q72.o(t, j)) != Double.doubleToLongBits(q72.o(t2, j))) {
                        return false;
                    }
                    break;
                    break;
                case 1:
                    if (!s(t, t2, i) || Float.floatToIntBits(q72.n(t, j)) != Float.floatToIntBits(q72.n(t2, j))) {
                        return false;
                    }
                    break;
                    break;
                case 2:
                    if (!s(t, t2, i) || q72.k(t, j) != q72.k(t2, j)) {
                        return false;
                    }
                    break;
                    break;
                case 3:
                    if (!s(t, t2, i) || q72.k(t, j) != q72.k(t2, j)) {
                        return false;
                    }
                    break;
                    break;
                case 4:
                    if (!s(t, t2, i) || q72.j(t, j) != q72.j(t2, j)) {
                        return false;
                    }
                    break;
                    break;
                case 5:
                    if (!s(t, t2, i) || q72.k(t, j) != q72.k(t2, j)) {
                        return false;
                    }
                    break;
                    break;
                case 6:
                    if (!s(t, t2, i) || q72.j(t, j) != q72.j(t2, j)) {
                        return false;
                    }
                    break;
                    break;
                case 7:
                    if (!s(t, t2, i) || q72.m(t, j) != q72.m(t2, j)) {
                        return false;
                    }
                    break;
                    break;
                case 8:
                    if (!s(t, t2, i) || !t62.a(q72.q(t, j), q72.q(t2, j))) {
                        return false;
                    }
                    break;
                    break;
                case 9:
                    if (!s(t, t2, i) || !t62.a(q72.q(t, j), q72.q(t2, j))) {
                        return false;
                    }
                    break;
                    break;
                case 10:
                    if (!s(t, t2, i) || !t62.a(q72.q(t, j), q72.q(t2, j))) {
                        return false;
                    }
                    break;
                    break;
                case 11:
                    if (!s(t, t2, i) || q72.j(t, j) != q72.j(t2, j)) {
                        return false;
                    }
                    break;
                    break;
                case 12:
                    if (!s(t, t2, i) || q72.j(t, j) != q72.j(t2, j)) {
                        return false;
                    }
                    break;
                    break;
                case 13:
                    if (!s(t, t2, i) || q72.j(t, j) != q72.j(t2, j)) {
                        return false;
                    }
                    break;
                    break;
                case 14:
                    if (!s(t, t2, i) || q72.k(t, j) != q72.k(t2, j)) {
                        return false;
                    }
                    break;
                    break;
                case 15:
                    if (!s(t, t2, i) || q72.j(t, j) != q72.j(t2, j)) {
                        return false;
                    }
                    break;
                    break;
                case 16:
                    if (!s(t, t2, i) || q72.k(t, j) != q72.k(t2, j)) {
                        return false;
                    }
                    break;
                    break;
                case 17:
                    if (!s(t, t2, i) || !t62.a(q72.q(t, j), q72.q(t2, j))) {
                        return false;
                    }
                    break;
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
                    if (!t62.a(q72.q(t, j), q72.q(t2, j))) {
                        return false;
                    }
                    break;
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
                    long jF = f(i) & 1048575;
                    if (q72.j(t, jF) != q72.j(t2, jF) || !t62.a(q72.q(t, j), q72.q(t2, j))) {
                        return false;
                    }
                    break;
                    break;
            }
        }
        if (!this.m.j(t).equals(this.m.j(t2))) {
            return false;
        }
        if (!this.f) {
            return true;
        }
        this.n.b(t);
        this.n.b(t2);
        throw null;
    }

    @Override // c.d.b.a.e.a.r62
    public final void h(T t) {
        int i;
        int i2 = this.j;
        while (true) {
            i = this.k;
            if (i2 >= i) {
                break;
            }
            long jC = c(this.i[i2]) & 1048575;
            Object objQ = q72.q(t, jC);
            if (objQ != null) {
                ((w52) objQ).f8091b = false;
                q72.f6830e.s(t, jC, objQ);
            }
            i2++;
        }
        int length = this.i.length;
        while (i < length) {
            this.l.b(t, this.i[i]);
            i++;
        }
        this.m.m(t);
        if (this.f) {
            this.n.d(t);
        }
    }

    /* JADX WARN: Code duplicated, block: B:193:0x053a A[Catch: all -> 0x00ad, TryCatch #2 {all -> 0x00ad, blocks: (B:3:0x0011, B:14:0x0036, B:20:0x0047, B:21:0x004b, B:22:0x005a, B:24:0x005f, B:25:0x0064, B:17:0x003c, B:34:0x0080, B:38:0x0093, B:183:0x051b, B:191:0x0535, B:193:0x053a, B:194:0x053f, B:39:0x0099, B:40:0x00a8, B:67:0x01f8, B:43:0x00b0, B:44:0x00c2, B:45:0x00d4, B:46:0x00e6, B:47:0x00f9, B:49:0x0108, B:163:0x0449, B:51:0x010e, B:52:0x011b, B:53:0x0128, B:54:0x0132, B:56:0x0139, B:57:0x0152, B:58:0x0169, B:59:0x016e, B:60:0x0181, B:61:0x018f, B:62:0x019d, B:63:0x01b0, B:64:0x01c3, B:65:0x01d1, B:66:0x01e5, B:68:0x01fd, B:70:0x020d, B:72:0x0215, B:77:0x0230, B:78:0x0235, B:74:0x0225, B:75:0x0227, B:76:0x022b, B:80:0x0239, B:81:0x024c, B:82:0x024f, B:110:0x02f5, B:83:0x0258, B:84:0x025b, B:112:0x02fe, B:85:0x0264, B:86:0x0267, B:114:0x0307, B:87:0x0270, B:88:0x0273, B:116:0x0310, B:89:0x027c, B:90:0x0288, B:118:0x0322, B:91:0x028e, B:92:0x0290, B:120:0x032c, B:93:0x0299, B:94:0x029b, B:131:0x037b, B:95:0x02a4, B:96:0x02a6, B:133:0x0384, B:97:0x02af, B:98:0x02b1, B:135:0x038d, B:99:0x02ba, B:100:0x02bc, B:137:0x0396, B:101:0x02c5, B:102:0x02c7, B:139:0x039f, B:103:0x02d0, B:104:0x02d2, B:141:0x03a8, B:105:0x02db, B:106:0x02dd, B:143:0x03b1, B:107:0x02e6, B:108:0x02e8, B:145:0x03ba, B:109:0x02f1, B:111:0x02fa, B:113:0x0303, B:115:0x030c, B:117:0x0315, B:119:0x0328, B:121:0x0331, B:122:0x033f, B:123:0x0351, B:128:0x035b, B:129:0x0369, B:130:0x0377, B:132:0x0380, B:134:0x0389, B:136:0x0392, B:138:0x039b, B:140:0x03a4, B:142:0x03ad, B:144:0x03b6, B:146:0x03bf, B:148:0x03c5, B:149:0x03d7, B:170:0x0488, B:150:0x03dd, B:151:0x03ed, B:181:0x0515, B:152:0x03f2, B:153:0x03fe, B:154:0x0403, B:155:0x0411, B:156:0x0416, B:157:0x0423, B:158:0x0433, B:160:0x0442, B:164:0x044f, B:165:0x0459, B:166:0x0463, B:167:0x046d, B:169:0x0473, B:171:0x048f, B:172:0x04a2, B:173:0x04a6, B:174:0x04b8, B:175:0x04c3, B:176:0x04cc, B:177:0x04dc, B:178:0x04ea, B:179:0x04f3, B:180:0x0506), top: B:215:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:199:0x054b A[LOOP:1: B:197:0x0547->B:199:0x054b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:201:0x0557  */
    /* JADX WARN: Code duplicated, block: B:293:0x0545 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x0011 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:344:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.r62
    public final void i(T t, b42 b42Var, k42 k42Var) {
        long j;
        long jX;
        long j2;
        int iM;
        p72 p72Var;
        long j3;
        Object objQ;
        Object objQ2;
        long j4;
        Object objQ3;
        p72 p72Var2;
        int iU;
        q52 q52Var;
        q52 q52Var2;
        q52 q52Var3;
        q52 q52Var4;
        q52 q52Var5;
        q52 q52Var6;
        q52 q52Var7;
        q52 q52Var8;
        q52 q52Var9;
        List<Integer> listA;
        q52 q52Var10;
        q52 q52Var11;
        q52 q52Var12;
        q52 q52Var13;
        int i;
        long j5;
        Object objValueOf;
        p72 p72Var3;
        Objects.requireNonNull(k42Var);
        f72<?, ?> f72Var = this.m;
        l42<?> l42Var = this.n;
        p42 p42VarC = null;
        Object objE = null;
        while (true) {
            try {
                int iV = b42Var.v();
                int iY = y(iV);
                if (iY >= 0) {
                    int iC = c(iY);
                    switch ((iC >>> 20) & 255) {
                        case 0:
                            b42Var.p(1);
                            q72.p(t, iC & 1048575, b42Var.f3631a.i());
                            v(t, iY);
                            break;
                        case 1:
                            b42Var.p(5);
                            q72.f6830e.f(t, iC & 1048575, b42Var.f3631a.j());
                            v(t, iY);
                            break;
                        case 2:
                            j = iC & 1048575;
                            jX = b42Var.x();
                            q72.l(t, j, jX);
                            v(t, iY);
                            break;
                        case 3:
                            j = iC & 1048575;
                            b42Var.p(0);
                            jX = b42Var.f3631a.k();
                            q72.l(t, j, jX);
                            v(t, iY);
                            break;
                        case 4:
                            j2 = iC & 1048575;
                            b42Var.p(0);
                            iM = b42Var.f3631a.m();
                            p72Var = q72.f6830e;
                            p72Var.o(t, j2, iM);
                            v(t, iY);
                            break;
                        case 5:
                            j = iC & 1048575;
                            jX = b42Var.y();
                            q72.l(t, j, jX);
                            v(t, iY);
                            break;
                        case 6:
                            j2 = iC & 1048575;
                            iM = b42Var.z();
                            p72Var = q72.f6830e;
                            p72Var.o(t, j2, iM);
                            v(t, iY);
                            break;
                        case 7:
                            b42Var.p(0);
                            q72.f6830e.d(t, iC & 1048575, b42Var.f3631a.p());
                            v(t, iY);
                            break;
                        case 8:
                            b(t, iC, b42Var);
                            v(t, iY);
                            break;
                        case 9:
                            if (u(t, iY)) {
                                j3 = iC & 1048575;
                                objQ = q72.q(t, j3);
                                r62<T> r62VarO = O(iY);
                                b42Var.p(2);
                                objQ2 = b42Var.q(r62VarO, k42Var);
                                q72.f6830e.s(t, j3, h52.c(objQ, objQ2));
                            } else {
                                j4 = iC & 1048575;
                                r62<T> r62VarO2 = O(iY);
                                b42Var.p(2);
                                objQ3 = b42Var.q(r62VarO2, k42Var);
                                p72Var2 = q72.f6830e;
                                p72Var2.s(t, j4, objQ3);
                                v(t, iY);
                            }
                            break;
                        case 10:
                            j4 = iC & 1048575;
                            objQ3 = b42Var.A();
                            p72Var2 = q72.f6830e;
                            p72Var2.s(t, j4, objQ3);
                            v(t, iY);
                            break;
                        case 11:
                            j2 = iC & 1048575;
                            iM = b42Var.B();
                            p72Var = q72.f6830e;
                            p72Var.o(t, j2, iM);
                            v(t, iY);
                            break;
                        case 12:
                            b42Var.p(0);
                            iU = b42Var.f3631a.u();
                            a52 a52VarQ = Q(iY);
                            if (a52VarQ != null && !a52VarQ.b(iU)) {
                                objE = t62.c(iV, iU, objE, f72Var);
                            }
                            q72.f6830e.o(t, iC & 1048575, iU);
                            v(t, iY);
                            break;
                        case 13:
                            j2 = iC & 1048575;
                            b42Var.p(5);
                            iM = b42Var.f3631a.v();
                            p72Var = q72.f6830e;
                            p72Var.o(t, j2, iM);
                            v(t, iY);
                            break;
                        case 14:
                            j = iC & 1048575;
                            b42Var.p(1);
                            jX = b42Var.f3631a.w();
                            q72.l(t, j, jX);
                            v(t, iY);
                            break;
                        case 15:
                            j2 = iC & 1048575;
                            b42Var.p(0);
                            iM = b42Var.f3631a.x();
                            p72Var = q72.f6830e;
                            p72Var.o(t, j2, iM);
                            v(t, iY);
                            break;
                        case 16:
                            j = iC & 1048575;
                            b42Var.p(0);
                            jX = b42Var.f3631a.y();
                            q72.l(t, j, jX);
                            v(t, iY);
                            break;
                        case 17:
                            if (u(t, iY)) {
                                j3 = iC & 1048575;
                                objQ = q72.q(t, j3);
                                r62<T> r62VarO3 = O(iY);
                                b42Var.p(3);
                                objQ2 = b42Var.r(r62VarO3, k42Var);
                                q72.f6830e.s(t, j3, h52.c(objQ, objQ2));
                            } else {
                                j4 = iC & 1048575;
                                r62<T> r62VarO4 = O(iY);
                                b42Var.p(3);
                                objQ3 = b42Var.r(r62VarO4, k42Var);
                                p72Var2 = q72.f6830e;
                                p72Var2.s(t, j4, objQ3);
                                v(t, iY);
                            }
                            break;
                        case 18:
                            q52Var = this.l;
                            b42Var.C(q52Var.a(t, iC & 1048575));
                            break;
                        case 19:
                            q52Var2 = this.l;
                            b42Var.D(q52Var2.a(t, iC & 1048575));
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 20 */:
                            q52Var3 = this.l;
                            b42Var.a(q52Var3.a(t, iC & 1048575));
                            break;
                        case 21:
                            q52Var4 = this.l;
                            b42Var.E(q52Var4.a(t, iC & 1048575));
                            break;
                        case 22:
                            q52Var5 = this.l;
                            b42Var.b(q52Var5.a(t, iC & 1048575));
                            break;
                        case 23:
                            q52Var6 = this.l;
                            b42Var.c(q52Var6.a(t, iC & 1048575));
                            break;
                        case 24:
                            q52Var7 = this.l;
                            b42Var.d(q52Var7.a(t, iC & 1048575));
                            break;
                        case 25:
                            q52Var8 = this.l;
                            b42Var.e(q52Var8.a(t, iC & 1048575));
                            break;
                        case 26:
                            if ((536870912 & iC) != 0) {
                                b42Var.f(this.l.a(t, iC & 1048575), true);
                            } else {
                                b42Var.f(this.l.a(t, iC & 1048575), false);
                            }
                            break;
                        case 27:
                            b42Var.g(this.l.a(t, iC & 1048575), O(iY), k42Var);
                            break;
                        case 28:
                            b42Var.i(this.l.a(t, iC & 1048575));
                            break;
                        case 29:
                            q52Var9 = this.l;
                            b42Var.j(q52Var9.a(t, iC & 1048575));
                            break;
                        case 30:
                            listA = this.l.a(t, iC & 1048575);
                            b42Var.k(listA);
                            objE = t62.b(iV, listA, Q(iY), objE, f72Var);
                            break;
                        case 31:
                            q52Var10 = this.l;
                            b42Var.l(q52Var10.a(t, iC & 1048575));
                            break;
                        case 32:
                            q52Var11 = this.l;
                            b42Var.m(q52Var11.a(t, iC & 1048575));
                            break;
                        case 33:
                            q52Var12 = this.l;
                            b42Var.n(q52Var12.a(t, iC & 1048575));
                            break;
                        case 34:
                            q52Var13 = this.l;
                            b42Var.o(q52Var13.a(t, iC & 1048575));
                            break;
                        case 35:
                            q52Var = this.l;
                            b42Var.C(q52Var.a(t, iC & 1048575));
                            break;
                        case 36:
                            q52Var2 = this.l;
                            b42Var.D(q52Var2.a(t, iC & 1048575));
                            break;
                        case 37:
                            q52Var3 = this.l;
                            b42Var.a(q52Var3.a(t, iC & 1048575));
                            break;
                        case 38:
                            q52Var4 = this.l;
                            b42Var.E(q52Var4.a(t, iC & 1048575));
                            break;
                        case 39:
                            q52Var5 = this.l;
                            b42Var.b(q52Var5.a(t, iC & 1048575));
                            break;
                        case 40:
                            q52Var6 = this.l;
                            b42Var.c(q52Var6.a(t, iC & 1048575));
                            break;
                        case 41:
                            q52Var7 = this.l;
                            b42Var.d(q52Var7.a(t, iC & 1048575));
                            break;
                        case 42:
                            q52Var8 = this.l;
                            b42Var.e(q52Var8.a(t, iC & 1048575));
                            break;
                        case 43:
                            q52Var9 = this.l;
                            b42Var.j(q52Var9.a(t, iC & 1048575));
                            break;
                        case 44:
                            listA = this.l.a(t, iC & 1048575);
                            b42Var.k(listA);
                            objE = t62.b(iV, listA, Q(iY), objE, f72Var);
                            break;
                        case 45:
                            q52Var10 = this.l;
                            b42Var.l(q52Var10.a(t, iC & 1048575));
                            break;
                        case 46:
                            q52Var11 = this.l;
                            b42Var.m(q52Var11.a(t, iC & 1048575));
                            break;
                        case 47:
                            q52Var12 = this.l;
                            b42Var.n(q52Var12.a(t, iC & 1048575));
                            break;
                        case 48:
                            q52Var13 = this.l;
                            b42Var.o(q52Var13.a(t, iC & 1048575));
                            break;
                        case 49:
                            b42Var.h(this.l.a(t, iC & 1048575), O(iY), k42Var);
                            break;
                        case 50:
                            Object objP = P(iY);
                            long jC = c(iY) & 1048575;
                            Object objQ4 = q72.q(t, jC);
                            if (objQ4 == null) {
                                try {
                                    objQ4 = w52.f8090c.a();
                                    q72.f6830e.s(t, jC, objQ4);
                                } catch (i52 unused) {
                                    f72Var.a(b42Var);
                                    if (objE == null) {
                                        objE = f72Var.k(t);
                                    }
                                    if (!f72Var.n(objE, b42Var)) {
                                        for (i = this.j; i < this.k; i++) {
                                            a(t, this.i[i], objE);
                                        }
                                        if (objE != null) {
                                            f72Var.l(t, objE);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                break;
                            } else if (!((w52) objQ4).f8091b) {
                                w52 w52VarA = w52.f8090c.a();
                                x52.b(w52VarA, objQ4);
                                q72.f6830e.s(t, jC, w52VarA);
                                objQ4 = w52VarA;
                            }
                            throw null;
                        case 51:
                            j5 = iC & 1048575;
                            b42Var.p(1);
                            objValueOf = Double.valueOf(b42Var.f3631a.i());
                            p72Var3 = q72.f6830e;
                            p72Var3.s(t, j5, objValueOf);
                            x(t, iV, iY);
                            break;
                        case 52:
                            j5 = iC & 1048575;
                            b42Var.p(5);
                            objValueOf = Float.valueOf(b42Var.f3631a.j());
                            p72Var3 = q72.f6830e;
                            p72Var3.s(t, j5, objValueOf);
                            x(t, iV, iY);
                            break;
                        case 53:
                            j5 = iC & 1048575;
                            objValueOf = Long.valueOf(b42Var.x());
                            p72Var3 = q72.f6830e;
                            p72Var3.s(t, j5, objValueOf);
                            x(t, iV, iY);
                            break;
                        case 54:
                            j5 = iC & 1048575;
                            b42Var.p(0);
                            objValueOf = Long.valueOf(b42Var.f3631a.k());
                            p72Var3 = q72.f6830e;
                            p72Var3.s(t, j5, objValueOf);
                            x(t, iV, iY);
                            break;
                        case 55:
                            j5 = iC & 1048575;
                            b42Var.p(0);
                            objValueOf = Integer.valueOf(b42Var.f3631a.m());
                            p72Var3 = q72.f6830e;
                            p72Var3.s(t, j5, objValueOf);
                            x(t, iV, iY);
                            break;
                        case 56:
                            j5 = iC & 1048575;
                            objValueOf = Long.valueOf(b42Var.y());
                            p72Var3 = q72.f6830e;
                            p72Var3.s(t, j5, objValueOf);
                            x(t, iV, iY);
                            break;
                        case 57:
                            j5 = iC & 1048575;
                            objValueOf = Integer.valueOf(b42Var.z());
                            p72Var3 = q72.f6830e;
                            p72Var3.s(t, j5, objValueOf);
                            x(t, iV, iY);
                            break;
                        case 58:
                            j5 = iC & 1048575;
                            b42Var.p(0);
                            objValueOf = Boolean.valueOf(b42Var.f3631a.p());
                            p72Var3 = q72.f6830e;
                            p72Var3.s(t, j5, objValueOf);
                            x(t, iV, iY);
                            break;
                        case 59:
                            b(t, iC, b42Var);
                            x(t, iV, iY);
                            break;
                        case 60:
                            int i2 = iC & 1048575;
                            if (w(t, iV, iY)) {
                                j5 = i2;
                                Object objQ5 = q72.q(t, j5);
                                r62<T> r62VarO5 = O(iY);
                                b42Var.p(2);
                                objValueOf = h52.c(objQ5, b42Var.q(r62VarO5, k42Var));
                                p72Var3 = q72.f6830e;
                                p72Var3.s(t, j5, objValueOf);
                            } else {
                                r62<T> r62VarO6 = O(iY);
                                b42Var.p(2);
                                q72.f6830e.s(t, i2, b42Var.q(r62VarO6, k42Var));
                                v(t, iY);
                            }
                            x(t, iV, iY);
                            break;
                        case 61:
                            j5 = iC & 1048575;
                            objValueOf = b42Var.A();
                            p72Var3 = q72.f6830e;
                            p72Var3.s(t, j5, objValueOf);
                            x(t, iV, iY);
                            break;
                        case 62:
                            j5 = iC & 1048575;
                            objValueOf = Integer.valueOf(b42Var.B());
                            p72Var3 = q72.f6830e;
                            p72Var3.s(t, j5, objValueOf);
                            x(t, iV, iY);
                            break;
                        case 63:
                            b42Var.p(0);
                            iU = b42Var.f3631a.u();
                            a52 a52VarQ2 = Q(iY);
                            if (a52VarQ2 == null || a52VarQ2.b(iU)) {
                                q72.f6830e.s(t, iC & 1048575, Integer.valueOf(iU));
                                x(t, iV, iY);
                            } else {
                                objE = t62.c(iV, iU, objE, f72Var);
                            }
                            break;
                        case 64:
                            j5 = iC & 1048575;
                            b42Var.p(5);
                            objValueOf = Integer.valueOf(b42Var.f3631a.v());
                            p72Var3 = q72.f6830e;
                            p72Var3.s(t, j5, objValueOf);
                            x(t, iV, iY);
                            break;
                        case 65:
                            j5 = iC & 1048575;
                            b42Var.p(1);
                            objValueOf = Long.valueOf(b42Var.f3631a.w());
                            p72Var3 = q72.f6830e;
                            p72Var3.s(t, j5, objValueOf);
                            x(t, iV, iY);
                            break;
                        case 66:
                            j5 = iC & 1048575;
                            b42Var.p(0);
                            objValueOf = Integer.valueOf(b42Var.f3631a.x());
                            p72Var3 = q72.f6830e;
                            p72Var3.s(t, j5, objValueOf);
                            x(t, iV, iY);
                            break;
                        case 67:
                            j5 = iC & 1048575;
                            b42Var.p(0);
                            objValueOf = Long.valueOf(b42Var.f3631a.y());
                            p72Var3 = q72.f6830e;
                            p72Var3.s(t, j5, objValueOf);
                            x(t, iV, iY);
                            break;
                        case 68:
                            j5 = iC & 1048575;
                            r62<T> r62VarO7 = O(iY);
                            b42Var.p(3);
                            objValueOf = b42Var.r(r62VarO7, k42Var);
                            p72Var3 = q72.f6830e;
                            p72Var3.s(t, j5, objValueOf);
                            x(t, iV, iY);
                            break;
                        default:
                            if (objE == null) {
                                try {
                                    objE = f72Var.g();
                                } catch (i52 unused2) {
                                    f72Var.a(b42Var);
                                    if (objE == null) {
                                        objE = f72Var.k(t);
                                    }
                                    if (!f72Var.n(objE, b42Var)) {
                                        while (i < this.k) {
                                            a(t, this.i[i], objE);
                                        }
                                        if (objE != null) {
                                            f72Var.l(t, objE);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                break;
                            }
                            if (!f72Var.n(objE, b42Var)) {
                                for (int i3 = this.j; i3 < this.k; i3++) {
                                    a(t, this.i[i3], objE);
                                }
                                f72Var.l(t, objE);
                                return;
                            }
                            break;
                            break;
                    }
                } else {
                    if (iV == Integer.MAX_VALUE) {
                        for (int i4 = this.j; i4 < this.k; i4++) {
                            a(t, this.i[i4], objE);
                        }
                        if (objE != null) {
                            f72Var.l(t, objE);
                            return;
                        }
                        return;
                    }
                    Object objF = !this.f ? null : l42Var.f(k42Var, this.f4262e, iV);
                    if (objF != null) {
                        if (p42VarC == null) {
                            p42VarC = l42Var.c(t);
                        }
                        p42 p42Var = p42VarC;
                        objE = l42Var.e(b42Var, objF, k42Var, p42Var, objE, f72Var);
                        p42VarC = p42Var;
                    } else {
                        f72Var.a(b42Var);
                        if (objE == null) {
                            objE = f72Var.k(t);
                        }
                        if (!f72Var.n(objE, b42Var)) {
                            for (int i5 = this.j; i5 < this.k; i5++) {
                                a(t, this.i[i5], objE);
                            }
                            if (objE != null) {
                                f72Var.l(t, objE);
                                return;
                            }
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                for (int i6 = this.j; i6 < this.k; i6++) {
                    a(t, this.i[i6], objE);
                }
                if (objE != null) {
                    f72Var.l(t, objE);
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:41:0x0099  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00de  */
    @Override // c.d.b.a.e.a.r62
    public final void j(T t, T t2) {
        Objects.requireNonNull(t2);
        for (int i = 0; i < this.f4258a.length; i += 3) {
            int iC = c(i);
            long j = 1048575 & iC;
            int i2 = this.f4258a[i];
            switch ((iC >>> 20) & 255) {
                case 0:
                    if (u(t2, i)) {
                        q72.p(t, j, q72.o(t2, j));
                        v(t, i);
                    }
                    break;
                case 1:
                    if (u(t2, i)) {
                        q72.f6830e.f(t, j, q72.n(t2, j));
                        v(t, i);
                    }
                    break;
                case 2:
                    if (u(t2, i)) {
                        q72.l(t, j, q72.k(t2, j));
                        v(t, i);
                    }
                    break;
                case 3:
                    if (u(t2, i)) {
                        q72.l(t, j, q72.k(t2, j));
                        v(t, i);
                    }
                    break;
                case 4:
                    if (u(t2, i)) {
                        q72.f6830e.o(t, j, q72.j(t2, j));
                        v(t, i);
                    }
                    break;
                case 5:
                    if (u(t2, i)) {
                        q72.l(t, j, q72.k(t2, j));
                        v(t, i);
                    }
                    break;
                case 6:
                    if (u(t2, i)) {
                        q72.f6830e.o(t, j, q72.j(t2, j));
                        v(t, i);
                    }
                    break;
                case 7:
                    if (u(t2, i)) {
                        q72.f6830e.d(t, j, q72.m(t2, j));
                        v(t, i);
                    }
                    break;
                case 8:
                    if (u(t2, i)) {
                        q72.f6830e.s(t, j, q72.q(t2, j));
                        v(t, i);
                    }
                    break;
                case 9:
                case 17:
                    H(t, t2, i);
                    break;
                case 10:
                    if (u(t2, i)) {
                        q72.f6830e.s(t, j, q72.q(t2, j));
                        v(t, i);
                    }
                    break;
                case 11:
                    if (u(t2, i)) {
                        q72.f6830e.o(t, j, q72.j(t2, j));
                        v(t, i);
                    }
                    break;
                case 12:
                    if (u(t2, i)) {
                        q72.f6830e.o(t, j, q72.j(t2, j));
                        v(t, i);
                    }
                    break;
                case 13:
                    if (u(t2, i)) {
                        q72.f6830e.o(t, j, q72.j(t2, j));
                        v(t, i);
                    }
                    break;
                case 14:
                    if (u(t2, i)) {
                        q72.l(t, j, q72.k(t2, j));
                        v(t, i);
                    }
                    break;
                case 15:
                    if (u(t2, i)) {
                        q72.f6830e.o(t, j, q72.j(t2, j));
                        v(t, i);
                    }
                    break;
                case 16:
                    if (u(t2, i)) {
                        q72.l(t, j, q72.k(t2, j));
                        v(t, i);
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
                    this.l.c(t, t2, j);
                    break;
                case 50:
                    Class<?> cls = t62.f7418a;
                    q72.f6830e.s(t, j, x52.b(q72.q(t, j), q72.q(t2, j)));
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
                    if (w(t2, i2, i)) {
                        q72.f6830e.s(t, j, q72.q(t2, j));
                        x(t, i2, i);
                    }
                    break;
                case 60:
                case 68:
                    I(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (w(t2, i2, i)) {
                        q72.f6830e.s(t, j, q72.q(t2, j));
                        x(t, i2, i);
                    }
                    break;
            }
        }
        f72<?, ?> f72Var = this.m;
        Class<?> cls2 = t62.f7418a;
        f72Var.i(t, f72Var.o(f72Var.j(t), f72Var.j(t2)));
        if (this.f) {
            this.n.b(t2);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0308  */
    /* JADX WARN: Code duplicated, block: B:131:0x038b  */
    /* JADX WARN: Code duplicated, block: B:134:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:137:0x03b5  */
    @Override // c.d.b.a.e.a.r62
    public final void k(T t, g42 g42Var) throws e42 {
        double dO;
        float fN;
        long jK;
        long jK2;
        int iJ;
        long jK3;
        int iJ2;
        boolean zM;
        int iJ3;
        int iJ4;
        int iJ5;
        long jK4;
        int iJ6;
        long jK5;
        if (!this.h) {
            A(t, g42Var);
            return;
        }
        if (this.f) {
            this.n.b(t);
            throw null;
        }
        int length = this.f4258a.length;
        for (int i = 0; i < length; i += 3) {
            int iC = c(i);
            int[] iArr = this.f4258a;
            int i2 = iArr[i];
            switch ((iC >>> 20) & 255) {
                case 0:
                    if (u(t, i)) {
                        dO = q72.o(t, iC & 1048575);
                        g42Var.b(i2, dO);
                    }
                    break;
                case 1:
                    if (u(t, i)) {
                        fN = q72.n(t, iC & 1048575);
                        g42Var.a(i2, fN);
                    }
                    break;
                case 2:
                    if (u(t, i)) {
                        jK = q72.k(t, iC & 1048575);
                        g42Var.f4699a.h(i2, jK);
                    }
                    break;
                case 3:
                    if (u(t, i)) {
                        jK2 = q72.k(t, iC & 1048575);
                        g42Var.f4699a.h(i2, jK2);
                    }
                    break;
                case 4:
                    if (u(t, i)) {
                        iJ = q72.j(t, iC & 1048575);
                        g42Var.f4699a.e(i2, iJ);
                    }
                    break;
                case 5:
                    if (u(t, i)) {
                        jK3 = q72.k(t, iC & 1048575);
                        g42Var.f4699a.i(i2, jK3);
                    }
                    break;
                case 6:
                    if (u(t, i)) {
                        iJ2 = q72.j(t, iC & 1048575);
                        g42Var.f4699a.g(i2, iJ2);
                    }
                    break;
                case 7:
                    if (u(t, i)) {
                        zM = q72.m(t, iC & 1048575);
                        g42Var.f4699a.j(i2, zM);
                    }
                    break;
                case 8:
                    if (u(t, i)) {
                        B(i2, q72.q(t, iC & 1048575), g42Var);
                    }
                    break;
                case 9:
                    if (u(t, i)) {
                        g42Var.e(i2, q72.q(t, iC & 1048575), O(i));
                    }
                    break;
                case 10:
                    if (u(t, i)) {
                        g42Var.f4699a.l(i2, (x32) q72.q(t, iC & 1048575));
                    }
                    break;
                case 11:
                    if (u(t, i)) {
                        iJ3 = q72.j(t, iC & 1048575);
                        g42Var.f4699a.f(i2, iJ3);
                    }
                    break;
                case 12:
                    if (u(t, i)) {
                        iJ4 = q72.j(t, iC & 1048575);
                        g42Var.f4699a.e(i2, iJ4);
                    }
                    break;
                case 13:
                    if (u(t, i)) {
                        iJ5 = q72.j(t, iC & 1048575);
                        g42Var.f4699a.g(i2, iJ5);
                    }
                    break;
                case 14:
                    if (u(t, i)) {
                        jK4 = q72.k(t, iC & 1048575);
                        g42Var.f4699a.i(i2, jK4);
                    }
                    break;
                case 15:
                    if (u(t, i)) {
                        iJ6 = q72.j(t, iC & 1048575);
                        g42Var.c(i2, iJ6);
                    }
                    break;
                case 16:
                    if (u(t, i)) {
                        jK5 = q72.k(t, iC & 1048575);
                        g42Var.d(i2, jK5);
                    }
                    break;
                case 17:
                    if (u(t, i)) {
                        g42Var.f(i2, q72.q(t, iC & 1048575), O(i));
                    }
                    break;
                case 18:
                    t62.d(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, false);
                    break;
                case 19:
                    t62.e(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, false);
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 20 */:
                    t62.f(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, false);
                    break;
                case 21:
                    t62.g(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, false);
                    break;
                case 22:
                    t62.k(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, false);
                    break;
                case 23:
                    t62.i(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, false);
                    break;
                case 24:
                    t62.n(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, false);
                    break;
                case 25:
                    t62.q(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, false);
                    break;
                case 26:
                    t62.r(iArr[i], (List) q72.q(t, iC & 1048575), g42Var);
                    break;
                case 27:
                    t62.t(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, O(i));
                    break;
                case 28:
                    t62.s(iArr[i], (List) q72.q(t, iC & 1048575), g42Var);
                    break;
                case 29:
                    t62.l(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, false);
                    break;
                case 30:
                    t62.p(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, false);
                    break;
                case 31:
                    t62.o(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, false);
                    break;
                case 32:
                    t62.j(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, false);
                    break;
                case 33:
                    t62.m(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, false);
                    break;
                case 34:
                    t62.h(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, false);
                    break;
                case 35:
                    t62.d(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, true);
                    break;
                case 36:
                    t62.e(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, true);
                    break;
                case 37:
                    t62.f(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, true);
                    break;
                case 38:
                    t62.g(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, true);
                    break;
                case 39:
                    t62.k(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, true);
                    break;
                case 40:
                    t62.i(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, true);
                    break;
                case 41:
                    t62.n(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, true);
                    break;
                case 42:
                    t62.q(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, true);
                    break;
                case 43:
                    t62.l(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, true);
                    break;
                case 44:
                    t62.p(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, true);
                    break;
                case 45:
                    t62.o(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, true);
                    break;
                case 46:
                    t62.j(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, true);
                    break;
                case 47:
                    t62.m(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, true);
                    break;
                case 48:
                    t62.h(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, true);
                    break;
                case 49:
                    t62.u(iArr[i], (List) q72.q(t, iC & 1048575), g42Var, O(i));
                    break;
                case 50:
                    if (q72.q(t, iC & 1048575) != null) {
                        throw null;
                    }
                    break;
                    break;
                case 51:
                    if (w(t, i2, i)) {
                        dO = n(t, iC & 1048575);
                        g42Var.b(i2, dO);
                    }
                    break;
                case 52:
                    if (w(t, i2, i)) {
                        fN = o(t, iC & 1048575);
                        g42Var.a(i2, fN);
                    }
                    break;
                case 53:
                    if (w(t, i2, i)) {
                        jK = q(t, iC & 1048575);
                        g42Var.f4699a.h(i2, jK);
                    }
                    break;
                case 54:
                    if (w(t, i2, i)) {
                        jK2 = q(t, iC & 1048575);
                        g42Var.f4699a.h(i2, jK2);
                    }
                    break;
                case 55:
                    if (w(t, i2, i)) {
                        iJ = p(t, iC & 1048575);
                        g42Var.f4699a.e(i2, iJ);
                    }
                    break;
                case 56:
                    if (w(t, i2, i)) {
                        jK3 = q(t, iC & 1048575);
                        g42Var.f4699a.i(i2, jK3);
                    }
                    break;
                case 57:
                    if (w(t, i2, i)) {
                        iJ2 = p(t, iC & 1048575);
                        g42Var.f4699a.g(i2, iJ2);
                    }
                    break;
                case 58:
                    if (w(t, i2, i)) {
                        zM = r(t, iC & 1048575);
                        g42Var.f4699a.j(i2, zM);
                    }
                    break;
                case 59:
                    if (w(t, i2, i)) {
                        B(i2, q72.q(t, iC & 1048575), g42Var);
                    }
                    break;
                case 60:
                    if (w(t, i2, i)) {
                        g42Var.e(i2, q72.q(t, iC & 1048575), O(i));
                    }
                    break;
                case 61:
                    if (w(t, i2, i)) {
                        g42Var.f4699a.l(i2, (x32) q72.q(t, iC & 1048575));
                    }
                    break;
                case 62:
                    if (w(t, i2, i)) {
                        iJ3 = p(t, iC & 1048575);
                        g42Var.f4699a.f(i2, iJ3);
                    }
                    break;
                case 63:
                    if (w(t, i2, i)) {
                        iJ4 = p(t, iC & 1048575);
                        g42Var.f4699a.e(i2, iJ4);
                    }
                    break;
                case 64:
                    if (w(t, i2, i)) {
                        iJ5 = p(t, iC & 1048575);
                        g42Var.f4699a.g(i2, iJ5);
                    }
                    break;
                case 65:
                    if (w(t, i2, i)) {
                        jK4 = q(t, iC & 1048575);
                        g42Var.f4699a.i(i2, jK4);
                    }
                    break;
                case 66:
                    if (w(t, i2, i)) {
                        iJ6 = p(t, iC & 1048575);
                        g42Var.c(i2, iJ6);
                    }
                    break;
                case 67:
                    if (w(t, i2, i)) {
                        jK5 = q(t, iC & 1048575);
                        g42Var.d(i2, jK5);
                    }
                    break;
                case 68:
                    if (w(t, i2, i)) {
                        g42Var.f(i2, q72.q(t, iC & 1048575), O(i));
                    }
                    break;
                default:
                    break;
            }
        }
        f72<?, ?> f72Var = this.m;
        f72Var.r(f72Var.j(t), g42Var);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ca A[LOOP:1: B:45:0x00b9->B:50:0x00ca, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.r62
    public final boolean l(T t) {
        int i;
        int i2;
        List list;
        r62 r62VarO;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.j) {
            int i7 = this.i[i5];
            int i8 = this.f4258a[i7];
            int iC = c(i7);
            int i9 = this.f4258a[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i4 = q.getInt(t, i10);
                }
                i2 = i4;
                i = i10;
            } else {
                i = i6;
                i2 = i4;
            }
            if ((268435456 & iC) != 0 && !t(t, i7, i, i2, i11)) {
                return false;
            }
            int i12 = (iC >>> 20) & 255;
            if (i12 == 9 || i12 == 17) {
                if (t(t, i7, i, i2, i11) && !O(i7).l(q72.q(t, iC & 1048575))) {
                    return false;
                }
            } else if (i12 == 27) {
                list = (List) q72.q(t, iC & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    r62VarO = O(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!r62VarO.l(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (i12 == 60 || i12 == 68) {
                if (w(t, i8, i7) && !O(i7).l(q72.q(t, iC & 1048575))) {
                    return false;
                }
            } else if (i12 == 49) {
                list = (List) q72.q(t, iC & 1048575);
                if (list.isEmpty()) {
                    r62VarO = O(i7);
                    while (i3 < list.size()) {
                        if (!r62VarO.l(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (i12 == 50 && !((w52) q72.q(t, iC & 1048575)).isEmpty()) {
                throw null;
            }
            i5++;
            i6 = i;
            i4 = i2;
        }
        if (!this.f) {
            return true;
        }
        this.n.b(t);
        throw null;
    }

    @Override // c.d.b.a.e.a.r62
    public final void m(T t, byte[] bArr, int i, int i2, k32 k32Var) throws j52 {
        if (this.h) {
            R(t, bArr, i, i2, k32Var);
        } else {
            D(t, bArr, i, i2, 0, k32Var);
        }
    }

    public final boolean s(T t, T t2, int i) {
        return u(t, i) == u(t2, i);
    }

    public final boolean t(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return u(t, i);
        }
        return (i3 & i4) != 0;
    }

    public final boolean u(T t, int i) {
        int[] iArr = this.f4258a;
        int i2 = iArr[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            return (q72.j(t, j) & (1 << (i2 >>> 20))) != 0;
        }
        int i3 = iArr[i + 1];
        long j2 = i3 & 1048575;
        switch ((i3 >>> 20) & 255) {
            case 0:
                return q72.o(t, j2) != 0.0d;
            case 1:
                return q72.n(t, j2) != 0.0f;
            case 2:
                return q72.k(t, j2) != 0;
            case 3:
                return q72.k(t, j2) != 0;
            case 4:
                return q72.j(t, j2) != 0;
            case 5:
                return q72.k(t, j2) != 0;
            case 6:
                return q72.j(t, j2) != 0;
            case 7:
                return q72.m(t, j2);
            case 8:
                Object objQ = q72.q(t, j2);
                if (objQ instanceof String) {
                    return !((String) objQ).isEmpty();
                }
                if (objQ instanceof x32) {
                    return !x32.f8300c.equals(objQ);
                }
                throw new IllegalArgumentException();
            case 9:
                return q72.q(t, j2) != null;
            case 10:
                return !x32.f8300c.equals(q72.q(t, j2));
            case 11:
                return q72.j(t, j2) != 0;
            case 12:
                return q72.j(t, j2) != 0;
            case 13:
                return q72.j(t, j2) != 0;
            case 14:
                return q72.k(t, j2) != 0;
            case 15:
                return q72.j(t, j2) != 0;
            case 16:
                return q72.k(t, j2) != 0;
            case 17:
                return q72.q(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final void v(T t, int i) {
        int i2 = this.f4258a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        q72.f6830e.o(t, j, (1 << (i2 >>> 20)) | q72.j(t, j));
    }

    public final boolean w(T t, int i, int i2) {
        return q72.j(t, (long) (this.f4258a[i2 + 2] & 1048575)) == i;
    }

    public final void x(T t, int i, int i2) {
        q72.f6830e.o(t, this.f4258a[i2 + 2] & 1048575, i);
    }

    public final int y(int i) {
        if (i < this.f4260c || i > this.f4261d) {
            return -1;
        }
        return z(i, 0);
    }

    public final int z(int i, int i2) {
        int length = (this.f4258a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.f4258a[i4];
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

    @Override // c.d.b.a.e.a.r62
    public final T zza() {
        return (T) ((x42) this.f4262e).u(4, null, null);
    }
}
