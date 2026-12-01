.class public Ltech/maryandrew/mangacolorizer/BookActivity$g;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/BookActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/BookActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/BookActivity;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$g;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity$g;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    .line 1
    iget-object v1, v0, Ltech/maryandrew/mangacolorizer/BookActivity;->z:Le/a/a/c;

    if-eqz v1, :cond_0

    .line 2
    new-instance v1, Le/a/a/q;

    invoke-direct {v1, v0}, Le/a/a/q;-><init>(Landroid/content/Context;)V

    .line 3
    iput-object v1, v0, Ltech/maryandrew/mangacolorizer/BookActivity;->o:Le/a/a/q;

    .line 4
    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity$g;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    .line 5
    iget-object v1, v0, Ltech/maryandrew/mangacolorizer/BookActivity;->o:Le/a/a/q;

    .line 6
    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/BookActivity;->z:Le/a/a/c;

    .line 7
    iget-object v0, v0, Le/a/a/c;->a:Ljava/lang/String;

    .line 8
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Ljava/io/File;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, v1, Le/a/a/q;->e:Landroid/content/Context;

    invoke-static {v4}, Ltech/maryandrew/mangacolorizer/Utils;->e(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "/Comic/"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    iput-object v2, v1, Le/a/a/q;->d:Ljava/io/File;

    invoke-virtual {v2}, Ljava/io/File;->list()[Ljava/lang/String;

    move-result-object v0

    array-length v0, v0

    sput v0, Le/a/a/q;->f:I

    .line 9
    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity$g;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    .line 10
    iget-object v1, v0, Ltech/maryandrew/mangacolorizer/BookActivity;->y:Landroidx/recyclerview/widget/RecyclerView;

    .line 11
    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/BookActivity;->o:Le/a/a/q;

    .line 12
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$e;)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity$g;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    .line 13
    iget-object v1, v0, Ltech/maryandrew/mangacolorizer/BookActivity;->y:Landroidx/recyclerview/widget/RecyclerView;

    .line 14
    new-instance v2, Landroidx/recyclerview/widget/GridLayoutManager;

    const/4 v3, 0x3

    invoke-direct {v2, v0, v3}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$m;)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity$g;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    .line 15
    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/BookActivity;->y:Landroidx/recyclerview/widget/RecyclerView;

    const/16 v1, 0x14

    .line 16
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setItemViewCacheSize(I)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity$g;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    .line 17
    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/BookActivity;->y:Landroidx/recyclerview/widget/RecyclerView;

    const/4 v1, 0x1

    .line 18
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->setDrawingCacheEnabled(Z)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/BookActivity$g;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    .line 19
    iget-object v0, v0, Ltech/maryandrew/mangacolorizer/BookActivity;->y:Landroidx/recyclerview/widget/RecyclerView;

    const/high16 v1, 0x100000

    .line 20
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->setDrawingCacheQuality(I)V

    :cond_0
    return-void
.end method
