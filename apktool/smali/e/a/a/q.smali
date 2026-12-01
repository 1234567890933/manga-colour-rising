.class public Le/a/a/q;
.super Landroidx/recyclerview/widget/RecyclerView$e;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le/a/a/q$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$e<",
        "Le/a/a/q$a;",
        ">;"
    }
.end annotation


# static fields
.field public static f:I


# instance fields
.field public c:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public d:Ljava/io/File;

.field public e:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$e;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Le/a/a/q;->c:Ljava/util/ArrayList;

    iput-object p1, p0, Le/a/a/q;->e:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    sget v0, Le/a/a/q;->f:I

    return v0
.end method

.method public c(Landroidx/recyclerview/widget/RecyclerView$a0;I)V
    .locals 6

    check-cast p1, Le/a/a/q$a;

    const-string v0, "PageRecViewAdapter"

    const-string v1, "onBindViewHolder:Called"

    .line 1
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, Ljava/io/File;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Le/a/a/q;->d:Ljava/io/File;

    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "/"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v2, Ljava/text/DecimalFormat;

    const-string v3, "000"

    invoke-direct {v2, v3}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    add-int/lit8 v3, p2, 0x1

    int-to-long v3, v3

    invoke-virtual {v2, v3, v4}, Ljava/text/DecimalFormat;->format(J)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ".jpeg"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 2
    iget-object v1, p1, Le/a/a/q$a;->t:Landroidx/cardview/widget/CardView;

    const/4 v2, 0x0

    .line 3
    invoke-virtual {v1, v2}, Landroid/widget/FrameLayout;->setClickable(Z)V

    :try_start_0
    iget-object v1, p0, Le/a/a/q;->e:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    invoke-static {v0}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    move-result-object v3

    invoke-virtual {v1, v3}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    iget-object v1, p0, Le/a/a/q;->e:Landroid/content/Context;

    invoke-static {v1}, Lc/b/a/b;->d(Landroid/content/Context;)Lc/b/a/h;

    move-result-object v1

    invoke-virtual {v1}, Lc/b/a/h;->k()Lc/b/a/g;

    move-result-object v1

    new-instance v3, Lc/b/a/q/d;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Lc/b/a/q/d;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v1, v3}, Lc/b/a/p/a;->k(Lc/b/a/l/m;)Lc/b/a/p/a;

    move-result-object v1

    check-cast v1, Lc/b/a/g;

    .line 4
    iput-object v0, v1, Lc/b/a/g;->G:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-boolean v0, v1, Lc/b/a/g;->J:Z

    .line 5
    iget-object v3, p1, Le/a/a/q$a;->u:Landroid/widget/ImageView;

    .line 6
    invoke-virtual {v1, v3}, Lc/b/a/g;->s(Landroid/widget/ImageView;)Lc/b/a/p/h/i;

    .line 7
    iget-object v1, p1, Le/a/a/q$a;->u:Landroid/widget/ImageView;

    .line 8
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 9
    iget-object v1, p1, Le/a/a/q$a;->t:Landroidx/cardview/widget/CardView;

    .line 10
    invoke-virtual {v1, v0}, Landroid/widget/FrameLayout;->setClickable(Z)V

    .line 11
    iget-object v0, p1, Le/a/a/q$a;->t:Landroidx/cardview/widget/CardView;

    .line 12
    new-instance v1, Le/a/a/p;

    invoke-direct {v1, p0, p2}, Le/a/a/p;-><init>(Le/a/a/q;I)V

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 13
    iget-object v1, p1, Le/a/a/q$a;->v:Landroid/widget/ProgressBar;

    mul-int/lit8 p2, p2, 0x64

    .line 14
    sget v2, Le/a/a/q;->f:I

    div-int/2addr p2, v2

    invoke-virtual {v1, p2}, Landroid/widget/ProgressBar;->setProgress(I)V

    invoke-virtual {v0}, Ljava/io/FileNotFoundException;->printStackTrace()V

    .line 15
    iget-object p2, p1, Le/a/a/q$a;->u:Landroid/widget/ImageView;

    const/16 v0, 0x8

    .line 16
    invoke-virtual {p2, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    :goto_0
    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p2

    iget p2, p2, Landroid/util/DisplayMetrics;->widthPixels:I

    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->heightPixels:I

    invoke-static {p2, v0}, Ljava/lang/Math;->min(II)I

    move-result p2

    div-int/lit8 p2, p2, 0x3

    .line 17
    iget-object p1, p1, Le/a/a/q$a;->t:Landroidx/cardview/widget/CardView;

    .line 18
    new-instance v0, Landroid/view/ViewGroup$LayoutParams;

    invoke-direct {v0, p2, p2}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {p1, v0}, Landroid/widget/FrameLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-void
.end method

.method public d(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$a0;
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p2

    const v0, 0x7f0d003f

    const/4 v1, 0x0

    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    new-instance p2, Le/a/a/q$a;

    invoke-direct {p2, p0, p1}, Le/a/a/q$a;-><init>(Le/a/a/q;Landroid/view/View;)V

    return-object p2
.end method
