package tech.maryandrew.mangacolorizer;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import b.b.c.g;

/* JADX INFO: loaded from: classes.dex */
public class SelectMultipleActivity extends g {
    public static boolean o = false;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SelectMultipleActivity.this.onBackPressed();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SelectMultipleActivity.this.onBackPressed();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AddFileActivity.k0 = false;
        if (o) {
            Toast.makeText(this, getString(R.string.processFinished), 0).show();
            Intent intent = new Intent(this, (Class<?>) BookActivity.class);
            intent.addFlags(335544320);
            Utils.f();
            intent.putExtra("bookName", Utils.i.f10848a);
            startActivity(intent);
        }
        this.g.a();
    }

    @Override // b.m.b.p, androidx.activity.ComponentActivity, b.i.b.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        o = false;
        super.onCreate(bundle);
        setContentView(R.layout.fragment_image_selecting_warning);
        ((RelativeLayout) findViewById(R.id.realBack)).setOnClickListener(new a());
        ImageView imageView = (ImageView) findViewById(R.id.gifDragSelect);
        ImageView imageView2 = (ImageView) findViewById(R.id.gifClickSelect);
        getAssets();
        c.b.a.b.e(this).l().u(Integer.valueOf(R.raw.click_select)).s(imageView2);
        c.b.a.b.e(this).l().u(Integer.valueOf(R.raw.drag_select)).s(imageView);
        ImageView imageView3 = (ImageView) findViewById(R.id.btnback);
        imageView3.setVisibility(0);
        imageView3.setOnClickListener(new b());
        int[] iArr = {R.id.shadeWarning, R.id.space, R.id.checkBoxCard};
        for (int i = 0; i < 3; i++) {
            try {
                findViewById(iArr[i]).setVisibility(8);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
