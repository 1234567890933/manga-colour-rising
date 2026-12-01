package c.b.a.l.t;

import android.content.res.AssetManager;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class n extends b<InputStream> {
    public n(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // c.b.a.l.t.d
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // c.b.a.l.t.b
    public void c(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // c.b.a.l.t.b
    public InputStream d(AssetManager assetManager, String str) {
        return assetManager.open(str);
    }
}
