package com.bumptech.glide.load;

import c.b.a.l.u.c0.b;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface ImageHeaderParser {

    public enum ImageType {
        GIF(true),
        JPEG(false),
        RAW(false),
        PNG_A(true),
        PNG(false),
        WEBP_A(true),
        WEBP(false),
        UNKNOWN(false);


        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f10626b;

        ImageType(boolean z) {
            this.f10626b = z;
        }

        public boolean hasAlpha() {
            return this.f10626b;
        }
    }

    ImageType a(ByteBuffer byteBuffer);

    int b(InputStream inputStream, b bVar);

    ImageType c(InputStream inputStream);
}
