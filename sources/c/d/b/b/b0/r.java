package c.d.b.b.b0;

import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public class r extends m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextWatcher f9956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextInputLayout.f f9957e;
    public final TextInputLayout.g f;

    public class a extends c.d.b.b.t.l {
        public a() {
        }

        @Override // c.d.b.b.t.l, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            r rVar = r.this;
            rVar.f9943c.setChecked(!r.e(rVar));
        }
    }

    public class b implements TextInputLayout.f {
        public b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(TextInputLayout textInputLayout) {
            EditText editText = textInputLayout.getEditText();
            textInputLayout.setEndIconVisible(true);
            textInputLayout.setEndIconCheckable(true);
            r rVar = r.this;
            rVar.f9943c.setChecked(!r.e(rVar));
            editText.removeTextChangedListener(r.this.f9956d);
            editText.addTextChangedListener(r.this.f9956d);
        }
    }

    public class c implements TextInputLayout.g {

        public class a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ EditText f9961b;

            public a(EditText editText) {
                this.f9961b = editText;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f9961b.removeTextChangedListener(r.this.f9956d);
            }
        }

        public c() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(TextInputLayout textInputLayout, int i) {
            EditText editText = textInputLayout.getEditText();
            if (editText == null || i != 1) {
                return;
            }
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            editText.post(new a(editText));
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EditText editText = r.this.f9941a.getEditText();
            if (editText == null) {
                return;
            }
            int selectionEnd = editText.getSelectionEnd();
            editText.setTransformationMethod(r.e(r.this) ? null : PasswordTransformationMethod.getInstance());
            if (selectionEnd >= 0) {
                editText.setSelection(selectionEnd);
            }
            r.this.f9941a.o();
        }
    }

    public r(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f9956d = new a();
        this.f9957e = new b();
        this.f = new c();
    }

    public static boolean e(r rVar) {
        EditText editText = rVar.f9941a.getEditText();
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    @Override // c.d.b.b.b0.m
    public void a() {
        this.f9941a.setEndIconDrawable(b.b.d.a.a.a(this.f9942b, R.drawable.design_password_eye));
        TextInputLayout textInputLayout = this.f9941a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.password_toggle_content_description));
        this.f9941a.setEndIconOnClickListener(new d());
        this.f9941a.a(this.f9957e);
        this.f9941a.g0.add(this.f);
        EditText editText = this.f9941a.getEditText();
        if (editText != null && (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224)) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
