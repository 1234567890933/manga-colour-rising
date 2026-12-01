package c.d.b.b.b0;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextInputLayout f9941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f9942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CheckableImageButton f9943c;

    public m(TextInputLayout textInputLayout) {
        this.f9941a = textInputLayout;
        this.f9942b = textInputLayout.getContext();
        this.f9943c = textInputLayout.getEndIconView();
    }

    public abstract void a();

    public boolean b(int i) {
        return true;
    }

    public void c(boolean z) {
    }

    public boolean d() {
        return false;
    }
}
