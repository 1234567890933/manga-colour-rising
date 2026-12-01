.class public final synthetic Lc/d/b/a/e/a/jo0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/uo0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/uo0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/jo0;->b:Lc/d/b/a/e/a/uo0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    iget-object v0, p0, Lc/d/b/a/e/a/jo0;->b:Lc/d/b/a/e/a/uo0;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/uo0;->l:Lc/d/b/a/e/a/gn0;

    .line 2
    monitor-enter v1

    :try_start_0
    sget-object v2, Lc/d/b/a/e/a/w2;->g1:Lc/d/b/a/e/a/o2;

    .line 3
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v4, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v4, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    sget-object v2, Lc/d/b/a/e/a/w2;->Z4:Lc/d/b/a/e/a/o2;

    .line 5
    iget-object v3, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {v3, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_1

    :cond_0
    iget-boolean v2, v1, Lc/d/b/a/e/a/gn0;->d:Z

    if-nez v2, :cond_2

    invoke-virtual {v1}, Lc/d/b/a/e/a/gn0;->e()Ljava/util/Map;

    move-result-object v2

    const-string v3, "action"

    const-string v5, "init_finished"
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v6, v2

    check-cast v6, Ljava/util/HashMap;

    :try_start_1
    invoke-virtual {v6, v3, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v3, v1, Lc/d/b/a/e/a/gn0;->b:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v2, v1, Lc/d/b/a/e/a/gn0;->b:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map;

    iget-object v5, v1, Lc/d/b/a/e/a/gn0;->f:Lc/d/b/a/e/a/cn0;

    invoke-virtual {v5, v3}, Lc/d/b/a/e/a/en0;->a(Ljava/util/Map;)V

    goto :goto_0

    :cond_1
    iput-boolean v4, v1, Lc/d/b/a/e/a/gn0;->d:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_2
    :goto_1
    monitor-exit v1

    .line 7
    iget-object v1, v0, Lc/d/b/a/e/a/uo0;->o:Lc/d/b/a/e/a/v90;

    .line 8
    sget-object v2, Lc/d/b/a/e/a/u90;->a:Lc/d/b/a/e/a/p80;

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    .line 9
    iput-boolean v4, v0, Lc/d/b/a/e/a/uo0;->b:Z

    return-void

    :catchall_0
    move-exception v0

    .line 10
    monitor-exit v1

    throw v0
.end method
