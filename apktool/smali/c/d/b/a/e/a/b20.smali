.class public final Lc/d/b/a/e/a/b20;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/fr0;

.field public final b:Lc/d/b/a/e/a/mg1;

.field public final c:Lc/d/b/a/e/a/bk1;

.field public final d:Lc/d/b/a/e/a/iw;

.field public final e:Lc/d/b/a/e/a/az0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/az0<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final f:Lc/d/b/a/e/a/l80;

.field public final g:Lc/d/b/a/e/a/hg1;

.field public final h:Lc/d/b/a/e/a/hs0;

.field public final i:Lc/d/b/a/e/a/y30;

.field public final j:Ljava/util/concurrent/Executor;

.field public final k:Lc/d/b/a/e/a/ur0;

.field public final l:Lc/d/b/a/e/a/mv0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/fr0;Lc/d/b/a/e/a/mg1;Lc/d/b/a/e/a/bk1;Lc/d/b/a/e/a/iw;Lc/d/b/a/e/a/az0;Lc/d/b/a/e/a/l80;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/hs0;Lc/d/b/a/e/a/y30;Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/ur0;Lc/d/b/a/e/a/mv0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/fr0;",
            "Lc/d/b/a/e/a/mg1;",
            "Lc/d/b/a/e/a/bk1;",
            "Lc/d/b/a/e/a/iw;",
            "Lc/d/b/a/e/a/az0<",
            "TT;>;",
            "Lc/d/b/a/e/a/l80;",
            "Lc/d/b/a/e/a/hg1;",
            "Lc/d/b/a/e/a/hs0;",
            "Lc/d/b/a/e/a/y30;",
            "Ljava/util/concurrent/Executor;",
            "Lc/d/b/a/e/a/ur0;",
            "Lc/d/b/a/e/a/mv0;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/b20;->a:Lc/d/b/a/e/a/fr0;

    iput-object p2, p0, Lc/d/b/a/e/a/b20;->b:Lc/d/b/a/e/a/mg1;

    iput-object p3, p0, Lc/d/b/a/e/a/b20;->c:Lc/d/b/a/e/a/bk1;

    iput-object p4, p0, Lc/d/b/a/e/a/b20;->d:Lc/d/b/a/e/a/iw;

    iput-object p5, p0, Lc/d/b/a/e/a/b20;->e:Lc/d/b/a/e/a/az0;

    iput-object p6, p0, Lc/d/b/a/e/a/b20;->f:Lc/d/b/a/e/a/l80;

    iput-object p7, p0, Lc/d/b/a/e/a/b20;->g:Lc/d/b/a/e/a/hg1;

    iput-object p8, p0, Lc/d/b/a/e/a/b20;->h:Lc/d/b/a/e/a/hs0;

    iput-object p9, p0, Lc/d/b/a/e/a/b20;->i:Lc/d/b/a/e/a/y30;

    iput-object p10, p0, Lc/d/b/a/e/a/b20;->j:Ljava/util/concurrent/Executor;

    iput-object p11, p0, Lc/d/b/a/e/a/b20;->k:Lc/d/b/a/e/a/ur0;

    iput-object p12, p0, Lc/d/b/a/e/a/b20;->l:Lc/d/b/a/e/a/mv0;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/ct1;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/xh;",
            ">;)",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/hg1;",
            ">;"
        }
    .end annotation

    sget-object v0, Lc/d/b/a/e/a/vj1;->e:Lc/d/b/a/e/a/vj1;

    iget-object v1, p0, Lc/d/b/a/e/a/b20;->g:Lc/d/b/a/e/a/hg1;

    if-eqz v1, :cond_0

    iget-object p1, p0, Lc/d/b/a/e/a/b20;->c:Lc/d/b/a/e/a/bk1;

    invoke-static {v1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    goto/16 :goto_3

    .line 1
    :cond_0
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v1, Lc/d/b/a/a/v/u;->i:Lc/d/b/a/e/a/fn2;

    .line 2
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v3, Lc/d/b/a/e/a/w2;->c2:Lc/d/b/a/e/a/o2;

    .line 3
    sget-object v4, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v5, v4, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v5, v3}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_1

    iget-object v3, v2, Lc/d/b/a/e/a/fn2;->b:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    invoke-virtual {v2}, Lc/d/b/a/e/a/fn2;->d()V

    sget-object v5, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    iget-object v6, v2, Lc/d/b/a/e/a/fn2;->a:Ljava/lang/Runnable;

    invoke-virtual {v5, v6}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iget-object v2, v2, Lc/d/b/a/e/a/fn2;->a:Ljava/lang/Runnable;

    sget-object v6, Lc/d/b/a/e/a/w2;->d2:Lc/d/b/a/e/a/o2;

    .line 5
    iget-object v7, v4, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {v7, v6}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Long;

    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    invoke-virtual {v5, v2, v6, v7}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    monitor-exit v3

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    .line 7
    :cond_1
    :goto_0
    iget-object v2, p0, Lc/d/b/a/e/a/b20;->b:Lc/d/b/a/e/a/mg1;

    iget-object v2, v2, Lc/d/b/a/e/a/mg1;->d:Lc/d/b/a/e/a/ds2;

    iget-object v2, v2, Lc/d/b/a/e/a/ds2;->t:Lc/d/b/a/e/a/vr2;

    if-eqz v2, :cond_5

    iget-object p1, p0, Lc/d/b/a/e/a/b20;->c:Lc/d/b/a/e/a/bk1;

    iget-object v2, p0, Lc/d/b/a/e/a/b20;->a:Lc/d/b/a/e/a/fr0;

    .line 8
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    iget-object v1, v1, Lc/d/b/a/a/v/u;->p:Lc/d/b/a/e/a/rb;

    .line 10
    iget-object v3, v2, Lc/d/b/a/e/a/fr0;->a:Landroid/content/Context;

    iget-object v5, v2, Lc/d/b/a/e/a/fr0;->b:Lc/d/b/a/e/a/tm;

    invoke-virtual {v1, v3, v5}, Lc/d/b/a/e/a/rb;->b(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/zb;

    move-result-object v1

    sget-object v3, Lc/d/b/a/e/a/wb;->b:Lc/d/b/a/e/a/vb;

    .line 11
    new-instance v5, Lc/d/b/a/e/a/ec;

    iget-object v1, v1, Lc/d/b/a/e/a/zb;->a:Lc/d/b/a/e/a/nb;

    const-string v6, "google.afma.response.normalize"

    invoke-direct {v5, v1, v6, v3, v3}, Lc/d/b/a/e/a/ec;-><init>(Lc/d/b/a/e/a/nb;Ljava/lang/String;Lc/d/b/a/e/a/tb;Lc/d/b/a/e/a/sb;)V

    .line 12
    iget-object v1, v2, Lc/d/b/a/e/a/fr0;->c:Lc/d/b/a/e/a/mg1;

    iget-object v1, v1, Lc/d/b/a/e/a/mg1;->d:Lc/d/b/a/e/a/ds2;

    iget-object v1, v1, Lc/d/b/a/e/a/ds2;->t:Lc/d/b/a/e/a/vr2;

    sget-object v3, Lc/d/b/a/e/a/w2;->n4:Lc/d/b/a/e/a/o2;

    .line 13
    iget-object v4, v4, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 14
    invoke-virtual {v4, v3}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    const-string v4, ""

    if-nez v3, :cond_2

    goto :goto_1

    :cond_2
    if-eqz v1, :cond_4

    :try_start_1
    new-instance v3, Lorg/json/JSONObject;

    iget-object v6, v1, Lc/d/b/a/e/a/vr2;->b:Ljava/lang/String;

    invoke-direct {v3, v6}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    new-instance v6, Lorg/json/JSONObject;

    iget-object v7, v1, Lc/d/b/a/e/a/vr2;->c:Ljava/lang/String;

    invoke-direct {v6, v7}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    const-string v7, "request_id"

    invoke-virtual {v3, v7, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v6, v7, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v7

    if-nez v7, :cond_4

    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    goto :goto_2

    :cond_3
    :goto_1
    invoke-static {v4}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v3

    new-instance v4, Lc/d/b/a/e/a/cr0;

    invoke-direct {v4, v2, v1}, Lc/d/b/a/e/a/cr0;-><init>(Lc/d/b/a/e/a/fr0;Lc/d/b/a/e/a/vr2;)V

    iget-object v1, v2, Lc/d/b/a/e/a/fr0;->d:Ljava/util/concurrent/Executor;

    invoke-static {v3, v4, v1}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    new-instance v3, Lc/d/b/a/e/a/dr0;

    invoke-direct {v3, v5}, Lc/d/b/a/e/a/dr0;-><init>(Lc/d/b/a/e/a/ec;)V

    iget-object v4, v2, Lc/d/b/a/e/a/fr0;->d:Ljava/util/concurrent/Executor;

    invoke-static {v1, v3, v4}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    new-instance v3, Lc/d/b/a/e/a/er0;

    invoke-direct {v3, v2}, Lc/d/b/a/e/a/er0;-><init>(Lc/d/b/a/e/a/fr0;)V

    iget-object v2, v2, Lc/d/b/a/e/a/fr0;->d:Ljava/util/concurrent/Executor;

    invoke-static {v1, v3, v2}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    goto :goto_3

    :catch_0
    :cond_4
    :goto_2
    new-instance v1, Lc/d/b/a/e/a/yy0;

    const/16 v2, 0xe

    const-string v3, "Mismatch request IDs."

    invoke-direct {v1, v2, v3}, Lc/d/b/a/e/a/yy0;-><init>(ILjava/lang/String;)V

    .line 15
    new-instance v2, Lc/d/b/a/e/a/xs1;

    invoke-direct {v2, v1}, Lc/d/b/a/e/a/xs1;-><init>(Ljava/lang/Throwable;)V

    move-object v1, v2

    .line 16
    :goto_3
    invoke-static {v1, v0, p1}, Lc/d/b/a/e/a/wh1;->q(Lc/d/b/a/e/a/ct1;Ljava/lang/Object;Lc/d/b/a/e/a/tj1;)Lc/d/b/a/e/a/sj1;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/sj1;->f()Lc/d/b/a/e/a/ij1;

    move-result-object p1

    return-object p1

    .line 17
    :cond_5
    iget-object v1, p0, Lc/d/b/a/e/a/b20;->c:Lc/d/b/a/e/a/bk1;

    invoke-virtual {v1, v0, p1}, Lc/d/b/a/e/a/tj1;->a(Ljava/lang/Object;Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/sj1;

    move-result-object p1

    iget-object v0, p0, Lc/d/b/a/e/a/b20;->k:Lc/d/b/a/e/a/ur0;

    .line 18
    new-instance v1, Lc/d/b/a/e/a/w10;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/w10;-><init>(Lc/d/b/a/e/a/ur0;)V

    .line 19
    iget-object v0, p1, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    .line 20
    iget-object v0, v0, Lc/d/b/a/e/a/tj1;->a:Lc/d/b/a/e/a/dt1;

    .line 21
    invoke-virtual {p1, v1, v0}, Lc/d/b/a/e/a/sj1;->b(Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/sj1;

    move-result-object p1

    .line 22
    invoke-virtual {p1}, Lc/d/b/a/e/a/sj1;->f()Lc/d/b/a/e/a/ij1;

    move-result-object p1

    return-object p1
.end method

.method public final b()Lc/d/b/a/e/a/ct1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/hg1;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/b20;->i:Lc/d/b/a/e/a/y30;

    invoke-virtual {v0}, Lc/d/b/a/e/a/y30;->b()Lc/d/b/a/e/a/ct1;

    move-result-object v0

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/b20;->a(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0
.end method

.method public final c(Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/ct1;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/hg1;",
            ">;)",
            "Lc/d/b/a/e/a/ct1<",
            "TT;>;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/b20;->c:Lc/d/b/a/e/a/bk1;

    sget-object v1, Lc/d/b/a/e/a/vj1;->f:Lc/d/b/a/e/a/vj1;

    invoke-virtual {v0, v1, p1}, Lc/d/b/a/e/a/tj1;->a(Ljava/lang/Object;Lc/d/b/a/e/a/ct1;)Lc/d/b/a/e/a/sj1;

    move-result-object p1

    new-instance v0, Lc/d/b/a/e/a/x10;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/x10;-><init>(Lc/d/b/a/e/a/b20;)V

    .line 1
    new-instance v1, Lc/d/b/a/e/a/nj1;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/nj1;-><init>(Lc/d/b/a/e/a/gj1;)V

    .line 2
    iget-object v0, p1, Lc/d/b/a/e/a/sj1;->f:Lc/d/b/a/e/a/tj1;

    .line 3
    iget-object v0, v0, Lc/d/b/a/e/a/tj1;->a:Lc/d/b/a/e/a/dt1;

    .line 4
    invoke-virtual {p1, v1, v0}, Lc/d/b/a/e/a/sj1;->b(Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/sj1;

    move-result-object p1

    .line 5
    iget-object v0, p0, Lc/d/b/a/e/a/b20;->e:Lc/d/b/a/e/a/az0;

    invoke-virtual {p1, v0}, Lc/d/b/a/e/a/sj1;->a(Lc/d/b/a/e/a/is1;)Lc/d/b/a/e/a/sj1;

    move-result-object p1

    sget-object v0, Lc/d/b/a/e/a/w2;->d3:Lc/d/b/a/e/a/o2;

    .line 6
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 7
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lc/d/b/a/e/a/w2;->e3:Lc/d/b/a/e/a/o2;

    .line 8
    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 9
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    int-to-long v0, v0

    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {p1, v0, v1, v2}, Lc/d/b/a/e/a/sj1;->e(JLjava/util/concurrent/TimeUnit;)Lc/d/b/a/e/a/sj1;

    move-result-object p1

    :cond_0
    invoke-virtual {p1}, Lc/d/b/a/e/a/sj1;->f()Lc/d/b/a/e/a/ij1;

    move-result-object p1

    return-object p1
.end method
