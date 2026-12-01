.class public Le/a/a/o$d;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le/a/a/o;->P(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Le/a/a/o;


# direct methods
.method public constructor <init>(Le/a/a/o;)V
    .locals 0

    iput-object p1, p0, Le/a/a/o$d;->a:Le/a/a/o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 2

    iget-object p1, p0, Le/a/a/o$d;->a:Le/a/a/o;

    invoke-virtual {p1}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1, p2}, Ltech/maryandrew/mangacolorizer/Utils;->r(Landroid/content/Context;Z)V

    if-eqz p2, :cond_0

    new-instance p1, Lb/b/c/d$a;

    iget-object p2, p0, Le/a/a/o$d;->a:Le/a/a/o;

    invoke-virtual {p2}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object p2

    invoke-direct {p1, p2}, Lb/b/c/d$a;-><init>(Landroid/content/Context;)V

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v0, p0, Le/a/a/o$d;->a:Le/a/a/o;

    const v1, 0x7f12005e

    invoke-virtual {v0, v1}, Lb/m/b/m;->C(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\n\n"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Le/a/a/o$d;->a:Le/a/a/o;

    const v1, 0x7f120047

    invoke-virtual {v0, v1}, Lb/m/b/m;->C(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 1
    iget-object v0, p1, Lb/b/c/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object p2, v0, Landroidx/appcompat/app/AlertController$b;->g:Ljava/lang/CharSequence;

    const p2, 0x7f1200e5

    .line 2
    new-instance v0, Le/a/a/o$d$b;

    invoke-direct {v0, p0}, Le/a/a/o$d$b;-><init>(Le/a/a/o$d;)V

    invoke-virtual {p1, p2, v0}, Lb/b/c/d$a;->c(ILandroid/content/DialogInterface$OnClickListener;)Lb/b/c/d$a;

    iget-object p2, p0, Le/a/a/o$d;->a:Le/a/a/o;

    const v0, 0x7f12009d

    invoke-virtual {p2, v0}, Lb/m/b/m;->C(I)Ljava/lang/String;

    move-result-object p2

    new-instance v0, Le/a/a/o$d$a;

    invoke-direct {v0, p0}, Le/a/a/o$d$a;-><init>(Le/a/a/o$d;)V

    .line 3
    iget-object v1, p1, Lb/b/c/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object p2, v1, Landroidx/appcompat/app/AlertController$b;->j:Ljava/lang/CharSequence;

    iput-object v0, v1, Landroidx/appcompat/app/AlertController$b;->k:Landroid/content/DialogInterface$OnClickListener;

    const/4 p2, 0x0

    .line 4
    iput-boolean p2, v1, Landroidx/appcompat/app/AlertController$b;->l:Z

    .line 5
    invoke-virtual {p1}, Lb/b/c/d$a;->f()Lb/b/c/d;

    :cond_0
    return-void
.end method
