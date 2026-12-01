.class public Ltech/maryandrew/mangacolorizer/AddFileActivity;
.super Lb/b/c/g;
.source ""

# interfaces
.implements Le/a/a/n$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ltech/maryandrew/mangacolorizer/AddFileActivity$p;
    }
.end annotation


# static fields
.field public static Y:Landroid/widget/TextView;

.field public static Z:Landroid/widget/FrameLayout;

.field public static a0:Landroid/widget/FrameLayout;

.field public static b0:Landroid/widget/ImageView;

.field public static c0:Landroid/widget/ImageView;

.field public static d0:Landroid/widget/ImageView;

.field public static e0:Landroid/widget/ImageView;

.field public static f0:Landroid/widget/ProgressBar;

.field public static g0:I

.field public static h0:Ltech/maryandrew/mangacolorizer/AddFileActivity$p;

.field public static i0:Ljava/io/File;

.field public static j0:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroid/net/Uri;",
            ">;"
        }
    .end annotation
.end field

.field public static k0:Z


# instance fields
.field public A:Landroid/widget/ImageView;

.field public B:Landroid/widget/RelativeLayout;

.field public C:Landroid/widget/RelativeLayout;

.field public D:Landroidx/core/widget/NestedScrollView;

.field public E:Landroid/graphics/Bitmap;

.field public F:Landroid/widget/ImageView;

.field public G:Landroid/widget/ImageView;

.field public H:Z

.field public I:Landroid/widget/RelativeLayout;

.field public J:Landroid/widget/FrameLayout;

