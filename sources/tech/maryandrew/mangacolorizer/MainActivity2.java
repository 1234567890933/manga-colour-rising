package tech.maryandrew.mangacolorizer;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import b.b.c.g;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity2 extends g {
    public RelativeLayout o;
    public RelativeLayout p;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MainActivity2.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://mangacolorizer.maryandrew.tech/New%20privacy.html")));
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MainActivity2.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://mangacolorizer.maryandrew.tech/new%20terms.html")));
        }
    }

    @Override // b.m.b.p, androidx.activity.ComponentActivity, b.i.b.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_main2);
        this.p = (RelativeLayout) findViewById(R.id.privacy);
        this.o = (RelativeLayout) findViewById(R.id.terms);
        this.p.setOnClickListener(new a());
        this.o.setOnClickListener(new b());
    }
}
