package c.b.a.l.w;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import c.b.a.l.n;
import c.b.a.l.o;
import c.b.a.l.p;
import c.b.a.l.q;
import c.b.a.l.u.w;
import c.b.a.l.w.c.d;
import c.b.a.l.w.c.e;
import c.b.a.l.w.c.l;
import c.b.a.l.w.c.m;
import c.b.a.l.w.c.r;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class a<T> implements q<ImageDecoder.Source, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f2675a = r.a();

    /* JADX INFO: renamed from: c.b.a.l.w.a$a, reason: collision with other inner class name */
    public class C0068a implements ImageDecoder.OnHeaderDecodedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f2676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f2677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f2678c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ c.b.a.l.b f2679d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ l f2680e;
        public final /* synthetic */ p f;

        /* JADX INFO: renamed from: c.b.a.l.w.a$a$a, reason: collision with other inner class name */
        public class C0069a implements ImageDecoder.OnPartialImageListener {
            public C0069a(C0068a c0068a) {
            }

            @Override // android.graphics.ImageDecoder.OnPartialImageListener
            public boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
                return false;
            }
        }

        public C0068a(int i, int i2, boolean z, c.b.a.l.b bVar, l lVar, p pVar) {
            this.f2676a = i;
            this.f2677b = i2;
            this.f2678c = z;
            this.f2679d = bVar;
            this.f2680e = lVar;
            this.f = pVar;
        }

        @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
        @SuppressLint({"Override"})
        public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            ColorSpace.Named named;
            boolean z = false;
            if (a.this.f2675a.b(this.f2676a, this.f2677b, this.f2678c, false)) {
                imageDecoder.setAllocator(3);
            } else {
                imageDecoder.setAllocator(1);
            }
            if (this.f2679d == c.b.a.l.b.PREFER_RGB_565) {
                imageDecoder.setMemorySizePolicy(0);
            }
            imageDecoder.setOnPartialImageListener(new C0069a(this));
            Size size = imageInfo.getSize();
            int width = this.f2676a;
            if (width == Integer.MIN_VALUE) {
                width = size.getWidth();
            }
            int height = this.f2677b;
            if (height == Integer.MIN_VALUE) {
                height = size.getHeight();
            }
            float fB = this.f2680e.b(size.getWidth(), size.getHeight(), width, height);
            int iRound = Math.round(size.getWidth() * fB);
            int iRound2 = Math.round(size.getHeight() * fB);
            if (Log.isLoggable("ImageDecoder", 2)) {
                StringBuilder sbJ = c.a.a.a.a.j("Resizing from [");
                sbJ.append(size.getWidth());
                sbJ.append("x");
                sbJ.append(size.getHeight());
                sbJ.append("] to [");
                sbJ.append(iRound);
                sbJ.append("x");
                sbJ.append(iRound2);
                sbJ.append("] scaleFactor: ");
                sbJ.append(fB);
                Log.v("ImageDecoder", sbJ.toString());
            }
            imageDecoder.setTargetSize(iRound, iRound2);
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                if (this.f == p.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) {
                    z = true;
                }
                if (z) {
                    named = ColorSpace.Named.DISPLAY_P3;
                }
                imageDecoder.setTargetColorSpace(ColorSpace.get(named));
            }
            if (i < 26) {
                return;
            }
            named = ColorSpace.Named.SRGB;
            imageDecoder.setTargetColorSpace(ColorSpace.get(named));
        }
    }

    @Override // c.b.a.l.q
    public /* bridge */ /* synthetic */ boolean b(ImageDecoder.Source source, o oVar) {
        return true;
    }

    @Override // c.b.a.l.q
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final w<T> a(ImageDecoder.Source source, int i, int i2, o oVar) throws IOException {
        c.b.a.l.b bVar = (c.b.a.l.b) oVar.c(m.f);
        l lVar = (l) oVar.c(l.f);
        n<Boolean> nVar = m.i;
        C0068a c0068a = new C0068a(i, i2, oVar.c(nVar) != null && ((Boolean) oVar.c(nVar)).booleanValue(), bVar, lVar, (p) oVar.c(m.g));
        d dVar = (d) this;
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, c0068a);
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            StringBuilder sbJ = c.a.a.a.a.j("Decoded [");
            sbJ.append(bitmapDecodeBitmap.getWidth());
            sbJ.append("x");
            sbJ.append(bitmapDecodeBitmap.getHeight());
            sbJ.append("] for [");
            sbJ.append(i);
            sbJ.append("x");
            sbJ.append(i2);
            sbJ.append("]");
            Log.v("BitmapImageDecoder", sbJ.toString());
        }
        return new e(bitmapDecodeBitmap, dVar.f2698b);
    }
}
