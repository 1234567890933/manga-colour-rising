package e.a.a;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import tech.maryandrew.mangacolorizer.R;
import tech.maryandrew.mangacolorizer.Utils;

/* JADX INFO: loaded from: classes.dex */
public class g extends b.b.c.p {
    public c k0;
    public EditText l0;
    public Button m0;
    public Button n0;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            g.this.y0(false, false);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (Utils.f.containsKey(g.this.l0.getText())) {
                Toast.makeText(g.this.k(), g.this.C(R.string.alreadyExists), 0).show();
                return;
            }
            g gVar = g.this;
            gVar.k0.c(gVar.l0.getText().toString());
            g.this.y0(false, false);
        }
    }

    public interface c {
        void c(String str);
    }

    public g(String str) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b.m.b.l, b.m.b.m
    public void J(Context context) {
        super.J(context);
        try {
            this.k0 = (c) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + "must implement ExampleDialogListener");
        }
    }

    @Override // b.b.c.p, b.m.b.l
    public Dialog z0(Bundle bundle) {
        b.b.c.d.a aVar = new b.b.c.d.a(g());
        View viewInflate = g().getLayoutInflater().inflate(R.layout.edit_name, (ViewGroup) null);
        this.m0 = (Button) viewInflate.findViewById(R.id.btnCancel);
        this.n0 = (Button) viewInflate.findViewById(R.id.btnConfirm);
        EditText editText = (EditText) viewInflate.findViewById(R.id.editTitle);
        this.l0 = editText;
        editText.requestFocus();
        Context contextK = k();
        k();
        ((InputMethodManager) contextK.getSystemService("input_method")).toggleSoftInput(1, 0);
        this.m0.setOnClickListener(new a());
        this.n0.setOnClickListener(new b());
        aVar.f712a.p = viewInflate;
        return aVar.a();
    }
}
