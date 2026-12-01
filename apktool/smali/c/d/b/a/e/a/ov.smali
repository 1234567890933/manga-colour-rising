.class public final synthetic Lc/d/b/a/e/a/ov;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/pv;

.field public final c:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/pv;Ljava/lang/Runnable;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ov;->b:Lc/d/b/a/e/a/pv;

    iput-object p2, p0, Lc/d/b/a/e/a/ov;->c:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    iget-object v0, p0, Lc/d/b/a/e/a/ov;->b:Lc/d/b/a/e/a/pv;

    iget-object v1, p0, Lc/d/b/a/e/a/ov;->c:Ljava/lang/Runnable;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "Adapters must be initialized on the main thread."

    invoke-static {v2}, Lb/v/c;->e(Ljava/lang/String;)V

    .line 2
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 3
    invoke-virtual {v2}, Lc/d/b/a/e/a/am;->e()Lc/d/b/a/a/v/b/v0;

    move-result-object v2

    check-cast v2, Lc/d/b/a/a/v/b/y0;

    invoke-virtual {v2}, Lc/d/b/a/a/v/b/y0;->p()Lc/d/b/a/e/a/wl;

    move-result-object v2

    .line 4
    iget-object v2, v2, Lc/d/b/a/e/a/wl;->c:Ljava/util/Map;

    .line 5
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_0

    goto/16 :goto_5

    :cond_0
    if-eqz v1, :cond_1

    :try_start_0
    invoke-interface {v1}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    const-string v1, "Could not initialize rewarded ads."

    invoke-static {v1, v0}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto/16 :goto_5

    :cond_1
    :goto_0
    iget-object v1, v0, Lc/d/b/a/e/a/pv;->d:Lc/d/b/a/e/a/uk0;

    .line 6
    iget-object v1, v1, Lc/d/b/a/e/a/uk0;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_2

    const/4 v1, 0x1

    goto :goto_1

    :cond_2
    const/4 v1, 0x0

    :goto_1
    if-nez v1, :cond_3

    goto/16 :goto_5

    .line 7
    :cond_3
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    invoke-interface {v2}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/d/b/a/e/a/sc;

    iget-object v3, v3, Lc/d/b/a/e/a/sc;->a:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lc/d/b/a/e/a/rc;

    iget-object v5, v4, Lc/d/b/a/e/a/rc;->g:Ljava/lang/String;

    iget-object v4, v4, Lc/d/b/a/e/a/rc;->a:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_6
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_5

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v1, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_7

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v1, v6, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_7
    if-eqz v5, :cond_6

    invoke-virtual {v1, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Collection;

    invoke-interface {v6, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_8
    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {v1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_9
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_b

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    :try_start_1
    iget-object v5, v0, Lc/d/b/a/e/a/pv;->e:Lc/d/b/a/e/a/jv0;

    invoke-interface {v5, v4, v2}, Lc/d/b/a/e/a/jv0;->a(Ljava/lang/String;Lorg/json/JSONObject;)Lc/d/b/a/e/a/kv0;

    move-result-object v5

    if-eqz v5, :cond_9

    iget-object v6, v5, Lc/d/b/a/e/a/kv0;->b:Ljava/lang/Object;

    check-cast v6, Lc/d/b/a/e/a/zg1;

    invoke-virtual {v6}, Lc/d/b/a/e/a/zg1;->a()Z

    move-result v7
    :try_end_1
    .catch Lc/d/b/a/e/a/qg1; {:try_start_1 .. :try_end_1} :catch_0

    if-nez v7, :cond_9

    .line 8
    :try_start_2
    iget-object v7, v6, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    invoke-interface {v7}, Lc/d/b/a/e/a/ad;->P()Z

    move-result v7
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    if-eqz v7, :cond_9

    .line 9
    :try_start_3
    iget-object v5, v5, Lc/d/b/a/e/a/kv0;->c:Lc/d/b/a/e/a/a60;

    check-cast v5, Lc/d/b/a/e/a/fx0;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    iget-object v7, v0, Lc/d/b/a/e/a/pv;->b:Landroid/content/Context;
    :try_end_3
    .catch Lc/d/b/a/e/a/qg1; {:try_start_3 .. :try_end_3} :catch_0

    .line 10
    :try_start_4
    iget-object v6, v6, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    .line 11
    new-instance v8, Lc/d/b/a/c/b;

    invoke-direct {v8, v7}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 12
    invoke-interface {v6, v8, v5, v3}, Lc/d/b/a/e/a/ad;->R0(Lc/d/b/a/c/a;Lc/d/b/a/e/a/vi;Ljava/util/List;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :try_start_5
    const-string v3, "Initialized rewarded video mediation adapter "

    .line 13
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v6

    if-eqz v6, :cond_a

    invoke-virtual {v3, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    goto :goto_4

    :cond_a
    new-instance v5, Ljava/lang/String;

    invoke-direct {v5, v3}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    move-object v3, v5

    :goto_4
    invoke-static {v3}, Lb/v/c;->h1(Ljava/lang/String;)V

    goto :goto_3

    :catchall_1
    move-exception v3

    .line 14
    new-instance v5, Lc/d/b/a/e/a/qg1;

    invoke-direct {v5, v3}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw v5

    :catchall_2
    move-exception v3

    .line 15
    new-instance v5, Lc/d/b/a/e/a/qg1;

    invoke-direct {v5, v3}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw v5
    :try_end_5
    .catch Lc/d/b/a/e/a/qg1; {:try_start_5 .. :try_end_5} :catch_0

    :catch_0
    move-exception v3

    .line 16
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    new-instance v6, Ljava/lang/StringBuilder;

    add-int/lit8 v5, v5, 0x38

    invoke-direct {v6, v5}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v5, "Failed to initialize rewarded video mediation adapter \""

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "\""

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v3}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto/16 :goto_3

    :cond_b
    :goto_5
    return-void
.end method
