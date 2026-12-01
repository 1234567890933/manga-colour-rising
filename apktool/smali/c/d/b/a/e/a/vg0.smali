.class public final synthetic Lc/d/b/a/e/a/vg0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final a:Lc/d/b/a/e/a/ct1;

.field public final b:Lc/d/b/a/e/a/ct1;

.field public final c:Lc/d/b/a/e/a/ct1;

.field public final d:Lc/d/b/a/e/a/ct1;

.field public final e:Lc/d/b/a/e/a/ct1;

.field public final f:Lorg/json/JSONObject;

.field public final g:Lc/d/b/a/e/a/ct1;

.field public final h:Lc/d/b/a/e/a/ct1;

.field public final i:Lc/d/b/a/e/a/ct1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/xg0;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/ct1;Lorg/json/JSONObject;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/ct1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/vg0;->a:Lc/d/b/a/e/a/ct1;

    iput-object p3, p0, Lc/d/b/a/e/a/vg0;->b:Lc/d/b/a/e/a/ct1;

    iput-object p4, p0, Lc/d/b/a/e/a/vg0;->c:Lc/d/b/a/e/a/ct1;

    iput-object p5, p0, Lc/d/b/a/e/a/vg0;->d:Lc/d/b/a/e/a/ct1;

    iput-object p6, p0, Lc/d/b/a/e/a/vg0;->e:Lc/d/b/a/e/a/ct1;

    iput-object p7, p0, Lc/d/b/a/e/a/vg0;->f:Lorg/json/JSONObject;

    iput-object p8, p0, Lc/d/b/a/e/a/vg0;->g:Lc/d/b/a/e/a/ct1;

    iput-object p9, p0, Lc/d/b/a/e/a/vg0;->h:Lc/d/b/a/e/a/ct1;

    iput-object p10, p0, Lc/d/b/a/e/a/vg0;->i:Lc/d/b/a/e/a/ct1;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 9

    iget-object v0, p0, Lc/d/b/a/e/a/vg0;->a:Lc/d/b/a/e/a/ct1;

    iget-object v1, p0, Lc/d/b/a/e/a/vg0;->b:Lc/d/b/a/e/a/ct1;

    iget-object v2, p0, Lc/d/b/a/e/a/vg0;->c:Lc/d/b/a/e/a/ct1;

    iget-object v3, p0, Lc/d/b/a/e/a/vg0;->d:Lc/d/b/a/e/a/ct1;

    iget-object v4, p0, Lc/d/b/a/e/a/vg0;->e:Lc/d/b/a/e/a/ct1;

    iget-object v5, p0, Lc/d/b/a/e/a/vg0;->f:Lorg/json/JSONObject;

    iget-object v6, p0, Lc/d/b/a/e/a/vg0;->g:Lc/d/b/a/e/a/ct1;

    iget-object v7, p0, Lc/d/b/a/e/a/vg0;->h:Lc/d/b/a/e/a/ct1;

    iget-object v8, p0, Lc/d/b/a/e/a/vg0;->i:Lc/d/b/a/e/a/ct1;

    invoke-interface {v0}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/ke0;

    invoke-interface {v1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    .line 1
    monitor-enter v0

    :try_start_0
    iput-object v1, v0, Lc/d/b/a/e/a/ke0;->e:Ljava/util/List;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_a

    monitor-exit v0

    .line 2
    invoke-interface {v2}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/l5;

    .line 3
    monitor-enter v0

    :try_start_1
    iput-object v1, v0, Lc/d/b/a/e/a/ke0;->o:Lc/d/b/a/e/a/l5;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_9

    monitor-exit v0

    .line 4
    invoke-interface {v3}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/l5;

    .line 5
    monitor-enter v0

    :try_start_2
    iput-object v1, v0, Lc/d/b/a/e/a/ke0;->p:Lc/d/b/a/e/a/l5;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_8

    monitor-exit v0

    .line 6
    invoke-interface {v4}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/f5;

    .line 7
    monitor-enter v0

    :try_start_3
    iput-object v1, v0, Lc/d/b/a/e/a/ke0;->c:Lc/d/b/a/e/a/f5;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_7

    monitor-exit v0

    const-string v1, "mute"

    .line 8
    invoke-virtual {v5, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    if-nez v1, :cond_1

    .line 9
    :cond_0
    :goto_0
    sget-object v1, Lc/d/b/a/e/a/kq1;->c:Lc/d/b/a/e/a/fq1;

    sget-object v1, Lc/d/b/a/e/a/sq1;->f:Lc/d/b/a/e/a/kq1;

    goto :goto_2

    :cond_1
    const-string v2, "reasons"

    .line 10
    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    move-result v2

    if-gtz v2, :cond_2

    goto :goto_0

    :cond_2
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    const/4 v3, 0x0

    :goto_1
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    move-result v4

    if-ge v3, v4, :cond_4

    invoke-virtual {v1, v3}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    move-result-object v4

    invoke-static {v4}, Lc/d/b/a/e/a/hh0;->e(Lorg/json/JSONObject;)Lc/d/b/a/e/a/m1;

    move-result-object v4

    if-eqz v4, :cond_3

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_4
    invoke-static {v2}, Lc/d/b/a/e/a/kq1;->s(Ljava/util/Collection;)Lc/d/b/a/e/a/kq1;

    move-result-object v1

    .line 11
    :goto_2
    monitor-enter v0

    :try_start_4
    iput-object v1, v0, Lc/d/b/a/e/a/ke0;->f:Ljava/util/List;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_6

    monitor-exit v0

    const-string v1, "mute"

    .line 12
    invoke-virtual {v5, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    const/4 v2, 0x0

    if-nez v1, :cond_5

    goto :goto_3

    :cond_5
    const-string v3, "default_reason"

    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    if-nez v1, :cond_6

    goto :goto_3

    :cond_6
    invoke-static {v1}, Lc/d/b/a/e/a/hh0;->e(Lorg/json/JSONObject;)Lc/d/b/a/e/a/m1;

    move-result-object v2

    .line 13
    :goto_3
    monitor-enter v0

    :try_start_5
    iput-object v2, v0, Lc/d/b/a/e/a/ke0;->g:Lc/d/b/a/e/a/m1;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    monitor-exit v0

    .line 14
    invoke-interface {v6}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/ir;

    if-eqz v1, :cond_7

    .line 15
    monitor-enter v0

    :try_start_6
    iput-object v1, v0, Lc/d/b/a/e/a/ke0;->i:Lc/d/b/a/e/a/ir;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    monitor-exit v0

    .line 16
    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->J()Landroid/view/View;

    move-result-object v2

    .line 17
    monitor-enter v0

    :try_start_7
    iput-object v2, v0, Lc/d/b/a/e/a/ke0;->l:Landroid/view/View;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    monitor-exit v0

    .line 18
    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->f()Lc/d/b/a/e/a/es;

    move-result-object v1

    .line 19
    monitor-enter v0

    :try_start_8
    iput-object v1, v0, Lc/d/b/a/e/a/ke0;->b:Lc/d/b/a/e/a/a1;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    monitor-exit v0

    goto :goto_4

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1

    :catchall_1
    move-exception v1

    .line 20
    monitor-exit v0

    throw v1

    :catchall_2
    move-exception v1

    .line 21
    monitor-exit v0

    throw v1

    .line 22
    :cond_7
    :goto_4
    invoke-interface {v7}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/ir;

    if-eqz v1, :cond_8

    .line 23
    monitor-enter v0

    :try_start_9
    iput-object v1, v0, Lc/d/b/a/e/a/ke0;->j:Lc/d/b/a/e/a/ir;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    monitor-exit v0

    goto :goto_5

    :catchall_3
    move-exception v1

    monitor-exit v0

    throw v1

    .line 24
    :cond_8
    :goto_5
    invoke-interface {v8}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_b

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/lh0;

    iget v3, v2, Lc/d/b/a/e/a/lh0;->a:I

    const/4 v4, 0x1

    if-eq v3, v4, :cond_a

    iget-object v3, v2, Lc/d/b/a/e/a/lh0;->b:Ljava/lang/String;

    iget-object v2, v2, Lc/d/b/a/e/a/lh0;->d:Lc/d/b/a/e/a/y4;

    .line 25
    monitor-enter v0

    if-nez v2, :cond_9

    :try_start_a
    iget-object v2, v0, Lc/d/b/a/e/a/ke0;->r:Lb/f/h;

    invoke-virtual {v2, v3}, Lb/f/h;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_7

    :cond_9
    iget-object v4, v0, Lc/d/b/a/e/a/ke0;->r:Lb/f/h;

    invoke-virtual {v4, v3, v2}, Lb/f/h;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    :goto_7
    monitor-exit v0

    goto :goto_6

    :catchall_4
    move-exception v1

    monitor-exit v0

    throw v1

    .line 26
    :cond_a
    iget-object v3, v2, Lc/d/b/a/e/a/lh0;->b:Ljava/lang/String;

    iget-object v2, v2, Lc/d/b/a/e/a/lh0;->c:Ljava/lang/String;

    invoke-virtual {v0, v3, v2}, Lc/d/b/a/e/a/ke0;->p(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_6

    :cond_b
    return-object v0

    :catchall_5
    move-exception v1

    .line 27
    monitor-exit v0

    throw v1

    :catchall_6
    move-exception v1

    .line 28
    monitor-exit v0

    throw v1

    :catchall_7
    move-exception v1

    .line 29
    monitor-exit v0

    throw v1

    :catchall_8
    move-exception v1

    .line 30
    monitor-exit v0

    throw v1

    :catchall_9
    move-exception v1

    .line 31
    monitor-exit v0

    throw v1

    :catchall_a
    move-exception v1

    .line 32
    monitor-exit v0

    throw v1
.end method
