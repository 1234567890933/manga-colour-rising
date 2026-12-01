.class public final Lc/d/b/a/e/a/ct0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/b80;
.implements Lc/d/b/a/e/a/tr2;
.implements Lc/d/b/a/e/a/k50;
.implements Lc/d/b/a/e/a/w40;


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Lc/d/b/a/e/a/wg1;

.field public final d:Lc/d/b/a/e/a/hg1;

.field public final e:Lc/d/b/a/e/a/wf1;

.field public final f:Lc/d/b/a/e/a/uu0;

.field public g:Ljava/lang/Boolean;

.field public final h:Z

.field public final i:Lc/d/b/a/e/a/mk1;

.field public final j:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/wg1;Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/uu0;Lc/d/b/a/e/a/mk1;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ct0;->b:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/ct0;->c:Lc/d/b/a/e/a/wg1;

    iput-object p3, p0, Lc/d/b/a/e/a/ct0;->d:Lc/d/b/a/e/a/hg1;

    iput-object p4, p0, Lc/d/b/a/e/a/ct0;->e:Lc/d/b/a/e/a/wf1;

    iput-object p5, p0, Lc/d/b/a/e/a/ct0;->f:Lc/d/b/a/e/a/uu0;

    sget-object p1, Lc/d/b/a/e/a/w2;->j4:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object p2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object p2, p2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {p2, p1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iput-boolean p1, p0, Lc/d/b/a/e/a/ct0;->h:Z

    iput-object p6, p0, Lc/d/b/a/e/a/ct0;->i:Lc/d/b/a/e/a/mk1;

    iput-object p7, p0, Lc/d/b/a/e/a/ct0;->j:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    invoke-virtual {p0}, Lc/d/b/a/e/a/ct0;->b()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/ct0;->i:Lc/d/b/a/e/a/mk1;

    const-string v1, "adapter_impression"

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/ct0;->c(Ljava/lang/String;)Lc/d/b/a/e/a/lk1;

    move-result-object v1

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/mk1;->b(Lc/d/b/a/e/a/lk1;)V

    return-void
.end method

.method public final b()Z
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/ct0;->g:Ljava/lang/Boolean;

    if-nez v0, :cond_2

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ct0;->g:Ljava/lang/Boolean;

    if-nez v0, :cond_1

    sget-object v0, Lc/d/b/a/e/a/w2;->S0:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 3
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 4
    iget-object v1, p0, Lc/d/b/a/e/a/ct0;->b:Landroid/content/Context;

    invoke-static {v1}, Lc/d/b/a/a/v/b/g1;->H(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    :try_start_1
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->matches(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    move-result v2
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 5
    :try_start_2
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    const-string v3, "CsiActionsListener.isPatternMatched"

    .line 6
    iget-object v4, v1, Lc/d/b/a/e/a/am;->e:Landroid/content/Context;

    iget-object v1, v1, Lc/d/b/a/e/a/am;->f:Lc/d/b/a/e/a/tm;

    invoke-static {v4, v1}, Lc/d/b/a/e/a/ih;->c(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/kh;

    move-result-object v1

    invoke-interface {v1, v0, v3}, Lc/d/b/a/e/a/kh;->a(Ljava/lang/Throwable;Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    .line 7
    :cond_0
    :goto_0
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p0, Lc/d/b/a/e/a/ct0;->g:Ljava/lang/Boolean;

    :cond_1
    monitor-exit p0

    goto :goto_2

    :goto_1
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0

    :cond_2
    :goto_2
    iget-object v0, p0, Lc/d/b/a/e/a/ct0;->g:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final c(Ljava/lang/String;)Lc/d/b/a/e/a/lk1;
    .locals 4

    invoke-static {p1}, Lc/d/b/a/e/a/lk1;->a(Ljava/lang/String;)Lc/d/b/a/e/a/lk1;

    move-result-object p1

    iget-object v0, p0, Lc/d/b/a/e/a/ct0;->d:Lc/d/b/a/e/a/hg1;

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Lc/d/b/a/e/a/lk1;->d(Lc/d/b/a/e/a/hg1;Lc/d/b/a/e/a/em;)Lc/d/b/a/e/a/lk1;

    iget-object v0, p0, Lc/d/b/a/e/a/ct0;->e:Lc/d/b/a/e/a/wf1;

    .line 1
    iget-object v1, p1, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    iget-object v0, v0, Lc/d/b/a/e/a/wf1;->v:Ljava/lang/String;

    const-string v2, "aai"

    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/ct0;->j:Ljava/lang/String;

    .line 3
    iget-object v1, p1, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v2, "request_id"

    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    iget-object v0, p0, Lc/d/b/a/e/a/ct0;->e:Lc/d/b/a/e/a/wf1;

    iget-object v0, v0, Lc/d/b/a/e/a/wf1;->s:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/ct0;->e:Lc/d/b/a/e/a/wf1;

    iget-object v0, v0, Lc/d/b/a/e/a/wf1;->s:Ljava/util/List;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 5
    iget-object v1, p1, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v2, "ancn"

    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/ct0;->e:Lc/d/b/a/e/a/wf1;

    iget-boolean v0, v0, Lc/d/b/a/e/a/wf1;->d0:Z

    if-eqz v0, :cond_2

    .line 7
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v0, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    const/4 v1, 0x1

    .line 8
    iget-object v2, p0, Lc/d/b/a/e/a/ct0;->b:Landroid/content/Context;

    invoke-static {v2}, Lc/d/b/a/a/v/b/g1;->f(Landroid/content/Context;)Z

    move-result v2

    if-eq v1, v2, :cond_1

    const-string v1, "offline"

    goto :goto_0

    :cond_1
    const-string v1, "online"

    .line 9
    :goto_0
    iget-object v2, p1, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v3, "device_connectivity"

    invoke-virtual {v2, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    iget-object v0, v0, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 11
    invoke-interface {v0}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v0

    .line 12
    iget-object v1, p1, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v2, "event_timestamp"

    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p1, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v1, "offline_ad"

    const-string v2, "1"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    return-object p1
.end method

.method public final d(Lc/d/b/a/e/a/lk1;)V
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/ct0;->e:Lc/d/b/a/e/a/wf1;

    iget-boolean v0, v0, Lc/d/b/a/e/a/wf1;->d0:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/ct0;->i:Lc/d/b/a/e/a/mk1;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/mk1;->a(Lc/d/b/a/e/a/lk1;)Ljava/lang/String;

    move-result-object v5

    new-instance p1, Lc/d/b/a/e/a/xu0;

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 2
    invoke-interface {v0}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v2

    iget-object v0, p0, Lc/d/b/a/e/a/ct0;->d:Lc/d/b/a/e/a/hg1;

    iget-object v0, v0, Lc/d/b/a/e/a/hg1;->b:Lc/d/b/a/e/a/gg1;

    iget-object v0, v0, Lc/d/b/a/e/a/gg1;->b:Lc/d/b/a/e/a/zf1;

    iget-object v4, v0, Lc/d/b/a/e/a/zf1;->b:Ljava/lang/String;

    const/4 v6, 0x2

    move-object v1, p1

    invoke-direct/range {v1 .. v6}, Lc/d/b/a/e/a/xu0;-><init>(JLjava/lang/String;Ljava/lang/String;I)V

    iget-object v0, p0, Lc/d/b/a/e/a/ct0;->f:Lc/d/b/a/e/a/uu0;

    .line 3
    new-instance v1, Lc/d/b/a/e/a/su0;

    invoke-direct {v1, v0, p1}, Lc/d/b/a/e/a/su0;-><init>(Lc/d/b/a/e/a/uu0;Lc/d/b/a/e/a/xu0;)V

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/uu0;->a(Lc/d/b/a/e/a/gj1;)V

    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/ct0;->i:Lc/d/b/a/e/a/mk1;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/mk1;->b(Lc/d/b/a/e/a/lk1;)V

    return-void
.end method

.method public final e()V
    .locals 5

    iget-boolean v0, p0, Lc/d/b/a/e/a/ct0;->h:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/ct0;->i:Lc/d/b/a/e/a/mk1;

    const-string v1, "ifts"

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/ct0;->c(Ljava/lang/String;)Lc/d/b/a/e/a/lk1;

    move-result-object v1

    .line 1
    iget-object v2, v1, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v3, "reason"

    const-string v4, "blocked"

    invoke-virtual {v2, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    invoke-interface {v0, v1}, Lc/d/b/a/e/a/mk1;->b(Lc/d/b/a/e/a/lk1;)V

    return-void
.end method

.method public final i()V
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/a/ct0;->b()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/ct0;->e:Lc/d/b/a/e/a/wf1;

    iget-boolean v0, v0, Lc/d/b/a/e/a/wf1;->d0:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    const-string v0, "impression"

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/ct0;->c(Ljava/lang/String;)Lc/d/b/a/e/a/lk1;

    move-result-object v0

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/ct0;->d(Lc/d/b/a/e/a/lk1;)V

    return-void
.end method

.method public final j()V
    .locals 2

    invoke-virtual {p0}, Lc/d/b/a/e/a/ct0;->b()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/ct0;->i:Lc/d/b/a/e/a/mk1;

    const-string v1, "adapter_shown"

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/ct0;->c(Ljava/lang/String;)Lc/d/b/a/e/a/lk1;

    move-result-object v1

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/mk1;->b(Lc/d/b/a/e/a/lk1;)V

    return-void
.end method

.method public final p(Lc/d/b/a/e/a/kc0;)V
    .locals 4

    iget-boolean v0, p0, Lc/d/b/a/e/a/ct0;->h:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    const-string v0, "ifts"

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/ct0;->c(Ljava/lang/String;)Lc/d/b/a/e/a/lk1;

    move-result-object v0

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v2, "reason"

    const-string v3, "exception"

    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    invoke-virtual {p1}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object p1

    .line 3
    iget-object v1, v0, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v2, "msg"

    invoke-virtual {v1, v2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    :cond_1
    iget-object p1, p0, Lc/d/b/a/e/a/ct0;->i:Lc/d/b/a/e/a/mk1;

    invoke-interface {p1, v0}, Lc/d/b/a/e/a/mk1;->b(Lc/d/b/a/e/a/lk1;)V

    return-void
.end method

.method public final y(Lc/d/b/a/e/a/xr2;)V
    .locals 5

    iget-boolean v0, p0, Lc/d/b/a/e/a/ct0;->h:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget v0, p1, Lc/d/b/a/e/a/xr2;->b:I

    iget-object v1, p1, Lc/d/b/a/e/a/xr2;->c:Ljava/lang/String;

    iget-object v2, p1, Lc/d/b/a/e/a/xr2;->d:Ljava/lang/String;

    const-string v3, "com.google.android.gms.ads"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v2, p1, Lc/d/b/a/e/a/xr2;->e:Lc/d/b/a/e/a/xr2;

    if-eqz v2, :cond_1

    iget-object v2, v2, Lc/d/b/a/e/a/xr2;->d:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    iget-object p1, p1, Lc/d/b/a/e/a/xr2;->e:Lc/d/b/a/e/a/xr2;

    iget v0, p1, Lc/d/b/a/e/a/xr2;->b:I

    iget-object v1, p1, Lc/d/b/a/e/a/xr2;->c:Ljava/lang/String;

    :cond_1
    iget-object p1, p0, Lc/d/b/a/e/a/ct0;->c:Lc/d/b/a/e/a/wg1;

    invoke-virtual {p1, v1}, Lc/d/b/a/e/a/wg1;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "ifts"

    invoke-virtual {p0, v1}, Lc/d/b/a/e/a/ct0;->c(Ljava/lang/String;)Lc/d/b/a/e/a/lk1;

    move-result-object v1

    .line 1
    iget-object v2, v1, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v3, "reason"

    const-string v4, "adapter"

    invoke-virtual {v2, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-ltz v0, :cond_2

    .line 2
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v0

    .line 3
    iget-object v2, v1, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v3, "arec"

    invoke-virtual {v2, v3, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    if-eqz p1, :cond_3

    iget-object v0, v1, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v2, "areec"

    invoke-virtual {v0, v2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    :cond_3
    iget-object p1, p0, Lc/d/b/a/e/a/ct0;->i:Lc/d/b/a/e/a/mk1;

    invoke-interface {p1, v1}, Lc/d/b/a/e/a/mk1;->b(Lc/d/b/a/e/a/lk1;)V

    return-void
.end method

.method public final z()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/ct0;->e:Lc/d/b/a/e/a/wf1;

    iget-boolean v0, v0, Lc/d/b/a/e/a/wf1;->d0:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    const-string v0, "click"

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/ct0;->c(Ljava/lang/String;)Lc/d/b/a/e/a/lk1;

    move-result-object v0

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/ct0;->d(Lc/d/b/a/e/a/lk1;)V

    return-void
.end method
