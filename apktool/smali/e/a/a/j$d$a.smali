.class public Le/a/a/j$d$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le/a/a/j$d;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Le/a/a/j$d;


# direct methods
.method public constructor <init>(Le/a/a/j$d;)V
    .locals 0

    iput-object p1, p0, Le/a/a/j$d$a;->b:Le/a/a/j$d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Le/a/a/j$d$a;->b:Le/a/a/j$d;

    iget-object v0, v0, Le/a/a/j$d;->c:Le/a/a/j;

    iget-object v0, v0, Le/a/a/j;->X:Landroid/widget/ProgressBar;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setVisibility(I)V

    new-instance v0, Le/a/a/f;

    iget-object v1, p0, Le/a/a/j$d$a;->b:Le/a/a/j$d;

    iget-object v1, v1, Le/a/a/j$d;->c:Le/a/a/j;

    invoke-virtual {v1}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v1

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Le/a/a/f;-><init>(Landroid/content/Context;I)V

    iget-object v1, p0, Le/a/a/j$d$a;->b:Le/a/a/j$d;

    iget-object v1, v1, Le/a/a/j$d;->b:[Ljava/util/ArrayList;

    const/4 v2, 0x0

    aget-object v1, v1, v2

    invoke-virtual {v0, v1}, Le/a/a/f;->e(Ljava/util/ArrayList;)V

    iget-object v1, p0, Le/a/a/j$d$a;->b:Le/a/a/j$d;

    iget-object v1, v1, Le/a/a/j$d;->c:Le/a/a/j;

    iget-object v1, v1, Le/a/a/j;->Z:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$e;)V

    iget-object v0, p0, Le/a/a/j$d$a;->b:Le/a/a/j$d;

    iget-object v0, v0, Le/a/a/j$d;->c:Le/a/a/j;

    iget-object v0, v0, Le/a/a/j;->Z:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->setVisibility(I)V

    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    iget-object v1, p0, Le/a/a/j$d$a;->b:Le/a/a/j$d;

    iget-object v1, v1, Le/a/a/j$d;->c:Le/a/a/j;

    invoke-virtual {v1}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v1

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    iget-object v1, p0, Le/a/a/j$d$a;->b:Le/a/a/j$d;

    iget-object v1, v1, Le/a/a/j$d;->c:Le/a/a/j;

    iget-object v1, v1, Le/a/a/j;->Z:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$m;)V

    return-void
.end method
