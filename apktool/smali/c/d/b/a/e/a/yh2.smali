.class public final Lc/d/b/a/e/a/yh2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ci2;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/ci2;",
        "Lc/d/b/a/e/a/yh2;",
        "Lc/d/b/a/e/a/yh2;",
        "Lc/d/b/a/e/a/yh2;"
    }
.end annotation


# instance fields
.field public A:Z

.field public B:J

.field public C:J

.field public D:J

.field public E:I

.field public F:Z

.field public G:Z

.field public final H:Lc/d/b/a/e/a/mj2;

.field public final b:Landroid/net/Uri;

.field public final c:Lc/d/b/a/e/a/jj2;

.field public final d:I

.field public final e:Landroid/os/Handler;

.field public final f:Lc/d/b/a/e/a/zh2;

.field public final g:Lc/d/b/a/e/a/di2;

.field public final h:J

.field public final i:Lc/d/b/a/e/a/uj2;

.field public final j:Lc/d/b/a/e/a/wh2;

.field public final k:Lc/d/b/a/e/a/xj2;

.field public final l:Ljava/lang/Runnable;

.field public final m:Ljava/lang/Runnable;

.field public final n:Landroid/os/Handler;

.field public final o:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lc/d/b/a/e/a/ni2;",
            ">;"
        }
    .end annotation
.end field

.field public p:Lc/d/b/a/e/a/bi2;

.field public q:Lc/d/b/a/e/a/pf2;

.field public r:Z

.field public s:Z

.field public t:Z

.field public u:Z

.field public v:I

.field public w:Lc/d/b/a/e/a/ri2;

.field public x:J

