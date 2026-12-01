package c.b.a.l.w.c;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class k implements ImageHeaderParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f2705a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f2706b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ByteBuffer f2707a;

        public a(ByteBuffer byteBuffer) {
            this.f2707a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // c.b.a.l.w.c.k.c
        public long a(long j) {
            int iMin = (int) Math.min(this.f2707a.remaining(), j);
            ByteBuffer byteBuffer = this.f2707a;
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }

        @Override // c.b.a.l.w.c.k.c
        public int b(byte[] bArr, int i) {
            int iMin = Math.min(i, this.f2707a.remaining());
            if (iMin == 0) {
                return -1;
            }
            this.f2707a.get(bArr, 0, iMin);
            return iMin;
        }

        @Override // c.b.a.l.w.c.k.c
        public short c() throws c.a {
            if (this.f2707a.remaining() >= 1) {
                return (short) (this.f2707a.get() & 255);
            }
            throw new c.a();
        }

        @Override // c.b.a.l.w.c.k.c
        public int d() {
            return (c() << 8) | c();
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ByteBuffer f2708a;

        public b(byte[] bArr, int i) {
            this.f2708a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        public short a(int i) {
            if (this.f2708a.remaining() - i >= 2) {
                return this.f2708a.getShort(i);
            }
            return (short) -1;
        }

        public int b(int i) {
            if (this.f2708a.remaining() - i >= 4) {
                return this.f2708a.getInt(i);
            }
            return -1;
        }
    }

    public interface c {

        public static final class a extends IOException {
            public a() {
                super("Unexpectedly reached end of a file");
            }
        }

        long a(long j);

        int b(byte[] bArr, int i);

        short c();

        int d();
    }

    public static final class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InputStream f2709a;

        public d(InputStream inputStream) {
            this.f2709a = inputStream;
        }

        @Override // c.b.a.l.w.c.k.c
        public long a(long j) throws IOException {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long jSkip = this.f2709a.skip(j2);
                if (jSkip <= 0) {
                    if (this.f2709a.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j2 -= jSkip;
            }
            return j - j2;
        }

        @Override // c.b.a.l.w.c.k.c
        public int b(byte[] bArr, int i) throws c.a {
            int i2 = 0;
            int i3 = 0;
            while (i2 < i && (i3 = this.f2709a.read(bArr, i2, i - i2)) != -1) {
                i2 += i3;
            }
            if (i2 == 0 && i3 == -1) {
                throw new c.a();
            }
            return i2;
        }

        @Override // c.b.a.l.w.c.k.c
        public short c() throws IOException {
            int i = this.f2709a.read();
            if (i != -1) {
                return (short) i;
            }
            throw new c.a();
        }

        @Override // c.b.a.l.w.c.k.c
        public int d() {
            return (c() << 8) | c();
        }
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser.ImageType a(ByteBuffer byteBuffer) {
        Objects.requireNonNull(byteBuffer, "Argument must not be null");
        return d(new a(byteBuffer));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int b(InputStream inputStream, c.b.a.l.u.c0.b bVar) {
        String str;
        Objects.requireNonNull(inputStream, "Argument must not be null");
        d dVar = new d(inputStream);
        Objects.requireNonNull(bVar, "Argument must not be null");
        try {
            int iD = dVar.d();
            if ((iD & 65496) == 65496 || iD == 19789 || iD == 18761) {
                int iE = e(dVar);
                if (iE != -1) {
                    byte[] bArr = (byte[]) bVar.e(iE, byte[].class);
                    try {
                        return f(dVar, bArr, iE);
                    } finally {
                        bVar.d(bArr);
                    }
                }
                if (!Log.isLoggable("DfltImageHeaderParser", 3)) {
                    return -1;
                }
                str = "Failed to parse exif segment length, or exif segment not found";
            } else {
                if (!Log.isLoggable("DfltImageHeaderParser", 3)) {
                    return -1;
                }
                str = "Parser doesn't handle magic number: " + iD;
            }
            Log.d("DfltImageHeaderParser", str);
            return -1;
        } catch (c.a unused) {
            return -1;
        }
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser.ImageType c(InputStream inputStream) {
        Objects.requireNonNull(inputStream, "Argument must not be null");
        return d(new d(inputStream));
    }

    public final ImageHeaderParser.ImageType d(c cVar) {
        try {
            int iD = cVar.d();
            if (iD == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int iC = (iD << 8) | cVar.c();
            if (iC == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int iC2 = (iC << 8) | cVar.c();
            if (iC2 == -1991225785) {
                cVar.a(21L);
                try {
                    return cVar.c() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (c.a unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            }
            if (iC2 != 1380533830) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            cVar.a(4L);
            if (((cVar.d() << 16) | cVar.d()) != 1464156752) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int iD2 = (cVar.d() << 16) | cVar.d();
            if ((iD2 & (-256)) != 1448097792) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int i = iD2 & 255;
            if (i == 88) {
                cVar.a(4L);
                return (cVar.c() & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
            }
            if (i != 76) {
                return ImageHeaderParser.ImageType.WEBP;
            }
            cVar.a(4L);
            return (cVar.c() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
        } catch (c.a unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    public final int e(c cVar) {
        short sC;
        int iD;
        long j;
        long jA;
        do {
            short sC2 = cVar.c();
            if (sC2 != 255) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown segmentId=" + ((int) sC2));
                }
                return -1;
            }
            sC = cVar.c();
            if (sC == 218) {
                return -1;
            }
            if (sC == 217) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            iD = cVar.d() - 2;
            if (sC == 225) {
                return iD;
            }
            j = iD;
            jA = cVar.a(j);
        } while (jA == j);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to skip enough data, type: " + ((int) sC) + ", wanted to skip: " + iD + ", but actually skipped: " + jA);
        }
        return -1;
    }

    public final int f(c cVar, byte[] bArr, int i) {
        ByteOrder byteOrder;
        StringBuilder sb;
        String str;
        String string;
        int iB = cVar.b(bArr, i);
        if (iB != i) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i + ", actually read: " + iB);
            }
            return -1;
        }
        boolean z = bArr != null && i > f2705a.length;
        if (z) {
            int i2 = 0;
            while (true) {
                byte[] bArr2 = f2705a;
                if (i2 >= bArr2.length) {
                    break;
                }
                if (bArr[i2] != bArr2[i2]) {
                    z = false;
                    break;
                }
                i2++;
            }
        }
        if (!z) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
            }
            return -1;
        }
        b bVar = new b(bArr, i);
        short sA = bVar.a(6);
        if (sA != 18761) {
            if (sA != 19789 && Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) sA));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        bVar.f2708a.order(byteOrder);
        int iB2 = bVar.b(10) + 6;
        short sA2 = bVar.a(iB2);
        for (int i3 = 0; i3 < sA2; i3++) {
            int i4 = (i3 * 12) + iB2 + 2;
            short sA3 = bVar.a(i4);
            if (sA3 == 274) {
                short sA4 = bVar.a(i4 + 2);
                if (sA4 >= 1 && sA4 <= 12) {
                    int iB3 = bVar.b(i4 + 4);
                    if (iB3 >= 0) {
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got tagIndex=" + i3 + " tagType=" + ((int) sA3) + " formatCode=" + ((int) sA4) + " componentCount=" + iB3);
                        }
                        int i5 = iB3 + f2706b[sA4];
                        if (i5 <= 4) {
                            int i6 = i4 + 8;
                            if (i6 >= 0 && i6 <= bVar.f2708a.remaining()) {
                                if (i5 >= 0 && i5 + i6 <= bVar.f2708a.remaining()) {
                                    return bVar.a(i6);
                                }
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    string = c.a.a.a.a.r("Illegal number of bytes for TI tag data tagType=", sA3);
                                    Log.d("DfltImageHeaderParser", string);
                                }
                            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                string = "Illegal tagValueOffset=" + i6 + " tagType=" + ((int) sA3);
                                Log.d("DfltImageHeaderParser", string);
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            sb = new StringBuilder();
                            str = "Got byte count > 4, not orientation, continuing, formatCode=";
                            sb.append(str);
                            sb.append((int) sA4);
                            string = sb.toString();
                            Log.d("DfltImageHeaderParser", string);
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        string = "Negative tiff component count";
                        Log.d("DfltImageHeaderParser", string);
                    }
                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    sb = new StringBuilder();
                    str = "Got invalid format code = ";
                    sb.append(str);
                    sb.append((int) sA4);
                    string = sb.toString();
                    Log.d("DfltImageHeaderParser", string);
                }
            }
        }
        return -1;
    }
}
