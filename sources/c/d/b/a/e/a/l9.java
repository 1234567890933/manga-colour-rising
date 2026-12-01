package c.d.b.a.e.a;

import android.content.Context;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class l9 implements oo2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile y8 f5788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f5789b;

    public l9(Context context) {
        this.f5789b = context;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0107 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0108  */
    /* JADX WARN: Code duplicated, block: B:31:0x010c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0115  */
    /* JADX WARN: Code duplicated, block: B:37:0x011f A[LOOP:1: B:35:0x011a->B:37:0x011f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x013c  */
    /* JADX WARN: Code duplicated, block: B:66:0x012b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.oo2
    public final kr2 a(s0<?> s0Var) {
        b9 b9Var;
        b9 b9Var2;
        HashMap map;
        String[] strArr;
        Map<String, String> mapL = s0Var.l();
        int size = mapL.size();
        String[] strArr2 = new String[size];
        String[] strArr3 = new String[size];
        int i = 0;
        int i2 = 0;
        for (Map.Entry<String, String> entry : mapL.entrySet()) {
            strArr2[i2] = entry.getKey();
            strArr3[i2] = entry.getValue();
            i2++;
        }
        z8 z8Var = new z8(s0Var.f7185d, strArr2, strArr3);
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        long jC = uVar.j.c();
        try {
            dn dnVar = new dn();
            this.f5788a = new y8(this.f5789b, uVar.q.a(), new j9(this, dnVar), new k9(dnVar));
            this.f5788a.a();
            g9 g9Var = new g9(z8Var);
            dt1 dt1Var = zm.f8791a;
            ct1 ct1VarR = hu0.r(hu0.s(dnVar, g9Var, dt1Var), ((Integer) ct2.j.f.a(w2.m2)).intValue(), TimeUnit.MILLISECONDS, zm.f8794d);
            ct1VarR.d(new i9(this), dt1Var);
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) ct1VarR.get();
            long jC2 = uVar.j.c();
            StringBuilder sb = new StringBuilder(52);
            sb.append("Http assets remote cache took ");
            sb.append(jC2 - jC);
            sb.append("ms");
            b.v.c.w0(sb.toString());
            Parcelable.Creator<b9> creator = b9.CREATOR;
            if (parcelFileDescriptor == null) {
                b.v.c.n1("File descriptor is empty, returning null.");
            } else {
                DataInputStream dataInputStream = new DataInputStream(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor));
                try {
                    try {
                        int i3 = dataInputStream.readInt();
                        byte[] bArr = new byte[i3];
                        dataInputStream.readFully(bArr, 0, i3);
                        try {
                            dataInputStream.close();
                        } catch (IOException unused) {
                        }
                        Parcel parcelObtain = Parcel.obtain();
                        try {
                            parcelObtain.unmarshall(bArr, 0, i3);
                            parcelObtain.setDataPosition(0);
                            b9 b9VarCreateFromParcel = creator.createFromParcel(parcelObtain);
                            parcelObtain.recycle();
                            b9Var = b9VarCreateFromParcel;
                            b9Var2 = b9Var;
                            if (b9Var2 == null) {
                                return null;
                            }
                            if (b9Var2.f3657b) {
                                throw new u8(b9Var2.f3658c);
                            }
                            if (b9Var2.f.length != b9Var2.g.length) {
                                return null;
                            }
                            map = new HashMap();
                            while (true) {
                                strArr = b9Var2.f;
                                if (i >= strArr.length) {
                                    return new kr2(b9Var2.f3659d, b9Var2.f3660e, map, kr2.a(map), b9Var2.h);
                                }
                                map.put(strArr[i], b9Var2.g[i]);
                                i++;
                            }
                        } catch (Throwable th) {
                            parcelObtain.recycle();
                            throw th;
                        }
                    } catch (IOException e2) {
                        b.v.c.p1("Could not read from parcel file descriptor", e2);
                        try {
                            dataInputStream.close();
                        } catch (IOException unused2) {
                        }
                        b9Var = null;
                        b9Var2 = b9Var;
                        if (b9Var2 == null) {
                            return null;
                        }
                        if (b9Var2.f3657b) {
                            throw new u8(b9Var2.f3658c);
                        }
                        if (b9Var2.f.length != b9Var2.g.length) {
                            return null;
                        }
                        map = new HashMap();
                        while (true) {
                            strArr = b9Var2.f;
                            if (i >= strArr.length) {
                                return new kr2(b9Var2.f3659d, b9Var2.f3660e, map, kr2.a(map), b9Var2.h);
                            }
                            map.put(strArr[i], b9Var2.g[i]);
                            i++;
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        dataInputStream.close();
                    } catch (IOException unused3) {
                    }
                    throw th2;
                }
            }
            b9Var = null;
            b9Var2 = b9Var;
            if (b9Var2 == null) {
                return null;
            }
            if (b9Var2.f3657b) {
                throw new u8(b9Var2.f3658c);
            }
            if (b9Var2.f.length != b9Var2.g.length) {
                return null;
            }
            map = new HashMap();
            while (true) {
                strArr = b9Var2.f;
                if (i >= strArr.length) {
                    return new kr2(b9Var2.f3659d, b9Var2.f3660e, map, kr2.a(map), b9Var2.h);
                }
                map.put(strArr[i], b9Var2.g[i]);
                i++;
            }
        } catch (InterruptedException | ExecutionException unused4) {
            long jC3 = c.d.b.a.a.v.u.B.j.c();
            StringBuilder sb2 = new StringBuilder(52);
            sb2.append("Http assets remote cache took ");
            sb2.append(jC3 - jC);
            sb2.append("ms");
            b.v.c.w0(sb2.toString());
            return null;
        } catch (Throwable th3) {
            long jC4 = c.d.b.a.a.v.u.B.j.c();
            StringBuilder sb3 = new StringBuilder(52);
            sb3.append("Http assets remote cache took ");
            sb3.append(jC4 - jC);
            sb3.append("ms");
            b.v.c.w0(sb3.toString());
            throw th3;
        }
    }
}