.field public y:[Z

.field public z:[Z


# direct methods
.method public constructor <init>(Landroid/net/Uri;Lc/d/b/a/e/a/jj2;[Lc/d/b/a/e/a/jf2;ILandroid/os/Handler;Lc/d/b/a/e/a/zh2;Lc/d/b/a/e/a/di2;Lc/d/b/a/e/a/mj2;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/yh2;->b:Landroid/net/Uri;

    iput-object p2, p0, Lc/d/b/a/e/a/yh2;->c:Lc/d/b/a/e/a/jj2;

    iput p4, p0, Lc/d/b/a/e/a/yh2;->d:I

    iput-object p5, p0, Lc/d/b/a/e/a/yh2;->e:Landroid/os/Handler;

    iput-object p6, p0, Lc/d/b/a/e/a/yh2;->f:Lc/d/b/a/e/a/zh2;

    iput-object p7, p0, Lc/d/b/a/e/a/yh2;->g:Lc/d/b/a/e/a/di2;

    iput-object p8, p0, Lc/d/b/a/e/a/yh2;->H:Lc/d/b/a/e/a/mj2;

    int-to-long p1, p9

    iput-wide p1, p0, Lc/d/b/a/e/a/yh2;->h:J

    new-instance p1, Lc/d/b/a/e/a/uj2;

    invoke-direct {p1}, Lc/d/b/a/e/a/uj2;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/yh2;->i:Lc/d/b/a/e/a/uj2;

    new-instance p1, Lc/d/b/a/e/a/wh2;

    invoke-direct {p1, p3, p0}, Lc/d/b/a/e/a/wh2;-><init>([Lc/d/b/a/e/a/jf2;Lc/d/b/a/e/a/yh2;)V

    iput-object p1, p0, Lc/d/b/a/e/a/yh2;->j:Lc/d/b/a/e/a/wh2;

    new-instance p1, Lc/d/b/a/e/a/xj2;

    invoke-direct {p1}, Lc/d/b/a/e/a/xj2;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/yh2;->k:Lc/d/b/a/e/a/xj2;

    new-instance p1, Lc/d/b/a/e/a/rh2;

    invoke-direct {p1, p0}, Lc/d/b/a/e/a/rh2;-><init>(Lc/d/b/a/e/a/yh2;)V

    iput-object p1, p0, Lc/d/b/a/e/a/yh2;->l:Ljava/lang/Runnable;

    new-instance p1, Lc/d/b/a/e/a/sh2;

    invoke-direct {p1, p0}, Lc/d/b/a/e/a/sh2;-><init>(Lc/d/b/a/e/a/yh2;)V

    iput-object p1, p0, Lc/d/b/a/e/a/yh2;->m:Ljava/lang/Runnable;

    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/yh2;->n:Landroid/os/Handler;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, Lc/d/b/a/e/a/yh2;->D:J

    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/yh2;->o:Landroid/util/SparseArray;

    const-wide/16 p1, -0x1

    iput-wide p1, p0, Lc/d/b/a/e/a/yh2;->B:J

    return-void
.end method


# virtual methods
.method public final a(J)Z
    .locals 0

    iget-boolean p1, p0, Lc/d/b/a/e/a/yh2;->F:Z

    if-nez p1, :cond_2

    iget-boolean p1, p0, Lc/d/b/a/e/a/yh2;->s:Z

    if-eqz p1, :cond_0

    iget p1, p0, Lc/d/b/a/e/a/yh2;->v:I

    if-eqz p1, :cond_2

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/yh2;->k:Lc/d/b/a/e/a/xj2;

    invoke-virtual {p1}, Lc/d/b/a/e/a/xj2;->a()Z

    move-result p1

    iget-object p2, p0, Lc/d/b/a/e/a/yh2;->i:Lc/d/b/a/e/a/uj2;

    invoke-virtual {p2}, Lc/d/b/a/e/a/uj2;->a()Z

    move-result p2

    if-nez p2, :cond_1

    invoke-virtual {p0}, Lc/d/b/a/e/a/yh2;->e()V

    const/4 p1, 0x1

    :cond_1
    return p1

    :cond_2
    const/4 p1, 0x0

    return p1
.end method

.method public final b(Lc/d/b/a/e/a/vh2;)V
    .locals 4

    iget-wide v0, p0, Lc/d/b/a/e/a/yh2;->B:J

    const-wide/16 v2, -0x1

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    .line 1
    iget-wide v0, p1, Lc/d/b/a/e/a/vh2;->i:J

    .line 2
    iput-wide v0, p0, Lc/d/b/a/e/a/yh2;->B:J

    :cond_0
    return-void
.end method

.method public final c(Lc/d/b/a/e/a/bi2;J)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/yh2;->p:Lc/d/b/a/e/a/bi2;

    iget-object p1, p0, Lc/d/b/a/e/a/yh2;->k:Lc/d/b/a/e/a/xj2;

    invoke-virtual {p1}, Lc/d/b/a/e/a/xj2;->a()Z

    invoke-virtual {p0}, Lc/d/b/a/e/a/yh2;->e()V

    return-void
.end method

.method public final d()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/yh2;->i:Lc/d/b/a/e/a/uj2;

    const/high16 v1, -0x80000000

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/uj2;->b(I)V

    return-void
.end method

.method public final e()V
    .locals 12

    new-instance v6, Lc/d/b/a/e/a/vh2;

    iget-object v2, p0, Lc/d/b/a/e/a/yh2;->b:Landroid/net/Uri;

    iget-object v3, p0, Lc/d/b/a/e/a/yh2;->c:Lc/d/b/a/e/a/jj2;

    iget-object v4, p0, Lc/d/b/a/e/a/yh2;->j:Lc/d/b/a/e/a/wh2;

    iget-object v5, p0, Lc/d/b/a/e/a/yh2;->k:Lc/d/b/a/e/a/xj2;

    move-object v0, v6

    move-object v1, p0

    invoke-direct/range {v0 .. v5}, Lc/d/b/a/e/a/vh2;-><init>(Lc/d/b/a/e/a/yh2;Landroid/net/Uri;Lc/d/b/a/e/a/jj2;Lc/d/b/a/e/a/wh2;Lc/d/b/a/e/a/xj2;)V

    iget-boolean v0, p0, Lc/d/b/a/e/a/yh2;->s:Z

    const/4 v1, 0x1

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lc/d/b/a/e/a/yh2;->n()Z

    move-result v0

    invoke-static {v0}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    iget-wide v4, p0, Lc/d/b/a/e/a/yh2;->x:J

    cmp-long v0, v4, v2

    if-eqz v0, :cond_1

    iget-wide v7, p0, Lc/d/b/a/e/a/yh2;->D:J

    cmp-long v0, v7, v4

    if-gez v0, :cond_0

    goto :goto_0

    :cond_0
    iput-boolean v1, p0, Lc/d/b/a/e/a/yh2;->F:Z

    iput-wide v2, p0, Lc/d/b/a/e/a/yh2;->D:J

    return-void

    :cond_1
    :goto_0
    iget-object v0, p0, Lc/d/b/a/e/a/yh2;->q:Lc/d/b/a/e/a/pf2;

    iget-wide v4, p0, Lc/d/b/a/e/a/yh2;->D:J

    invoke-interface {v0, v4, v5}, Lc/d/b/a/e/a/pf2;->f(J)J

    move-result-wide v4

    iget-wide v7, p0, Lc/d/b/a/e/a/yh2;->D:J

    .line 1
    iget-object v0, v6, Lc/d/b/a/e/a/vh2;->e:Lc/d/b/a/e/a/mf2;

    iput-wide v4, v0, Lc/d/b/a/e/a/mf2;->a:J

    iput-wide v7, v6, Lc/d/b/a/e/a/vh2;->h:J

    iput-boolean v1, v6, Lc/d/b/a/e/a/vh2;->g:Z

    .line 2
    iput-wide v2, p0, Lc/d/b/a/e/a/yh2;->D:J

    :cond_2
    invoke-virtual {p0}, Lc/d/b/a/e/a/yh2;->l()I

    move-result v0

    iput v0, p0, Lc/d/b/a/e/a/yh2;->E:I

    iget v0, p0, Lc/d/b/a/e/a/yh2;->d:I

    const/4 v4, -0x1

    const/4 v5, 0x6

    const/4 v7, 0x3

    if-ne v0, v4, :cond_4

    iget-boolean v0, p0, Lc/d/b/a/e/a/yh2;->s:Z

    if-eqz v0, :cond_3

    iget-wide v8, p0, Lc/d/b/a/e/a/yh2;->B:J

    const-wide/16 v10, -0x1

    cmp-long v0, v8, v10

    if-nez v0, :cond_3

    iget-object v0, p0, Lc/d/b/a/e/a/yh2;->q:Lc/d/b/a/e/a/pf2;

    if-eqz v0, :cond_5

    invoke-interface {v0}, Lc/d/b/a/e/a/pf2;->a()J

    move-result-wide v8

    cmp-long v0, v8, v2

    if-eqz v0, :cond_5

    :cond_3
    move v5, v7

    goto :goto_1

    :cond_4
    move v5, v0

    :cond_5
    :goto_1
    iget-object v2, p0, Lc/d/b/a/e/a/yh2;->i:Lc/d/b/a/e/a/uj2;

    .line 3
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v3

    if-eqz v3, :cond_6

    goto :goto_2

    :cond_6
    const/4 v1, 0x0

    :goto_2
    invoke-static {v1}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v7

    new-instance v9, Lc/d/b/a/e/a/sj2;

    move-object v0, v9

    move-object v1, v2

    move-object v2, v3

    move-object v3, v6

    move-object v4, p0

    move-wide v6, v7

    invoke-direct/range {v0 .. v7}, Lc/d/b/a/e/a/sj2;-><init>(Lc/d/b/a/e/a/uj2;Landroid/os/Looper;Lc/d/b/a/e/a/vh2;Lc/d/b/a/e/a/yh2;IJ)V

    const-wide/16 v0, 0x0

    invoke-virtual {v9, v0, v1}, Lc/d/b/a/e/a/sj2;->a(J)V

    return-void
.end method

.method public final f(J)J
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/yh2;->q:Lc/d/b/a/e/a/pf2;

    invoke-interface {v0}, Lc/d/b/a/e/a/pf2;->zza()Z

    move-result v0

    const/4 v1, 0x1

    if-eq v1, v0, :cond_0

    const-wide/16 p1, 0x0

    :cond_0
    iput-wide p1, p0, Lc/d/b/a/e/a/yh2;->C:J

    iget-object v0, p0, Lc/d/b/a/e/a/yh2;->o:Landroid/util/SparseArray;

    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v0

    invoke-virtual {p0}, Lc/d/b/a/e/a/yh2;->n()Z

    move-result v2

    xor-int/2addr v1, v2

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-eqz v1, :cond_2

    if-ge v3, v0, :cond_4

    iget-object v4, p0, Lc/d/b/a/e/a/yh2;->y:[Z

    aget-boolean v4, v4, v3

    if-eqz v4, :cond_1

    iget-object v1, p0, Lc/d/b/a/e/a/yh2;->o:Landroid/util/SparseArray;

    invoke-virtual {v1, v3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/ni2;

    invoke-virtual {v1, p1, p2, v2}, Lc/d/b/a/e/a/ni2;->i(JZ)Z

    move-result v1

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    iput-wide p1, p0, Lc/d/b/a/e/a/yh2;->D:J

    iput-boolean v2, p0, Lc/d/b/a/e/a/yh2;->F:Z

    iget-object v1, p0, Lc/d/b/a/e/a/yh2;->i:Lc/d/b/a/e/a/uj2;

    invoke-virtual {v1}, Lc/d/b/a/e/a/uj2;->a()Z

    move-result v1

    if-eqz v1, :cond_3

    iget-object v0, p0, Lc/d/b/a/e/a/yh2;->i:Lc/d/b/a/e/a/uj2;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/uj2;->b:Lc/d/b/a/e/a/sj2;

    invoke-virtual {v0, v2}, Lc/d/b/a/e/a/sj2;->b(Z)V

    goto :goto_2

    :cond_3
    move v1, v2

    :goto_1
    if-ge v1, v0, :cond_4

    .line 2
    iget-object v3, p0, Lc/d/b/a/e/a/yh2;->o:Landroid/util/SparseArray;

    invoke-virtual {v3, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/ni2;

    iget-object v4, p0, Lc/d/b/a/e/a/yh2;->y:[Z

    aget-boolean v4, v4, v1

    invoke-virtual {v3, v4}, Lc/d/b/a/e/a/ni2;->e(Z)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_4
    :goto_2
    iput-boolean v2, p0, Lc/d/b/a/e/a/yh2;->u:Z

    return-wide p1
.end method

.method public final g()Lc/d/b/a/e/a/ri2;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/yh2;->w:Lc/d/b/a/e/a/ri2;

    return-object v0
.end method

.method public final h()J
    .locals 8

    iget-boolean v0, p0, Lc/d/b/a/e/a/yh2;->F:Z

    const-wide/high16 v1, -0x8000000000000000L

    if-eqz v0, :cond_0

    return-wide v1

    :cond_0
    invoke-virtual {p0}, Lc/d/b/a/e/a/yh2;->n()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-wide v0, p0, Lc/d/b/a/e/a/yh2;->D:J

    return-wide v0

    :cond_1
    iget-boolean v0, p0, Lc/d/b/a/e/a/yh2;->A:Z

    if-eqz v0, :cond_3

    iget-object v0, p0, Lc/d/b/a/e/a/yh2;->o:Landroid/util/SparseArray;

    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v0

    const-wide v3, 0x7fffffffffffffffL

    const/4 v5, 0x0

    :goto_0
    if-ge v5, v0, :cond_4

    iget-object v6, p0, Lc/d/b/a/e/a/yh2;->z:[Z

    aget-boolean v6, v6, v5

    if-eqz v6, :cond_2

    iget-object v6, p0, Lc/d/b/a/e/a/yh2;->o:Landroid/util/SparseArray;

    invoke-virtual {v6, v5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lc/d/b/a/e/a/ni2;

    invoke-virtual {v6}, Lc/d/b/a/e/a/ni2;->h()J

    move-result-wide v6

    invoke-static {v3, v4, v6, v7}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v3

    :cond_2
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_3
    invoke-virtual {p0}, Lc/d/b/a/e/a/yh2;->m()J

    move-result-wide v3

    :cond_4
    cmp-long v0, v3, v1

    if-nez v0, :cond_5

    iget-wide v0, p0, Lc/d/b/a/e/a/yh2;->C:J

    return-wide v0

    :cond_5
    return-wide v3
.end method

.method public final i()J
    .locals 2

    iget-boolean v0, p0, Lc/d/b/a/e/a/yh2;->u:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/yh2;->u:Z

    iget-wide v0, p0, Lc/d/b/a/e/a/yh2;->C:J

    return-wide v0

    :cond_0
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    return-wide v0
.end method

.method public final j([Lc/d/b/a/e/a/ui2;[Z[Lc/d/b/a/e/a/xh2;[ZJ)J
    .locals 4

    iget-boolean v0, p0, Lc/d/b/a/e/a/yh2;->s:Z

    invoke-static {v0}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    array-length v2, p1

    if-ge v1, v2, :cond_2

    aget-object v2, p3, v1

    if-eqz v2, :cond_1

    aget-object v3, p1, v1

    if-eqz v3, :cond_0

    aget-boolean v3, p2, v1

    if-nez v3, :cond_1

    .line 1
    :cond_0
    iget v2, v2, Lc/d/b/a/e/a/xh2;->a:I

    .line 2
    iget-object v3, p0, Lc/d/b/a/e/a/yh2;->y:[Z

    aget-boolean v3, v3, v2

    invoke-static {v3}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    iget v3, p0, Lc/d/b/a/e/a/yh2;->v:I

    add-int/lit8 v3, v3, -0x1

    iput v3, p0, Lc/d/b/a/e/a/yh2;->v:I

    iget-object v3, p0, Lc/d/b/a/e/a/yh2;->y:[Z

    aput-boolean v0, v3, v2

    iget-object v3, p0, Lc/d/b/a/e/a/yh2;->o:Landroid/util/SparseArray;

    invoke-virtual {v3, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/ni2;

    invoke-virtual {v2}, Lc/d/b/a/e/a/ni2;->f()V

    const/4 v2, 0x0

    aput-object v2, p3, v1

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    move p2, v0

    move v1, p2

    :goto_1
    array-length v2, p1

    const/4 v3, 0x1

    if-ge p2, v2, :cond_6

    aget-object v2, p3, p2

    if-nez v2, :cond_5

    aget-object v2, p1, p2

    if-eqz v2, :cond_5

    .line 3
    iget-object v1, v2, Lc/d/b/a/e/a/ui2;->c:[I

    array-length v1, v1

    if-ne v1, v3, :cond_3

    move v1, v3

    goto :goto_2

    :cond_3
    move v1, v0

    .line 4
    :goto_2
    invoke-static {v1}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    .line 5
    iget-object v1, v2, Lc/d/b/a/e/a/ui2;->c:[I

    aget v1, v1, v0

    if-nez v1, :cond_4

    move v1, v3

    goto :goto_3

    :cond_4
    move v1, v0

    .line 6
    :goto_3
    invoke-static {v1}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    iget-object v1, p0, Lc/d/b/a/e/a/yh2;->w:Lc/d/b/a/e/a/ri2;

    .line 7
    iget-object v2, v2, Lc/d/b/a/e/a/ui2;->a:Lc/d/b/a/e/a/qi2;

    .line 8
    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/ri2;->a(Lc/d/b/a/e/a/qi2;)I

    move-result v1

    iget-object v2, p0, Lc/d/b/a/e/a/yh2;->y:[Z

    aget-boolean v2, v2, v1

    xor-int/2addr v2, v3

    invoke-static {v2}, Lc/d/b/a/e/a/wh1;->h1(Z)V

    iget v2, p0, Lc/d/b/a/e/a/yh2;->v:I

    add-int/2addr v2, v3

    iput v2, p0, Lc/d/b/a/e/a/yh2;->v:I

    iget-object v2, p0, Lc/d/b/a/e/a/yh2;->y:[Z

    aput-boolean v3, v2, v1

    new-instance v2, Lc/d/b/a/e/a/xh2;

    invoke-direct {v2, p0, v1}, Lc/d/b/a/e/a/xh2;-><init>(Lc/d/b/a/e/a/yh2;I)V

    aput-object v2, p3, p2

    aput-boolean v3, p4, p2

    move v1, v3

    :cond_5
    add-int/lit8 p2, p2, 0x1

    goto :goto_1

    :cond_6
    iget-boolean p1, p0, Lc/d/b/a/e/a/yh2;->t:Z

    if-nez p1, :cond_8

    iget-object p1, p0, Lc/d/b/a/e/a/yh2;->o:Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result p1

    move p2, v0

    :goto_4
    if-ge p2, p1, :cond_8

    iget-object v2, p0, Lc/d/b/a/e/a/yh2;->y:[Z

    aget-boolean v2, v2, p2

    if-nez v2, :cond_7

    iget-object v2, p0, Lc/d/b/a/e/a/yh2;->o:Landroid/util/SparseArray;

    invoke-virtual {v2, p2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/ni2;

    invoke-virtual {v2}, Lc/d/b/a/e/a/ni2;->f()V

    :cond_7
    add-int/lit8 p2, p2, 0x1

    goto :goto_4

    :cond_8
    iget p1, p0, Lc/d/b/a/e/a/yh2;->v:I

    if-nez p1, :cond_9

    iput-boolean v0, p0, Lc/d/b/a/e/a/yh2;->u:Z

    iget-object p1, p0, Lc/d/b/a/e/a/yh2;->i:Lc/d/b/a/e/a/uj2;

    invoke-virtual {p1}, Lc/d/b/a/e/a/uj2;->a()Z

    move-result p1

    if-eqz p1, :cond_d

    iget-object p1, p0, Lc/d/b/a/e/a/yh2;->i:Lc/d/b/a/e/a/uj2;

    .line 9
    iget-object p1, p1, Lc/d/b/a/e/a/uj2;->b:Lc/d/b/a/e/a/sj2;

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/sj2;->b(Z)V

    goto :goto_7

    .line 10
    :cond_9
    iget-boolean p1, p0, Lc/d/b/a/e/a/yh2;->t:Z

    if-eqz p1, :cond_a

    if-eqz v1, :cond_d

    goto :goto_5

    :cond_a
    const-wide/16 p1, 0x0

    cmp-long p1, p5, p1

    if-nez p1, :cond_b

    goto :goto_7

    :cond_b
    :goto_5
    invoke-virtual {p0, p5, p6}, Lc/d/b/a/e/a/yh2;->f(J)J

    move-result-wide p5

    :goto_6
    array-length p1, p3

    if-ge v0, p1, :cond_d

    aget-object p1, p3, v0

    if-eqz p1, :cond_c

    aput-boolean v3, p4, v0

    :cond_c
    add-int/lit8 v0, v0, 0x1

    goto :goto_6

    :cond_d
    :goto_7
    iput-boolean v3, p0, Lc/d/b/a/e/a/yh2;->t:Z

    return-wide p5
.end method

.method public final k(J)V
    .locals 0

    return-void
.end method

.method public final l()I
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/yh2;->o:Landroid/util/SparseArray;

    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v0

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v1, v0, :cond_0

    iget-object v3, p0, Lc/d/b/a/e/a/yh2;->o:Landroid/util/SparseArray;

    invoke-virtual {v3, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/ni2;

    .line 1
    iget-object v3, v3, Lc/d/b/a/e/a/ni2;->a:Lc/d/b/a/e/a/li2;

    .line 2
    iget v4, v3, Lc/d/b/a/e/a/li2;->j:I

    iget v3, v3, Lc/d/b/a/e/a/li2;->i:I

    add-int/2addr v4, v3

    add-int/2addr v2, v4

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return v2
.end method

.method public final m()J
    .locals 6

    iget-object v0, p0, Lc/d/b/a/e/a/yh2;->o:Landroid/util/SparseArray;

    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v0

    const-wide/high16 v1, -0x8000000000000000L

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v0, :cond_0

    iget-object v4, p0, Lc/d/b/a/e/a/yh2;->o:Landroid/util/SparseArray;

    invoke-virtual {v4, v3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lc/d/b/a/e/a/ni2;

    invoke-virtual {v4}, Lc/d/b/a/e/a/ni2;->h()J

    move-result-wide v4

    invoke-static {v1, v2, v4, v5}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v1

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    return-wide v1
.end method

.method public final n()Z
    .locals 4

    iget-wide v0, p0, Lc/d/b/a/e/a/yh2;->D:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final o(II)Lc/d/b/a/e/a/ni2;
    .locals 1

    iget-object p2, p0, Lc/d/b/a/e/a/yh2;->o:Landroid/util/SparseArray;

    invoke-virtual {p2, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lc/d/b/a/e/a/ni2;

    if-nez p2, :cond_0

    new-instance p2, Lc/d/b/a/e/a/ni2;

    iget-object v0, p0, Lc/d/b/a/e/a/yh2;->H:Lc/d/b/a/e/a/mj2;

    invoke-direct {p2, v0}, Lc/d/b/a/e/a/ni2;-><init>(Lc/d/b/a/e/a/mj2;)V

    .line 1
    iput-object p0, p2, Lc/d/b/a/e/a/ni2;->j:Lc/d/b/a/e/a/yh2;

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/yh2;->o:Landroid/util/SparseArray;

    invoke-virtual {v0, p1, p2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :cond_0
    return-object p2
.end method

.method public final p()V
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/d/b/a/e/a/yh2;->r:Z

    iget-object v0, p0, Lc/d/b/a/e/a/yh2;->n:Landroid/os/Handler;

    iget-object v1, p0, Lc/d/b/a/e/a/yh2;->l:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final q(Lc/d/b/a/e/a/pf2;)V
    .locals 1

    iput-object p1, p0, Lc/d/b/a/e/a/yh2;->q:Lc/d/b/a/e/a/pf2;

    iget-object p1, p0, Lc/d/b/a/e/a/yh2;->n:Landroid/os/Handler;

    iget-object v0, p0, Lc/d/b/a/e/a/yh2;->l:Ljava/lang/Runnable;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final bridge r(Lc/d/b/a/e/a/vh2;Z)V
    .locals 2

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/yh2;->b(Lc/d/b/a/e/a/vh2;)V

    if-nez p2, :cond_1

    iget p1, p0, Lc/d/b/a/e/a/yh2;->v:I

    if-lez p1, :cond_1

    iget-object p1, p0, Lc/d/b/a/e/a/yh2;->o:Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result p1

    const/4 p2, 0x0

    :goto_0
    if-ge p2, p1, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/yh2;->o:Landroid/util/SparseArray;

    invoke-virtual {v0, p2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/ni2;

    iget-object v1, p0, Lc/d/b/a/e/a/yh2;->y:[Z

    aget-boolean v1, v1, p2

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/ni2;->e(Z)V

    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lc/d/b/a/e/a/yh2;->p:Lc/d/b/a/e/a/bi2;

    invoke-interface {p1, p0}, Lc/d/b/a/e/a/bi2;->e(Lc/d/b/a/e/a/oi2;)V

    :cond_1
    return-void
.end method

.method public final zza()J
    .locals 2

    iget v0, p0, Lc/d/b/a/e/a/yh2;->v:I

    if-nez v0, :cond_0

    const-wide/high16 v0, -0x8000000000000000L

    return-wide v0

    :cond_0
    invoke-virtual {p0}, Lc/d/b/a/e/a/yh2;->h()J

    move-result-wide v0

    return-wide v0
.end method
