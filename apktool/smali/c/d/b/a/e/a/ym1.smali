.class public final Lc/d/b/a/e/a/ym1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 16

    .line 1
    sget-object v1, Lc/d/b/a/e/a/cn1;->g:Lc/d/b/a/e/a/cn1;

    const/4 v2, 0x0

    .line 2
    iput v2, v1, Lc/d/b/a/e/a/cn1;->b:I

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v3

    iput-wide v3, v1, Lc/d/b/a/e/a/cn1;->f:J

    iget-object v0, v1, Lc/d/b/a/e/a/cn1;->d:Lc/d/b/a/e/a/vm1;

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    sget-object v3, Lc/d/b/a/e/a/bm1;->c:Lc/d/b/a/e/a/bm1;

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v3, :cond_a

    .line 5
    invoke-virtual {v3}, Lc/d/b/a/e/a/bm1;->b()Ljava/util/Collection;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_a

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lc/d/b/a/e/a/ql1;

    invoke-virtual {v6}, Lc/d/b/a/e/a/ql1;->g()Landroid/view/View;

    move-result-object v7

    .line 6
    iget-boolean v8, v6, Lc/d/b/a/e/a/ql1;->e:Z

    if-eqz v8, :cond_1

    iget-boolean v8, v6, Lc/d/b/a/e/a/ql1;->f:Z

    if-nez v8, :cond_1

    move v8, v5

    goto :goto_1

    :cond_1
    move v8, v2

    :goto_1
    if-eqz v8, :cond_0

    .line 7
    iget-object v8, v6, Lc/d/b/a/e/a/ql1;->g:Ljava/lang/String;

    if-eqz v7, :cond_9

    .line 8
    invoke-virtual {v7}, Landroid/view/View;->hasWindowFocus()Z

    move-result v9

    if-nez v9, :cond_2

    const-string v9, "noWindowFocus"

    goto :goto_3

    :cond_2
    new-instance v9, Ljava/util/HashSet;

    invoke-direct {v9}, Ljava/util/HashSet;-><init>()V

    move-object v10, v7

    :goto_2
    if-eqz v10, :cond_5

    invoke-static {v10}, Lc/d/b/a/e/a/wh1;->t0(Landroid/view/View;)Ljava/lang/String;

    move-result-object v11

    if-eqz v11, :cond_3

    move-object v9, v11

    goto :goto_3

    :cond_3
    invoke-virtual {v9, v10}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    invoke-virtual {v10}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v10

    instance-of v11, v10, Landroid/view/View;

    if-eqz v11, :cond_4

    check-cast v10, Landroid/view/View;

    goto :goto_2

    :cond_4
    move-object v10, v4

    goto :goto_2

    :cond_5
    iget-object v10, v0, Lc/d/b/a/e/a/vm1;->d:Ljava/util/HashSet;

    invoke-virtual {v10, v9}, Ljava/util/HashSet;->addAll(Ljava/util/Collection;)Z

    move-object v9, v4

    :goto_3
    if-nez v9, :cond_8

    iget-object v9, v0, Lc/d/b/a/e/a/vm1;->e:Ljava/util/HashSet;

    invoke-virtual {v9, v8}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-object v9, v0, Lc/d/b/a/e/a/vm1;->a:Ljava/util/HashMap;

    invoke-virtual {v9, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    iget-object v7, v6, Lc/d/b/a/e/a/ql1;->b:Ljava/util/List;

    .line 10
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_6
    :goto_4
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_0

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lc/d/b/a/e/a/em1;

    .line 11
    iget-object v9, v8, Lc/d/b/a/e/a/em1;->a:Lc/d/b/a/e/a/jn1;

    .line 12
    invoke-virtual {v9}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Landroid/view/View;

    if-eqz v9, :cond_6

    iget-object v10, v0, Lc/d/b/a/e/a/vm1;->b:Ljava/util/HashMap;

    invoke-virtual {v10, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lc/d/b/a/e/a/um1;

    if-eqz v10, :cond_7

    .line 13
    iget-object v8, v6, Lc/d/b/a/e/a/ql1;->g:Ljava/lang/String;

    .line 14
    iget-object v9, v10, Lc/d/b/a/e/a/um1;->b:Ljava/util/ArrayList;

    invoke-virtual {v9, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    .line 15
    :cond_7
    iget-object v10, v0, Lc/d/b/a/e/a/vm1;->b:Ljava/util/HashMap;

    new-instance v11, Lc/d/b/a/e/a/um1;

    .line 16
    iget-object v12, v6, Lc/d/b/a/e/a/ql1;->g:Ljava/lang/String;

    .line 17
    invoke-direct {v11, v8, v12}, Lc/d/b/a/e/a/um1;-><init>(Lc/d/b/a/e/a/em1;Ljava/lang/String;)V

    invoke-virtual {v10, v9, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :cond_8
    iget-object v6, v0, Lc/d/b/a/e/a/vm1;->f:Ljava/util/HashSet;

    invoke-virtual {v6, v8}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-object v6, v0, Lc/d/b/a/e/a/vm1;->c:Ljava/util/HashMap;

    invoke-virtual {v6, v8, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v6, v0, Lc/d/b/a/e/a/vm1;->g:Ljava/util/HashMap;

    invoke-virtual {v6, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_0

    :cond_9
    iget-object v6, v0, Lc/d/b/a/e/a/vm1;->f:Ljava/util/HashSet;

    invoke-virtual {v6, v8}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-object v6, v0, Lc/d/b/a/e/a/vm1;->g:Ljava/util/HashMap;

    const-string v7, "noAdView"

    invoke-virtual {v6, v8, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_0

    .line 18
    :cond_a
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v6

    iget-object v0, v1, Lc/d/b/a/e/a/cn1;->c:Lc/d/b/a/e/a/mm1;

    .line 19
    iget-object v3, v0, Lc/d/b/a/e/a/mm1;->b:Lc/d/b/a/e/a/nm1;

    .line 20
    iget-object v0, v1, Lc/d/b/a/e/a/cn1;->d:Lc/d/b/a/e/a/vm1;

    .line 21
    iget-object v0, v0, Lc/d/b/a/e/a/vm1;->f:Ljava/util/HashSet;

    .line 22
    invoke-virtual {v0}, Ljava/util/HashSet;->size()I

    move-result v0

    if-lez v0, :cond_c

    iget-object v0, v1, Lc/d/b/a/e/a/cn1;->d:Lc/d/b/a/e/a/vm1;

    .line 23
    iget-object v0, v0, Lc/d/b/a/e/a/vm1;->f:Ljava/util/HashSet;

    .line 24
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_5
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_c

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v9, v0

    check-cast v9, Ljava/lang/String;

    invoke-static {v2, v2, v2, v2}, Lc/d/b/a/e/a/tm1;->a(IIII)Lorg/json/JSONObject;

    move-result-object v12

    iget-object v0, v1, Lc/d/b/a/e/a/cn1;->d:Lc/d/b/a/e/a/vm1;

    .line 25
    iget-object v0, v0, Lc/d/b/a/e/a/vm1;->c:Ljava/util/HashMap;

    invoke-virtual {v0, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    .line 26
    iget-object v10, v1, Lc/d/b/a/e/a/cn1;->c:Lc/d/b/a/e/a/mm1;

    .line 27
    iget-object v10, v10, Lc/d/b/a/e/a/mm1;->a:Lc/d/b/a/e/a/om1;

    .line 28
    iget-object v11, v1, Lc/d/b/a/e/a/cn1;->d:Lc/d/b/a/e/a/vm1;

    .line 29
    iget-object v11, v11, Lc/d/b/a/e/a/vm1;->g:Ljava/util/HashMap;

    invoke-virtual {v11, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    if-eqz v11, :cond_b

    .line 30
    invoke-virtual {v10, v0}, Lc/d/b/a/e/a/om1;->c(Landroid/view/View;)Lorg/json/JSONObject;

    move-result-object v10

    :try_start_0
    const-string v0, "adSessionId"

    .line 31
    invoke-virtual {v10, v0, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_6

    :catch_0
    move-exception v0

    const-string v13, "Error with setting ad session id"

    invoke-static {v13, v0}, Lc/d/b/a/e/a/wh1;->V(Ljava/lang/String;Ljava/lang/Exception;)V

    :goto_6
    :try_start_1
    const-string v0, "notVisibleReason"

    .line 32
    invoke-virtual {v10, v0, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_7

    :catch_1
    move-exception v0

    const-string v11, "Error with setting not visible reason"

    invoke-static {v11, v0}, Lc/d/b/a/e/a/wh1;->V(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 33
    :goto_7
    invoke-static {v12, v10}, Lc/d/b/a/e/a/tm1;->c(Lorg/json/JSONObject;Lorg/json/JSONObject;)V

    :cond_b
    invoke-static {v12}, Lc/d/b/a/e/a/tm1;->d(Lorg/json/JSONObject;)V

    new-instance v11, Ljava/util/HashSet;

    invoke-direct {v11}, Ljava/util/HashSet;-><init>()V

    invoke-virtual {v11, v9}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-object v10, v1, Lc/d/b/a/e/a/cn1;->e:Lc/d/b/a/e/a/wm1;

    .line 34
    iget-object v0, v10, Lc/d/b/a/e/a/wm1;->b:Lc/d/b/a/e/a/fn1;

    new-instance v15, Lc/d/b/a/e/a/hn1;

    move-object v9, v15

    move-wide v13, v6

    invoke-direct/range {v9 .. v14}, Lc/d/b/a/e/a/hn1;-><init>(Lc/d/b/a/e/a/wm1;Ljava/util/HashSet;Lorg/json/JSONObject;J)V

    invoke-virtual {v0, v15}, Lc/d/b/a/e/a/fn1;->a(Lc/d/b/a/e/a/en1;)V

    goto :goto_5

    .line 35
    :cond_c
    iget-object v0, v1, Lc/d/b/a/e/a/cn1;->d:Lc/d/b/a/e/a/vm1;

    .line 36
    iget-object v0, v0, Lc/d/b/a/e/a/vm1;->e:Ljava/util/HashSet;

    .line 37
    invoke-virtual {v0}, Ljava/util/HashSet;->size()I

    move-result v0

    if-lez v0, :cond_d

    invoke-static {v2, v2, v2, v2}, Lc/d/b/a/e/a/tm1;->a(IIII)Lorg/json/JSONObject;

    move-result-object v12

    .line 38
    invoke-virtual {v3, v4, v12, v1, v5}, Lc/d/b/a/e/a/nm1;->a(Landroid/view/View;Lorg/json/JSONObject;Lc/d/b/a/e/a/jm1;Z)V

    .line 39
    invoke-static {v12}, Lc/d/b/a/e/a/tm1;->d(Lorg/json/JSONObject;)V

    iget-object v10, v1, Lc/d/b/a/e/a/cn1;->e:Lc/d/b/a/e/a/wm1;

    iget-object v0, v1, Lc/d/b/a/e/a/cn1;->d:Lc/d/b/a/e/a/vm1;

    .line 40
    iget-object v11, v0, Lc/d/b/a/e/a/vm1;->e:Ljava/util/HashSet;

    .line 41
    iget-object v0, v10, Lc/d/b/a/e/a/wm1;->b:Lc/d/b/a/e/a/fn1;

    new-instance v3, Lc/d/b/a/e/a/in1;

    move-object v9, v3

    move-wide v13, v6

    invoke-direct/range {v9 .. v14}, Lc/d/b/a/e/a/in1;-><init>(Lc/d/b/a/e/a/wm1;Ljava/util/HashSet;Lorg/json/JSONObject;J)V

    invoke-virtual {v0, v3}, Lc/d/b/a/e/a/fn1;->a(Lc/d/b/a/e/a/en1;)V

    goto :goto_8

    .line 42
    :cond_d
    iget-object v0, v1, Lc/d/b/a/e/a/cn1;->e:Lc/d/b/a/e/a/wm1;

    .line 43
    iget-object v3, v0, Lc/d/b/a/e/a/wm1;->b:Lc/d/b/a/e/a/fn1;

    new-instance v4, Lc/d/b/a/e/a/gn1;

    invoke-direct {v4, v0}, Lc/d/b/a/e/a/gn1;-><init>(Lc/d/b/a/e/a/wm1;)V

    invoke-virtual {v3, v4}, Lc/d/b/a/e/a/fn1;->a(Lc/d/b/a/e/a/en1;)V

    .line 44
    :goto_8
    iget-object v0, v1, Lc/d/b/a/e/a/cn1;->d:Lc/d/b/a/e/a/vm1;

    .line 45
    iget-object v3, v0, Lc/d/b/a/e/a/vm1;->a:Ljava/util/HashMap;

    invoke-virtual {v3}, Ljava/util/HashMap;->clear()V

    iget-object v3, v0, Lc/d/b/a/e/a/vm1;->b:Ljava/util/HashMap;

    invoke-virtual {v3}, Ljava/util/HashMap;->clear()V

    iget-object v3, v0, Lc/d/b/a/e/a/vm1;->c:Ljava/util/HashMap;

    invoke-virtual {v3}, Ljava/util/HashMap;->clear()V

    iget-object v3, v0, Lc/d/b/a/e/a/vm1;->d:Ljava/util/HashSet;

    invoke-virtual {v3}, Ljava/util/HashSet;->clear()V

    iget-object v3, v0, Lc/d/b/a/e/a/vm1;->e:Ljava/util/HashSet;

    invoke-virtual {v3}, Ljava/util/HashSet;->clear()V

    iget-object v3, v0, Lc/d/b/a/e/a/vm1;->f:Ljava/util/HashSet;

    invoke-virtual {v3}, Ljava/util/HashSet;->clear()V

    iget-object v3, v0, Lc/d/b/a/e/a/vm1;->g:Ljava/util/HashMap;

    invoke-virtual {v3}, Ljava/util/HashMap;->clear()V

    iput-boolean v2, v0, Lc/d/b/a/e/a/vm1;->h:Z

    .line 46
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v2

    iget-wide v4, v1, Lc/d/b/a/e/a/cn1;->f:J

    sub-long/2addr v2, v4

    iget-object v0, v1, Lc/d/b/a/e/a/cn1;->a:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_f

    iget-object v0, v1, Lc/d/b/a/e/a/cn1;->a:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_e
    :goto_9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/bn1;

    sget-object v4, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v4, v2, v3}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    invoke-interface {v1}, Lc/d/b/a/e/a/bn1;->a()V

    instance-of v4, v1, Lc/d/b/a/e/a/an1;

    if-eqz v4, :cond_e

    check-cast v1, Lc/d/b/a/e/a/an1;

    invoke-interface {v1}, Lc/d/b/a/e/a/an1;->zza()V

    goto :goto_9

    :cond_f
    return-void
.end method
