package e.a.a;

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f10850c;

    public c(int i, String str, ArrayList<Uri> arrayList, File file) {
        this.f10848a = str;
        this.f10850c = file;
    }

    public c(String str) {
        this.f10848a = str;
    }

    public void a(int i, int i2) {
        if (i > i2) {
            this.f10849b = i2;
        }
        this.f10849b = i;
    }

    public String toString() {
        return super.toString();
    }
}
