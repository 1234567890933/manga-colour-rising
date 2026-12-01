.class public Le/a/a/r;
.super Landroidx/recyclerview/widget/RecyclerView$e;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le/a/a/r$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$e<",
        "Le/a/a/r$a;",
        ">;"
    }
.end annotation


# instance fields
.field public c:[Ljava/lang/String;

.field public d:I

.field public e:Landroid/content/Context;

.field public f:Landroid/content/res/AssetManager;

.field public g:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$e;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Le/a/a/r;->g:Z

    iput-object p1, p0, Le/a/a/r;->e:Landroid/content/Context;

    iput v0, p0, Le/a/a/r;->d:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;I)V
    .locals 1

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$e;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Le/a/a/r;->g:Z

    iput p2, p0, Le/a/a/r;->d:I

    iput-object p1, p0, Le/a/a/r;->e:Landroid/content/Context;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Z)V
    .locals 1

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$e;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Le/a/a/r;->g:Z

    iput-object p1, p0, Le/a/a/r;->e:Landroid/content/Context;

    iput-boolean p2, p0, Le/a/a/r;->g:Z

    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    iget-object v0, p0, Le/a/a/r;->c:[Ljava/lang/String;

    array-length v0, v0

    return v0
.end method

.method public c(Landroidx/recyclerview/widget/RecyclerView$a0;I)V
    .locals 2

    check-cast p1, Le/a/a/r$a;

    const-string v0, "PelletRecViewAdapter"

    const-string v1, "onBindViewHolder:Called"

    .line 1
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :try_start_0
    iget-object v0, p0, Le/a/a/r;->f:Landroid/content/res/AssetManager;

    iget-object v1, p0, Le/a/a/r;->c:[Ljava/lang/String;

    aget-object v1, v1, p2

    invoke-virtual {v0, v1}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v0

    invoke-static {v0}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object v0

    .line 2
    iget-object v1, p1, Le/a/a/r$a;->u:Landroid/widget/ImageView;

    .line 3
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/io/IOException;->printStackTrace()V

    :goto_0
    iget v0, p0, Le/a/a/r;->d:I

    if-eq v0, p2, :cond_0

    .line 4
    iget-object p1, p1, Le/a/a/r$a;->t:Landroidx/cardview/widget/CardView;

    const p2, 0x7f0600e7

    goto :goto_1

    :cond_0
    iget-object p1, p1, Le/a/a/r$a;->t:Landroidx/cardview/widget/CardView;

    const p2, 0x7f0600ea

    .line 5
    :goto_1
    invoke-virtual {p1, p2}, Landroid/widget/FrameLayout;->setBackgroundResource(I)V

    return-void
.end method

.method public d(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$a0;
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p2

    const v0, 0x7f0d0040

    const/4 v1, 0x0

    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p2

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object p1

    iput-object p1, p0, Le/a/a/r;->f:Landroid/content/res/AssetManager;

    new-instance p1, Le/a/a/r$a;

    invoke-direct {p1, p0, p2}, Le/a/a/r$a;-><init>(Le/a/a/r;Landroid/view/View;)V

    return-object p1
.end method

.method public e([Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Le/a/a/r;->c:[Ljava/lang/String;

    .line 1
    iget-object p1, p0, Landroidx/recyclerview/widget/RecyclerView$e;->a:Landroidx/recyclerview/widget/RecyclerView$f;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$f;->b()V

    return-void
.end method
