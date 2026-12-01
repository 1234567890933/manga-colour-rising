.class public final Lc/d/b/a/e/a/jy;
.super Lc/d/b/a/e/a/x00;
.source ""


# instance fields
.field public final i:Landroid/view/View;

.field public final j:Lc/d/b/a/e/a/ir;

.field public final k:Lc/d/b/a/e/a/xf1;

.field public final l:I

.field public final m:Z

.field public final n:Z

.field public final o:Lc/d/b/a/e/a/cy;

.field public p:Lc/d/b/a/e/a/ym2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/w00;Landroid/view/View;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/xf1;IZZLc/d/b/a/e/a/cy;)V
    .locals 0

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/x00;-><init>(Lc/d/b/a/e/a/w00;)V

    iput-object p2, p0, Lc/d/b/a/e/a/jy;->i:Landroid/view/View;

    iput-object p3, p0, Lc/d/b/a/e/a/jy;->j:Lc/d/b/a/e/a/ir;

    iput-object p4, p0, Lc/d/b/a/e/a/jy;->k:Lc/d/b/a/e/a/xf1;

    iput p5, p0, Lc/d/b/a/e/a/jy;->l:I

    iput-boolean p6, p0, Lc/d/b/a/e/a/jy;->m:Z

    iput-boolean p7, p0, Lc/d/b/a/e/a/jy;->n:Z

    iput-object p8, p0, Lc/d/b/a/e/a/jy;->o:Lc/d/b/a/e/a/cy;

    return-void
.end method


# virtual methods
.method public final c()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/jy;->j:Lc/d/b/a/e/a/ir;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/jy;->j:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/pr;

    invoke-virtual {v0}, Lc/d/b/a/e/a/pr;->k()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method
