package c.b.a.l.v;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class s<Data> implements n<Integer, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n<Uri, Data> f2637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f2638b;

    public static final class a implements o<Integer, AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources f2639a;

        public a(Resources resources) {
            this.f2639a = resources;
        }

        @Override // c.b.a.l.v.o
        public n<Integer, AssetFileDescriptor> b(r rVar) {
            return new s(this.f2639a, rVar.b(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class b implements o<Integer, ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources f2640a;

        public b(Resources resources) {
            this.f2640a = resources;
        }

        @Override // c.b.a.l.v.o
        public n<Integer, ParcelFileDescriptor> b(r rVar) {
            return new s(this.f2640a, rVar.b(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static class c implements o<Integer, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources f2641a;

        public c(Resources resources) {
            this.f2641a = resources;
        }

        @Override // c.b.a.l.v.o
        public n<Integer, InputStream> b(r rVar) {
            return new s(this.f2641a, rVar.b(Uri.class, InputStream.class));
        }
    }

    public static class d implements o<Integer, Uri> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources f2642a;

        public d(Resources resources) {
            this.f2642a = resources;
        }

        @Override // c.b.a.l.v.o
        public n<Integer, Uri> b(r rVar) {
            return new s(this.f2642a, v.f2645a);
        }
    }

    public s(Resources resources, n<Uri, Data> nVar) {
        this.f2638b = resources;
        this.f2637a = nVar;
    }

    @Override // c.b.a.l.v.n
    public n.a a(Integer num, int i, int i2, c.b.a.l.o oVar) {
        Uri uri;
        Integer num2 = num;
        try {
            uri = Uri.parse("android.resource://" + this.f2638b.getResourcePackageName(num2.intValue()) + '/' + this.f2638b.getResourceTypeName(num2.intValue()) + '/' + this.f2638b.getResourceEntryName(num2.intValue()));
        } catch (Resources.NotFoundException e2) {
            if (Log.isLoggable("ResourceLoader", 5)) {
                Log.w("ResourceLoader", "Received invalid resource id: " + num2, e2);
            }
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        return this.f2637a.a(uri, i, i2, oVar);
    }

    @Override // c.b.a.l.v.n
    public /* bridge */ /* synthetic */ boolean b(Integer num) {
        return true;
    }
}