.field public K:[I

.field public L:[Ljava/lang/String;

.field public M:Landroid/widget/RelativeLayout;

.field public N:Landroid/widget/ImageView;

.field public O:Le/a/a/q;

.field public P:Le/a/a/r;

.field public Q:Ljava/lang/String;

.field public R:Z

.field public S:I

.field public T:I

.field public U:I

.field public V:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public W:Landroid/widget/TextView;

.field public X:Lc/d/b/a/a/y/b;

.field public o:Landroid/widget/Button;

.field public p:Landroid/widget/Button;

.field public q:Landroid/widget/Button;

.field public r:Landroidx/cardview/widget/CardView;

.field public s:Landroid/widget/TextView;

.field public t:Landroid/widget/TextView;

.field public u:Landroid/widget/ProgressBar;

.field public v:Landroid/widget/EditText;

.field public w:Landroidx/recyclerview/widget/RecyclerView;

.field public x:Landroidx/recyclerview/widget/RecyclerView;

.field public y:Landroid/widget/FrameLayout;

.field public z:Landroid/widget/TextView;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-class v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;

    const/4 v0, -0x1

    sput v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->g0:I

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->j0:Ljava/util/ArrayList;

    const/4 v0, 0x0

    sput-boolean v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->k0:Z

    const-string v0, "native-lib"

    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lb/b/c/g;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->H:Z

    new-instance v1, Le/a/a/q;

    invoke-direct {v1, p0}, Le/a/a/q;-><init>(Landroid/content/Context;)V

    iput-object v1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->O:Le/a/a/q;

    iput v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->T:I

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->V:Ljava/util/ArrayList;

    return-void
.end method

.method public static A()V
    .locals 2

    sget-object v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->a0:Landroid/widget/FrameLayout;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setVisibility(I)V

    const/4 v0, -0x1

    sput v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->g0:I

    return-void
.end method

.method public static D(Landroid/content/Context;I)V
    .locals 8

    sput p1, Ltech/maryandrew/mangacolorizer/AddFileActivity;->g0:I

    sget-object v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->a0:Landroid/widget/FrameLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setVisibility(I)V

    new-instance v0, Ljava/io/File;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->i0:Ljava/io/File;

    invoke-virtual {v3}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "/"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v4, Ljava/text/DecimalFormat;

    const-string v5, "000"

    invoke-direct {v4, v5}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    add-int/lit8 v5, p1, 0x1

    int-to-long v6, v5

    invoke-virtual {v4, v6, v7}, Ljava/text/DecimalFormat;->format(J)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, ".jpeg"

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    const/4 v4, 0x1

    invoke-static {v4, v4, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v2

    sget-object v4, Ltech/maryandrew/mangacolorizer/AddFileActivity;->Y:Landroid/widget/TextView;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->j0:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v3

    invoke-static {v0}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    move-result-object v0

    invoke-virtual {v3, v0}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object v0

    invoke-static {v0}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object v2

    sget-object v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->f0:Landroid/widget/ProgressBar;

    const/16 v3, 0x8

    invoke-virtual {v0, v3}, Landroid/widget/ProgressBar;->setVisibility(I)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    :try_start_1
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    sget-object v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->j0:Ljava/util/ArrayList;

    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/net/Uri;

    invoke-virtual {v0, p1}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object p1

    invoke-static {p1}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object v2

    sget-object p1, Ltech/maryandrew/mangacolorizer/AddFileActivity;->f0:Landroid/widget/ProgressBar;

    invoke-virtual {p1, v1}, Landroid/widget/ProgressBar;->setVisibility(I)V
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :goto_0
    sget-object p1, Ltech/maryandrew/mangacolorizer/AddFileActivity;->b0:Landroid/widget/ImageView;

    new-instance v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$c;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/AddFileActivity$c;-><init>(Landroid/content/Context;)V

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    sget-object p1, Ltech/maryandrew/mangacolorizer/AddFileActivity;->d0:Landroid/widget/ImageView;

    new-instance v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$d;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/AddFileActivity$d;-><init>(Landroid/content/Context;)V

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    sget-object p1, Ltech/maryandrew/mangacolorizer/AddFileActivity;->c0:Landroid/widget/ImageView;

    new-instance v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$e;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/AddFileActivity$e;-><init>(Landroid/content/Context;)V

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    sget-object p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->e0:Landroid/widget/ImageView;

    new-instance p1, Ltech/maryandrew/mangacolorizer/AddFileActivity$f;

    invoke-direct {p1}, Ltech/maryandrew/mangacolorizer/AddFileActivity$f;-><init>()V

    invoke-virtual {p0, p1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    sget-object p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->b0:Landroid/widget/ImageView;

    invoke-virtual {p0, v2}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    return-void
.end method

.method public static y(Ltech/maryandrew/mangacolorizer/AddFileActivity;Landroid/content/ContentResolver;Landroid/net/Uri;)Ljava/lang/String;
    .locals 6

    .line 1
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p1

    move-object v1, p2

    invoke-virtual/range {v0 .. v5}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object p0

    const-string p1, "_display_name"

    invoke-interface {p0, p1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result p1

    invoke-interface {p0}, Landroid/database/Cursor;->moveToFirst()Z

    invoke-interface {p0, p1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    return-object p1
.end method


# virtual methods
.method public final B()V
    .locals 3

    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.GET_CONTENT"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v1, "image/*"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "android.intent.extra.ALLOW_MULTIPLE"

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V

    return-void
.end method

.method public final C(Ljava/lang/String;)V
    .locals 4

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->v:Landroid/widget/EditText;

    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    .line 1
    sget-object v0, Ltech/maryandrew/mangacolorizer/Utils;->f:Ljava/util/HashMap;

    if-eqz v0, :cond_1

    const/4 v1, 0x0

    move-object v2, p1

    .line 2
    :goto_0
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    add-int/lit8 v1, v1, 0x1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " ("

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ")"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_0

    :cond_0
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->v:Landroid/widget/EditText;

    invoke-virtual {p1, v2}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    return-void
.end method

.method public g(Z)V
    .locals 2

    xor-int/lit8 p1, p1, 0x1

    .line 1
    sput-boolean p1, Ltech/maryandrew/mangacolorizer/Utils;->c:Z

    const/4 v0, 0x0

    const-string v1, "shared preferences"

    invoke-virtual {p0, v1, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    new-instance v1, Lc/d/e/i;

    invoke-direct {v1}, Lc/d/e/i;-><init>()V

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {v1, p1}, Lc/d/e/i;->f(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "showSelectionWarning"

    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 2
    invoke-virtual {p0}, Ltech/maryandrew/mangacolorizer/AddFileActivity;->B()V

    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 9

    invoke-super {p0, p1, p2, p3}, Lb/m/b/p;->onActivityResult(IILandroid/content/Intent;)V

    const/4 v0, -0x1

    const/4 v1, 0x0

    if-ne p2, v0, :cond_5

    if-nez p1, :cond_5

    const v2, 0x7f12009a

    invoke-virtual {p0, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Ltech/maryandrew/mangacolorizer/AddFileActivity;->C(Ljava/lang/String;)V

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    sput-object v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->j0:Ljava/util/ArrayList;

    iget-object v3, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->W:Landroid/widget/TextView;

    const-string v4, ""

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p3}, Landroid/content/Intent;->getClipData()Landroid/content/ClipData;

    move-result-object v3

    const v5, 0x7f120062

    if-eqz v3, :cond_2

    invoke-virtual {p3}, Landroid/content/Intent;->getClipData()Landroid/content/ClipData;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/ClipData;->getItemCount()I

    move-result v3

    move v6, v1

    :goto_0
    if-ge v6, v3, :cond_0

    invoke-virtual {p3}, Landroid/content/Intent;->getClipData()Landroid/content/ClipData;

    move-result-object v7

    invoke-virtual {v7, v6}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    move-result-object v7

    invoke-virtual {v7}, Landroid/content/ClipData$Item;->getUri()Landroid/net/Uri;

    move-result-object v7

    sget-object v8, Ltech/maryandrew/mangacolorizer/AddFileActivity;->j0:Ljava/util/ArrayList;

    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_0
    const-string v3, "shared preferences"

    .line 1
    invoke-virtual {p0, v3, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v3

    const-string v6, "isSortingPages"

    invoke-interface {v3, v6, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v3

    sput-boolean v3, Ltech/maryandrew/mangacolorizer/Utils;->a:Z

    if-eqz v3, :cond_1

    .line 2
    sget-object v3, Ltech/maryandrew/mangacolorizer/AddFileActivity;->j0:Ljava/util/ArrayList;

    new-instance v6, Ltech/maryandrew/mangacolorizer/AddFileActivity$a;

    invoke-direct {v6, p0}, Ltech/maryandrew/mangacolorizer/AddFileActivity$a;-><init>(Ltech/maryandrew/mangacolorizer/AddFileActivity;)V

    invoke-static {v3, v6}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    :cond_1
    iget-object v3, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->W:Landroid/widget/TextView;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    goto :goto_1

    :cond_2
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v3

    if-eqz v3, :cond_3

    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v3

    sget-object v6, Ltech/maryandrew/mangacolorizer/AddFileActivity;->j0:Ljava/util/ArrayList;

    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v3, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->W:Landroid/widget/TextView;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    :goto_1
    invoke-virtual {p0, v5}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " "

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v5, Ltech/maryandrew/mangacolorizer/AddFileActivity;->j0:Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v5

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_3
    :try_start_0
    new-instance v3, Ljava/io/File;

    sget-object v5, Ltech/maryandrew/mangacolorizer/AddFileActivity;->j0:Ljava/util/ArrayList;

    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/net/Uri;

    invoke-virtual {v5}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v3, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v3

    invoke-virtual {v3}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Ltech/maryandrew/mangacolorizer/AddFileActivity;->C(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v3

    invoke-virtual {v3}, Ljava/lang/Exception;->printStackTrace()V

    :goto_2
    iget-object v3, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->v:Landroid/widget/EditText;

    invoke-virtual {v3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    if-ne v3, v4, :cond_4

    invoke-virtual {p0, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Ltech/maryandrew/mangacolorizer/AddFileActivity;->C(Ljava/lang/String;)V

    :cond_4
    iget-object v2, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->B:Landroid/widget/RelativeLayout;

    invoke-virtual {v2, v1}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :cond_5
    if-ne p2, v0, :cond_6

    const/4 p2, 0x4

    if-ne p1, p2, :cond_6

    if-eqz p3, :cond_6

    :try_start_1
    invoke-virtual {p0}, Landroid/app/Activity;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p1

    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object p1

    invoke-static {p1}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object p1

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->E:Landroid/graphics/Bitmap;
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    invoke-static {p0}, Lc/b/a/b;->e(Lb/m/b/p;)Lc/b/a/h;

    move-result-object p1

    invoke-virtual {p1}, Lc/b/a/h;->k()Lc/b/a/g;

    move-result-object p1

    iget-object p2, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->E:Landroid/graphics/Bitmap;

    invoke-virtual {p1, p2}, Lc/b/a/g;->t(Landroid/graphics/Bitmap;)Lc/b/a/g;

    move-result-object p1

    new-instance p2, Lc/b/a/q/d;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p3

    invoke-direct {p2, p3}, Lc/b/a/q/d;-><init>(Ljava/lang/Object;)V

    invoke-virtual {p1, p2}, Lc/b/a/p/a;->k(Lc/b/a/l/m;)Lc/b/a/p/a;

    move-result-object p1

    check-cast p1, Lc/b/a/g;

    iget-object p2, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->G:Landroid/widget/ImageView;

    invoke-virtual {p1, p2}, Lc/b/a/g;->s(Landroid/widget/ImageView;)Lc/b/a/p/h/i;

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->E:Landroid/graphics/Bitmap;

    const/16 p2, 0x200

    invoke-static {p1, p2, p2, v1}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    move-result-object p1

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->E:Landroid/graphics/Bitmap;

    invoke-static {}, Ltech/maryandrew/mangacolorizer/Utils;->f()Ltech/maryandrew/mangacolorizer/Utils;

    move-result-object p1

    iget-object p2, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->E:Landroid/graphics/Bitmap;

    const/high16 p3, 0x41500000    # 13.0f

    .line 3
    invoke-virtual {p1, p2, p2, p3}, Ltech/maryandrew/mangacolorizer/Utils;->blur(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;F)V

    .line 4
    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->I:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v1}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->A:Landroid/widget/ImageView;

    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->F:Landroid/widget/ImageView;

    new-instance p2, Ltech/maryandrew/mangacolorizer/AddFileActivity$b;

    invoke-direct {p2, p0}, Ltech/maryandrew/mangacolorizer/AddFileActivity$b;-><init>(Ltech/maryandrew/mangacolorizer/AddFileActivity;)V

    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->H:Z

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->B:Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v1}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    :cond_6
    return-void
.end method

.method public onBackPressed()V
    .locals 2

    sget v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->g0:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    invoke-static {}, Ltech/maryandrew/mangacolorizer/AddFileActivity;->A()V

    return-void

    .line 1
    :cond_0
    sget-boolean v0, Ltech/maryandrew/mangacolorizer/Utils;->j:Z

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {p0}, Ltech/maryandrew/mangacolorizer/AddFileActivity;->z()V

    goto :goto_0

    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->j0:Ljava/util/ArrayList;

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->W:Landroid/widget/TextView;

    const-string v1, ""

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    new-instance v0, Landroid/content/Intent;

    const-class v1, Ltech/maryandrew/mangacolorizer/MainActivity;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const v1, 0x10008000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    invoke-virtual {p0, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    :goto_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 5

    invoke-super {p0, p1}, Lb/m/b/p;->onCreate(Landroid/os/Bundle;)V

    const p1, 0x7f0d001c

    invoke-virtual {p0, p1}, Lb/b/c/g;->setContentView(I)V

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    const v0, 0x7f0600e6

    invoke-virtual {p0, v0}, Landroid/app/Activity;->getColor(I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/view/Window;->setNavigationBarColor(I)V

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    const/high16 v0, -0x80000000

    invoke-virtual {p1, v0}, Landroid/view/Window;->addFlags(I)V

    invoke-virtual {p0}, Lb/b/c/g;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f060065

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/view/Window;->setStatusBarColor(I)V

    const p1, 0x7f0a004f

    invoke-virtual {p0, p1}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ImageView;

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->N:Landroid/widget/ImageView;

    const p1, 0x7f0a0050

    invoke-virtual {p0, p1}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ImageView;

    const v0, 0x7f0a0051

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->M:Landroid/widget/RelativeLayout;

    const v0, 0x7f0a00d7

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/EditText;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->v:Landroid/widget/EditText;

    const v0, 0x7f0a0181

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->W:Landroid/widget/TextView;

    const v0, 0x7f0a016c

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->o:Landroid/widget/Button;

    const v0, 0x7f0a022e

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->p:Landroid/widget/Button;

    const v0, 0x7f0a0079

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->q:Landroid/widget/Button;

    const v0, 0x7f0a018e

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->w:Landroidx/recyclerview/widget/RecyclerView;

    const v0, 0x7f0a008a

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->z:Landroid/widget/TextView;

    const v0, 0x7f0a00a9

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->B:Landroid/widget/RelativeLayout;

    const v0, 0x7f0a0113

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->G:Landroid/widget/ImageView;

    const v0, 0x7f0a0127

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->I:Landroid/widget/RelativeLayout;

    const v0, 0x7f0a0081

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->F:Landroid/widget/ImageView;

    const v0, 0x7f0a012a

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->A:Landroid/widget/ImageView;

    const v0, 0x7f0a0197

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/FrameLayout;

    sput-object v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->Z:Landroid/widget/FrameLayout;

    const v0, 0x7f0a0193

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/FrameLayout;

    sput-object v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->a0:Landroid/widget/FrameLayout;

    const v0, 0x7f0a007f

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    sput-object v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->c0:Landroid/widget/ImageView;

    const v0, 0x7f0a0082

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    sput-object v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->d0:Landroid/widget/ImageView;

    const v0, 0x7f0a024a

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    sput-object v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->Y:Landroid/widget/TextView;

    const v0, 0x7f0a0078

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    sput-object v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->e0:Landroid/widget/ImageView;

    const v0, 0x7f0a0194

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    sput-object v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->b0:Landroid/widget/ImageView;

    const v0, 0x7f0a0195

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ProgressBar;

    sput-object v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->f0:Landroid/widget/ProgressBar;

    const v0, 0x7f0a0171

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/core/widget/NestedScrollView;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->D:Landroidx/core/widget/NestedScrollView;

    const v0, 0x7f0a00af

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->x:Landroidx/recyclerview/widget/RecyclerView;

    const v0, 0x7f0a024b

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->s:Landroid/widget/TextView;

    const v0, 0x7f0a0235

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->t:Landroid/widget/TextView;

    const v0, 0x7f0a0076

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/cardview/widget/CardView;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->r:Landroidx/cardview/widget/CardView;

    const v0, 0x7f0a0199

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ProgressBar;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->u:Landroid/widget/ProgressBar;

    const v0, 0x7f0a0217

    invoke-virtual {p0, v0}, Lb/b/c/g;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/FrameLayout;

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->y:Landroid/widget/FrameLayout;

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->B:Landroid/widget/RelativeLayout;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->W:Landroid/widget/TextView;

    const-string v2, ""

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 1
    sget-boolean v0, Ltech/maryandrew/mangacolorizer/Utils;->j:Z

    const v2, 0x7f12009a

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->M:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    sget-object v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->Z:Landroid/widget/FrameLayout;

    invoke-virtual {v0, v3}, Landroid/widget/FrameLayout;->setVisibility(I)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->M:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v3}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    invoke-virtual {p0, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ltech/maryandrew/mangacolorizer/AddFileActivity;->C(Ljava/lang/String;)V

    sget-object v0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->Z:Landroid/widget/FrameLayout;

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setVisibility(I)V

    invoke-static {}, Ltech/maryandrew/mangacolorizer/AddFileActivity;->A()V

    .line 3
    :goto_0
    iput-boolean v3, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->H:Z

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->I:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->A:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 4
    invoke-virtual {p0, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ltech/maryandrew/mangacolorizer/AddFileActivity;->C(Ljava/lang/String;)V

    .line 5
    new-instance v0, Le/a/a/r;

    .line 6
    sget-boolean v1, Ltech/maryandrew/mangacolorizer/Utils;->a:Z

    const-string v1, "shared preferences"

    invoke-virtual {p0, v1, v3}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v1

    const-string v2, "lastSelectedPellet"

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    sput v1, Ltech/maryandrew/mangacolorizer/Utils;->b:I

    .line 7
    invoke-direct {v0, p0, v1}, Le/a/a/r;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->P:Le/a/a/r;

    invoke-virtual {p0}, Landroid/app/Activity;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v0

    :try_start_0
    const-string v1, "pellets"

    invoke-virtual {v0, v1}, Landroid/content/res/AssetManager;->list(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->L:[Ljava/lang/String;

    invoke-static {v0}, Ljava/util/Arrays;->sort([Ljava/lang/Object;)V

    move v0, v3

    :goto_1
    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->L:[Ljava/lang/String;

    array-length v2, v1

    if-ge v0, v2, :cond_1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "pellets/"

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->L:[Ljava/lang/String;

    aget-object v4, v4, v0

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    aput-object v2, v1, v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :catch_0
    :cond_1
    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->P:Le/a/a/r;

    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->L:[Ljava/lang/String;

    invoke-virtual {v0, v1}, Le/a/a/r;->e([Ljava/lang/String;)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->w:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->P:Le/a/a/r;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$e;)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->w:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-direct {v1, v3, v3}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(IZ)V

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$m;)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->w:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->P:Le/a/a/r;

    .line 8
    iget v1, v1, Le/a/a/r;->d:I

    add-int/lit8 v1, v1, -0x1

    .line 9
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->i0(I)V

    .line 10
    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->o:Landroid/widget/Button;

    new-instance v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$g;

    invoke-direct {v1, p0}, Ltech/maryandrew/mangacolorizer/AddFileActivity$g;-><init>(Ltech/maryandrew/mangacolorizer/AddFileActivity;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->z:Landroid/widget/TextView;

    new-instance v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$h;

    invoke-direct {v1, p0}, Ltech/maryandrew/mangacolorizer/AddFileActivity$h;-><init>(Ltech/maryandrew/mangacolorizer/AddFileActivity;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->q:Landroid/widget/Button;

    new-instance v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;

    invoke-direct {v1, p0}, Ltech/maryandrew/mangacolorizer/AddFileActivity$i;-><init>(Ltech/maryandrew/mangacolorizer/AddFileActivity;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->p:Landroid/widget/Button;

    new-instance v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$j;

    invoke-direct {v1, p0}, Ltech/maryandrew/mangacolorizer/AddFileActivity$j;-><init>(Ltech/maryandrew/mangacolorizer/AddFileActivity;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->r:Landroidx/cardview/widget/CardView;

    new-instance v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$k;

    invoke-direct {v1, p0}, Ltech/maryandrew/mangacolorizer/AddFileActivity$k;-><init>(Ltech/maryandrew/mangacolorizer/AddFileActivity;)V

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->N:Landroid/widget/ImageView;

    new-instance v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$l;

    invoke-direct {v1, p0}, Ltech/maryandrew/mangacolorizer/AddFileActivity$l;-><init>(Ltech/maryandrew/mangacolorizer/AddFileActivity;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance v0, Ltech/maryandrew/mangacolorizer/AddFileActivity$m;

    invoke-direct {v0, p0}, Ltech/maryandrew/mangacolorizer/AddFileActivity$m;-><init>(Ltech/maryandrew/mangacolorizer/AddFileActivity;)V

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public onRestoreInstanceState(Landroid/os/Bundle;)V
    .locals 1

    invoke-super {p0, p1}, Landroid/app/Activity;->onRestoreInstanceState(Landroid/os/Bundle;)V

    const-string v0, "progress"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result p1

    iput p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->T:I

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->u:Landroid/widget/ProgressBar;

    invoke-virtual {v0, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2

    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->onSaveInstanceState(Landroid/os/Bundle;)V

    iget v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity;->T:I

    const-string v1, "progress"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    return-void
.end method

.method public final native resize(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V
.end method

.method public final z()V
    .locals 4

    new-instance v0, Lb/b/c/d$a;

    invoke-direct {v0, p0}, Lb/b/c/d$a;-><init>(Landroid/content/Context;)V

    const v1, 0x7f1200da

    invoke-virtual {v0, v1}, Lb/b/c/d$a;->e(I)Lb/b/c/d$a;

    .line 1
    iget-object v1, v0, Lb/b/c/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iget-object v2, v1, Landroidx/appcompat/app/AlertController$b;->a:Landroid/content/Context;

    const v3, 0x7f1200d9

    invoke-virtual {v2, v3}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object v2

    iput-object v2, v1, Landroidx/appcompat/app/AlertController$b;->g:Ljava/lang/CharSequence;

    .line 2
    new-instance v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$o;

    invoke-direct {v1, p0}, Ltech/maryandrew/mangacolorizer/AddFileActivity$o;-><init>(Ltech/maryandrew/mangacolorizer/AddFileActivity;)V

    const v2, 0x7f12003e

    invoke-virtual {v0, v2, v1}, Lb/b/c/d$a;->c(ILandroid/content/DialogInterface$OnClickListener;)Lb/b/c/d$a;

    new-instance v1, Ltech/maryandrew/mangacolorizer/AddFileActivity$n;

    invoke-direct {v1, p0}, Ltech/maryandrew/mangacolorizer/AddFileActivity$n;-><init>(Ltech/maryandrew/mangacolorizer/AddFileActivity;)V

    const v2, 0x7f120056

    invoke-virtual {v0, v2, v1}, Lb/b/c/d$a;->b(ILandroid/content/DialogInterface$OnClickListener;)Lb/b/c/d$a;

    invoke-virtual {v0}, Lb/b/c/d$a;->f()Lb/b/c/d;

    return-void
.end method
