.class public final Lc/d/b/a/e/a/kf1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/d31;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/d31<",
        "Lc/d/b/a/e/a/mj0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/util/concurrent/Executor;

.field public final c:Lc/d/b/a/e/a/ct;

.field public final d:Lc/d/b/a/e/a/bf1;

.field public final e:Lc/d/b/a/e/a/pd1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/pd1<",
            "Lc/d/b/a/e/a/pj0;",
            "Lc/d/b/a/e/a/mj0;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Lc/d/b/a/e/a/ig1;

.field public final g:Lc/d/b/a/e/a/lg1;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field

.field public h:Lc/d/b/a/e/a/ct1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/mj0;",
            ">;"
        }
    .end annotation

    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/ct;Lc/d/b/a/e/a/pd1;Lc/d/b/a/e/a/bf1;Lc/d/b/a/e/a/lg1;Lc/d/b/a/e/a/ig1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/concurrent/Executor;",
            "Lc/d/b/a/e/a/ct;",
            "Lc/d/b/a/e/a/pd1<",
            "Lc/d/b/a/e/a/pj0;",
            "Lc/d/b/a/e/a/mj0;",
            ">;",
            "Lc/d/b/a/e/a/bf1;",
            "Lc/d/b/a/e/a/lg1;",
            "Lc/d/b/a/e/a/ig1;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/kf1;->a:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/kf1;->b:Ljava/util/concurrent/Executor;

    iput-object p3, p0, Lc/d/b/a/e/a/kf1;->c:Lc/d/b/a/e/a/ct;

    iput-object p4, p0, Lc/d/b/a/e/a/kf1;->e:Lc/d/b/a/e/a/pd1;

    iput-object p5, p0, Lc/d/b/a/e/a/kf1;->d:Lc/d/b/a/e/a/bf1;

    iput-object p6, p0, Lc/d/b/a/e/a/kf1;->g:Lc/d/b/a/e/a/lg1;

    iput-object p7, p0, Lc/d/b/a/e/a/kf1;->f:Lc/d/b/a/e/a/ig1;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    const/4 v0, 0x0

    throw v0
.end method

