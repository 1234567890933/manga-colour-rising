.class public final Lc/d/b/a/e/a/kx0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/lc0;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lc/d/b/a/e/a/tm;

.field public final c:Lc/d/b/a/e/a/ct1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/ib0;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lc/d/b/a/e/a/wf1;

.field public final e:Lc/d/b/a/e/a/ir;

.field public final f:Lc/d/b/a/e/a/mg1;

.field public final g:Lc/d/b/a/e/a/i8;

.field public final h:Z


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/mg1;ZLc/d/b/a/e/a/i8;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/kx0;->a:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/kx0;->b:Lc/d/b/a/e/a/tm;

    iput-object p3, p0, Lc/d/b/a/e/a/kx0;->c:Lc/d/b/a/e/a/ct1;

    iput-object p4, p0, Lc/d/b/a/e/a/kx0;->d:Lc/d/b/a/e/a/wf1;

    iput-object p5, p0, Lc/d/b/a/e/a/kx0;->e:Lc/d/b/a/e/a/ir;

    iput-object p6, p0, Lc/d/b/a/e/a/kx0;->f:Lc/d/b/a/e/a/mg1;

    iput-object p8, p0, Lc/d/b/a/e/a/kx0;->g:Lc/d/b/a/e/a/i8;

    iput-boolean p7, p0, Lc/d/b/a/e/a/kx0;->h:Z

    return-void
.end method


# virtual methods
.method public final a(ZLandroid/content/Context;)V
    .locals 13

    iget-object v0, p0, Lc/d/b/a/e/a/kx0;->c:Lc/d/b/a/e/a/ct1;

    invoke-static {v0}, Lc/d/b/a/e/a/hu0;->y(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/ib0;

    iget-object v1, p0, Lc/d/b/a/e/a/kx0;->e:Lc/d/b/a/e/a/ir;

    const/4 v2, 0x1

    invoke-interface {v1, v2}, Lc/d/b/a/e/a/ir;->C0(Z)V

    new-instance v1, Lc/d/b/a/a/v/l;

    iget-boolean v3, p0, Lc/d/b/a/e/a/kx0;->h:Z

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    iget-object v3, p0, Lc/d/b/a/e/a/kx0;->g:Lc/d/b/a/e/a/i8;

    invoke-virtual {v3, v4}, Lc/d/b/a/e/a/i8;->a(Z)Z

    move-result v3

    move v5, v3

    goto :goto_0

    :cond_0
    move v5, v4

    .line 1
    :goto_0
    sget-object v11, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v3, v11, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 2
    iget-object v3, p0, Lc/d/b/a/e/a/kx0;->a:Landroid/content/Context;

    invoke-static {v3}, Lc/d/b/a/a/v/b/g1;->i(Landroid/content/Context;)Z

    move-result v6

    iget-boolean v3, p0, Lc/d/b/a/e/a/kx0;->h:Z

    if-eqz v3, :cond_1

    iget-object v3, p0, Lc/d/b/a/e/a/kx0;->g:Lc/d/b/a/e/a/i8;

    invoke-virtual {v3}, Lc/d/b/a/e/a/i8;->b()Z

    move-result v3

    move v7, v3

    goto :goto_1

    :cond_1
    move v7, v4

    :goto_1
    iget-boolean v3, p0, Lc/d/b/a/e/a/kx0;->h:Z

    if-eqz v3, :cond_2

    iget-object v3, p0, Lc/d/b/a/e/a/kx0;->g:Lc/d/b/a/e/a/i8;

    invoke-virtual {v3}, Lc/d/b/a/e/a/i8;->c()F

    move-result v3

    goto :goto_2

    :cond_2
    const/4 v3, 0x0

    :goto_2
    move v8, v3

    iget-object v3, p0, Lc/d/b/a/e/a/kx0;->d:Lc/d/b/a/e/a/wf1;

    iget-boolean v9, v3, Lc/d/b/a/e/a/wf1;->J:Z

    const/4 v10, 0x0

    move-object v3, v1

    move v4, v5

    move v5, v6

    move v6, v7

    move v7, v8

    move v8, p1

    invoke-direct/range {v3 .. v10}, Lc/d/b/a/a/v/l;-><init>(ZZZFZZZ)V

    .line 3
    iget-object p1, v11, Lc/d/b/a/a/v/u;->b:Lc/d/b/a/a/v/a/p;

    .line 4
    new-instance p1, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ib0;->j()Lc/d/b/a/e/a/bc0;

    move-result-object v4

    iget-object v5, p0, Lc/d/b/a/e/a/kx0;->e:Lc/d/b/a/e/a/ir;

    iget-object v0, p0, Lc/d/b/a/e/a/kx0;->d:Lc/d/b/a/e/a/wf1;

    iget v6, v0, Lc/d/b/a/e/a/wf1;->L:I

    iget-object v7, p0, Lc/d/b/a/e/a/kx0;->b:Lc/d/b/a/e/a/tm;

    iget-object v8, v0, Lc/d/b/a/e/a/wf1;->A:Ljava/lang/String;

    iget-object v0, v0, Lc/d/b/a/e/a/wf1;->r:Lc/d/b/a/e/a/bg1;

    iget-object v10, v0, Lc/d/b/a/e/a/bg1;->b:Ljava/lang/String;

    iget-object v11, v0, Lc/d/b/a/e/a/bg1;->a:Ljava/lang/String;

    iget-object v0, p0, Lc/d/b/a/e/a/kx0;->f:Lc/d/b/a/e/a/mg1;

    iget-object v12, v0, Lc/d/b/a/e/a/mg1;->f:Ljava/lang/String;

    move-object v3, p1

    move-object v9, v1

    invoke-direct/range {v3 .. v12}, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;-><init>(Lc/d/b/a/a/v/a/r;Lc/d/b/a/e/a/ir;ILc/d/b/a/e/a/tm;Ljava/lang/String;Lc/d/b/a/a/v/l;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {p2, p1, v2}, Lc/d/b/a/a/v/a/p;->a(Landroid/content/Context;Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;Z)V

    return-void
.end method
