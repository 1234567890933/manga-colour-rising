.class public Le/a/a/o$f;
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

    iput-object p1, p0, Le/a/a/o$f;->a:Le/a/a/o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 2

    iget-object p1, p0, Le/a/a/o$f;->a:Le/a/a/o;

    invoke-virtual {p1}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object p1

    .line 1
    sput-boolean p2, Ltech/maryandrew/mangacolorizer/Utils;->a:Z

    const/4 v0, 0x0

    const-string v1, "shared preferences"

    invoke-virtual {p1, v1, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    const-string v0, "isSortingPages"

    invoke-interface {p1, v0, p2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    if-eqz p2, :cond_0

    .line 2
    new-instance p1, Lb/b/c/d$a;

    iget-object p2, p0, Le/a/a/o$f;->a:Le/a/a/o;

    invoke-virtual {p2}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object p2

    invoke-direct {p1, p2}, Lb/b/c/d$a;-><init>(Landroid/content/Context;)V

    iget-object p2, p0, Le/a/a/o$f;->a:Le/a/a/o;

    const v0, 0x7f1200aa

    invoke-virtual {p2, v0}, Lb/m/b/m;->C(I)Ljava/lang/String;

    move-result-object p2

    .line 3
    iget-object v0, p1, Lb/b/c/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object p2, v0, Landroidx/appcompat/app/AlertController$b;->g:Ljava/lang/CharSequence;

    .line 4
    iget-object p2, p0, Le/a/a/o$f;->a:Le/a/a/o;

    const v0, 0x7f1200a6

    invoke-virtual {p2, v0}, Lb/m/b/m;->C(I)Ljava/lang/String;

    move-result-object p2

    new-instance v0, Le/a/a/o$f$a;

    invoke-direct {v0, p0}, Le/a/a/o$f$a;-><init>(Le/a/a/o$f;)V

    invoke-virtual {p1, p2, v0}, Lb/b/c/d$a;->d(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lb/b/c/d$a;

    invoke-virtual {p1}, Lb/b/c/d$a;->f()Lb/b/c/d;

    :cond_0
    return-void
.end method