.method public final b(Lc/d/b/a/e/a/ds2;Ljava/lang/String;Lc/d/b/a/e/a/b31;Lc/d/b/a/e/a/c31;)Z
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ds2;",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/b31;",
            "Lc/d/b/a/e/a/c31<",
            "-",
            "Lc/d/b/a/e/a/mj0;",
            ">;)Z"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    const/4 v3, 0x1

    if-nez v2, :cond_0

    const-string v1, "Ad unit ID should not be null for rewarded video ad."

    invoke-static {v1}, Lb/v/c;->n1(Ljava/lang/String;)V

    iget-object v1, v0, Lc/d/b/a/e/a/kf1;->b:Ljava/util/concurrent/Executor;

    new-instance v2, Lc/d/b/a/e/a/ef1;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/ef1;-><init>(Lc/d/b/a/e/a/kf1;)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    goto :goto_0

    :cond_0
    iget-object v4, v0, Lc/d/b/a/e/a/kf1;->h:Lc/d/b/a/e/a/ct1;

    if-eqz v4, :cond_1

    invoke-interface {v4}, Ljava/util/concurrent/Future;->isDone()Z

    move-result v4

    if-nez v4, :cond_1

    :goto_0
    const/4 v3, 0x0

    goto/16 :goto_1

    :cond_1
    iget-object v4, v0, Lc/d/b/a/e/a/kf1;->a:Landroid/content/Context;

    iget-boolean v5, v1, Lc/d/b/a/e/a/ds2;->g:Z

    invoke-static {v4, v5}, Lc/d/b/a/e/a/hu0;->i(Landroid/content/Context;Z)V

    sget-object v4, Lc/d/b/a/e/a/w2;->g5:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v5, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v5, v5, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v5, v4}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_2

    iget-boolean v4, v1, Lc/d/b/a/e/a/ds2;->g:Z

    if-eqz v4, :cond_2

    iget-object v4, v0, Lc/d/b/a/e/a/kf1;->c:Lc/d/b/a/e/a/ct;

    invoke-virtual {v4}, Lc/d/b/a/e/a/ct;->z()Lc/d/b/a/e/a/kp0;

    move-result-object v4

    invoke-virtual {v4, v3}, Lc/d/b/a/e/a/kp0;->b(Z)V

    :cond_2
    iget-object v4, v0, Lc/d/b/a/e/a/kf1;->g:Lc/d/b/a/e/a/lg1;

    .line 3
    iput-object v2, v4, Lc/d/b/a/e/a/lg1;->c:Ljava/lang/String;

    .line 4
    new-instance v2, Lc/d/b/a/e/a/hs2;

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x1

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-string v6, "reward_mb"

    move-object v5, v2

    invoke-direct/range {v5 .. v20}, Lc/d/b/a/e/a/hs2;-><init>(Ljava/lang/String;IIZII[Lc/d/b/a/e/a/hs2;ZZZZZZZZ)V

    .line 5
    iput-object v2, v4, Lc/d/b/a/e/a/lg1;->b:Lc/d/b/a/e/a/hs2;

    .line 6
    iput-object v1, v4, Lc/d/b/a/e/a/lg1;->a:Lc/d/b/a/e/a/ds2;

    .line 7
    invoke-virtual {v4}, Lc/d/b/a/e/a/lg1;->a()Lc/d/b/a/e/a/mg1;

    move-result-object v1

    new-instance v2, Lc/d/b/a/e/a/jf1;

    const/4 v4, 0x0

    invoke-direct {v2, v4}, Lc/d/b/a/e/a/jf1;-><init>(Lc/d/b/a/e/a/if1;)V

    iput-object v1, v2, Lc/d/b/a/e/a/jf1;->a:Lc/d/b/a/e/a/mg1;

    iget-object v1, v0, Lc/d/b/a/e/a/kf1;->e:Lc/d/b/a/e/a/pd1;

    new-instance v5, Lc/d/b/a/e/a/qd1;

    invoke-direct {v5, v2, v4}, Lc/d/b/a/e/a/qd1;-><init>(Lc/d/b/a/e/a/nd1;Lc/d/b/a/e/a/xh;)V

    new-instance v4, Lc/d/b/a/e/a/ff1;

    invoke-direct {v4, v0}, Lc/d/b/a/e/a/ff1;-><init>(Lc/d/b/a/e/a/kf1;)V

    invoke-interface {v1, v5, v4}, Lc/d/b/a/e/a/pd1;->a(Lc/d/b/a/e/a/qd1;Lc/d/b/a/e/a/od1;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    iput-object v1, v0, Lc/d/b/a/e/a/kf1;->h:Lc/d/b/a/e/a/ct1;

    new-instance v4, Lc/d/b/a/e/a/if1;

    move-object/from16 v5, p4

    invoke-direct {v4, v0, v5, v2}, Lc/d/b/a/e/a/if1;-><init>(Lc/d/b/a/e/a/kf1;Lc/d/b/a/e/a/c31;Lc/d/b/a/e/a/jf1;)V

    iget-object v2, v0, Lc/d/b/a/e/a/kf1;->b:Ljava/util/concurrent/Executor;

    .line 8
    new-instance v5, Lc/d/b/a/e/a/vs1;

    invoke-direct {v5, v1, v4}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    invoke-interface {v1, v5, v2}, Lc/d/b/a/e/a/ct1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    :goto_1
    return v3
.end method

.method public final c(Lc/d/b/a/e/a/nd1;)Lc/d/b/a/e/a/dv;
    .locals 3

    check-cast p1, Lc/d/b/a/e/a/jf1;

    iget-object v0, p0, Lc/d/b/a/e/a/kf1;->c:Lc/d/b/a/e/a/ct;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ct;->t()Lc/d/b/a/e/a/dv;

    move-result-object v0

    new-instance v1, Lc/d/b/a/e/a/c40;

    invoke-direct {v1}, Lc/d/b/a/e/a/c40;-><init>()V

    iget-object v2, p0, Lc/d/b/a/e/a/kf1;->a:Landroid/content/Context;

    .line 1
    iput-object v2, v1, Lc/d/b/a/e/a/c40;->a:Landroid/content/Context;

    .line 2
    iget-object p1, p1, Lc/d/b/a/e/a/jf1;->a:Lc/d/b/a/e/a/mg1;

    .line 3
    iput-object p1, v1, Lc/d/b/a/e/a/c40;->b:Lc/d/b/a/e/a/mg1;

    .line 4
    iget-object p1, p0, Lc/d/b/a/e/a/kf1;->f:Lc/d/b/a/e/a/ig1;

    .line 5
    iput-object p1, v1, Lc/d/b/a/e/a/c40;->d:Lc/d/b/a/e/a/ig1;

    .line 6
    new-instance p1, Lc/d/b/a/e/a/d40;

    invoke-direct {p1, v1}, Lc/d/b/a/e/a/d40;-><init>(Lc/d/b/a/e/a/c40;)V

    .line 7
    iput-object p1, v0, Lc/d/b/a/e/a/dv;->b:Lc/d/b/a/e/a/d40;

    .line 8
    new-instance p1, Lc/d/b/a/e/a/r80;

    invoke-direct {p1}, Lc/d/b/a/e/a/r80;-><init>()V

    .line 9
    new-instance v1, Lc/d/b/a/e/a/s80;

    invoke-direct {v1, p1}, Lc/d/b/a/e/a/s80;-><init>(Lc/d/b/a/e/a/r80;)V

    .line 10
    iput-object v1, v0, Lc/d/b/a/e/a/dv;->a:Lc/d/b/a/e/a/s80;

    return-object v0
.end method
