.class public final synthetic Lc/d/b/a/e/a/kr;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/pr;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/pr;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/kr;->b:Lc/d/b/a/e/a/pr;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/kr;->b:Lc/d/b/a/e/a/pr;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->k0()V

    iget-object v0, v0, Lc/d/b/a/e/a/pr;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->B()Lc/d/b/a/a/v/a/o;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v1, v0, Lc/d/b/a/a/v/a/o;->m:Lc/d/b/a/a/v/a/k;

    iget-object v2, v0, Lc/d/b/a/a/v/a/o;->g:Lc/d/b/a/a/v/a/t;

    invoke-virtual {v1, v2}, Landroid/widget/RelativeLayout;->removeView(Landroid/view/View;)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lc/d/b/a/a/v/a/o;->H3(Z)V

    :cond_0
    return-void
.end method
