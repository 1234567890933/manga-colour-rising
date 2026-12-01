.class public final Lc/d/b/a/e/a/wv0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/lc0;


# instance fields
.field public final a:Lc/d/b/a/e/a/tm;

.field public final b:Lc/d/b/a/e/a/ct1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/ky;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lc/d/b/a/e/a/wf1;

.field public final d:Lc/d/b/a/e/a/ir;

.field public final e:Lc/d/b/a/e/a/mg1;

.field public final f:Lc/d/b/a/e/a/i8;

.field public final g:Z


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/mg1;ZLc/d/b/a/e/a/i8;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/tm;",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/ky;",
            ">;",
            "Lc/d/b/a/e/a/wf1;",
            "Lc/d/b/a/e/a/ir;",
            "Lc/d/b/a/e/a/mg1;",
            "Z",
            "Lc/d/b/a/e/a/i8;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/wv0;->a:Lc/d/b/a/e/a/tm;

    iput-object p2, p0, Lc/d/b/a/e/a/wv0;->b:Lc/d/b/a/e/a/ct1;

    iput-object p3, p0, Lc/d/b/a/e/a/wv0;->c:Lc/d/b/a/e/a/wf1;

    iput-object p4, p0, Lc/d/b/a/e/a/wv0;->d:Lc/d/b/a/e/a/ir;

    iput-object p5, p0, Lc/d/b/a/e/a/wv0;->e:Lc/d/b/a/e/a/mg1;

    iput-boolean p6, p0, Lc/d/b/a/e/a/wv0;->g:Z

    iput-object p7, p0, Lc/d/b/a/e/a/wv0;->f:Lc/d/b/a/e/a/i8;

    return-void
.end method


# virtual methods
.method public final a(ZLandroid/content/Context;)V
    .locals 13

    iget-object v0, p0, Lc/d/b/a/e/a/wv0;->b:Lc/d/b/a/e/a/ct1;

    invoke-static {v0}, Lc/d/b/a/e/a/hu0;->y(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/ky;

    iget-object v1, p0, Lc/d/b/a/e/a/wv0;->d:Lc/d/b/a/e/a/ir;

    const/4 v2, 0x1

    invoke-interface {v1, v2}, Lc/d/b/a/e/a/ir;->C0(Z)V

    new-instance v1, Lc/d/b/a/a/v/l;

    iget-boolean v3, p0, Lc/d/b/a/e/a/wv0;->g:Z

    if-eqz v3, :cond_0

    iget-object v3, p0, Lc/d/b/a/e/a/wv0;->f:Lc/d/b/a/e/a/i8;

    invoke-virtual {v3, v2}, Lc/d/b/a/e/a/i8;->a(Z)Z

    move-result v3

    move v4, v3

    goto :goto_0

    :cond_0
    move v4, v2

    :goto_0
    iget-boolean v3, p0, Lc/d/b/a/e/a/wv0;->g:Z

    if-eqz v3, :cond_1

    iget-object v3, p0, Lc/d/b/a/e/a/wv0;->f:Lc/d/b/a/e/a/i8;

    invoke-virtual {v3}, Lc/d/b/a/e/a/i8;->b()Z

    move-result v3

    goto :goto_1

    :cond_1
    const/4 v3, 0x0

    :goto_1
    move v6, v3

    iget-boolean v3, p0, Lc/d/b/a/e/a/wv0;->g:Z

    if-eqz v3, :cond_2

    iget-object v3, p0, Lc/d/b/a/e/a/wv0;->f:Lc/d/b/a/e/a/i8;

    invoke-virtual {v3}, Lc/d/b/a/e/a/i8;->c()F

    move-result v3

    goto :goto_2

    :cond_2
    const/4 v3, 0x0

    :goto_2
    move v7, v3

    const/4 v5, 0x1

    iget-object v3, p0, Lc/d/b/a/e/a/wv0;->c:Lc/d/b/a/e/a/wf1;

    iget-boolean v9, v3, Lc/d/b/a/e/a/wf1;->J:Z

    const/4 v10, 0x0

    move-object v3, v1

    move v8, p1

    invoke-direct/range {v3 .. v10}, Lc/d/b/a/a/v/l;-><init>(ZZZFZZZ)V

    .line 1
    sget-object p1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p1, p1, Lc/d/b/a/a/v/u;->b:Lc/d/b/a/a/v/a/p;

    .line 2
    new-instance p1, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ky;->j()Lc/d/b/a/e/a/bc0;

    move-result-object v4

    iget-object v5, p0, Lc/d/b/a/e/a/wv0;->d:Lc/d/b/a/e/a/ir;

    iget-object v0, p0, Lc/d/b/a/e/a/wv0;->c:Lc/d/b/a/e/a/wf1;

    iget v0, v0, Lc/d/b/a/e/a/wf1;->L:I

    const/4 v3, -0x1

    if-eq v0, v3, :cond_3

    :goto_3
    move v6, v0

    goto :goto_4

    :cond_3
    iget-object v0, p0, Lc/d/b/a/e/a/wv0;->e:Lc/d/b/a/e/a/mg1;

    iget-object v0, v0, Lc/d/b/a/e/a/mg1;->j:Lc/d/b/a/e/a/os2;

    if-eqz v0, :cond_5

    iget v0, v0, Lc/d/b/a/e/a/os2;->b:I

    if-ne v0, v2, :cond_4

    const/4 v0, 0x7

    goto :goto_3

    :cond_4
    const/4 v3, 0x2

    if-ne v0, v3, :cond_5

    const/4 v0, 0x6

    goto :goto_3

    :cond_5
    const-string v0, "Error setting app open orientation; no targeting orientation available."

    invoke-static {v0}, Lb/v/c;->h1(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/wv0;->c:Lc/d/b/a/e/a/wf1;

    iget v0, v0, Lc/d/b/a/e/a/wf1;->L:I

    goto :goto_3

    :goto_4
    iget-object v7, p0, Lc/d/b/a/e/a/wv0;->a:Lc/d/b/a/e/a/tm;

    iget-object v0, p0, Lc/d/b/a/e/a/wv0;->c:Lc/d/b/a/e/a/wf1;

    iget-object v8, v0, Lc/d/b/a/e/a/wf1;->A:Ljava/lang/String;

    iget-object v0, v0, Lc/d/b/a/e/a/wf1;->r:Lc/d/b/a/e/a/bg1;

    iget-object v10, v0, Lc/d/b/a/e/a/bg1;->b:Ljava/lang/String;

    iget-object v11, v0, Lc/d/b/a/e/a/bg1;->a:Ljava/lang/String;

    iget-object v0, p0, Lc/d/b/a/e/a/wv0;->e:Lc/d/b/a/e/a/mg1;

    iget-object v12, v0, Lc/d/b/a/e/a/mg1;->f:Ljava/lang/String;

    move-object v3, p1

    move-object v9, v1

    invoke-direct/range {v3 .. v12}, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;-><init>(Lc/d/b/a/a/v/a/r;Lc/d/b/a/e/a/ir;ILc/d/b/a/e/a/tm;Ljava/lang/String;Lc/d/b/a/a/v/l;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {p2, p1, v2}, Lc/d/b/a/a/v/a/p;->a(Landroid/content/Context;Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;Z)V

    return-void
.end method
