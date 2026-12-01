.class public Le/a/a/r$a$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le/a/a/r$a;-><init>(Le/a/a/r;Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Le/a/a/r$a;


# direct methods
.method public constructor <init>(Le/a/a/r$a;Le/a/a/r;)V
    .locals 0

    iput-object p1, p0, Le/a/a/r$a$a;->b:Le/a/a/r$a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    iget-object p1, p0, Le/a/a/r$a$a;->b:Le/a/a/r$a;

    iget-object v0, p1, Le/a/a/r$a;->v:Le/a/a/r;

    .line 1
    iget v0, v0, Le/a/a/r;->d:I

    .line 2
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$a0;->e()I

    move-result p1

    const/4 v1, 0x1

    if-eq v0, p1, :cond_1

    iget-object p1, p0, Le/a/a/r$a$a;->b:Le/a/a/r$a;

    iget-object p1, p1, Le/a/a/r$a;->v:Le/a/a/r;

    .line 3
    iget v0, p1, Le/a/a/r;->d:I

    const/4 v2, -0x1

    if-eq v0, v2, :cond_0

    .line 4
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$e;->a:Landroidx/recyclerview/widget/RecyclerView$f;

    invoke-virtual {p1, v0, v1}, Landroidx/recyclerview/widget/RecyclerView$f;->c(II)V

    .line 5
    :cond_0
    iget-object p1, p0, Le/a/a/r$a$a;->b:Le/a/a/r$a;

    iget-object v0, p1, Le/a/a/r$a;->v:Le/a/a/r;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$a0;->e()I

    move-result p1

    .line 6
    iput p1, v0, Le/a/a/r;->d:I

    .line 7
    iget-object p1, p0, Le/a/a/r$a$a;->b:Le/a/a/r$a;

    .line 8
    iget-object p1, p1, Le/a/a/r$a;->t:Landroidx/cardview/widget/CardView;

    const v0, 0x7f0600ea

    .line 9
    invoke-virtual {p1, v0}, Landroid/widget/FrameLayout;->setBackgroundResource(I)V

    :cond_1
    iget-object p1, p0, Le/a/a/r$a$a;->b:Le/a/a/r$a;

    iget-object v0, p1, Le/a/a/r$a;->v:Le/a/a/r;

    .line 10
    iget-boolean v2, v0, Le/a/a/r;->g:Z

    if-eqz v2, :cond_3

    const/4 v2, 0x0

    .line 11
    :try_start_0
    iget-object v3, v0, Le/a/a/r;->f:Landroid/content/res/AssetManager;

    .line 12
    iget-object v0, v0, Le/a/a/r;->c:[Ljava/lang/String;

    .line 13
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$a0;->e()I

    move-result p1

    aget-object p1, v0, p1

    invoke-virtual {v3, p1}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/io/IOException;->printStackTrace()V

    :goto_0
    invoke-static {v2}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object p1

    iget-object v0, p0, Le/a/a/r$a$a;->b:Le/a/a/r$a;

    iget-object v0, v0, Le/a/a/r$a;->v:Le/a/a/r;

    .line 14
    iget-object v0, v0, Le/a/a/r;->e:Landroid/content/Context;

    .line 15
    invoke-static {v0}, Lc/b/a/b;->d(Landroid/content/Context;)Lc/b/a/h;

    move-result-object v0

    invoke-virtual {v0}, Lc/b/a/h;->k()Lc/b/a/g;

    move-result-object v0

    invoke-virtual {v0, p1}, Lc/b/a/g;->t(Landroid/graphics/Bitmap;)Lc/b/a/g;

    move-result-object p1

    sget-object v0, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->K:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Lc/b/a/g;->s(Landroid/widget/ImageView;)Lc/b/a/p/h/i;

    .line 16
    sget-object p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->M:Landroid/widget/TextView;

    const-string v0, "Colorise"

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    sget-object p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->H:Landroidx/cardview/widget/CardView;

    invoke-virtual {p1, v1}, Landroid/widget/FrameLayout;->setClickable(Z)V

    sget-object p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->I:Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;

    if-eqz p1, :cond_2

    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity$h;->b:Z

    .line 18
    :cond_2
    sget-object p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->J:Landroid/widget/ProgressBar;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/widget/ProgressBar;->setVisibility(I)V

    sget-object p1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;->H:Landroidx/cardview/widget/CardView;

    invoke-virtual {p1, v1}, Landroid/widget/FrameLayout;->setClickable(Z)V

    :cond_3
    return-void
.end method
