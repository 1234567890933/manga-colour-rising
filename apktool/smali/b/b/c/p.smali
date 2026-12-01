.class public Lb/b/c/p;
.super Lb/m/b/l;
.source ""


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lb/m/b/l;-><init>()V

    return-void
.end method


# virtual methods
.method public B0(Landroid/app/Dialog;I)V
    .locals 3

    instance-of v0, p1, Lb/b/c/o;

    if-eqz v0, :cond_2

    move-object v0, p1

    check-cast v0, Lb/b/c/o;

    const/4 v1, 0x1

    if-eq p2, v1, :cond_1

    const/4 v2, 0x2

    if-eq p2, v2, :cond_1

    const/4 v2, 0x3

    if-eq p2, v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object p1

    const/16 p2, 0x18

    invoke-virtual {p1, p2}, Landroid/view/Window;->addFlags(I)V

    .line 1
    :cond_1
    invoke-virtual {v0}, Lb/b/c/o;->a()Lb/b/c/i;

    move-result-object p1

    invoke-virtual {p1, v1}, Lb/b/c/i;->u(I)Z

    goto :goto_0

    .line 2
    :cond_2
    invoke-super {p0, p1, p2}, Lb/m/b/l;->B0(Landroid/app/Dialog;I)V

    :goto_0
    return-void
.end method

.method public z0(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 2

    new-instance p1, Lb/b/c/o;

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v0

    .line 1
    iget v1, p0, Lb/m/b/l;->Z:I

    .line 2
    invoke-direct {p1, v0, v1}, Lb/b/c/o;-><init>(Landroid/content/Context;I)V

    return-object p1
.end method
