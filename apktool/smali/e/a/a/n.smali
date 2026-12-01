.class public Le/a/a/n;
.super Lb/b/c/p;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le/a/a/n$b;
    }
.end annotation


# instance fields
.field public k0:Landroid/widget/CheckBox;

.field public l0:Landroid/widget/ImageView;

.field public m0:Landroid/widget/ImageView;

.field public n0:Le/a/a/n$b;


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

    check-cast v0, Le/a/a/n$b;

    iput-object v0, p0, Le/a/a/n;->n0:Le/a/a/n$b;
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
    .locals 3

    new-instance p1, Lb/b/c/d$a;

    invoke-virtual {p0}, Lb/m/b/m;->g()Lb/m/b/p;

    move-result-object v0

    invoke-direct {p1, v0}, Lb/b/c/d$a;-><init>(Landroid/content/Context;)V

    invoke-virtual {p0}, Lb/m/b/m;->g()Lb/m/b/p;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v0

    const v1, 0x7f0d0039

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    const v1, 0x7f0a0099

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/CheckBox;

    iput-object v1, p0, Le/a/a/n;->k0:Landroid/widget/CheckBox;

    const v1, 0x7f0a00fb

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/ImageView;

    iput-object v1, p0, Le/a/a/n;->l0:Landroid/widget/ImageView;

    const v1, 0x7f0a00fa

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/ImageView;

    iput-object v1, p0, Le/a/a/n;->m0:Landroid/widget/ImageView;

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Lc/b/a/b;->d(Landroid/content/Context;)Lc/b/a/h;

    move-result-object v1

    invoke-virtual {v1}, Lc/b/a/h;->l()Lc/b/a/g;

    move-result-object v1

    const/high16 v2, 0x7f110000

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, Lc/b/a/g;->u(Ljava/lang/Integer;)Lc/b/a/g;

    move-result-object v1

    iget-object v2, p0, Le/a/a/n;->m0:Landroid/widget/ImageView;

    invoke-virtual {v1, v2}, Lc/b/a/g;->s(Landroid/widget/ImageView;)Lc/b/a/p/h/i;

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Lc/b/a/b;->d(Landroid/content/Context;)Lc/b/a/h;

    move-result-object v1

    invoke-virtual {v1}, Lc/b/a/h;->l()Lc/b/a/g;

    move-result-object v1

    const v2, 0x7f110001

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, Lc/b/a/g;->u(Ljava/lang/Integer;)Lc/b/a/g;

    move-result-object v1

    iget-object v2, p0, Le/a/a/n;->l0:Landroid/widget/ImageView;

    invoke-virtual {v1, v2}, Lc/b/a/g;->s(Landroid/widget/ImageView;)Lc/b/a/p/h/i;

    .line 1
    iget-object v1, p1, Lb/b/c/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v0, v1, Landroidx/appcompat/app/AlertController$b;->p:Landroid/view/View;

    .line 2
    new-instance v0, Le/a/a/n$a;

    invoke-direct {v0, p0}, Le/a/a/n$a;-><init>(Le/a/a/n;)V

    const-string v2, "continue"

    .line 3
    iput-object v2, v1, Landroidx/appcompat/app/AlertController$b;->h:Ljava/lang/CharSequence;

    iput-object v0, v1, Landroidx/appcompat/app/AlertController$b;->i:Landroid/content/DialogInterface$OnClickListener;

    .line 4
    invoke-virtual {p1}, Lb/b/c/d$a;->a()Lb/b/c/d;

    move-result-object p1

    return-object p1
.end method
