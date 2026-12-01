.class public Le/a/a/s;
.super Lb/b/c/p;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le/a/a/s$c;
    }
.end annotation


# instance fields
.field public k0:Le/a/a/s$c;

.field public l0:Landroidx/recyclerview/widget/RecyclerView;

.field public m0:Le/a/a/r;

.field public n0:[Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lb/b/c/p;-><init>()V

    return-void
.end method


# virtual methods
.method public J(Landroid/content/Context;)V
    .locals 2

    invoke-super {p0, p1}, Lb/m/b/l;->J(Landroid/content/Context;)V

    :try_start_0
    move-object v0, p1

    check-cast v0, Le/a/a/s$c;

    iput-object v0, p0, Le/a/a/s;->k0:Le/a/a/s$c;
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    new-instance v0, Ljava/lang/ClassCastException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "must implement ExampleDialogListener"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/ClassCastException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public z0(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 6

    new-instance p1, Lb/b/c/d$a;

    invoke-virtual {p0}, Lb/m/b/m;->g()Lb/m/b/p;

    move-result-object v0

    invoke-direct {p1, v0}, Lb/b/c/d$a;-><init>(Landroid/content/Context;)V

    invoke-virtual {p0}, Lb/m/b/m;->g()Lb/m/b/p;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v0

    const v1, 0x7f0d003d

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    const v1, 0x7f0a018e

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroidx/recyclerview/widget/RecyclerView;

    iput-object v1, p0, Le/a/a/s;->l0:Landroidx/recyclerview/widget/RecyclerView;

    .line 1
    new-instance v1, Le/a/a/r;

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v2

    invoke-direct {v1, v2}, Le/a/a/r;-><init>(Landroid/content/Context;)V

    iput-object v1, p0, Le/a/a/s;->m0:Le/a/a/r;

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v1

    const/4 v2, 0x0

    :try_start_0
    const-string v3, "pellets"

    invoke-virtual {v1, v3}, Landroid/content/res/AssetManager;->list(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Le/a/a/s;->n0:[Ljava/lang/String;

    invoke-static {v1}, Ljava/util/Arrays;->sort([Ljava/lang/Object;)V

    move v1, v2

    :goto_0
    iget-object v3, p0, Le/a/a/s;->n0:[Ljava/lang/String;

    array-length v4, v3

    if-ge v1, v4, :cond_0

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "pellets/"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, Le/a/a/s;->n0:[Ljava/lang/String;

    aget-object v5, v5, v1

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    aput-object v4, v3, v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :catch_0
    move-exception v1

    invoke-virtual {v1}, Ljava/io/IOException;->printStackTrace()V

    :cond_0
    iget-object v1, p0, Le/a/a/s;->m0:Le/a/a/r;

    iget-object v3, p0, Le/a/a/s;->n0:[Ljava/lang/String;

    invoke-virtual {v1, v3}, Le/a/a/r;->e([Ljava/lang/String;)V

    iget-object v1, p0, Le/a/a/s;->l0:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v3, p0, Le/a/a/s;->m0:Le/a/a/r;

    invoke-virtual {v1, v3}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$e;)V

    iget-object v1, p0, Le/a/a/s;->l0:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v3, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    invoke-direct {v3, v2, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(IZ)V

    invoke-virtual {v1, v3}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 2
    iget-object v1, p1, Lb/b/c/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v0, v1, Landroidx/appcompat/app/AlertController$b;->p:Landroid/view/View;

    const v0, 0x7f1200bb

    .line 3
    invoke-virtual {p0, v0}, Lb/m/b/m;->C(I)Ljava/lang/String;

    move-result-object v0

    .line 4
    iget-object v1, p1, Lb/b/c/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v0, v1, Landroidx/appcompat/app/AlertController$b;->e:Ljava/lang/CharSequence;

    const v0, 0x7f12002e

    .line 5
    invoke-virtual {p0, v0}, Lb/m/b/m;->C(I)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Le/a/a/s$b;

    invoke-direct {v1, p0}, Le/a/a/s$b;-><init>(Le/a/a/s;)V

    .line 6
    iget-object v2, p1, Lb/b/c/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v0, v2, Landroidx/appcompat/app/AlertController$b;->j:Ljava/lang/CharSequence;

    iput-object v1, v2, Landroidx/appcompat/app/AlertController$b;->k:Landroid/content/DialogInterface$OnClickListener;

    const v0, 0x7f120001

    .line 7
    invoke-virtual {p0, v0}, Lb/m/b/m;->C(I)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Le/a/a/s$a;

    invoke-direct {v1, p0}, Le/a/a/s$a;-><init>(Le/a/a/s;)V

    invoke-virtual {p1, v0, v1}, Lb/b/c/d$a;->d(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lb/b/c/d$a;

    invoke-virtual {p1}, Lb/b/c/d$a;->a()Lb/b/c/d;

    move-result-object p1

    return-object p1
.end method
