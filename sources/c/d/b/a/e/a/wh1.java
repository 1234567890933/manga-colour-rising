package c.d.b.a.e.a;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.math.BigInteger;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.security.DigestException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECField;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public final class wh1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f8156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static c.d.b.a.f.b.ka f8157b;

    public static <V> V A(Future<V> future) {
        V v;
        boolean z = false;
        while (true) {
            try {
                v = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return v;
    }

    public static boolean A0(String str) {
        return "video".equals(P0(str));
    }

    public static String A1(int i, int i2, @NullableDecl String str) {
        if (i < 0) {
            return f1("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return f1("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException(c.a.a.a.a.o(26, "negative size: ", i2));
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e0  */
    public static String B(Context context) {
        String str;
        String str2 = f8156a;
        if (str2 != null) {
            return str2;
        }
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
        String str3 = resolveInfoResolveActivity != null ? resolveInfoResolveActivity.activityInfo.packageName : null;
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : listQueryIntentActivities) {
            Intent intent2 = new Intent();
            intent2.setAction("android.support.customtabs.action.CustomTabsService");
            intent2.setPackage(resolveInfo.activityInfo.packageName);
            if (packageManager.resolveService(intent2, 0) != null) {
                arrayList.add(resolveInfo.activityInfo.packageName);
            }
        }
        if (arrayList.isEmpty()) {
            f8156a = null;
        } else {
            if (arrayList.size() == 1) {
                str = (String) arrayList.get(0);
            } else if (TextUtils.isEmpty(str3)) {
                str = "com.android.chrome";
                if (!arrayList.contains("com.android.chrome")) {
                    str = "com.chrome.beta";
                    if (!arrayList.contains("com.chrome.beta")) {
                        str = "com.chrome.dev";
                        if (!arrayList.contains("com.chrome.dev")) {
                            str = "com.google.android.apps.chrome";
                            if (arrayList.contains("com.google.android.apps.chrome")) {
                            }
                        }
                    }
                }
            } else {
                try {
                    List<ResolveInfo> listQueryIntentActivities2 = context.getPackageManager().queryIntentActivities(intent, 64);
                    if (listQueryIntentActivities2 != null && listQueryIntentActivities2.size() != 0) {
                        Iterator<ResolveInfo> it = listQueryIntentActivities2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ResolveInfo next = it.next();
                                IntentFilter intentFilter = next.filter;
                                if (intentFilter == null || intentFilter.countDataAuthorities() == 0 || intentFilter.countDataPaths() == 0 || next.activityInfo == null) {
                                }
                            } else if (arrayList.contains(str3)) {
                                f8156a = str3;
                            }
                            str = "com.android.chrome";
                            if (!arrayList.contains("com.android.chrome")) {
                                str = "com.chrome.beta";
                                if (!arrayList.contains("com.chrome.beta")) {
                                    str = "com.chrome.dev";
                                    if (!arrayList.contains("com.chrome.dev")) {
                                        str = "com.google.android.apps.chrome";
                                        if (arrayList.contains("com.google.android.apps.chrome")) {
                                        }
                                    }
                                }
                            }
                        }
                    } else if (arrayList.contains(str3)) {
                        f8156a = str3;
                    } else {
                        str = "com.android.chrome";
                        if (!arrayList.contains("com.android.chrome")) {
                            str = "com.chrome.beta";
                            if (!arrayList.contains("com.chrome.beta")) {
                                str = "com.chrome.dev";
                                if (!arrayList.contains("com.chrome.dev")) {
                                    str = "com.google.android.apps.chrome";
                                    if (arrayList.contains("com.google.android.apps.chrome")) {
                                    }
                                }
                            }
                        }
                    }
                } catch (RuntimeException unused) {
                    Log.e("CustomTabsHelper", "Runtime exception while getting specialized handlers");
                }
            }
            f8156a = str;
        }
        return f8156a;
    }

    public static byte[] B0(String str, boolean z) {
        byte[] bArrDecode = Base64.decode(str, true != z ? 2 : 11);
        if (bArrDecode.length != 0 || str.length() <= 0) {
            return bArrDecode;
        }
        throw new IllegalArgumentException(str.length() != 0 ? "Unable to decode ".concat(str) : new String("Unable to decode "));
    }

    public static boolean B1(byte b2) {
        return b2 > -65;
    }

    public static String C(Context context, String str) {
        try {
            Objects.requireNonNull(context, "null reference");
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier(str, "string", resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue));
            if (identifier != 0) {
                return resources.getString(identifier);
            }
        } catch (Resources.NotFoundException unused) {
        }
        return null;
    }

    public static byte[] C0(byte[] bArr) {
        int length = bArr.length;
        if (length >= 16) {
            throw new IllegalArgumentException("x must be smaller than a block.");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 16);
        bArrCopyOf[length] = -128;
        return bArrCopyOf;
    }

    public static boolean C1(byte b2) {
        return b2 > -65;
    }

    public static String D(x32 x32Var) {
        String str;
        StringBuilder sb = new StringBuilder(x32Var.m());
        for (int i = 0; i < x32Var.m(); i++) {
            int iJ = x32Var.j(i);
            if (iJ == 34) {
                str = "\\\"";
            } else if (iJ == 39) {
                str = "\\'";
            } else if (iJ != 92) {
                switch (iJ) {
                    case 7:
                        str = "\\a";
                        break;
                    case 8:
                        str = "\\b";
                        break;
                    case 9:
                        str = "\\t";
                        break;
                    case 10:
                        str = "\\n";
                        break;
                    case 11:
                        str = "\\v";
                        break;
                    case 12:
                        str = "\\f";
                        break;
                    case 13:
                        str = "\\r";
                        break;
                    default:
                        if (iJ < 32 || iJ > 126) {
                            sb.append('\\');
                            sb.append((char) (((iJ >>> 6) & 3) + 48));
                            sb.append((char) (((iJ >>> 3) & 7) + 48));
                            iJ = (iJ & 7) + 48;
                        }
                        sb.append((char) iJ);
                        continue;
                        break;
                }
            } else {
                str = "\\\\";
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public static final byte[] D0(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        if (bArr.length - i3 < i || bArr2.length - i3 < i2) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        byte[] bArr3 = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            bArr3[i4] = (byte) (bArr[i4 + i] ^ bArr2[i4 + i2]);
        }
        return bArr3;
    }

    public static int D1(int i) {
        if (i == 1) {
            return 32;
        }
        if (i == 2) {
            return 64;
        }
        throw new IllegalArgumentException(c.a.a.a.a.o(44, "Unknown content digest algorthm: ", i));
    }

    public static String E(c.d.b.a.e.d.t3 t3Var) {
        String str;
        StringBuilder sb = new StringBuilder(t3Var.g());
        for (int i = 0; i < t3Var.g(); i++) {
            int iD = t3Var.d(i);
            if (iD == 34) {
                str = "\\\"";
            } else if (iD == 39) {
                str = "\\'";
            } else if (iD != 92) {
                switch (iD) {
                    case 7:
                        str = "\\a";
                        break;
                    case 8:
                        str = "\\b";
                        break;
                    case 9:
                        str = "\\t";
                        break;
                    case 10:
                        str = "\\n";
                        break;
                    case 11:
                        str = "\\v";
                        break;
                    case 12:
                        str = "\\f";
                        break;
                    case 13:
                        str = "\\r";
                        break;
                    default:
                        if (iD < 32 || iD > 126) {
                            sb.append('\\');
                            sb.append((char) (((iD >>> 6) & 3) + 48));
                            sb.append((char) (((iD >>> 3) & 7) + 48));
                            iD = (iD & 7) + 48;
                        }
                        sb.append((char) iD);
                        continue;
                        break;
                }
            } else {
                str = "\\\\";
            }
            sb.append(str);
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:68:0x00c5  */
    public static String[] E0(String str, boolean z) {
        String str2;
        Character.UnicodeBlock unicodeBlockOf;
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        char[] charArray = str.toCharArray();
        int length = str.length();
        int i = 0;
        boolean z2 = false;
        int i2 = 0;
        while (i < length) {
            int iCodePointAt = Character.codePointAt(charArray, i);
            int iCharCount = Character.charCount(iCodePointAt);
            if (Character.isLetter(iCodePointAt) && ((unicodeBlockOf = Character.UnicodeBlock.of(iCodePointAt)) == Character.UnicodeBlock.BOPOMOFO || unicodeBlockOf == Character.UnicodeBlock.BOPOMOFO_EXTENDED || unicodeBlockOf == Character.UnicodeBlock.CJK_COMPATIBILITY || unicodeBlockOf == Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS || unicodeBlockOf == Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS_SUPPLEMENT || unicodeBlockOf == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS || unicodeBlockOf == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A || unicodeBlockOf == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_B || unicodeBlockOf == Character.UnicodeBlock.ENCLOSED_CJK_LETTERS_AND_MONTHS || unicodeBlockOf == Character.UnicodeBlock.HANGUL_JAMO || unicodeBlockOf == Character.UnicodeBlock.HANGUL_SYLLABLES || unicodeBlockOf == Character.UnicodeBlock.HIRAGANA || unicodeBlockOf == Character.UnicodeBlock.KATAKANA || unicodeBlockOf == Character.UnicodeBlock.KATAKANA_PHONETIC_EXTENSIONS || ((iCodePointAt >= 65382 && iCodePointAt <= 65437) || (iCodePointAt >= 65441 && iCodePointAt <= 65500)))) {
                if (z2) {
                    arrayList.add(new String(charArray, i2, i - i2));
                }
                str2 = new String(charArray, i, iCharCount);
            } else {
                if (Character.isLetterOrDigit(iCodePointAt) || Character.getType(iCodePointAt) == 6 || Character.getType(iCodePointAt) == 8) {
                    if (true != z2) {
                        i2 = i;
                    }
                    z2 = true;
                } else if (z && Character.charCount(iCodePointAt) == 1 && Character.toChars(iCodePointAt)[0] == '\'') {
                    if (true != z2) {
                        i2 = i;
                    }
                    z2 = true;
                } else if (z2) {
                    str2 = new String(charArray, i2, i - i2);
                }
                i += iCharCount;
            }
            arrayList.add(str2);
            z2 = false;
            i += iCharCount;
        }
        if (z2) {
            arrayList.add(new String(charArray, i2, i - i2));
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static int E1(byte[] bArr, int i, k32 k32Var) throws j52 {
        int iM = m(bArr, i, k32Var);
        int i2 = k32Var.f5540a;
        if (i2 < 0) {
            throw j52.b();
        }
        if (i2 > bArr.length - iM) {
            throw j52.a();
        }
        if (i2 == 0) {
            k32Var.f5542c = x32.f8300c;
            return iM;
        }
        k32Var.f5542c = x32.B(bArr, iM, i2);
        return iM + i2;
    }

    public static String F(@NullableDecl String str) {
        int i = wp1.f8213a;
        return str == null ? "" : str;
    }

    public static X509Certificate[][] F0(FileChannel fileChannel, ap1 ap1Var) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer byteBufferI1 = I1(ap1Var.f3547a);
                int i = 0;
                while (byteBufferI1.hasRemaining()) {
                    i++;
                    try {
                        arrayList.add(W0(I1(byteBufferI1), map, certificateFactory));
                    } catch (IOException | SecurityException | BufferUnderflowException e2) {
                        StringBuilder sb = new StringBuilder(48);
                        sb.append("Failed to parse/verify signer #");
                        sb.append(i);
                        sb.append(" block");
                        throw new SecurityException(sb.toString(), e2);
                    }
                }
                if (i <= 0) {
                    throw new SecurityException("No signers found");
                }
                if (map.isEmpty()) {
                    throw new SecurityException("No content digests found");
                }
                long j = ap1Var.f3548b;
                long j2 = ap1Var.f3549c;
                long j3 = ap1Var.f3550d;
                ByteBuffer byteBuffer = ap1Var.f3551e;
                if (map.isEmpty()) {
                    throw new SecurityException("No digests provided");
                }
                vz0 vz0Var = new vz0(fileChannel, 0L, j);
                vz0 vz0Var2 = new vz0(fileChannel, j2, j3 - j2);
                ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                x1(byteBufferDuplicate);
                int iPosition = byteBufferDuplicate.position() + 16;
                if (j < 0 || j > 4294967295L) {
                    StringBuilder sb2 = new StringBuilder(47);
                    sb2.append("uint32 value of out range: ");
                    sb2.append(j);
                    throw new IllegalArgumentException(sb2.toString());
                }
                byteBufferDuplicate.putInt(byteBufferDuplicate.position() + iPosition, (int) j);
                il ilVar = new il(byteBufferDuplicate);
                int size = map.size();
                int[] iArr = new int[size];
                Iterator it = map.keySet().iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    iArr[i2] = ((Integer) it.next()).intValue();
                    i2++;
                }
                try {
                    byte[][] bArrR1 = r1(iArr, new x90[]{vz0Var, vz0Var2, ilVar});
                    for (int i3 = 0; i3 < size; i3++) {
                        int i4 = iArr[i3];
                        if (!MessageDigest.isEqual((byte[]) map.get(Integer.valueOf(i4)), bArrR1[i3])) {
                            throw new SecurityException(z1(i4).concat(" digest of contents did not verify"));
                        }
                    }
                    return (X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]);
                } catch (DigestException e3) {
                    throw new SecurityException("Failed to compute digest(s) of contents", e3);
                }
            } catch (IOException e4) {
                throw new SecurityException("Failed to read list of signers", e4);
            }
        } catch (CertificateException e5) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e5);
        }
    }

    public static int F1(r62 r62Var, byte[] bArr, int i, int i2, k32 k32Var) throws j52 {
        int iN0 = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iN0 = n0(i3, bArr, iN0, k32Var);
            i3 = k32Var.f5540a;
        }
        int i4 = iN0;
        if (i3 < 0 || i3 > i2 - i4) {
            throw j52.a();
        }
        Object objZza = r62Var.zza();
        int i5 = i3 + i4;
        r62Var.m(objZza, bArr, i4, i5, k32Var);
        r62Var.h(objZza);
        k32Var.f5542c = objZza;
        return i5;
    }

    public static String G(String str, String[] strArr, String[] strArr2) {
        int iMin = Math.min(strArr.length, strArr2.length);
        for (int i = 0; i < iMin; i++) {
            String str2 = strArr[i];
            if ((str == null && str2 == null) ? true : str == null ? false : str.equals(str2)) {
                return strArr2[i];
            }
        }
        return null;
    }

    public static long G0(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    public static ByteBuffer G1(ByteBuffer byteBuffer, int i) {
        if (i < 0) {
            throw new IllegalArgumentException(c.a.a.a.a.o(17, "size: ", i));
        }
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        int i2 = i + iPosition;
        if (i2 < iPosition || i2 > iLimit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i2);
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.order(byteBuffer.order());
            byteBuffer.position(i2);
            return byteBufferSlice;
        } finally {
            byteBuffer.limit(iLimit);
        }
    }

    public static String H(byte[] bArr, boolean z) {
        return Base64.encodeToString(bArr, true != z ? 2 : 11);
    }

    public static void H0(boolean z, @NullableDecl Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static int H1(r62 r62Var, byte[] bArr, int i, int i2, int i3, k32 k32Var) {
        e62 e62Var = (e62) r62Var;
        Object objZza = e62Var.zza();
        int iD = e62Var.D(objZza, bArr, i, i2, i3, k32Var);
        e62Var.h(objZza);
        k32Var.f5542c = objZza;
        return iD;
    }

    public static Date I(long j) {
        return new Date((j - 2082844800) * 1000);
    }

    public static int I0(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException();
        }
        return 0;
    }

    public static ByteBuffer I1(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() < 4) {
            throw new IOException(c.a.a.a.a.o(93, "Remaining buffer too short to contain length of length-prefixed field. Remaining: ", byteBuffer.remaining()));
        }
        int i = byteBuffer.getInt();
        if (i < 0) {
            throw new IllegalArgumentException("Negative length");
        }
        if (i <= byteBuffer.remaining()) {
            return G1(byteBuffer, i);
        }
        throw new IOException(c.a.a.a.a.p(101, "Length-prefixed field longer than remaining buffer. Field length: ", i, ", remaining: ", byteBuffer.remaining()));
    }

    public static Set<String> J(SQLiteDatabase sQLiteDatabase, String str) {
        HashSet hashSet = new HashSet();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 22);
        sb.append("SELECT * FROM ");
        sb.append(str);
        sb.append(" LIMIT 0");
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery(sb.toString(), null);
        try {
            Collections.addAll(hashSet, cursorRawQuery.getColumnNames());
            return hashSet;
        } finally {
            cursorRawQuery.close();
        }
    }

    public static int J0(tz1 tz1Var) throws GeneralSecurityException {
        int iOrdinal = tz1Var.ordinal();
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return 3;
                }
                String strValueOf = String.valueOf(tz1Var);
                throw new GeneralSecurityException(c.a.a.a.a.f(new StringBuilder(strValueOf.length() + 20), "unknown curve type: ", strValueOf));
            }
        }
        return i;
    }

    public static int J1(int i, byte[] bArr, int i2, int i3, f52<?> f52Var, k32 k32Var) {
        y42 y42Var = (y42) f52Var;
        int iM = m(bArr, i2, k32Var);
        while (true) {
            y42Var.k(k32Var.f5540a);
            if (iM >= i3) {
                break;
            }
            int iM2 = m(bArr, iM, k32Var);
            if (i != k32Var.f5540a) {
                break;
            }
            iM = m(bArr, iM2, k32Var);
        }
        return iM;
    }

    public static void K(byte b2, byte b3, byte b4, byte b5, char[] cArr, int i) throws c.d.b.a.e.d.e5 {
        if (!C1(b3)) {
            if ((((b3 + 112) + (b2 << 28)) >> 30) == 0 && !C1(b4) && !C1(b5)) {
                int i2 = ((b2 & 7) << 18) | ((b3 & 63) << 12) | ((b4 & 63) << 6) | (b5 & 63);
                cArr[i] = (char) ((i2 >>> 10) + 55232);
                cArr[i + 1] = (char) ((i2 & 1023) + 56320);
                return;
            }
        }
        throw c.d.b.a.e.d.e5.e();
    }

    public static int K0(byte[] bArr, int i, k32 k32Var) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            k32Var.f5541b = j;
            return i2;
        }
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        long j2 = (j & 127) | (((long) (b2 & 127)) << 7);
        int i4 = 7;
        while (b2 < 0) {
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b3 & 127)) << i4;
            b2 = b3;
            i3 = i5;
        }
        k32Var.f5541b = j2;
        return i3;
    }

    public static byte[] K1(ByteBuffer byteBuffer) throws IOException {
        int i = byteBuffer.getInt();
        if (i < 0) {
            throw new IOException("Negative length");
        }
        if (i > byteBuffer.remaining()) {
            throw new IOException(c.a.a.a.a.p(90, "Underflow while reading length-prefixed value. Length: ", i, ", available: ", byteBuffer.remaining()));
        }
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        return bArr;
    }

    public static void L(byte b2, byte b3, byte b4, char[] cArr, int i) throws c.d.b.a.e.d.e5 {
        if (C1(b3) || ((b2 == -32 && b3 < -96) || ((b2 == -19 && b3 >= -96) || C1(b4)))) {
            throw c.d.b.a.e.d.e5.e();
        }
        cArr[i] = (char) (((b2 & 15) << 12) | ((b3 & 63) << 6) | (b4 & 63));
    }

    public static int L0(byte[] bArr, int i, c.d.b.a.e.d.s3 s3Var) throws c.d.b.a.e.d.e5 {
        int iN = n(bArr, i, s3Var);
        int i2 = s3Var.f9162a;
        if (i2 < 0) {
            throw c.d.b.a.e.d.e5.b();
        }
        if (i2 == 0) {
            s3Var.f9164c = "";
            return iN;
        }
        s3Var.f9164c = new String(bArr, iN, i2, c.d.b.a.e.d.w4.f9221a);
        return iN + i2;
    }

    public static int L1(byte[] bArr, int i, f52<?> f52Var, k32 k32Var) throws j52 {
        y42 y42Var = (y42) f52Var;
        int iM = m(bArr, i, k32Var);
        int i2 = k32Var.f5540a + iM;
        while (iM < i2) {
            iM = m(bArr, iM, k32Var);
            y42Var.k(k32Var.f5540a);
        }
        if (iM == i2) {
            return iM;
        }
        throw j52.a();
    }

    public static void M(byte b2, byte b3, char[] cArr, int i) throws c.d.b.a.e.d.e5 {
        if (b2 < -62 || C1(b3)) {
            throw c.d.b.a.e.d.e5.e();
        }
        cArr[i] = (char) (((b2 & 31) << 6) | (b3 & 63));
    }

    public static final <O> sj1<O> M0(Callable<O> callable, dt1 dt1Var, Object obj, tj1 tj1Var) {
        return new sj1<>(tj1Var, obj, tj1.f7503d, Collections.emptyList(), dt1Var.d(callable));
    }

    public static void M1(int i, byte[] bArr) {
        bArr[1] = (byte) (i & 255);
        bArr[2] = (byte) ((i >>> 8) & 255);
        bArr[3] = (byte) ((i >>> 16) & 255);
        bArr[4] = (byte) (i >> 24);
    }

    public static void N(Bundle bundle, Object obj) {
        if (obj instanceof Double) {
            bundle.putDouble("value", ((Double) obj).doubleValue());
        } else if (obj instanceof Long) {
            bundle.putLong("value", ((Long) obj).longValue());
        } else {
            bundle.putString("value", obj.toString());
        }
    }

    public static File N0(String str, File file) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file2 = new File(file, str);
        d1(file2, false);
        return file2;
    }

    public static int N1(r62<?> r62Var, int i, byte[] bArr, int i2, int i3, f52<?> f52Var, k32 k32Var) throws j52 {
        int iF1 = F1(r62Var, bArr, i2, i3, k32Var);
        while (true) {
            f52Var.add(k32Var.f5542c);
            if (iF1 >= i3) {
                break;
            }
            int iM = m(bArr, iF1, k32Var);
            if (i != k32Var.f5540a) {
                break;
            }
            iF1 = F1(r62Var, bArr, iM, i3, k32Var);
        }
        return iF1;
    }

    public static void O(kz1 kz1Var) throws GeneralSecurityException {
        g1(J0(kz1Var.v().v()));
        u0(kz1Var.v().w());
        if (kz1Var.x() == dz1.UNKNOWN_FORMAT) {
            throw new GeneralSecurityException("unknown EC point format");
        }
        j02 j02VarV = kz1Var.w().v();
        Logger logger = uu1.f7794a;
        synchronized (uu1.class) {
            zt1<?> zt1VarA = uu1.h(j02VarV.v()).a();
            if (!uu1.f7797d.get(j02VarV.v()).booleanValue()) {
                String strValueOf = String.valueOf(j02VarV.v());
                throw new GeneralSecurityException(strValueOf.length() != 0 ? "newKey-operation not permitted for key type ".concat(strValueOf) : new String("newKey-operation not permitted for key type "));
            }
            ((au1) zt1VarA).b(j02VarV.w());
        }
    }

    @NonNullDecl
    public static <T> T O0(@NonNullDecl T t, @NullableDecl String str, @NullableDecl Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(f1(str, obj));
    }

    public static int O1(int i, byte[] bArr, int i2, int i3, g72 g72Var, k32 k32Var) throws j52 {
        if ((i >>> 3) == 0) {
            throw j52.d();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iK0 = K0(bArr, i2, k32Var);
            g72Var.c(i, Long.valueOf(k32Var.f5541b));
            return iK0;
        }
        if (i4 == 1) {
            g72Var.c(i, Long.valueOf(m1(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iM = m(bArr, i2, k32Var);
            int i5 = k32Var.f5540a;
            if (i5 < 0) {
                throw j52.b();
            }
            if (i5 > bArr.length - iM) {
                throw j52.a();
            }
            g72Var.c(i, i5 == 0 ? x32.f8300c : x32.B(bArr, iM, i5));
            return iM + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw j52.d();
            }
            g72Var.c(i, Integer.valueOf(a1(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        g72 g72VarA = g72.a();
        int i7 = 0;
        while (i2 < i3) {
            int iM2 = m(bArr, i2, k32Var);
            int i8 = k32Var.f5540a;
            i7 = i8;
            if (i8 == i6) {
                i2 = iM2;
                break;
            }
            int iO1 = O1(i7, bArr, iM2, i3, g72VarA, k32Var);
            i7 = i8;
            i2 = iO1;
        }
        if (i2 > i3 || i7 != i6) {
            throw j52.f();
        }
        g72Var.c(i, g72VarA);
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0217  */
    /* JADX WARN: Code duplicated, block: B:102:0x021b  */
    /* JADX WARN: Code duplicated, block: B:103:0x021e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0222  */
    /* JADX WARN: Code duplicated, block: B:107:0x0229  */
    /* JADX WARN: Code duplicated, block: B:116:0x0244  */
    /* JADX WARN: Code duplicated, block: B:117:0x0246  */
    /* JADX WARN: Code duplicated, block: B:120:0x024a  */
    /* JADX WARN: Code duplicated, block: B:121:0x024c  */
    /* JADX WARN: Code duplicated, block: B:151:0x014f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x017b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x017b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x01d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x025a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x004d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x004d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x004d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x004d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:52:0x013c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0141  */
    /* JADX WARN: Code duplicated, block: B:58:0x0157  */
    /* JADX WARN: Code duplicated, block: B:60:0x016b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0170  */
    /* JADX WARN: Code duplicated, block: B:66:0x0195  */
    /* JADX WARN: Code duplicated, block: B:67:0x019a  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:74:0x01be  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:82:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:95:0x0205  */
    /* JADX WARN: Code duplicated, block: B:97:0x0209  */
    public static void P(c.d.b.a.e.d.e6 e6Var, StringBuilder sb, int i) {
        String str;
        String strValueOf;
        String strValueOf2;
        String str2;
        String str3;
        Method method;
        String str4;
        Method method2;
        Object objN;
        String strJ0;
        Object obj;
        boolean zEquals;
        String strValueOf3;
        String str5;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method3 : e6Var.getClass().getDeclaredMethods()) {
            map2.put(method3.getName(), method3);
            if (method3.getParameterTypes().length == 0) {
                map.put(method3.getName(), method3);
                if (method3.getName().startsWith("get")) {
                    treeSet.add(method3.getName());
                }
            }
        }
        for (String str6 : treeSet) {
            String strSubstring = str6.startsWith("get") ? str6.substring(3) : str6;
            boolean zBooleanValue = true;
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List")) {
                if (!strSubstring.endsWith("Map") && !strSubstring.equals("Map")) {
                    String strValueOf4 = String.valueOf(strSubstring.substring(0, 1).toLowerCase());
                    String strValueOf5 = String.valueOf(strSubstring.substring(1, strSubstring.length() - 3));
                    String strConcat = strValueOf5.length() != 0 ? strValueOf4.concat(strValueOf5) : new String(strValueOf4);
                    Method method4 = (Method) map.get(str6);
                    if (method4 != null && method4.getReturnType().equals(Map.class) && !method4.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method4.getModifiers())) {
                        W(sb, i, j0(strConcat), c.d.b.a.e.d.u4.n(method4, e6Var, new Object[0]));
                    }
                }
                if (strSubstring.length() != 0) {
                    str = "set".concat(strSubstring);
                } else {
                    str = new String("set");
                }
                if (((Method) map2.get(str)) == null) {
                    if (strSubstring.endsWith("Bytes")) {
                        strValueOf3 = String.valueOf(strSubstring.substring(0, strSubstring.length() - 5));
                        if (strValueOf3.length() != 0) {
                            str5 = "get".concat(strValueOf3);
                        } else {
                            str5 = new String("get");
                        }
                        if (!map.containsKey(str5)) {
                        }
                    }
                    strValueOf = String.valueOf(strSubstring.substring(0, 1).toLowerCase());
                    strValueOf2 = String.valueOf(strSubstring.substring(1));
                    if (strValueOf2.length() != 0) {
                        str2 = strValueOf.concat(strValueOf2);
                    } else {
                        str2 = new String(strValueOf);
                    }
                    if (strSubstring.length() != 0) {
                        str3 = "get".concat(strSubstring);
                    } else {
                        str3 = new String("get");
                    }
                    method = (Method) map.get(str3);
                    if (strSubstring.length() != 0) {
                        str4 = "has".concat(strSubstring);
                    } else {
                        str4 = new String("has");
                    }
                    method2 = (Method) map.get(str4);
                    if (method != null) {
                        objN = c.d.b.a.e.d.u4.n(method, e6Var, new Object[0]);
                        if (method2 == null) {
                            if (objN instanceof Boolean) {
                                if (((Boolean) objN).booleanValue()) {
                                    zEquals = false;
                                } else {
                                    zEquals = true;
                                }
                            } else if (objN instanceof Integer) {
                                if (((Integer) objN).intValue() == 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objN instanceof Float) {
                                if (((Float) objN).floatValue() == 0.0f) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (objN instanceof Double) {
                                if (objN instanceof String) {
                                    obj = "";
                                } else if (objN instanceof c.d.b.a.e.d.t3) {
                                    obj = c.d.b.a.e.d.t3.f9176c;
                                } else if ((objN instanceof c.d.b.a.e.d.e6) ? !((objN instanceof Enum) && ((Enum) objN).ordinal() == 0) : objN != ((c.d.b.a.e.d.e6) objN).e()) {
                                    zEquals = false;
                                } else {
                                    zEquals = true;
                                }
                                zEquals = objN.equals(obj);
                            } else if (((Double) objN).doubleValue() == 0.0d) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                            if (zEquals) {
                                zBooleanValue = false;
                            }
                        } else {
                            zBooleanValue = ((Boolean) c.d.b.a.e.d.u4.n(method2, e6Var, new Object[0])).booleanValue();
                        }
                        if (zBooleanValue) {
                            strJ0 = j0(str2);
                            W(sb, i, strJ0, objN);
                        }
                    }
                }
            } else {
                String strValueOf6 = String.valueOf(strSubstring.substring(0, 1).toLowerCase());
                String strValueOf7 = String.valueOf(strSubstring.substring(1, strSubstring.length() - 4));
                String strConcat2 = strValueOf7.length() != 0 ? strValueOf6.concat(strValueOf7) : new String(strValueOf6);
                Method method5 = (Method) map.get(str6);
                if (method5 == null || !method5.getReturnType().equals(List.class)) {
                    if (!strSubstring.endsWith("Map")) {
                    }
                    if (strSubstring.length() != 0) {
                        str = "set".concat(strSubstring);
                    } else {
                        str = new String("set");
                    }
                    if (((Method) map2.get(str)) == null) {
                        if (strSubstring.endsWith("Bytes")) {
                            strValueOf3 = String.valueOf(strSubstring.substring(0, strSubstring.length() - 5));
                            if (strValueOf3.length() != 0) {
                                str5 = "get".concat(strValueOf3);
                            } else {
                                str5 = new String("get");
                            }
                            if (!map.containsKey(str5)) {
                            }
                        }
                        strValueOf = String.valueOf(strSubstring.substring(0, 1).toLowerCase());
                        strValueOf2 = String.valueOf(strSubstring.substring(1));
                        if (strValueOf2.length() != 0) {
                            str2 = strValueOf.concat(strValueOf2);
                        } else {
                            str2 = new String(strValueOf);
                        }
                        if (strSubstring.length() != 0) {
                            str3 = "get".concat(strSubstring);
                        } else {
                            str3 = new String("get");
                        }
                        method = (Method) map.get(str3);
                        if (strSubstring.length() != 0) {
                            str4 = "has".concat(strSubstring);
                        } else {
                            str4 = new String("has");
                        }
                        method2 = (Method) map.get(str4);
                        if (method != null) {
                            objN = c.d.b.a.e.d.u4.n(method, e6Var, new Object[0]);
                            if (method2 == null) {
                                if (objN instanceof Boolean) {
                                    if (((Boolean) objN).booleanValue()) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objN instanceof Integer) {
                                    if (((Integer) objN).intValue() == 0) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objN instanceof Float) {
                                    if (((Float) objN).floatValue() == 0.0f) {
                                        zEquals = true;
                                    } else {
                                        zEquals = false;
                                    }
                                } else if (objN instanceof Double) {
                                    if (objN instanceof String) {
                                        obj = "";
                                    } else if (objN instanceof c.d.b.a.e.d.t3) {
                                        obj = c.d.b.a.e.d.t3.f9176c;
                                    } else if (objN instanceof c.d.b.a.e.d.e6) {
                                        zEquals = false;
                                    } else {
                                        zEquals = false;
                                    }
                                    zEquals = objN.equals(obj);
                                } else if (((Double) objN).doubleValue() == 0.0d) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                                if (zEquals) {
                                    zBooleanValue = false;
                                }
                            } else {
                                zBooleanValue = ((Boolean) c.d.b.a.e.d.u4.n(method2, e6Var, new Object[0])).booleanValue();
                            }
                            if (zBooleanValue) {
                                strJ0 = j0(str2);
                            }
                        }
                    }
                } else {
                    strJ0 = j0(strConcat2);
                    objN = c.d.b.a.e.d.u4.n(method5, e6Var, new Object[0]);
                }
                W(sb, i, strJ0, objN);
            }
        }
        if (e6Var instanceof c.d.b.a.e.d.u4.d) {
            Iterator<Map.Entry<T, Object>> itL = ((c.d.b.a.e.d.u4.d) e6Var).zzc.l();
            if (itL.hasNext()) {
                throw new NoSuchMethodError();
            }
        }
        c.d.b.a.e.d.e7 e7Var = ((c.d.b.a.e.d.u4) e6Var).zzb;
        if (e7Var != null) {
            for (int i2 = 0; i2 < e7Var.f8937a; i2++) {
                W(sb, i, String.valueOf(e7Var.f8938b[i2] >>> 3), e7Var.f8939c[i2]);
            }
        }
    }

    public static String P0(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(47);
        if (iIndexOf == -1) {
            throw new IllegalArgumentException(str.length() != 0 ? "Invalid mime type: ".concat(str) : new String("Invalid mime type: "));
        }
        return str.substring(0, iIndexOf);
    }

    public static void Q(c.d.b.a.f.b.s3 s3Var, SQLiteDatabase sQLiteDatabase) {
        if (s3Var == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        File file = new File(sQLiteDatabase.getPath());
        if (!file.setReadable(false, false)) {
            s3Var.i.a("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            s3Var.i.a("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            s3Var.i.a("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        s3Var.i.a("Failed to turn on database write permission for owner");
    }

    public static /* synthetic */ void Q0(byte b2, byte b3, char[] cArr, int i) throws j52 {
        if (b2 < -62 || B1(b3)) {
            throw j52.g();
        }
        cArr[i] = (char) (((b2 & 31) << 6) | (b3 & 63));
    }

    public static void R(c.d.b.a.f.b.s3 s3Var, SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String[] strArr) {
        boolean zMoveToFirst;
        if (s3Var == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = sQLiteDatabase.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
                zMoveToFirst = cursorQuery.moveToFirst();
                cursorQuery.close();
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            s3Var.i.c("Error querying for table", str, e2);
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            zMoveToFirst = false;
        }
        if (!zMoveToFirst) {
            sQLiteDatabase.execSQL(str2);
        }
        try {
            Set<String> setJ = J(sQLiteDatabase, str);
            for (String str4 : str3.split(",")) {
                if (!((HashSet) setJ).remove(str4)) {
                    StringBuilder sb = new StringBuilder(str.length() + 35 + String.valueOf(str4).length());
                    sb.append("Table ");
                    sb.append(str);
                    sb.append(" is missing required column: ");
                    sb.append(str4);
                    throw new SQLiteException(sb.toString());
                }
            }
            if (strArr != null) {
                for (int i = 0; i < strArr.length; i += 2) {
                    if (!((HashSet) setJ).remove(strArr[i])) {
                        sQLiteDatabase.execSQL(strArr[i + 1]);
                    }
                }
            }
            if (((HashSet) setJ).isEmpty()) {
                return;
            }
            s3Var.i.c("Table has extra columns. table, columns", str, TextUtils.join(", ", setJ));
        } catch (SQLiteException e3) {
            s3Var.f.b("Failed to verify columns on table that was just created", str);
            throw e3;
        }
    }

    public static void R0(ul1 ul1Var, rl1 rl1Var, tl1 tl1Var) {
        ul1 ul1Var2 = ul1.NATIVE;
        if (ul1Var == ul1.NONE) {
            throw new IllegalArgumentException("Impression owner is none");
        }
        if (rl1Var == rl1.DEFINED_BY_JAVASCRIPT && ul1Var == ul1Var2) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        if (tl1Var == tl1.DEFINED_BY_JAVASCRIPT && ul1Var == ul1Var2) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
    }

    public static void S(Object obj, Object obj2) {
        if (obj == null) {
            String strValueOf = String.valueOf(obj2);
            throw new NullPointerException(c.a.a.a.a.f(new StringBuilder(strValueOf.length() + 24), "null key in entry: null=", strValueOf));
        }
        if (obj2 != null) {
            return;
        }
        String strValueOf2 = String.valueOf(obj);
        throw new NullPointerException(c.a.a.a.a.g(new StringBuilder(strValueOf2.length() + 26), "null value in entry: ", strValueOf2, "=null"));
    }

    public static void S0(b62 b62Var, StringBuilder sb, int i) {
        Object obj;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : b62Var.getClass().getDeclaredMethods()) {
            map2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                map.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    treeSet.add(method.getName());
                }
            }
        }
        for (String str : treeSet) {
            String strSubstring = str.startsWith("get") ? str.substring(3) : str;
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List")) {
                String strValueOf = String.valueOf(strSubstring.substring(0, 1).toLowerCase());
                String strValueOf2 = String.valueOf(strSubstring.substring(1, strSubstring.length() - 4));
                String strConcat = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
                Method method2 = (Method) map.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    x0(sb, i, e1(strConcat), x42.j(method2, b62Var, new Object[0]));
                }
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map")) {
                String strValueOf3 = String.valueOf(strSubstring.substring(0, 1).toLowerCase());
                String strValueOf4 = String.valueOf(strSubstring.substring(1, strSubstring.length() - 3));
                String strConcat2 = strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3);
                Method method3 = (Method) map.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    x0(sb, i, e1(strConcat2), x42.j(method3, b62Var, new Object[0]));
                }
            }
            if (((Method) map2.get(strSubstring.length() != 0 ? "set".concat(strSubstring) : new String("set"))) != null) {
                if (strSubstring.endsWith("Bytes")) {
                    String strValueOf5 = String.valueOf(strSubstring.substring(0, strSubstring.length() - 5));
                    if (!map.containsKey(strValueOf5.length() != 0 ? "get".concat(strValueOf5) : new String("get"))) {
                    }
                }
                String strValueOf6 = String.valueOf(strSubstring.substring(0, 1).toLowerCase());
                String strValueOf7 = String.valueOf(strSubstring.substring(1));
                String strConcat3 = strValueOf7.length() != 0 ? strValueOf6.concat(strValueOf7) : new String(strValueOf6);
                Method method4 = (Method) map.get(strSubstring.length() != 0 ? "get".concat(strSubstring) : new String("get"));
                Method method5 = (Method) map.get(strSubstring.length() != 0 ? "has".concat(strSubstring) : new String("has"));
                if (method4 != null) {
                    Object objJ = x42.j(method4, b62Var, new Object[0]);
                    if (method5 == null) {
                        if (objJ instanceof Boolean) {
                            if (((Boolean) objJ).booleanValue()) {
                                x0(sb, i, e1(strConcat3), objJ);
                            }
                        } else if (objJ instanceof Integer) {
                            if (((Integer) objJ).intValue() != 0) {
                                x0(sb, i, e1(strConcat3), objJ);
                            }
                        } else if (objJ instanceof Float) {
                            if (((Float) objJ).floatValue() != 0.0f) {
                                x0(sb, i, e1(strConcat3), objJ);
                            }
                        } else if (!(objJ instanceof Double)) {
                            if (objJ instanceof String) {
                                obj = "";
                            } else if (objJ instanceof x32) {
                                obj = x32.f8300c;
                            } else if (objJ instanceof b62) {
                                if (objJ != ((b62) objJ).c()) {
                                    x0(sb, i, e1(strConcat3), objJ);
                                }
                            } else if (!(objJ instanceof Enum) || ((Enum) objJ).ordinal() != 0) {
                                x0(sb, i, e1(strConcat3), objJ);
                            }
                            if (!objJ.equals(obj)) {
                                x0(sb, i, e1(strConcat3), objJ);
                            }
                        } else if (((Double) objJ).doubleValue() != 0.0d) {
                            x0(sb, i, e1(strConcat3), objJ);
                        }
                    } else if (((Boolean) x42.j(method5, b62Var, new Object[0])).booleanValue()) {
                        x0(sb, i, e1(strConcat3), objJ);
                    }
                }
            }
        }
        if (b62Var instanceof v42) {
            throw null;
        }
        g72 g72Var = ((x42) b62Var).zzc;
        if (g72Var != null) {
            for (int i2 = 0; i2 < g72Var.f4718a; i2++) {
                x0(sb, i, String.valueOf(g72Var.f4719b[i2] >>> 3), g72Var.f4720c[i2]);
            }
        }
    }

    public static void T(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    public static <T> void T0(T t, Class<T> cls) {
        if (t == null) {
            throw new IllegalStateException(String.valueOf(cls.getCanonicalName()).concat(" must be set"));
        }
    }

    public static void U(String str) {
        if (hk2.f5025a >= 18) {
            Trace.beginSection(str);
        }
    }

    public static final void U0(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i) {
        if (i < 0 || byteBuffer2.remaining() < i || byteBuffer3.remaining() < i || byteBuffer.remaining() < i) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        for (int i2 = 0; i2 < i; i2++) {
            byteBuffer.put((byte) (byteBuffer2.get() ^ byteBuffer3.get()));
        }
    }

    public static void V(String str, Exception exc) {
        int i = jl1.f5437a;
        Log.e("OMIDLIB", str, exc);
    }

    public static final void V0(byte[] bArr, String str, Context context, pn1 pn1Var) {
        if (pn1Var == null) {
            return;
        }
        StringBuilder sbJ = c.a.a.a.a.j("os.arch:");
        sbJ.append(System.getProperty("os.arch"));
        sbJ.append(";");
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            if (strArr != null) {
                sbJ.append("supported_abis:");
                sbJ.append(Arrays.toString(strArr));
                sbJ.append(";");
            }
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
        sbJ.append("CPU_ABI:");
        sbJ.append(Build.CPU_ABI);
        sbJ.append(";CPU_ABI2:");
        sbJ.append(Build.CPU_ABI2);
        sbJ.append(";");
        if (bArr != null) {
            sbJ.append("ELF:");
            sbJ.append(Arrays.toString(bArr));
            sbJ.append(";");
        }
        if (str != null) {
            sbJ.append("dbg:");
            sbJ.append(str);
            sbJ.append(";");
        }
        pn1Var.e(4007, sbJ.toString());
    }

    public static final void W(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                W(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                W(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(' ');
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            c.d.b.a.e.d.t3 t3Var = c.d.b.a.e.d.t3.f9176c;
            sb.append(E(new c.d.b.a.e.d.z3(((String) obj).getBytes(c.d.b.a.e.d.w4.f9221a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof c.d.b.a.e.d.t3) {
            sb.append(": \"");
            sb.append(E((c.d.b.a.e.d.t3) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof c.d.b.a.e.d.u4) {
            sb.append(" {");
            P((c.d.b.a.e.d.u4) obj, sb, i + 2);
            sb.append("\n");
            while (i2 < i) {
                sb.append(' ');
                i2++;
            }
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj.toString());
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i4 = i + 2;
        W(sb, i4, "key", entry.getKey());
        W(sb, i4, "value", entry.getValue());
        sb.append("\n");
        while (i2 < i) {
            sb.append(' ');
            i2++;
        }
        sb.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:109:0x0200  */
    /* JADX WARN: Code duplicated, block: B:111:0x0215  */
    /* JADX WARN: Code duplicated, block: B:113:0x0222  */
    /* JADX WARN: Code duplicated, block: B:115:0x022a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0232  */
    /* JADX WARN: Code duplicated, block: B:119:0x023a  */
    /* JADX WARN: Code duplicated, block: B:156:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x0178 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x013c A[Catch: SignatureException -> 0x024a, InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException | InvalidKeySpecException -> 0x024c, InvalidKeyException -> 0x024e, InvalidKeySpecException -> 0x0250, NoSuchAlgorithmException -> 0x0252, TryCatch #5 {InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException | InvalidKeySpecException -> 0x024c, blocks: (B:68:0x0126, B:70:0x013c, B:71:0x013f), top: B:138:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0148  */
    /* JADX WARN: Code duplicated, block: B:76:0x015b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0166 A[Catch: IOException | BufferUnderflowException -> 0x0180, IOException -> 0x0182, TryCatch #8 {IOException | BufferUnderflowException -> 0x0180, blocks: (B:77:0x015c, B:79:0x0166, B:81:0x0173, B:82:0x0178, B:83:0x017f), top: B:136:0x015c }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0197  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a9  */
    public static X509Certificate[] W0(ByteBuffer byteBuffer, Map<Integer, byte[]> map, CertificateFactory certificateFactory) throws IOException {
        String str;
        String str2;
        Pair pairCreate;
        String str3;
        AlgorithmParameterSpec algorithmParameterSpec;
        Signature signature;
        ByteBuffer byteBufferI1;
        ArrayList arrayList;
        int i;
        byte[] bArrPut;
        ByteBuffer byteBufferI2;
        ArrayList arrayList2;
        int i2;
        ByteBuffer byteBufferI3;
        int i3;
        PSSParameterSpec pSSParameterSpec;
        String str4;
        ByteBuffer byteBufferI4 = I1(byteBuffer);
        ByteBuffer byteBufferI5 = I1(byteBuffer);
        byte[] bArrK1 = K1(byteBuffer);
        ArrayList arrayList3 = new ArrayList();
        byte[] bArrK2 = null;
        int i4 = 0;
        int i5 = -1;
        byte[] bArrK3 = null;
        while (byteBufferI5.hasRemaining()) {
            i4++;
            try {
                ByteBuffer byteBufferI6 = I1(byteBufferI5);
                if (byteBufferI6.remaining() < 8) {
                    throw new SecurityException("Signature record too short");
                }
                int i6 = byteBufferI6.getInt();
                arrayList3.add(Integer.valueOf(i6));
                if (i6 != 513 && i6 != 514 && i6 != 769) {
                    switch (i6) {
                        case 257:
                        case 258:
                        case 259:
                        case 260:
                            break;
                        default:
                            continue;
                    }
                }
                if (i5 != -1) {
                    int iS1 = s1(i6);
                    int iS2 = s1(i5);
                    if (iS1 != 1 && iS2 == 1) {
                    }
                }
                bArrK3 = K1(byteBufferI6);
                i5 = i6;
            } catch (IOException | BufferUnderflowException e2) {
                throw new SecurityException(c.a.a.a.a.o(45, "Failed to parse signature record #", i4), e2);
            }
        }
        if (i5 == -1) {
            if (i4 == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        if (i5 == 513 || i5 == 514) {
            str = "EC";
        } else if (i5 != 769) {
            switch (i5) {
                case 257:
                case 258:
                case 259:
                case 260:
                    str = "RSA";
                    break;
                default:
                    String strValueOf = String.valueOf(Long.toHexString(i5));
                    throw new IllegalArgumentException(strValueOf.length() != 0 ? "Unknown signature algorithm: 0x".concat(strValueOf) : new String("Unknown signature algorithm: 0x"));
            }
        } else {
            str = "DSA";
        }
        try {
            if (i5 == 513) {
                str2 = "SHA256withECDSA";
            } else if (i5 == 514) {
                str2 = "SHA512withECDSA";
            } else if (i5 != 769) {
                switch (i5) {
                    case 257:
                        pSSParameterSpec = new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1);
                        str4 = "SHA256withRSA/PSS";
                        pairCreate = Pair.create(str4, pSSParameterSpec);
                        str3 = (String) pairCreate.first;
                        algorithmParameterSpec = (AlgorithmParameterSpec) pairCreate.second;
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArrK1));
                        signature = Signature.getInstance(str3);
                        signature.initVerify(publicKeyGeneratePublic);
                        if (algorithmParameterSpec != null) {
                            signature.setParameter(algorithmParameterSpec);
                        }
                        signature.update(byteBufferI4);
                        if (!signature.verify(bArrK3)) {
                            throw new SecurityException(String.valueOf(str3).concat(" signature did not verify"));
                        }
                        byteBufferI4.clear();
                        byteBufferI1 = I1(byteBufferI4);
                        arrayList = new ArrayList();
                        i = 0;
                        while (byteBufferI1.hasRemaining()) {
                            i++;
                            try {
                                byteBufferI3 = I1(byteBufferI1);
                                if (byteBufferI3.remaining() < 8) {
                                    throw new IOException("Record too short");
                                }
                                i3 = byteBufferI3.getInt();
                                arrayList.add(Integer.valueOf(i3));
                                if (i3 == i5) {
                                    bArrK2 = K1(byteBufferI3);
                                }
                            } catch (IOException | BufferUnderflowException e3) {
                                throw new IOException(c.a.a.a.a.o(42, "Failed to parse digest record #", i), e3);
                            }
                        }
                        if (!arrayList3.equals(arrayList)) {
                            throw new SecurityException("Signature algorithms don't match between digests and signatures records");
                        }
                        int iS3 = s1(i5);
                        bArrPut = map.put(Integer.valueOf(iS3), bArrK2);
                        if (bArrPut == null && !MessageDigest.isEqual(bArrPut, bArrK2)) {
                            throw new SecurityException(z1(iS3).concat(" contents digest does not match the digest specified by a preceding signer"));
                        }
                        byteBufferI2 = I1(byteBufferI4);
                        arrayList2 = new ArrayList();
                        i2 = 0;
                        while (byteBufferI2.hasRemaining()) {
                            i2++;
                            byte[] bArrK4 = K1(byteBufferI2);
                            try {
                                arrayList2.add(new ab2((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrK4)), bArrK4));
                            } catch (CertificateException e4) {
                                throw new SecurityException(c.a.a.a.a.o(41, "Failed to decode certificate #", i2), e4);
                            }
                        }
                        if (arrayList2.isEmpty()) {
                            throw new SecurityException("No certificates listed");
                        }
                        if (Arrays.equals(bArrK1, ((X509Certificate) arrayList2.get(0)).getPublicKey().getEncoded())) {
                            return (X509Certificate[]) arrayList2.toArray(new X509Certificate[arrayList2.size()]);
                        }
                        throw new SecurityException("Public key mismatch between certificate and signature record");
                    case 258:
                        pSSParameterSpec = new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1);
                        str4 = "SHA512withRSA/PSS";
                        pairCreate = Pair.create(str4, pSSParameterSpec);
                        str3 = (String) pairCreate.first;
                        algorithmParameterSpec = (AlgorithmParameterSpec) pairCreate.second;
                        PublicKey publicKeyGeneratePublic2 = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArrK1));
                        signature = Signature.getInstance(str3);
                        signature.initVerify(publicKeyGeneratePublic2);
                        if (algorithmParameterSpec != null) {
                            signature.setParameter(algorithmParameterSpec);
                        }
                        signature.update(byteBufferI4);
                        if (!signature.verify(bArrK3)) {
                            throw new SecurityException(String.valueOf(str3).concat(" signature did not verify"));
                        }
                        byteBufferI4.clear();
                        byteBufferI1 = I1(byteBufferI4);
                        arrayList = new ArrayList();
                        i = 0;
                        while (byteBufferI1.hasRemaining()) {
                            i++;
                            byteBufferI3 = I1(byteBufferI1);
                            if (byteBufferI3.remaining() < 8) {
                                throw new IOException("Record too short");
                            }
                            i3 = byteBufferI3.getInt();
                            arrayList.add(Integer.valueOf(i3));
                            if (i3 == i5) {
                                bArrK2 = K1(byteBufferI3);
                            }
                        }
                        if (!arrayList3.equals(arrayList)) {
                            throw new SecurityException("Signature algorithms don't match between digests and signatures records");
                        }
                        int iS4 = s1(i5);
                        bArrPut = map.put(Integer.valueOf(iS4), bArrK2);
                        if (bArrPut == null) {
                            break;
                        }
                        byteBufferI2 = I1(byteBufferI4);
                        arrayList2 = new ArrayList();
                        i2 = 0;
                        while (byteBufferI2.hasRemaining()) {
                            i2++;
                            byte[] bArrK5 = K1(byteBufferI2);
                            arrayList2.add(new ab2((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrK5)), bArrK5));
                        }
                        if (arrayList2.isEmpty()) {
                            throw new SecurityException("No certificates listed");
                        }
                        if (Arrays.equals(bArrK1, ((X509Certificate) arrayList2.get(0)).getPublicKey().getEncoded())) {
                            return (X509Certificate[]) arrayList2.toArray(new X509Certificate[arrayList2.size()]);
                        }
                        throw new SecurityException("Public key mismatch between certificate and signature record");
                    case 259:
                        str2 = "SHA256withRSA";
                        break;
                    case 260:
                        str2 = "SHA512withRSA";
                        break;
                    default:
                        String strValueOf2 = String.valueOf(Long.toHexString(i5));
                        throw new IllegalArgumentException(strValueOf2.length() != 0 ? "Unknown signature algorithm: 0x".concat(strValueOf2) : new String("Unknown signature algorithm: 0x"));
                }
            } else {
                str2 = "SHA256withDSA";
            }
            PublicKey publicKeyGeneratePublic3 = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArrK1));
            signature = Signature.getInstance(str3);
            signature.initVerify(publicKeyGeneratePublic3);
            if (algorithmParameterSpec != null) {
                signature.setParameter(algorithmParameterSpec);
            }
            signature.update(byteBufferI4);
            if (!signature.verify(bArrK3)) {
                throw new SecurityException(String.valueOf(str3).concat(" signature did not verify"));
            }
            byteBufferI4.clear();
            byteBufferI1 = I1(byteBufferI4);
            arrayList = new ArrayList();
            i = 0;
            while (byteBufferI1.hasRemaining()) {
                i++;
                byteBufferI3 = I1(byteBufferI1);
                if (byteBufferI3.remaining() < 8) {
                    throw new IOException("Record too short");
                }
                i3 = byteBufferI3.getInt();
                arrayList.add(Integer.valueOf(i3));
                if (i3 == i5) {
                    bArrK2 = K1(byteBufferI3);
                }
            }
            if (!arrayList3.equals(arrayList)) {
                throw new SecurityException("Signature algorithms don't match between digests and signatures records");
            }
            int iS5 = s1(i5);
            bArrPut = map.put(Integer.valueOf(iS5), bArrK2);
            if (bArrPut == null) {
            }
            byteBufferI2 = I1(byteBufferI4);
            arrayList2 = new ArrayList();
            i2 = 0;
            while (byteBufferI2.hasRemaining()) {
                i2++;
                byte[] bArrK6 = K1(byteBufferI2);
                arrayList2.add(new ab2((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrK6)), bArrK6));
            }
            if (arrayList2.isEmpty()) {
                throw new SecurityException("No certificates listed");
            }
            if (Arrays.equals(bArrK1, ((X509Certificate) arrayList2.get(0)).getPublicKey().getEncoded())) {
                return (X509Certificate[]) arrayList2.toArray(new X509Certificate[arrayList2.size()]);
            }
            throw new SecurityException("Public key mismatch between certificate and signature record");
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException | InvalidKeySpecException e5) {
            throw new SecurityException(c.a.a.a.a.g(new StringBuilder(String.valueOf(str3).length() + 27), "Failed to verify ", str3, " signature"), e5);
        }
        pairCreate = Pair.create(str2, null);
        str3 = (String) pairCreate.first;
        algorithmParameterSpec = (AlgorithmParameterSpec) pairCreate.second;
    }

    public static void X(ECPoint eCPoint, EllipticCurve ellipticCurve) throws GeneralSecurityException {
        BigInteger bigIntegerV0 = v0(ellipticCurve);
        BigInteger affineX = eCPoint.getAffineX();
        BigInteger affineY = eCPoint.getAffineY();
        if (affineX == null || affineY == null) {
            throw new GeneralSecurityException("point is at infinity");
        }
        if (affineX.signum() == -1 || affineX.compareTo(bigIntegerV0) >= 0) {
            throw new GeneralSecurityException("x is out of range");
        }
        if (affineY.signum() == -1 || affineY.compareTo(bigIntegerV0) >= 0) {
            throw new GeneralSecurityException("y is out of range");
        }
        if (!affineY.multiply(affineY).mod(bigIntegerV0).equals(affineX.multiply(affineX).add(ellipticCurve.getA()).multiply(affineX).add(ellipticCurve.getB()).mod(bigIntegerV0))) {
            throw new GeneralSecurityException("Point is not on curve");
        }
    }

    public static int X0(int i) {
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static void Y(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static int Y0(int i, int i2, @NullableDecl String str) {
        String strF1;
        if (i >= 0 && i < i2) {
            return i;
        }
        if (i < 0) {
            strF1 = f1("%s (%s) must not be negative", "index", Integer.valueOf(i));
        } else {
            if (i2 < 0) {
                throw new IllegalArgumentException(c.a.a.a.a.o(26, "negative size: ", i2));
            }
            strF1 = f1("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IndexOutOfBoundsException(strF1);
    }

    public static void Z(boolean z, @NullableDecl Object obj) {
        if (!z) {
            throw new IllegalArgumentException((String) obj);
        }
    }

    public static int Z0(dz1 dz1Var) throws GeneralSecurityException {
        int iOrdinal = dz1Var.ordinal();
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return 3;
                }
                String strValueOf = String.valueOf(dz1Var);
                throw new GeneralSecurityException(c.a.a.a.a.f(new StringBuilder(strValueOf.length() + 22), "unknown point format: ", strValueOf));
            }
        }
        return i;
    }

    public static <TResult> TResult a(c.d.b.a.g.f<TResult> fVar, long j, TimeUnit timeUnit) throws TimeoutException {
        boolean z;
        b.v.c.g("Must not be called on the main application thread");
        b.v.c.h(fVar, "Task must not be null");
        b.v.c.h(timeUnit, "TimeUnit must not be null");
        c.d.b.a.g.t tVar = (c.d.b.a.g.t) fVar;
        synchronized (tVar.f9897a) {
            z = tVar.f9899c;
        }
        if (z) {
            return (TResult) z(fVar);
        }
        c.d.b.a.g.h hVar = new c.d.b.a.g.h(null);
        Executor executor = c.d.b.a.g.g.f9873a;
        c.d.b.a.g.q<TResult> qVar = tVar.f9898b;
        int i = c.d.b.a.g.u.f9902a;
        qVar.b(new c.d.b.a.g.o(executor, hVar));
        tVar.g();
        tVar.f9898b.b(new c.d.b.a.g.n(executor, hVar));
        tVar.g();
        tVar.f9898b.b(new c.d.b.a.g.l(executor, hVar));
        tVar.g();
        if (hVar.f9874a.await(j, timeUnit)) {
            return (TResult) z(fVar);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static boolean a0() {
        try {
            Class.forName("android.app.Application", false, null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static int a1(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public static int b(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }

    public static /* synthetic */ boolean b0(byte b2) {
        return b2 >= 0;
    }

    public static int b1(byte[] bArr, int i, c.d.b.a.e.d.s3 s3Var) throws c.d.b.a.e.d.e5 {
        int iN = n(bArr, i, s3Var);
        int i2 = s3Var.f9162a;
        if (i2 < 0) {
            throw c.d.b.a.e.d.e5.b();
        }
        if (i2 == 0) {
            s3Var.f9164c = "";
            return iN;
        }
        s3Var.f9164c = c.d.b.a.e.d.m7.f9066a.c(bArr, iN, i2);
        return iN + i2;
    }

    public static int c(int i, byte[] bArr, int i2, int i3, c.d.b.a.e.d.s3 s3Var) throws c.d.b.a.e.d.e5 {
        if ((i >>> 3) == 0) {
            throw c.d.b.a.e.d.e5.c();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return o0(bArr, i2, s3Var);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return n(bArr, i2, s3Var) + s3Var.f9162a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw c.d.b.a.e.d.e5.c();
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = n(bArr, i2, s3Var);
            i6 = s3Var.f9162a;
            if (i6 == i5) {
                break;
            }
            i2 = c(i6, bArr, i2, i3, s3Var);
        }
        if (i2 > i3 || i6 != i5) {
            throw c.d.b.a.e.d.e5.d();
        }
        return i2;
    }

    public static boolean c0(nc2 nc2Var) {
        int iOrdinal = nc2Var.ordinal();
        return iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4;
    }

    public static final sj1 c1(final hj1 hj1Var, dt1 dt1Var, Object obj, tj1 tj1Var) {
        return M0(new Callable(hj1Var) { // from class: c.d.b.a.e.a.mj1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final hj1 f6072a;

            {
                this.f6072a = hj1Var;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                this.f6072a.zza();
                return null;
            }
        }, dt1Var, obj, tj1Var);
    }

    public static int d(int i, byte[] bArr, int i2, int i3, c.d.b.a.e.d.b5<?> b5Var, c.d.b.a.e.d.s3 s3Var) {
        c.d.b.a.e.d.x4 x4Var = (c.d.b.a.e.d.x4) b5Var;
        int iN = n(bArr, i2, s3Var);
        while (true) {
            x4Var.k(s3Var.f9162a);
            if (iN >= i3) {
                break;
            }
            int iN2 = n(bArr, iN, s3Var);
            if (i != s3Var.f9162a) {
                break;
            }
            iN = n(bArr, iN2, s3Var);
        }
        return iN;
    }

    public static boolean d0(@NullableDecl Object obj, @NullableDecl Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static File d1(File file, boolean z) {
        if (z && file.exists() && !file.isDirectory()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static int e(int i, byte[] bArr, int i2, int i3, c.d.b.a.e.d.e7 e7Var, c.d.b.a.e.d.s3 s3Var) throws c.d.b.a.e.d.e5 {
        if ((i >>> 3) == 0) {
            throw c.d.b.a.e.d.e5.c();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iO0 = o0(bArr, i2, s3Var);
            e7Var.a(i, Long.valueOf(s3Var.f9163b));
            return iO0;
        }
        if (i4 == 1) {
            e7Var.a(i, Long.valueOf(G0(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iN = n(bArr, i2, s3Var);
            int i5 = s3Var.f9162a;
            if (i5 < 0) {
                throw c.d.b.a.e.d.e5.b();
            }
            if (i5 > bArr.length - iN) {
                throw c.d.b.a.e.d.e5.a();
            }
            e7Var.a(i, i5 == 0 ? c.d.b.a.e.d.t3.f9176c : c.d.b.a.e.d.t3.m(bArr, iN, i5));
            return iN + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw c.d.b.a.e.d.e5.c();
            }
            e7Var.a(i, Integer.valueOf(l(bArr, i2)));
            return i2 + 4;
        }
        c.d.b.a.e.d.e7 e7VarC = c.d.b.a.e.d.e7.c();
        int i6 = (i & (-8)) | 4;
        int i7 = 0;
        while (i2 < i3) {
            int iN2 = n(bArr, i2, s3Var);
            int i8 = s3Var.f9162a;
            i7 = i8;
            if (i8 == i6) {
                i2 = iN2;
                break;
            }
            int iE = e(i7, bArr, iN2, i3, e7VarC, s3Var);
            i7 = i8;
            i2 = iE;
        }
        if (i2 > i3 || i7 != i6) {
            throw c.d.b.a.e.d.e5.d();
        }
        e7Var.a(i, e7VarC);
        return i2;
    }

    public static boolean e0(String str) {
        return "audio".equals(P0(str));
    }

    public static final String e1(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt)) {
                sb.append("_");
            }
            sb.append(Character.toLowerCase(cCharAt));
        }
        return sb.toString();
    }

    public static int f(int i, byte[] bArr, int i2, c.d.b.a.e.d.s3 s3Var) {
        int i3;
        int i4;
        int i5 = i & 127;
        int i6 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 < 0) {
            int i7 = i5 | ((b2 & 127) << 7);
            int i8 = i6 + 1;
            byte b3 = bArr[i6];
            if (b3 >= 0) {
                i3 = b3 << 14;
            } else {
                i5 = i7 | ((b3 & 127) << 14);
                i6 = i8 + 1;
                byte b4 = bArr[i8];
                if (b4 >= 0) {
                    i4 = b4 << 21;
                } else {
                    i7 = i5 | ((b4 & 127) << 21);
                    i8 = i6 + 1;
                    byte b5 = bArr[i6];
                    if (b5 >= 0) {
                        i3 = b5 << 28;
                    } else {
                        int i9 = i7 | ((b5 & 127) << 28);
                        while (true) {
                            int i10 = i8 + 1;
                            if (bArr[i8] >= 0) {
                                s3Var.f9162a = i9;
                                return i10;
                            }
                            i8 = i10;
                        }
                    }
                }
            }
            s3Var.f9162a = i7 | i3;
            return i8;
        }
        i4 = b2 << 7;
        s3Var.f9162a = i5 | i4;
        return i6;
    }

    public static byte[] f0(byte[] bArr) {
        if (bArr.length != 16) {
            throw new IllegalArgumentException("value must be a block.");
        }
        byte[] bArr2 = new byte[16];
        for (int i = 0; i < 16; i++) {
            byte b2 = bArr[i];
            byte b3 = (byte) ((b2 + b2) & 254);
            bArr2[i] = b3;
            if (i < 15) {
                bArr2[i] = (byte) (((bArr[i + 1] >> 7) & 1) | b3);
            }
        }
        bArr2[15] = (byte) (((byte) ((bArr[0] >> 7) & 135)) ^ bArr2[15]);
        return bArr2;
    }

    public static String f1(@NullableDecl String str, @NullableDecl Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String string;
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i2 >= length) {
                break;
            }
            Object obj = objArr[i2];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e2) {
                    String name = obj.getClass().getName();
                    String hexString = Integer.toHexString(System.identityHashCode(obj));
                    StringBuilder sb = new StringBuilder(name.length() + 1 + String.valueOf(hexString).length());
                    sb.append(name);
                    sb.append('@');
                    sb.append(hexString);
                    String string2 = sb.toString();
                    Logger logger = Logger.getLogger("com.google.common.base.Strings");
                    Level level = Level.WARNING;
                    String strValueOf = String.valueOf(string2);
                    logger.logp(level, "com.google.common.base.Strings", "lenientToString", strValueOf.length() != 0 ? "Exception during lenientFormat for ".concat(strValueOf) : new String("Exception during lenientFormat for "), (Throwable) e2);
                    String name2 = e2.getClass().getName();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(string2).length() + 9 + name2.length());
                    c.a.a.a.a.k(sb2, "<", string2, " threw ", name2);
                    sb2.append(">");
                    string = sb2.toString();
                }
            }
            objArr[i2] = string;
            i2++;
        }
        StringBuilder sb3 = new StringBuilder((length * 16) + str.length());
        int i3 = 0;
        while (true) {
            length2 = objArr.length;
            if (i >= length2 || (iIndexOf = str.indexOf("%s", i3)) == -1) {
                break;
            }
            sb3.append((CharSequence) str, i3, iIndexOf);
            sb3.append(objArr[i]);
            i3 = iIndexOf + 2;
            i++;
        }
        sb3.append((CharSequence) str, i3, str.length());
        if (i < length2) {
            sb3.append(" [");
            sb3.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb3.append(", ");
                sb3.append(objArr[i4]);
            }
            sb3.append(']');
        }
        return sb3.toString();
    }

    public static int g(c.d.b.a.e.d.s6<?> s6Var, int i, byte[] bArr, int i2, int i3, c.d.b.a.e.d.b5<?> b5Var, c.d.b.a.e.d.s3 s3Var) throws c.d.b.a.e.d.e5 {
        int i4 = i(s6Var, bArr, i2, i3, s3Var);
        while (true) {
            b5Var.add(s3Var.f9164c);
            if (i4 >= i3) {
                break;
            }
            int iN = n(bArr, i4, s3Var);
            if (i != s3Var.f9162a) {
                break;
            }
            i4 = i(s6Var, bArr, iN, i3, s3Var);
        }
        return i4;
    }

    public static byte[] g0(byte[]... bArr) throws GeneralSecurityException {
        int i = 0;
        for (byte[] bArr2 : bArr) {
            int length = bArr2.length;
            if (i > Integer.MAX_VALUE - length) {
                throw new GeneralSecurityException("exceeded size limit");
            }
            i += length;
        }
        byte[] bArr3 = new byte[i];
        int i2 = 0;
        for (byte[] bArr4 : bArr) {
            int length2 = bArr4.length;
            System.arraycopy(bArr4, 0, bArr3, i2, length2);
            i2 += length2;
        }
        return bArr3;
    }

    public static ECParameterSpec g1(int i) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i2 = i - 1;
        if (i2 == 0) {
            str = "115792089210356248762697446949407573530086143415290314195533631308867097853951";
            str2 = "115792089210356248762697446949407573529996955224135760342422259061068512044369";
            str3 = "5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b";
            str4 = "6b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296";
            str5 = "4fe342e2fe1a7f9b8ee7eb4a7c0f9e162bce33576b315ececbb6406837bf51f5";
        } else if (i2 != 1) {
            str = "6864797660130609714981900799081393217269435300143305409394463459185543183397656052122559640661454554977296311391480858037121987999716643812574028291115057151";
            str2 = "6864797660130609714981900799081393217269435300143305409394463459185543183397655394245057746333217197532963996371363321113864768612440380340372808892707005449";
            str3 = "051953eb9618e1c9a1f929a21a0b68540eea2da725b99b315f3b8b489918ef109e156193951ec7e937b1652c0bd3bb1bf073573df883d2c34f1ef451fd46b503f00";
            str4 = "c6858e06b70404e9cd9e3ecb662395b4429c648139053fb521f828af606b4d3dbaa14b5e77efe75928fe1dc127a2ffa8de3348b3c1856a429bf97e7e31c2e5bd66";
            str5 = "11839296a789a3bc0045c8a5fb42c7d1bd998f54449579b446817afbd17273e662c97ee72995ef42640c550b9013fad0761353c7086a272c24088be94769fd16650";
        } else {
            str = "39402006196394479212279040100143613805079739270465446667948293404245721771496870329047266088258938001861606973112319";
            str2 = "39402006196394479212279040100143613805079739270465446667946905279627659399113263569398956308152294913554433653942643";
            str3 = "b3312fa7e23ee7e4988e056be3f82d19181d9c6efe8141120314088f5013875ac656398d8a2ed19d2a85c8edd3ec2aef";
            str4 = "aa87ca22be8b05378eb1c71ef320ad746e1d3b628ba79b9859f741e082542a385502f25dbf55296c3a545e3872760ab7";
            str5 = "3617de4a96262c6f5d9e98bf9292dc29f8f41dbd289a147ce9da3113b5f0b8c00a60b1ce1d7e819d7a431d7c90ea0e5f";
        }
        return u1(str, str2, str3, str4, str5);
    }

    public static int h(c.d.b.a.e.d.s6 s6Var, byte[] bArr, int i, int i2, int i3, c.d.b.a.e.d.s3 s3Var) {
        c.d.b.a.e.d.g6 g6Var = (c.d.b.a.e.d.g6) s6Var;
        Object objA = g6Var.k.a(g6Var.f8982e);
        int iL = g6Var.l(objA, bArr, i, i2, i3, s3Var);
        g6Var.d(objA);
        s3Var.f9164c = objA;
        return iL;
    }

    public static Object[] h0(Object[] objArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            r0(objArr[i2], i2);
        }
        return objArr;
    }

    public static void h1(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    public static int i(c.d.b.a.e.d.s6 s6Var, byte[] bArr, int i, int i2, c.d.b.a.e.d.s3 s3Var) throws c.d.b.a.e.d.e5 {
        int iF = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iF = f(i3, bArr, iF, s3Var);
            i3 = s3Var.f9162a;
        }
        int i4 = iF;
        if (i3 < 0 || i3 > i2 - i4) {
            throw c.d.b.a.e.d.e5.a();
        }
        Object objZza = s6Var.zza();
        int i5 = i3 + i4;
        s6Var.h(objZza, bArr, i4, i5, s3Var);
        s6Var.d(objZza);
        s3Var.f9164c = objZza;
        return i5;
    }

    public static X509Certificate[][] i0(String str) {
        Pair<ByteBuffer, Long> pairN1;
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
        try {
            int i = 0;
            if (randomAccessFile.length() < 22) {
                pairN1 = null;
            } else {
                pairN1 = n1(randomAccessFile, 0);
                if (pairN1 == null) {
                    pairN1 = n1(randomAccessFile, 65535);
                }
            }
            if (pairN1 == null) {
                long length = randomAccessFile.length();
                StringBuilder sb = new StringBuilder(102);
                sb.append("Not an APK file: ZIP End of Central Directory record not found in file with ");
                sb.append(length);
                sb.append(" bytes");
                throw new z92(sb.toString());
            }
            ByteBuffer byteBuffer = (ByteBuffer) pairN1.first;
            long jLongValue = ((Long) pairN1.second).longValue();
            long j = (-20) + jLongValue;
            if (j >= 0) {
                randomAccessFile.seek(j);
                if (randomAccessFile.readInt() == 1347094023) {
                    throw new z92("ZIP64 APK not supported");
                }
            }
            x1(byteBuffer);
            long j2 = ((long) byteBuffer.getInt(byteBuffer.position() + 16)) & 4294967295L;
            if (j2 >= jLongValue) {
                StringBuilder sb2 = new StringBuilder(122);
                sb2.append("ZIP Central Directory offset out of range: ");
                sb2.append(j2);
                sb2.append(". ZIP End of Central Directory offset: ");
                sb2.append(jLongValue);
                throw new z92(sb2.toString());
            }
            x1(byteBuffer);
            if ((((long) byteBuffer.getInt(byteBuffer.position() + 12)) & 4294967295L) + j2 != jLongValue) {
                throw new z92("ZIP Central Directory is not immediately followed by End of Central Directory");
            }
            if (j2 < 32) {
                StringBuilder sb3 = new StringBuilder(87);
                sb3.append("APK too small for APK Signing Block. ZIP Central Directory offset: ");
                sb3.append(j2);
                throw new z92(sb3.toString());
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            byteBufferAllocate.order(byteOrder);
            randomAccessFile.seek(j2 - ((long) byteBufferAllocate.capacity()));
            randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
            if (byteBufferAllocate.getLong(8) != 2334950737559900225L || byteBufferAllocate.getLong(16) != 3617552046287187010L) {
                throw new z92("No APK Signing Block before ZIP Central Directory");
            }
            long j3 = byteBufferAllocate.getLong(0);
            if (j3 < byteBufferAllocate.capacity() || j3 > 2147483639) {
                StringBuilder sb4 = new StringBuilder(57);
                sb4.append("APK Signing Block size out of range: ");
                sb4.append(j3);
                throw new z92(sb4.toString());
            }
            int i2 = (int) (8 + j3);
            long j4 = j2 - ((long) i2);
            if (j4 < 0) {
                StringBuilder sb5 = new StringBuilder(59);
                sb5.append("APK Signing Block offset out of range: ");
                sb5.append(j4);
                throw new z92(sb5.toString());
            }
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i2);
            byteBufferAllocate2.order(byteOrder);
            randomAccessFile.seek(j4);
            randomAccessFile.readFully(byteBufferAllocate2.array(), byteBufferAllocate2.arrayOffset(), byteBufferAllocate2.capacity());
            long j5 = byteBufferAllocate2.getLong(0);
            if (j5 != j3) {
                StringBuilder sb6 = new StringBuilder(103);
                sb6.append("APK Signing Block sizes in header and footer do not match: ");
                sb6.append(j5);
                sb6.append(" vs ");
                sb6.append(j3);
                throw new z92(sb6.toString());
            }
            Pair pairCreate = Pair.create(byteBufferAllocate2, Long.valueOf(j4));
            ByteBuffer byteBuffer2 = (ByteBuffer) pairCreate.first;
            long jLongValue2 = ((Long) pairCreate.second).longValue();
            if (byteBuffer2.order() != byteOrder) {
                throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
            }
            int iCapacity = byteBuffer2.capacity() - 24;
            if (iCapacity < 8) {
                StringBuilder sb7 = new StringBuilder(38);
                sb7.append("end < start: ");
                sb7.append(iCapacity);
                sb7.append(" < ");
                sb7.append(8);
                throw new IllegalArgumentException(sb7.toString());
            }
            int iCapacity2 = byteBuffer2.capacity();
            if (iCapacity > byteBuffer2.capacity()) {
                StringBuilder sb8 = new StringBuilder(41);
                sb8.append("end > capacity: ");
                sb8.append(iCapacity);
                sb8.append(" > ");
                sb8.append(iCapacity2);
                throw new IllegalArgumentException(sb8.toString());
            }
            int iLimit = byteBuffer2.limit();
            int iPosition = byteBuffer2.position();
            try {
                byteBuffer2.position(0);
                byteBuffer2.limit(iCapacity);
                byteBuffer2.position(8);
                ByteBuffer byteBufferSlice = byteBuffer2.slice();
                byteBufferSlice.order(byteBuffer2.order());
                byteBuffer2.position(0);
                byteBuffer2.limit(iLimit);
                byteBuffer2.position(iPosition);
                while (byteBufferSlice.hasRemaining()) {
                    i++;
                    if (byteBufferSlice.remaining() < 8) {
                        StringBuilder sb9 = new StringBuilder(70);
                        sb9.append("Insufficient data to read size of APK Signing Block entry #");
                        sb9.append(i);
                        throw new z92(sb9.toString());
                    }
                    long j6 = byteBufferSlice.getLong();
                    if (j6 < 4 || j6 > 2147483647L) {
                        StringBuilder sb10 = new StringBuilder(76);
                        sb10.append("APK Signing Block entry #");
                        sb10.append(i);
                        sb10.append(" size out of range: ");
                        sb10.append(j6);
                        throw new z92(sb10.toString());
                    }
                    int i3 = (int) j6;
                    int iPosition2 = byteBufferSlice.position() + i3;
                    if (i3 > byteBufferSlice.remaining()) {
                        int iRemaining = byteBufferSlice.remaining();
                        StringBuilder sb11 = new StringBuilder(91);
                        sb11.append("APK Signing Block entry #");
                        sb11.append(i);
                        sb11.append(" size out of range: ");
                        sb11.append(i3);
                        sb11.append(", available: ");
                        sb11.append(iRemaining);
                        throw new z92(sb11.toString());
                    }
                    if (byteBufferSlice.getInt() == 1896449818) {
                        X509Certificate[][] x509CertificateArrF0 = F0(randomAccessFile.getChannel(), new ap1(G1(byteBufferSlice, i3 - 4), jLongValue2, j2, jLongValue, byteBuffer));
                        randomAccessFile.close();
                        try {
                            randomAccessFile.close();
                        } catch (IOException unused) {
                        }
                        return x509CertificateArrF0;
                    }
                    byteBufferSlice.position(iPosition2);
                }
                throw new z92("No APK Signature Scheme v2 block in APK Signing Block");
            } catch (Throwable th) {
                byteBuffer2.position(0);
                byteBuffer2.limit(iLimit);
                byteBuffer2.position(iPosition);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                randomAccessFile.close();
            } catch (IOException unused2) {
            }
            throw th2;
        }
    }

    public static void i1(byte[] bArr, long j, int i) {
        int i2 = 0;
        while (i2 < 4) {
            bArr[i + i2] = (byte) (255 & j);
            i2++;
            j >>= 8;
        }
    }

    public static int j(String str) {
        byte[] bytes;
        try {
            bytes = str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            bytes = str.getBytes();
        }
        int length = bytes.length;
        int i = 0;
        int i2 = (length & (-4)) + 0;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4 += 4) {
            int i5 = ((bytes[i4] & 255) | ((bytes[i4 + 1] & 255) << 8) | ((bytes[i4 + 2] & 255) << 16) | (bytes[i4 + 3] << 24)) * (-862048943);
            int i6 = i3 ^ (((i5 << 15) | (i5 >>> 17)) * 461845907);
            i3 = (((i6 >>> 19) | (i6 << 13)) * 5) - 430675100;
        }
        int i7 = length & 3;
        if (i7 == 1) {
            int i8 = ((bytes[i2] & 255) | i) * (-862048943);
            i3 ^= ((i8 >>> 17) | (i8 << 15)) * 461845907;
        } else {
            if (i7 != 2) {
                i = i7 == 3 ? (bytes[i2 + 2] & 255) << 16 : 0;
            }
            i |= (bytes[i2 + 1] & 255) << 8;
            int i9 = ((bytes[i2] & 255) | i) * (-862048943);
            i3 ^= ((i9 >>> 17) | (i9 << 15)) * 461845907;
        }
        int i10 = i3 ^ length;
        int i11 = (i10 ^ (i10 >>> 16)) * (-2048144789);
        int i12 = (i11 ^ (i11 >>> 13)) * (-1028477387);
        return i12 ^ (i12 >>> 16);
    }

    public static final String j0(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt)) {
                sb.append("_");
            }
            sb.append(Character.toLowerCase(cCharAt));
        }
        return sb.toString();
    }

    public static final byte[] j1(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        if (length == bArr2.length) {
            return D0(bArr, 0, bArr2, 0, length);
        }
        throw new IllegalArgumentException("The lengths of x and y should match.");
    }

    public static int k(Set<?> set) {
        Iterator<?> it = set.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    public static boolean k0(byte b2) {
        return b2 >= 0;
    }

    public static int k1(int i, int i2, @NullableDecl String str) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(A1(i, i2, "index"));
        }
        return i;
    }

    public static int l(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public static boolean l0(@NullableDecl Object obj, @NullableDecl Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int l1(byte[] bArr, int i, c.d.b.a.e.d.s3 s3Var) throws c.d.b.a.e.d.e5 {
        int iN = n(bArr, i, s3Var);
        int i2 = s3Var.f9162a;
        if (i2 < 0) {
            throw c.d.b.a.e.d.e5.b();
        }
        if (i2 > bArr.length - iN) {
            throw c.d.b.a.e.d.e5.a();
        }
        if (i2 == 0) {
            s3Var.f9164c = c.d.b.a.e.d.t3.f9176c;
            return iN;
        }
        s3Var.f9164c = c.d.b.a.e.d.t3.m(bArr, iN, i2);
        return iN + i2;
    }

    public static int m(byte[] bArr, int i, k32 k32Var) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return n0(b2, bArr, i2, k32Var);
        }
        k32Var.f5540a = b2;
        return i2;
    }

    public static int m0(int i, String str) {
        if (i >= 0) {
            return i;
        }
        StringBuilder sb = new StringBuilder(str.length() + 40);
        sb.append(str);
        sb.append(" cannot be negative but was: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    public static long m1(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    public static int n(byte[] bArr, int i, c.d.b.a.e.d.s3 s3Var) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return f(b2, bArr, i2, s3Var);
        }
        s3Var.f9162a = b2;
        return i2;
    }

    public static int n0(int i, byte[] bArr, int i2, k32 k32Var) {
        int i3;
        int i4;
        int i5 = i & 127;
        int i6 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 < 0) {
            int i7 = i5 | ((b2 & 127) << 7);
            int i8 = i6 + 1;
            byte b3 = bArr[i6];
            if (b3 >= 0) {
                i3 = b3 << 14;
            } else {
                i5 = i7 | ((b3 & 127) << 14);
                i6 = i8 + 1;
                byte b4 = bArr[i8];
                if (b4 >= 0) {
                    i4 = b4 << 21;
                } else {
                    i7 = i5 | ((b4 & 127) << 21);
                    i8 = i6 + 1;
                    byte b5 = bArr[i6];
                    if (b5 >= 0) {
                        i3 = b5 << 28;
                    } else {
                        int i9 = i7 | ((b5 & 127) << 28);
                        while (true) {
                            int i10 = i8 + 1;
                            if (bArr[i8] >= 0) {
                                k32Var.f5540a = i9;
                                return i10;
                            }
                            i8 = i10;
                        }
                    }
                }
            }
            k32Var.f5540a = i7 | i3;
            return i8;
        }
        i4 = b2 << 7;
        k32Var.f5540a = i5 | i4;
        return i6;
    }

    public static Pair<ByteBuffer, Long> n1(RandomAccessFile randomAccessFile, int i) throws IOException {
        int i2;
        long length = randomAccessFile.length();
        if (length < 22) {
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(((int) Math.min(i, (-22) + length)) + 22);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        long jCapacity = length - ((long) byteBufferAllocate.capacity());
        randomAccessFile.seek(jCapacity);
        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
        x1(byteBufferAllocate);
        int iCapacity = byteBufferAllocate.capacity();
        if (iCapacity >= 22) {
            int i3 = iCapacity - 22;
            int iMin = Math.min(i3, 65535);
            int i4 = 0;
            while (true) {
                if (i4 >= iMin) {
                    i2 = -1;
                    break;
                }
                i2 = i3 - i4;
                if (byteBufferAllocate.getInt(i2) == 101010256 && ((char) byteBufferAllocate.getShort(i2 + 20)) == i4) {
                    break;
                }
                i4++;
            }
        } else {
            i2 = -1;
            break;
        }
        if (i2 == -1) {
            return null;
        }
        byteBufferAllocate.position(i2);
        ByteBuffer byteBufferSlice = byteBufferAllocate.slice();
        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
        return Pair.create(byteBufferSlice, Long.valueOf(jCapacity + ((long) i2)));
    }

    public static int o(byte[] bArr, int i, c.d.b.a.e.d.b5<?> b5Var, c.d.b.a.e.d.s3 s3Var) throws c.d.b.a.e.d.e5 {
        c.d.b.a.e.d.x4 x4Var = (c.d.b.a.e.d.x4) b5Var;
        int iN = n(bArr, i, s3Var);
        int i2 = s3Var.f9162a + iN;
        while (iN < i2) {
            iN = n(bArr, iN, s3Var);
            x4Var.k(s3Var.f9162a);
        }
        if (iN == i2) {
            return iN;
        }
        throw c.d.b.a.e.d.e5.a();
    }

    public static int o0(byte[] bArr, int i, c.d.b.a.e.d.s3 s3Var) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            s3Var.f9163b = j;
            return i2;
        }
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        long j2 = (j & 127) | (((long) (b2 & 127)) << 7);
        int i4 = 7;
        while (b2 < 0) {
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b3 & 127)) << i4;
            b2 = b3;
            i3 = i5;
        }
        s3Var.f9163b = j2;
        return i3;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:11:0x0015  */
    /* JADX WARN: Code duplicated, block: B:12:0x0016 A[PHI: r2
      0x0016: PHI (r2v3 byte) = (r2v2 byte), (r2v9 byte) binds: [B:9:0x0011, B:11:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x001c  */
    public static /* synthetic */ void o1(byte b2, byte b3, byte b4, char[] cArr, int i) throws j52 {
        if (!B1(b3)) {
            if (b2 != -32) {
                if (b2 != -19) {
                    if (!B1(b4)) {
                        cArr[i] = (char) (((b2 & 15) << 12) | ((b3 & 63) << 6) | (b4 & 63));
                        return;
                    }
                } else if (b3 < -96) {
                    b2 = -19;
                    if (!B1(b4)) {
                        cArr[i] = (char) (((b2 & 15) << 12) | ((b3 & 63) << 6) | (b4 & 63));
                        return;
                    }
                }
            } else if (b3 >= -96) {
                b2 = -32;
                if (b2 != -19) {
                    if (!B1(b4)) {
                        cArr[i] = (char) (((b2 & 15) << 12) | ((b3 & 63) << 6) | (b4 & 63));
                        return;
                    }
                } else if (b3 < -96) {
                    b2 = -19;
                    if (!B1(b4)) {
                        cArr[i] = (char) (((b2 & 15) << 12) | ((b3 & 63) << 6) | (b4 & 63));
                        return;
                    }
                }
            }
        }
        throw j52.g();
    }

    public static w01 p(Context context, String str, String str2) {
        w01 w01VarPoll;
        try {
            w01VarPoll = new sn1(context, str, str2).f7329d.poll(5000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            w01VarPoll = null;
        }
        return w01VarPoll == null ? sn1.e() : w01VarPoll;
    }

    public static long p0(byte[] bArr, int i) {
        return ((long) (((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16))) & 4294967295L;
    }

    public static void p1(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException((String) obj);
        }
    }

    public static final <O> sj1<O> q(ct1<O> ct1Var, Object obj, tj1 tj1Var) {
        return new sj1<>(tj1Var, obj, tj1.f7503d, Collections.emptyList(), ct1Var);
    }

    /* JADX WARN: Code duplicated, block: B:66:0x010a A[PHI: r8
      0x010a: PHI (r8v11 'e' java.lang.Exception) = (r8v10 'e' java.lang.Exception), (r8v12 'e' java.lang.Exception) binds: [B:65:0x0108, B:62:0x0104] A[DONT_GENERATE, DONT_INLINE]] */
    public static final nc2 q0(Context context, pn1 pn1Var) {
        String str;
        nc2 nc2Var;
        nc2 nc2Var2 = nc2.ARM7;
        nc2 nc2Var3 = nc2.ARM64;
        nc2 nc2Var4 = nc2.X86_64;
        nc2 nc2Var5 = nc2.X86;
        nc2 nc2Var6 = nc2.UNKNOWN;
        nc2 nc2Var7 = nc2.UNSUPPORTED;
        File file = new File(new File(context.getApplicationInfo().dataDir), "lib");
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles(new fr1(Pattern.compile(".*\\.so$", 2)));
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                if (pn1Var != null) {
                    str = "No .so";
                    pn1Var.e(5017, str);
                }
                nc2Var = nc2Var6;
            } else {
                try {
                    FileInputStream fileInputStream = new FileInputStream(fileArrListFiles[0]);
                    try {
                        byte[] bArr = new byte[20];
                        if (fileInputStream.read(bArr) == 20) {
                            byte[] bArr2 = {0, 0};
                            if (bArr[5] == 2) {
                                V0(bArr, null, context, pn1Var);
                            } else {
                                bArr2[0] = bArr[19];
                                bArr2[1] = bArr[18];
                                short s = ByteBuffer.wrap(bArr2).getShort();
                                if (s == 3) {
                                    fileInputStream.close();
                                    nc2Var = nc2Var5;
                                } else if (s == 40) {
                                    fileInputStream.close();
                                    nc2Var = nc2Var2;
                                } else if (s == 62) {
                                    fileInputStream.close();
                                    nc2Var = nc2Var4;
                                } else if (s != 183) {
                                    V0(bArr, null, context, pn1Var);
                                } else {
                                    fileInputStream.close();
                                    nc2Var = nc2Var3;
                                }
                            }
                        }
                        fileInputStream.close();
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            e32.f4247a.a(th, th2);
                        }
                        throw th;
                    }
                } catch (IOException e2) {
                    V0(null, e2.toString(), context, pn1Var);
                }
                nc2Var = nc2Var7;
            }
        } else {
            if (pn1Var != null) {
                str = "No lib/";
                pn1Var.e(5017, str);
            }
            nc2Var = nc2Var6;
        }
        if (nc2Var == nc2Var6) {
            HashSet hashSet = new HashSet(Arrays.asList("i686", "armv71"));
            String property = System.getProperty("os.arch");
            if (TextUtils.isEmpty(property) || !hashSet.contains(property)) {
                try {
                    String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
                    if (strArr == null || strArr.length <= 0) {
                        property = Build.CPU_ABI;
                        if (property == null) {
                            property = Build.CPU_ABI2;
                        }
                    } else {
                        property = strArr[0];
                    }
                } catch (IllegalAccessException e3) {
                    e = e3;
                    if (pn1Var != null) {
                        pn1Var.c(2024, 0L, e);
                    }
                } catch (NoSuchFieldException e4) {
                    e = e4;
                    if (pn1Var != null) {
                        pn1Var.c(2024, 0L, e);
                    }
                }
            }
            if (TextUtils.isEmpty(property)) {
                V0(null, "Empty dev arch", context, pn1Var);
            } else if (property.equalsIgnoreCase("i686") || property.equalsIgnoreCase("x86")) {
                nc2Var2 = nc2Var5;
            } else if (property.equalsIgnoreCase("x86_64")) {
                nc2Var2 = nc2Var4;
            } else if (property.equalsIgnoreCase("arm64-v8a")) {
                nc2Var2 = nc2Var3;
            } else if (!property.equalsIgnoreCase("armeabi-v7a") && !property.equalsIgnoreCase("armv71")) {
                V0(null, property, context, pn1Var);
            }
            nc2Var2 = nc2Var7;
        } else {
            nc2Var2 = nc2Var;
        }
        if (pn1Var != null) {
            pn1Var.e(5018, nc2Var2.name());
        }
        return nc2Var2;
    }

    public static boolean q1(File file) {
        boolean z;
        if (!file.exists()) {
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            int length = fileArrListFiles.length;
            z = true;
            for (int i = 0; i < length; i++) {
                File file2 = fileArrListFiles[i];
                z = file2 != null && q1(file2) && z;
            }
        } else {
            z = true;
        }
        return file.delete() && z;
    }

    public static ep1 r(Context context, int i, nc2 nc2Var, String str, String str2, pn1 pn1Var) {
        ep1 ep1VarPoll;
        tn1 tn1Var = new tn1(context, 1, nc2Var, str, str2, pn1Var);
        try {
            ep1VarPoll = tn1Var.f7536e.poll(50000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e2) {
            tn1Var.f(2009, tn1Var.h, e2);
            ep1VarPoll = null;
        }
        tn1Var.f(3004, tn1Var.h, null);
        if (ep1VarPoll != null) {
            pn1.f6717d = ep1VarPoll.f4392d == 7 ? w80.DISABLED : w80.ENABLED;
        }
        return ep1VarPoll == null ? tn1.e() : ep1VarPoll;
    }

    public static Object r0(Object obj, int i) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(c.a.a.a.a.o(20, "at index ", i));
    }

    public static byte[][] r1(int[] iArr, x90[] x90VarArr) throws DigestException {
        int length;
        long j = 0;
        int i = 0;
        long jZza = 0;
        for (int i2 = 0; i2 < 3; i2++) {
            jZza += (x90VarArr[i2].zza() + 1048575) / 1048576;
        }
        if (jZza >= 2097151) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Too many chunks: ");
            sb.append(jZza);
            throw new DigestException(sb.toString());
        }
        int i3 = (int) jZza;
        byte[][] bArr = new byte[iArr.length][];
        int i4 = 0;
        while (true) {
            length = iArr.length;
            if (i4 >= length) {
                break;
            }
            byte[] bArr2 = new byte[(D1(iArr[i4]) * i3) + 5];
            bArr2[0] = 90;
            M1(i3, bArr2);
            bArr[i4] = bArr2;
            i4++;
        }
        byte[] bArr3 = new byte[5];
        bArr3[0] = -91;
        MessageDigest[] messageDigestArr = new MessageDigest[length];
        for (int i5 = 0; i5 < iArr.length; i5++) {
            String strZ1 = z1(iArr[i5]);
            try {
                messageDigestArr[i5] = MessageDigest.getInstance(strZ1);
            } catch (NoSuchAlgorithmException e2) {
                throw new RuntimeException(strZ1.concat(" digest not supported"), e2);
            }
        }
        long j2 = 1048576;
        int i6 = 0;
        int i7 = 3;
        int i8 = 0;
        while (i < i7) {
            x90 x90Var = x90VarArr[i];
            int i9 = i8;
            int i10 = i6;
            long jZza2 = x90Var.zza();
            long j3 = j2;
            long j4 = j;
            while (jZza2 > j) {
                int iMin = (int) Math.min(jZza2, j3);
                M1(iMin, bArr3);
                for (int i11 = 0; i11 < length; i11++) {
                    messageDigestArr[i11].update(bArr3);
                }
                try {
                    x90Var.a(messageDigestArr, j4, iMin);
                    int i12 = 0;
                    while (i12 < iArr.length) {
                        int i13 = iArr[i12];
                        byte[] bArr4 = bArr[i12];
                        int iD1 = D1(i13);
                        byte[] bArr5 = bArr3;
                        MessageDigest messageDigest = messageDigestArr[i12];
                        MessageDigest[] messageDigestArr2 = messageDigestArr;
                        int iDigest = messageDigest.digest(bArr4, (i9 * iD1) + 5, iD1);
                        if (iDigest != iD1) {
                            String algorithm = messageDigest.getAlgorithm();
                            StringBuilder sb2 = new StringBuilder(String.valueOf(algorithm).length() + 46);
                            sb2.append("Unexpected output size of ");
                            sb2.append(algorithm);
                            sb2.append(" digest: ");
                            sb2.append(iDigest);
                            throw new RuntimeException(sb2.toString());
                        }
                        i12++;
                        bArr3 = bArr5;
                        messageDigestArr = messageDigestArr2;
                    }
                    long j5 = iMin;
                    j4 += j5;
                    jZza2 -= j5;
                    i9++;
                    j = 0;
                    j3 = 1048576;
                } catch (IOException e3) {
                    throw new DigestException(c.a.a.a.a.p(59, "Failed to digest chunk #", i9, " of section #", i10), e3);
                }
            }
            i8 = i9;
            i6 = i10 + 1;
            i++;
            j = 0;
            i7 = 3;
            j2 = 1048576;
            messageDigestArr = messageDigestArr;
        }
        byte[][] bArr6 = new byte[iArr.length][];
        for (int i14 = 0; i14 < iArr.length; i14++) {
            int i15 = iArr[i14];
            byte[] bArr7 = bArr[i14];
            String strZ2 = z1(i15);
            try {
                bArr6[i14] = MessageDigest.getInstance(strZ2).digest(bArr7);
            } catch (NoSuchAlgorithmException e4) {
                throw new RuntimeException(strZ2.concat(" digest not supported"), e4);
            }
        }
        return bArr6;
    }

    public static dt1 s() {
        o2<Boolean> o2Var = w2.m3;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            return zm.f8793c;
        }
        return ((Boolean) ct2Var.f.a(w2.l3)).booleanValue() ? zm.f8791a : zm.f8795e;
    }

    @NonNullDecl
    public static <T> T s0(@NonNullDecl T t, @NullableDecl Object obj) {
        Objects.requireNonNull(t, (String) obj);
        return t;
    }

    public static int s1(int i) {
        if (i == 513) {
            return 1;
        }
        if (i == 514) {
            return 2;
        }
        if (i == 769) {
            return 1;
        }
        switch (i) {
            case 257:
            case 259:
                return 1;
            case 258:
            case 260:
                return 2;
            default:
                String strValueOf = String.valueOf(Long.toHexString(i));
                throw new IllegalArgumentException(strValueOf.length() != 0 ? "Unknown signature algorithm: 0x".concat(strValueOf) : new String("Unknown signature algorithm: 0x"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x01e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x01d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0193  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d4  */
    @Deprecated
    public static yt1 t(eu1 eu1Var) throws GeneralSecurityException {
        iu1<P> iu1Var;
        ByteBuffer byteBufferPut;
        byte[] bArrArray;
        ju1 ju1Var;
        List<iu1<?>> listPut;
        List<iu1<?>> listEmptyList;
        uu1.e(new uw1());
        h02 h02Var = h02.ENABLED;
        lu1<?, ?> lu1Var = uu1.f.get(yt1.class);
        Class<?> clsB = lu1Var == null ? null : lu1Var.b();
        if (clsB == null) {
            String name = yt1.class.getName();
            throw new GeneralSecurityException(name.length() != 0 ? "No wrapper found for ".concat(name) : new String("No wrapper found for "));
        }
        p02 p02Var = eu1Var.f4420a;
        int i = vu1.f8034a;
        int iV = p02Var.v();
        int i2 = 0;
        boolean z = false;
        boolean z2 = true;
        for (o02 o02Var : p02Var.w()) {
            if (o02Var.x() == h02Var) {
                if (!o02Var.v()) {
                    throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(o02Var.y())));
                }
                if (o02Var.z() == g12.UNKNOWN_PREFIX) {
                    throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(o02Var.y())));
                }
                if (o02Var.x() == h02.UNKNOWN_STATUS) {
                    throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(o02Var.y())));
                }
                if (o02Var.y() == iV) {
                    if (z) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z = true;
                }
                z2 &= o02Var.w().x() == f02.ASYMMETRIC_PUBLIC;
                i2++;
            }
        }
        if (i2 == 0) {
            throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
        }
        if (!z && !z2) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
        ku1<?> ku1Var = new ku1<>(clsB);
        for (o02 o02Var2 : eu1Var.f4420a.w()) {
            if (o02Var2.x() == h02Var) {
                g02 g02VarW = o02Var2.w();
                Object objK = uu1.k(g02VarW.v(), g02VarW.w(), clsB);
                if (o02Var2.x() != h02Var) {
                    throw new GeneralSecurityException("only ENABLED key is allowed");
                }
                int iOrdinal = o02Var2.z().ordinal();
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        if (iOrdinal == 3) {
                            bArrArray = ut1.f7786a;
                        } else if (iOrdinal != 4) {
                            throw new GeneralSecurityException("unknown output prefix type");
                        }
                        iu1Var = new iu1<>(objK, bArrArray, o02Var2.x(), o02Var2.z());
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(iu1Var);
                        ju1Var = new ju1(iu1Var.a());
                        listPut = ku1Var.f5726a.put(ju1Var, Collections.unmodifiableList(arrayList));
                        if (listPut != null) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.addAll(listPut);
                            arrayList2.add(iu1Var);
                            ku1Var.f5726a.put(ju1Var, Collections.unmodifiableList(arrayList2));
                        }
                        if (o02Var2.y() != eu1Var.f4420a.v()) {
                            continue;
                        } else {
                            if (iu1Var.f5271c == h02Var) {
                                throw new IllegalArgumentException("the primary entry has to be ENABLED");
                            }
                            listEmptyList = ku1Var.f5726a.get(new ju1(iu1Var.a()));
                            if (listEmptyList == null) {
                                listEmptyList = Collections.emptyList();
                            }
                            if (!listEmptyList.isEmpty()) {
                                throw new IllegalArgumentException("the primary entry cannot be set to an entry which is not held by this primitive set");
                            }
                            ku1Var.f5727b = iu1Var;
                        }
                    }
                    byteBufferPut = ByteBuffer.allocate(5).put((byte) 0);
                } else {
                    byteBufferPut = ByteBuffer.allocate(5).put((byte) 1);
                }
                bArrArray = byteBufferPut.putInt(o02Var2.y()).array();
                iu1Var = new iu1<>(objK, bArrArray, o02Var2.x(), o02Var2.z());
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(iu1Var);
                ju1Var = new ju1(iu1Var.a());
                listPut = ku1Var.f5726a.put(ju1Var, Collections.unmodifiableList(arrayList3));
                if (listPut != null) {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.addAll(listPut);
                    arrayList4.add(iu1Var);
                    ku1Var.f5726a.put(ju1Var, Collections.unmodifiableList(arrayList4));
                }
                if (o02Var2.y() != eu1Var.f4420a.v()) {
                    continue;
                } else {
                    if (iu1Var.f5271c == h02Var) {
                        throw new IllegalArgumentException("the primary entry has to be ENABLED");
                    }
                    listEmptyList = ku1Var.f5726a.get(new ju1(iu1Var.a()));
                    if (listEmptyList == null) {
                        listEmptyList = Collections.emptyList();
                    }
                    if (!listEmptyList.isEmpty()) {
                        throw new IllegalArgumentException("the primary entry cannot be set to an entry which is not held by this primitive set");
                    }
                    ku1Var.f5727b = iu1Var;
                }
            }
        }
        lu1<?, ?> lu1Var2 = uu1.f.get(yt1.class);
        if (lu1Var2 == null) {
            String name2 = ku1Var.f5728c.getName();
            throw new GeneralSecurityException(name2.length() != 0 ? "No wrapper found for ".concat(name2) : new String("No wrapper found for "));
        }
        if (lu1Var2.b().equals(ku1Var.f5728c)) {
            return (yt1) lu1Var2.c(ku1Var);
        }
        String strValueOf = String.valueOf(lu1Var2.b());
        String strValueOf2 = String.valueOf(ku1Var.f5728c);
        throw new GeneralSecurityException(c.a.a.a.a.h(new StringBuilder(strValueOf.length() + 44 + strValueOf2.length()), "Wrong input primitive class, expected ", strValueOf, ", got ", strValueOf2));
    }

    public static String t0(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        int visibility = view.getVisibility();
        if (visibility != 0) {
            if (visibility != 4) {
                return visibility != 8 ? "viewNotVisible" : "viewGone";
            }
            return "viewInvisible";
        }
        if (view.getAlpha() == 0.0f) {
            return "viewAlphaZero";
        }
        return null;
    }

    public static int t1(byte[] bArr, int i, k32 k32Var) throws j52 {
        int iM = m(bArr, i, k32Var);
        int i2 = k32Var.f5540a;
        if (i2 < 0) {
            throw j52.b();
        }
        if (i2 == 0) {
            k32Var.f5542c = "";
            return iM;
        }
        k32Var.f5542c = new String(bArr, iM, i2, h52.f4926a);
        return iM + i2;
    }

    @Deprecated
    public static final eu1 u(byte[] bArr) throws GeneralSecurityException {
        try {
            p02 p02VarY = p02.y(bArr, k42.a());
            for (o02 o02Var : p02VarY.w()) {
                if (o02Var.w().x() == f02.UNKNOWN_KEYMATERIAL || o02Var.w().x() == f02.SYMMETRIC || o02Var.w().x() == f02.ASYMMETRIC_PRIVATE) {
                    throw new GeneralSecurityException("keyset contains secret key material");
                }
            }
            if (p02VarY.x() > 0) {
                return new eu1(p02VarY);
            }
            throw new GeneralSecurityException("empty keyset");
        } catch (j52 unused) {
            throw new GeneralSecurityException("invalid keyset");
        }
    }

    public static String u0(uz1 uz1Var) throws NoSuchAlgorithmException {
        int iOrdinal = uz1Var.ordinal();
        if (iOrdinal == 1) {
            return "HmacSha1";
        }
        if (iOrdinal == 3) {
            return "HmacSha256";
        }
        if (iOrdinal == 4) {
            return "HmacSha512";
        }
        String strValueOf = String.valueOf(uz1Var);
        throw new NoSuchAlgorithmException(c.a.a.a.a.f(new StringBuilder(strValueOf.length() + 27), "hash unsupported for HMAC: ", strValueOf));
    }

    public static ECParameterSpec u1(String str, String str2, String str3, String str4, String str5) {
        BigInteger bigInteger = new BigInteger(str);
        return new ECParameterSpec(new EllipticCurve(new ECFieldFp(bigInteger), bigInteger.subtract(new BigInteger("3")), new BigInteger(str3, 16)), new ECPoint(new BigInteger(str4, 16), new BigInteger(str5, 16)), new BigInteger(str2), 1);
    }

    public static <T> c.d.b.a.e.d.z2<T> v(c.d.b.a.e.d.z2<T> z2Var) {
        if ((z2Var instanceof c.d.b.a.e.d.c3) || (z2Var instanceof c.d.b.a.e.d.a3)) {
            return z2Var;
        }
        return z2Var instanceof Serializable ? new c.d.b.a.e.d.a3(z2Var) : new c.d.b.a.e.d.c3(z2Var);
    }

    public static BigInteger v0(EllipticCurve ellipticCurve) throws GeneralSecurityException {
        ECField field = ellipticCurve.getField();
        if (field instanceof ECFieldFp) {
            return ((ECFieldFp) field).getP();
        }
        throw new GeneralSecurityException("Only curves over prime order fields are supported");
    }

    public static /* synthetic */ void v1(byte b2, byte b3, byte b4, byte b5, char[] cArr, int i) throws j52 {
        if (!B1(b3)) {
            if ((((b3 + 112) + (b2 << 28)) >> 30) == 0 && !B1(b4) && !B1(b5)) {
                int i2 = ((b2 & 7) << 18) | ((b3 & 63) << 12) | ((b4 & 63) << 6) | (b5 & 63);
                cArr[i] = (char) ((i2 >>> 10) + 55232);
                cArr[i + 1] = (char) ((i2 & 1023) + 56320);
                return;
            }
        }
        throw j52.g();
    }

    public static File w(String str, String str2, File file) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return new File(N0(str, file), str2);
    }

    public static void w0() {
        if (hk2.f5025a >= 18) {
            Trace.endSection();
        }
    }

    public static void w1(int i, int i2, int i3) {
        String strA1;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strA1 = A1(i, i3, "start index");
            } else {
                strA1 = (i2 < 0 || i2 > i3) ? A1(i2, i3, "end index") : f1("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strA1);
        }
    }

    public static <T> T x(Bundle bundle, String str, Class<T> cls, T t) {
        T t2 = (T) bundle.get(str);
        if (t2 == null) {
            return t;
        }
        if (cls.isAssignableFrom(t2.getClass())) {
            return t2;
        }
        throw new IllegalStateException(String.format("Invalid conditional user property field type. '%s' expected [%s] but was [%s]", str, cls.getCanonicalName(), t2.getClass().getCanonicalName()));
    }

    public static final void x0(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                x0(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                x0(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(' ');
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(D(x32.D((String) obj)));
            sb.append('\"');
            return;
        }
        if (obj instanceof x32) {
            sb.append(": \"");
            sb.append(D((x32) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof x42) {
            sb.append(" {");
            S0((x42) obj, sb, i + 2);
            sb.append("\n");
            while (i2 < i) {
                sb.append(' ');
                i2++;
            }
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj.toString());
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i4 = i + 2;
        x0(sb, i4, "key", entry.getKey());
        x0(sb, i4, "value", entry.getValue());
        sb.append("\n");
        while (i2 < i) {
            sb.append(' ');
            i2++;
        }
        sb.append("}");
    }

    public static void x1(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    public static <V> V y(c.d.b.a.e.d.d2<V> d2Var) {
        try {
            return d2Var.zza();
        } catch (SecurityException unused) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return d2Var.zza();
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }

    public static void y0(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException((String) obj);
        }
    }

    public static int y1(byte[] bArr, int i, k32 k32Var) throws j52 {
        int iM = m(bArr, i, k32Var);
        int i2 = k32Var.f5540a;
        if (i2 < 0) {
            throw j52.b();
        }
        if (i2 == 0) {
            k32Var.f5542c = "";
            return iM;
        }
        k32Var.f5542c = v72.c(bArr, iM, i2);
        return iM + i2;
    }

    public static <TResult> TResult z(c.d.b.a.g.f<TResult> fVar) throws ExecutionException {
        if (fVar.c()) {
            return fVar.b();
        }
        if (((c.d.b.a.g.t) fVar).f9900d) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(fVar.a());
    }

    public static boolean z0(File file, byte[] bArr) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                fileOutputStream2.write(bArr);
                fileOutputStream2.flush();
                try {
                    fileOutputStream2.close();
                    return true;
                } catch (IOException unused) {
                    return true;
                }
            } catch (IOException unused2) {
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream == null) {
                    return false;
                }
                try {
                    fileOutputStream.close();
                    return false;
                } catch (IOException unused3) {
                    return false;
                }
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String z1(int i) {
        if (i == 1) {
            return "SHA-256";
        }
        if (i == 2) {
            return "SHA-512";
        }
        throw new IllegalArgumentException(c.a.a.a.a.o(44, "Unknown content digest algorthm: ", i));
    }
}
