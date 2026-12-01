.class public final Lc/d/b/a/e/a/db1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/c31;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/c31<",
        "Lc/d/b/a/e/a/jy;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/eb1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/eb1;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/db1;->a:Lc/d/b/a/e/a/eb1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;)V
    .locals 7

    check-cast p1, Lc/d/b/a/e/a/jy;

    iget-object v0, p0, Lc/d/b/a/e/a/db1;->a:Lc/d/b/a/e/a/eb1;

    iget-object v0, v0, Lc/d/b/a/e/a/eb1;->l:Lc/d/b/a/e/a/jy;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/x00;->b()V

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/db1;->a:Lc/d/b/a/e/a/eb1;

    iput-object p1, v0, Lc/d/b/a/e/a/eb1;->l:Lc/d/b/a/e/a/jy;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/eb1;->d:Landroid/view/ViewGroup;

    .line 2
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    iget-object v0, p0, Lc/d/b/a/e/a/db1;->a:Lc/d/b/a/e/a/eb1;

    .line 3
    iget-object v0, v0, Lc/d/b/a/e/a/eb1;->d:Landroid/view/ViewGroup;

    .line 4
    iget-object v1, p1, Lc/d/b/a/e/a/jy;->i:Landroid/view/View;

    .line 5
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->e:Lc/d/b/a/a/v/b/d;

    .line 6
    invoke-virtual {v2}, Lc/d/b/a/a/v/b/d;->j()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 7
    iget-boolean v0, p1, Lc/d/b/a/e/a/jy;->m:Z

    if-nez v0, :cond_1

    .line 8
    iget-object v0, p0, Lc/d/b/a/e/a/db1;->a:Lc/d/b/a/e/a/eb1;

    .line 9
    iget-object v0, v0, Lc/d/b/a/e/a/eb1;->i:Lc/d/b/a/e/a/tm;

    .line 10
    iget v0, v0, Lc/d/b/a/e/a/tm;->d:I

    sget-object v1, Lc/d/b/a/e/a/w2;->W2:Lc/d/b/a/e/a/o2;

    .line 11
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 12
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ge v0, v1, :cond_8

    :cond_1
    iget-object v0, p0, Lc/d/b/a/e/a/db1;->a:Lc/d/b/a/e/a/eb1;

    .line 13
    invoke-virtual {p1}, Lc/d/b/a/e/a/jy;->c()Z

    move-result v1

    sget-object v2, Lc/d/b/a/e/a/w2;->H2:Lc/d/b/a/e/a/o2;

    .line 14
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 15
    invoke-virtual {v3, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    new-instance v3, Lc/d/b/a/a/v/a/s;

    invoke-direct {v3}, Lc/d/b/a/a/v/a/s;-><init>()V

    const/16 v4, 0x32

    iput v4, v3, Lc/d/b/a/a/v/a/s;->d:I

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eq v4, v1, :cond_2

    move v6, v5

    goto :goto_0

    :cond_2
    move v6, v2

    :goto_0
    iput v6, v3, Lc/d/b/a/a/v/a/s;->a:I

    if-eq v4, v1, :cond_3

    move v1, v2

    goto :goto_1

    :cond_3
    move v1, v5

    :goto_1
    iput v1, v3, Lc/d/b/a/a/v/a/s;->b:I

    iput v2, v3, Lc/d/b/a/a/v/a/s;->c:I

    new-instance v1, Lc/d/b/a/a/v/a/t;

    iget-object v2, v0, Lc/d/b/a/e/a/eb1;->c:Landroid/content/Context;

    invoke-direct {v1, v2, v3, v0}, Lc/d/b/a/a/v/a/t;-><init>(Landroid/content/Context;Lc/d/b/a/a/v/a/s;Lc/d/b/a/a/v/a/b;)V

    .line 16
    new-instance v0, Landroid/widget/RelativeLayout$LayoutParams;

    const/4 v2, -0x2

    invoke-direct {v0, v2, v2}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(II)V

    const/16 v2, 0xa

    invoke-virtual {v0, v2}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    invoke-virtual {p1}, Lc/d/b/a/e/a/jy;->c()Z

    move-result v2

    if-eq v4, v2, :cond_4

    const/16 v2, 0x9

    goto :goto_2

    :cond_4
    const/16 v2, 0xb

    :goto_2
    invoke-virtual {v0, v2}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    .line 17
    iget-object v2, p1, Lc/d/b/a/e/a/jy;->j:Lc/d/b/a/e/a/ir;

    if-eqz v2, :cond_5

    invoke-interface {v2}, Lc/d/b/a/e/a/ir;->i0()Z

    move-result v2

    if-eqz v2, :cond_5

    move v2, v4

    goto :goto_3

    :cond_5
    move v2, v5

    :goto_3
    if-eqz v2, :cond_6

    .line 18
    iget-boolean v2, p1, Lc/d/b/a/e/a/jy;->n:Z

    if-nez v2, :cond_6

    goto :goto_4

    :cond_6
    move v4, v5

    .line 19
    :goto_4
    iget-object v2, v1, Lc/d/b/a/a/v/a/t;->b:Landroid/widget/ImageButton;

    if-eqz v4, :cond_7

    const/16 v5, 0x8

    :cond_7
    invoke-virtual {v2, v5}, Landroid/widget/ImageButton;->setVisibility(I)V

    .line 20
    iget-object v2, p0, Lc/d/b/a/e/a/db1;->a:Lc/d/b/a/e/a/eb1;

    .line 21
    iget-object v2, v2, Lc/d/b/a/e/a/eb1;->d:Landroid/view/ViewGroup;

    .line 22
    invoke-virtual {v2, v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    :cond_8
    iget-object v0, p0, Lc/d/b/a/e/a/db1;->a:Lc/d/b/a/e/a/eb1;

    .line 23
    iget-object v1, p1, Lc/d/b/a/e/a/jy;->j:Lc/d/b/a/e/a/ir;

    if-eqz v1, :cond_9

    invoke-interface {v1, v0}, Lc/d/b/a/e/a/ir;->V(Lc/d/b/a/e/a/sm2;)V

    .line 24
    :cond_9
    iget-object v0, p0, Lc/d/b/a/e/a/db1;->a:Lc/d/b/a/e/a/eb1;

    .line 25
    iget-object v1, v0, Lc/d/b/a/e/a/eb1;->d:Landroid/view/ViewGroup;

    .line 26
    invoke-static {v0}, Lc/d/b/a/e/a/eb1;->D3(Lc/d/b/a/e/a/eb1;)Lc/d/b/a/e/a/hs2;

    move-result-object v0

    iget v0, v0, Lc/d/b/a/e/a/hs2;->d:I

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->setMinimumHeight(I)V

    iget-object v0, p0, Lc/d/b/a/e/a/db1;->a:Lc/d/b/a/e/a/eb1;

    .line 27
    iget-object v1, v0, Lc/d/b/a/e/a/eb1;->d:Landroid/view/ViewGroup;

    .line 28
    invoke-static {v0}, Lc/d/b/a/e/a/eb1;->D3(Lc/d/b/a/e/a/eb1;)Lc/d/b/a/e/a/hs2;

    move-result-object v0

    iget v0, v0, Lc/d/b/a/e/a/hs2;->g:I

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->setMinimumWidth(I)V

    iget-object v0, p0, Lc/d/b/a/e/a/db1;->a:Lc/d/b/a/e/a/eb1;

    .line 29
    iget-object v0, v0, Lc/d/b/a/e/a/eb1;->h:Lc/d/b/a/e/a/yb1;

    .line 30
    new-instance v1, Lc/d/b/a/e/a/uy;

    iget-object v2, p0, Lc/d/b/a/e/a/db1;->a:Lc/d/b/a/e/a/eb1;

    invoke-direct {v1, p1, v2}, Lc/d/b/a/e/a/uy;-><init>(Lc/d/b/a/e/a/jy;Lc/d/b/a/e/a/t;)V

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/yb1;->b(Lc/d/b/a/e/a/vm2;)V

    invoke-virtual {p1}, Lc/d/b/a/e/a/x00;->a()V

    return-void
.end method

.method public final zza()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/db1;->a:Lc/d/b/a/e/a/eb1;

    const/4 v1, 0x0

    iput-object v1, v0, Lc/d/b/a/e/a/eb1;->l:Lc/d/b/a/e/a/jy;

    return-void
.end method
