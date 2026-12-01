.class public Le/a/a/g;
.super Lb/b/c/p;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le/a/a/g$c;
    }
.end annotation


# instance fields
.field public k0:Le/a/a/g$c;

.field public l0:Landroid/widget/EditText;

.field public m0:Landroid/widget/Button;

.field public n0:Landroid/widget/Button;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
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

    check-cast v0, Le/a/a/g$c;

    iput-object v0, p0, Le/a/a/g;->k0:Le/a/a/g$c;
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
    .locals 4

    new-instance p1, Lb/b/c/d$a;

    invoke-virtual {p0}, Lb/m/b/m;->g()Lb/m/b/p;

    move-result-object v0

    invoke-direct {p1, v0}, Lb/b/c/d$a;-><init>(Landroid/content/Context;)V

    invoke-virtual {p0}, Lb/m/b/m;->g()Lb/m/b/p;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v0

    const v1, 0x7f0d0036

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    const v1, 0x7f0a0076

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/Button;

    iput-object v1, p0, Le/a/a/g;->m0:Landroid/widget/Button;

    const v1, 0x7f0a007b

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/Button;

    iput-object v1, p0, Le/a/a/g;->n0:Landroid/widget/Button;

    const v1, 0x7f0a00d7

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/EditText;

    iput-object v1, p0, Le/a/a/g;->l0:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->requestFocus()Z

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    const-string v2, "input_method"

    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/inputmethod/InputMethodManager;

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Landroid/view/inputmethod/InputMethodManager;->toggleSoftInput(II)V

    iget-object v1, p0, Le/a/a/g;->m0:Landroid/widget/Button;

    new-instance v2, Le/a/a/g$a;

    invoke-direct {v2, p0}, Le/a/a/g$a;-><init>(Le/a/a/g;)V

    invoke-virtual {v1, v2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v1, p0, Le/a/a/g;->n0:Landroid/widget/Button;

    new-instance v2, Le/a/a/g$b;

    invoke-direct {v2, p0}, Le/a/a/g$b;-><init>(Le/a/a/g;)V

    invoke-virtual {v1, v2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1
    iget-object v1, p1, Lb/b/c/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v0, v1, Landroidx/appcompat/app/AlertController$b;->p:Landroid/view/View;

    .line 2
    invoke-virtual {p1}, Lb/b/c/d$a;->a()Lb/b/c/d;

    move-result-object p1

    return-object p1
.end method
