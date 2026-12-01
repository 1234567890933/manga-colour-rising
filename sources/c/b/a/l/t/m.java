package c.b.a.l.t;

import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class m implements e<ParcelFileDescriptor> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f2373a;

    public static final class a implements e.a<ParcelFileDescriptor> {
        @Override // c.b.a.l.t.e.a
        public Class<ParcelFileDescriptor> a() {
            return ParcelFileDescriptor.class;
        }

        @Override // c.b.a.l.t.e.a
        public e<ParcelFileDescriptor> b(ParcelFileDescriptor parcelFileDescriptor) {
            return new m(parcelFileDescriptor);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ParcelFileDescriptor f2374a;

        public b(ParcelFileDescriptor parcelFileDescriptor) {
            this.f2374a = parcelFileDescriptor;
        }
    }

    public m(ParcelFileDescriptor parcelFileDescriptor) {
        this.f2373a = new b(parcelFileDescriptor);
    }

    @Override // c.b.a.l.t.e
    public void b() {
    }

    @Override // c.b.a.l.t.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ParcelFileDescriptor a() throws IOException {
        b bVar = this.f2373a;
        Objects.requireNonNull(bVar);
        try {
            Os.lseek(bVar.f2374a.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
            return bVar.f2374a;
        } catch (ErrnoException e2) {
            throw new IOException(e2);
        }
    }
}
