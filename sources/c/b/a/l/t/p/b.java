package c.b.a.l.t.p;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import c.b.a.e;
import c.b.a.l.t.g;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class b implements c.b.a.l.t.d<InputStream> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f2376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f2377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InputStream f2378d;

    public static class a implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String[] f2379b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentResolver f2380a;

        public a(ContentResolver contentResolver) {
            this.f2380a = contentResolver;
        }

        @Override // c.b.a.l.t.p.c
        public Cursor a(Uri uri) {
            return this.f2380a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f2379b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* JADX INFO: renamed from: c.b.a.l.t.p.b$b, reason: collision with other inner class name */
    public static class C0055b implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String[] f2381b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentResolver f2382a;

        public C0055b(ContentResolver contentResolver) {
            this.f2382a = contentResolver;
        }

        @Override // c.b.a.l.t.p.c
        public Cursor a(Uri uri) {
            return this.f2382a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f2381b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    public b(Uri uri, d dVar) {
        this.f2376b = uri;
        this.f2377c = dVar;
    }

    public static b c(Context context, Uri uri, c cVar) {
        return new b(uri, new d(c.b.a.b.b(context).f2252e.e(), cVar, c.b.a.b.b(context).f, context.getContentResolver()));
    }

    @Override // c.b.a.l.t.d
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // c.b.a.l.t.d
    public void b() {
        InputStream inputStream = this.f2378d;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // c.b.a.l.t.d
    public void cancel() {
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d A[PHI: r6
      0x004d: PHI (r6v4 android.database.Cursor) = (r6v3 android.database.Cursor), (r6v9 android.database.Cursor) binds: [B:22:0x004b, B:13:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    /* JADX WARN: Code duplicated, block: B:35:0x0072  */
    /* JADX WARN: Code duplicated, block: B:39:0x007f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:74:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0023: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:10:0x0023 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.NullPointerException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r6v2 */
    public final InputStream d() throws Throwable {
        SecurityException e2;
        Cursor cursorA;
        ?? r6;
        String string;
        File file;
        Uri uriFromFile;
        InputStream inputStreamOpenInputStream;
        int iX;
        Uri uri;
        d dVar = this.f2377c;
        Uri uri2 = this.f2376b;
        Objects.requireNonNull(dVar);
        boolean z = false;
        ?? r5 = 0;
        InputStream inputStreamOpenInputStream2 = null;
        try {
            try {
                cursorA = dVar.f2384a.a(uri2);
                if (cursorA != null) {
                    try {
                        if (cursorA.moveToFirst()) {
                            string = cursorA.getString(0);
                            cursorA.close();
                        }
                    } catch (SecurityException e3) {
                        e2 = e3;
                        if (Log.isLoggable("ThumbStreamOpener", 3)) {
                            Log.d("ThumbStreamOpener", "Failed to query for thumbnail for Uri: " + uri2, e2);
                        }
                        if (cursorA != null) {
                            cursorA.close();
                        }
                    }
                    if (TextUtils.isEmpty(string)) {
                        inputStreamOpenInputStream = null;
                    } else {
                        file = new File(string);
                        if (file.exists() && 0 < file.length()) {
                            z = true;
                        }
                        if (z) {
                            uriFromFile = Uri.fromFile(file);
                            try {
                                inputStreamOpenInputStream = dVar.f2386c.openInputStream(uriFromFile);
                            } catch (NullPointerException e4) {
                                throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri2 + " -> " + uriFromFile).initCause(e4));
                            }
                        } else {
                            inputStreamOpenInputStream = null;
                        }
                    }
                    if (inputStreamOpenInputStream != null) {
                        d dVar2 = this.f2377c;
                        uri = this.f2376b;
                        Objects.requireNonNull(dVar2);
                        try {
                            try {
                                inputStreamOpenInputStream2 = dVar2.f2386c.openInputStream(uri);
                                iX = b.v.c.x(dVar2.f2387d, inputStreamOpenInputStream2, dVar2.f2385b);
                                if (inputStreamOpenInputStream2 != null) {
                                    try {
                                        inputStreamOpenInputStream2.close();
                                    } catch (IOException unused) {
                                    }
                                }
                            } catch (Throwable th) {
                                if (0 != 0) {
                                    try {
                                        r5.close();
                                    } catch (IOException unused2) {
                                    }
                                }
                                throw th;
                            }
                        } catch (IOException | NullPointerException e5) {
                            if (Log.isLoggable("ThumbStreamOpener", 3)) {
                                Log.d("ThumbStreamOpener", "Failed to open uri: " + uri, e5);
                            }
                            if (inputStreamOpenInputStream2 != null) {
                                try {
                                    inputStreamOpenInputStream2.close();
                                } catch (IOException unused3) {
                                }
                            }
                            iX = -1;
                        }
                    } else {
                        iX = -1;
                    }
                    if (iX != -1) {
                        return new g(inputStreamOpenInputStream, iX);
                    }
                    return inputStreamOpenInputStream;
                }
                if (cursorA != null) {
                    cursorA.close();
                }
            } catch (Throwable th2) {
                th = th2;
                r5 = r6;
                if (r5 != 0) {
                    r5.close();
                }
                throw th;
            }
        } catch (SecurityException e6) {
            e2 = e6;
            cursorA = null;
        } catch (Throwable th3) {
            th = th3;
            if (r5 != 0) {
                r5.close();
            }
            throw th;
        }
        string = null;
        if (TextUtils.isEmpty(string)) {
            inputStreamOpenInputStream = null;
        } else {
            file = new File(string);
            if (file.exists()) {
                z = true;
            }
            if (z) {
                inputStreamOpenInputStream = null;
            } else {
                uriFromFile = Uri.fromFile(file);
                inputStreamOpenInputStream = dVar.f2386c.openInputStream(uriFromFile);
            }
        }
        if (inputStreamOpenInputStream != null) {
            d dVar3 = this.f2377c;
            uri = this.f2376b;
            Objects.requireNonNull(dVar3);
            inputStreamOpenInputStream2 = dVar3.f2386c.openInputStream(uri);
            iX = b.v.c.x(dVar3.f2387d, inputStreamOpenInputStream2, dVar3.f2385b);
            if (inputStreamOpenInputStream2 != null) {
                inputStreamOpenInputStream2.close();
            }
        } else {
            iX = -1;
        }
        if (iX != -1) {
            return new g(inputStreamOpenInputStream, iX);
        }
        return inputStreamOpenInputStream;
    }

    @Override // c.b.a.l.t.d
    public c.b.a.l.a e() {
        return c.b.a.l.a.LOCAL;
    }

    @Override // c.b.a.l.t.d
    public void f(e eVar, c.b.a.l.t.d.a<? super InputStream> aVar) throws Throwable {
        try {
            InputStream inputStreamD = d();
            this.f2378d = inputStreamD;
            aVar.d(inputStreamD);
        } catch (FileNotFoundException e2) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e2);
            }
            aVar.c(e2);
        }
    }
}
