package b.b.i;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class t0 extends b.j.a.c implements View.OnClickListener {
    public static final /* synthetic */ int z = 0;
    public final SearchView m;
    public final SearchableInfo n;
    public final Context o;
    public final WeakHashMap<String, Drawable.ConstantState> p;
    public final int q;
    public int r;
    public ColorStateList s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f1061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextView f1062b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ImageView f1063c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ImageView f1064d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ImageView f1065e;

        public a(View view) {
            this.f1061a = (TextView) view.findViewById(R.id.text1);
            this.f1062b = (TextView) view.findViewById(R.id.text2);
            this.f1063c = (ImageView) view.findViewById(R.id.icon1);
            this.f1064d = (ImageView) view.findViewById(R.id.icon2);
            this.f1065e = (ImageView) view.findViewById(tech.maryandrew.mangacolorizer.R.id.edit_query);
        }
    }

    public t0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.r = 1;
        this.t = -1;
        this.u = -1;
        this.v = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.m = searchView;
        this.n = searchableInfo;
        this.q = searchView.getSuggestionCommitIconResId();
        this.o = context;
        this.p = weakHashMap;
    }

    public static String l(Cursor cursor, int i) {
        if (i == -1) {
            return null;
        }
        try {
            return cursor.getString(i);
        } catch (Exception e2) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e2);
            return null;
        }
    }

    @Override // b.j.a.a
    public void a(View view, Context context, Cursor cursor) throws FileNotFoundException {
        Drawable drawableG;
        String string;
        Drawable drawable;
        CharSequence charSequenceL;
        a aVar = (a) view.getTag();
        int i = this.y;
        int i2 = i != -1 ? cursor.getInt(i) : 0;
        if (aVar.f1061a != null) {
            String strL = l(cursor, this.t);
            TextView textView = aVar.f1061a;
            textView.setText(strL);
            textView.setVisibility(TextUtils.isEmpty(strL) ? 8 : 0);
        }
        if (aVar.f1062b != null) {
            String strL2 = l(cursor, this.v);
            if (strL2 != null) {
                if (this.s == null) {
                    TypedValue typedValue = new TypedValue();
                    this.o.getTheme().resolveAttribute(tech.maryandrew.mangacolorizer.R.attr.textColorSearchUrl, typedValue, true);
                    this.s = this.o.getResources().getColorStateList(typedValue.resourceId);
                }
                SpannableString spannableString = new SpannableString(strL2);
                spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.s, null), 0, strL2.length(), 33);
                charSequenceL = spannableString;
            } else {
                charSequenceL = l(cursor, this.u);
            }
            if (TextUtils.isEmpty(charSequenceL)) {
                TextView textView2 = aVar.f1061a;
                if (textView2 != null) {
                    textView2.setSingleLine(false);
                    aVar.f1061a.setMaxLines(2);
                }
            } else {
                TextView textView3 = aVar.f1061a;
                if (textView3 != null) {
                    textView3.setSingleLine(true);
                    aVar.f1061a.setMaxLines(1);
                }
            }
            TextView textView4 = aVar.f1062b;
            textView4.setText(charSequenceL);
            textView4.setVisibility(TextUtils.isEmpty(charSequenceL) ? 8 : 0);
        }
        ImageView imageView = aVar.f1063c;
        if (imageView != null) {
            int i3 = this.w;
            if (i3 == -1) {
                drawableG = null;
            } else {
                drawableG = g(cursor.getString(i3));
                if (drawableG == null) {
                    ComponentName searchActivity = this.n.getSearchActivity();
                    String strFlattenToShortString = searchActivity.flattenToShortString();
                    if (this.p.containsKey(strFlattenToShortString)) {
                        Drawable.ConstantState constantState = this.p.get(strFlattenToShortString);
                        drawableG = constantState == null ? null : constantState.newDrawable(this.o.getResources());
                    } else {
                        PackageManager packageManager = this.o.getPackageManager();
                        try {
                            ActivityInfo activityInfo = packageManager.getActivityInfo(searchActivity, 128);
                            int iconResource = activityInfo.getIconResource();
                            if (iconResource != 0) {
                                drawable = packageManager.getDrawable(searchActivity.getPackageName(), iconResource, activityInfo.applicationInfo);
                                if (drawable == null) {
                                    string = "Invalid icon resource " + iconResource + " for " + searchActivity.flattenToShortString();
                                    Log.w("SuggestionsAdapter", string);
                                    drawable = null;
                                }
                            } else {
                                drawable = null;
                            }
                        } catch (PackageManager.NameNotFoundException e2) {
                            string = e2.toString();
                        }
                        this.p.put(strFlattenToShortString, drawable == null ? null : drawable.getConstantState());
                        drawableG = drawable;
                    }
                    if (drawableG == null) {
                        drawableG = this.o.getPackageManager().getDefaultActivityIcon();
                    }
                }
            }
            imageView.setImageDrawable(drawableG);
            if (drawableG == null) {
                imageView.setVisibility(4);
            } else {
                imageView.setVisibility(0);
                drawableG.setVisible(false, false);
                drawableG.setVisible(true, false);
            }
        }
        ImageView imageView2 = aVar.f1064d;
        if (imageView2 != null) {
            int i4 = this.x;
            Drawable drawableG2 = i4 != -1 ? g(cursor.getString(i4)) : null;
            imageView2.setImageDrawable(drawableG2);
            if (drawableG2 == null) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                drawableG2.setVisible(false, false);
                drawableG2.setVisible(true, false);
            }
        }
        int i5 = this.r;
        if (i5 != 2 && (i5 != 1 || (i2 & 1) == 0)) {
            aVar.f1065e.setVisibility(8);
            return;
        }
        aVar.f1065e.setVisibility(0);
        aVar.f1065e.setTag(aVar.f1061a.getText());
        aVar.f1065e.setOnClickListener(this);
    }

    @Override // b.j.a.a
    public void b(Cursor cursor) {
        try {
            super.b(cursor);
            if (cursor != null) {
                this.t = cursor.getColumnIndex("suggest_text_1");
                this.u = cursor.getColumnIndex("suggest_text_2");
                this.v = cursor.getColumnIndex("suggest_text_2_url");
                this.w = cursor.getColumnIndex("suggest_icon_1");
                this.x = cursor.getColumnIndex("suggest_icon_2");
                this.y = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e2) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e2);
        }
    }

    @Override // b.j.a.a
    public CharSequence c(Cursor cursor) {
        String strL;
        String strL2;
        if (cursor == null) {
            return null;
        }
        String strL3 = l(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (strL3 != null) {
            return strL3;
        }
        if (this.n.shouldRewriteQueryFromData() && (strL2 = l(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return strL2;
        }
        if (!this.n.shouldRewriteQueryFromText() || (strL = l(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return strL;
    }

    @Override // b.j.a.c, b.j.a.a
    public View d(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewInflate = this.l.inflate(this.j, viewGroup, false);
        viewInflate.setTag(new a(viewInflate));
        ((ImageView) viewInflate.findViewById(tech.maryandrew.mangacolorizer.R.id.edit_query)).setImageResource(this.q);
        return viewInflate;
    }

    public Drawable e(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException(c.a.a.a.a.s("No authority: ", uri));
        }
        try {
            Resources resourcesForApplication = this.o.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException(c.a.a.a.a.s("No path: ", uri));
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException(c.a.a.a.a.s("Single path segment is not a resource ID: ", uri));
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException(c.a.a.a.a.s("More than two path segments: ", uri));
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException(c.a.a.a.a.s("No resource found for: ", uri));
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException(c.a.a.a.a.s("No package found for authority: ", uri));
        }
    }

    public final Drawable g(String str) throws FileNotFoundException {
        Drawable drawableE = null;
        if (str != null && !str.isEmpty() && !"0".equals(str)) {
            try {
                int i = Integer.parseInt(str);
                String str2 = "android.resource://" + this.o.getPackageName() + "/" + i;
                Drawable.ConstantState constantState = this.p.get(str2);
                Drawable drawableNewDrawable = constantState == null ? null : constantState.newDrawable();
                if (drawableNewDrawable != null) {
                    return drawableNewDrawable;
                }
                Context context = this.o;
                Object obj = b.i.c.a.f1379a;
                Drawable drawableB = b.i.c.a.c.b(context, i);
                if (drawableB != null) {
                    this.p.put(str2, drawableB.getConstantState());
                }
                return drawableB;
            } catch (Resources.NotFoundException unused) {
                Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
                return null;
            } catch (NumberFormatException unused2) {
                Drawable.ConstantState constantState2 = this.p.get(str);
                Drawable drawableNewDrawable2 = constantState2 == null ? null : constantState2.newDrawable();
                if (drawableNewDrawable2 != null) {
                    return drawableNewDrawable2;
                }
                Uri uri = Uri.parse(str);
                try {
                    if ("android.resource".equals(uri.getScheme())) {
                        try {
                            drawableE = e(uri);
                        } catch (Resources.NotFoundException unused3) {
                            throw new FileNotFoundException("Resource does not exist: " + uri);
                        }
                    } else {
                        InputStream inputStreamOpenInputStream = this.o.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream == null) {
                            throw new FileNotFoundException("Failed to open " + uri);
                        }
                        try {
                            Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e2) {
                                Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e2);
                            }
                            drawableE = drawableCreateFromStream;
                        } catch (Throwable th) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e3) {
                                Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e3);
                            }
                            throw th;
                        }
                    }
                } catch (FileNotFoundException e4) {
                    Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e4.getMessage());
                }
                if (drawableE != null) {
                    this.p.put(str, drawableE.getConstantState());
                }
            }
        }
        return drawableE;
    }

    @Override // b.j.a.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i, view, viewGroup);
        } catch (RuntimeException e2) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e2);
            View viewInflate = this.l.inflate(this.k, viewGroup, false);
            if (viewInflate != null) {
                ((a) viewInflate.getTag()).f1061a.setText(e2.toString());
            }
            return viewInflate;
        }
    }

    @Override // b.j.a.a, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i, view, viewGroup);
        } catch (RuntimeException e2) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e2);
            View viewD = d(this.o, this.f1608d, viewGroup);
            ((a) viewD.getTag()).f1061a.setText(e2.toString());
            return viewD;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    public Cursor i(SearchableInfo searchableInfo, String str, int i) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i));
        }
        return this.o.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    public final void m(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras == null || extras.getBoolean("in_progress")) {
        }
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        m(this.f1608d);
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        m(this.f1608d);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.m.x((CharSequence) tag);
        }
    }
}
