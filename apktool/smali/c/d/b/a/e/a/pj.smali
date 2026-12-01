.class public final synthetic Lc/d/b/a/e/a/pj;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/tj;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/tj;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/pj;->a:Lc/d/b/a/e/a/tj;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 11

    iget-object v0, p0, Lc/d/b/a/e/a/pj;->a:Lc/d/b/a/e/a/tj;

    check-cast p1, Ljava/util/Map;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez p1, :cond_0

    goto/16 :goto_5

    :cond_0
    :try_start_0
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_7

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-interface {p1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    new-instance v6, Lorg/json/JSONObject;

    invoke-direct {v6, v5}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v5, "matches"

    invoke-virtual {v6, v5}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v5

    if-eqz v5, :cond_1

    iget-object v6, v0, Lc/d/b/a/e/a/tj;->h:Ljava/lang/Object;

    monitor-enter v6
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    move-result v7

    iget-object v8, v0, Lc/d/b/a/e/a/tj;->h:Ljava/lang/Object;

    monitor-enter v8
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    iget-object v9, v0, Lc/d/b/a/e/a/tj;->b:Ljava/util/LinkedHashMap;

    invoke-virtual {v9, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lc/d/b/a/e/a/x82;

    monitor-exit v8
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-nez v9, :cond_3

    :try_start_3
    const-string v5, "Cannot find the corresponding resource object for "

    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v7

    if-eqz v7, :cond_2

    invoke-virtual {v5, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    goto :goto_1

    :cond_2
    new-instance v4, Ljava/lang/String;

    invoke-direct {v4, v5}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_1
    invoke-static {v4}, Lb/v/c;->C0(Ljava/lang/String;)V

    goto :goto_4

    :cond_3
    move v4, v1

    :goto_2
    if-ge v4, v7, :cond_5

    invoke-virtual {v5, v4}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v8

    const-string v10, "threat_type"

    invoke-virtual {v8, v10}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 2
    iget-boolean v10, v9, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v10, :cond_4

    invoke-virtual {v9}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v1, v9, Lc/d/b/a/e/a/u42;->d:Z

    :cond_4
    iget-object v10, v9, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v10, Lc/d/b/a/e/a/y82;

    invoke-static {v10, v8}, Lc/d/b/a/e/a/y82;->D(Lc/d/b/a/e/a/y82;Ljava/lang/String;)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    .line 3
    :cond_5
    iget-boolean v4, v0, Lc/d/b/a/e/a/tj;->f:Z

    if-lez v7, :cond_6

    move v5, v2

    goto :goto_3

    :cond_6
    move v5, v1

    :goto_3
    or-int/2addr v4, v5

    iput-boolean v4, v0, Lc/d/b/a/e/a/tj;->f:Z

    :goto_4
    monitor-exit v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_0

    :catchall_0
    move-exception p1

    :try_start_4
    monitor-exit v8
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :try_start_5
    throw p1

    :catchall_1
    move-exception p1

    monitor-exit v6
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :try_start_6
    throw p1

    :cond_7
    :goto_5
    iget-boolean p1, v0, Lc/d/b/a/e/a/tj;->f:Z

    if-eqz p1, :cond_9

    iget-object p1, v0, Lc/d/b/a/e/a/tj;->h:Ljava/lang/Object;

    monitor-enter p1
    :try_end_6
    .catch Lorg/json/JSONException; {:try_start_6 .. :try_end_6} :catch_0

    :try_start_7
    iget-object v3, v0, Lc/d/b/a/e/a/tj;->a:Lc/d/b/a/e/a/c82;

    sget-object v4, Lc/d/b/a/e/a/u82;->l:Lc/d/b/a/e/a/u82;

    .line 4
    iget-boolean v5, v3, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v5, :cond_8

    invoke-virtual {v3}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v1, v3, Lc/d/b/a/e/a/u42;->d:Z

    :cond_8
    iget-object v3, v3, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v3, Lc/d/b/a/e/a/c92;

    invoke-static {v3, v4}, Lc/d/b/a/e/a/c92;->A(Lc/d/b/a/e/a/c92;Lc/d/b/a/e/a/u82;)V

    .line 5
    monitor-exit p1

    goto :goto_6

    :catchall_2
    move-exception v0

    monitor-exit p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    :try_start_8
    throw v0

    :cond_9
    :goto_6
    iget-boolean p1, v0, Lc/d/b/a/e/a/tj;->f:Z

    const/4 v3, 0x0

    if-eqz p1, :cond_a

    iget-object v4, v0, Lc/d/b/a/e/a/tj;->g:Lc/d/b/a/e/a/wj;

    iget-boolean v4, v4, Lc/d/b/a/e/a/wj;->h:Z

    if-nez v4, :cond_c

    :cond_a
    iget-boolean v4, v0, Lc/d/b/a/e/a/tj;->k:Z

    if-eqz v4, :cond_b

    iget-object v4, v0, Lc/d/b/a/e/a/tj;->g:Lc/d/b/a/e/a/wj;

    iget-boolean v4, v4, Lc/d/b/a/e/a/wj;->g:Z

    if-nez v4, :cond_c

    :cond_b
    if-nez p1, :cond_14

    iget-object p1, v0, Lc/d/b/a/e/a/tj;->g:Lc/d/b/a/e/a/wj;

    iget-boolean p1, p1, Lc/d/b/a/e/a/wj;->e:Z

    if-eqz p1, :cond_14

    :cond_c
    iget-object p1, v0, Lc/d/b/a/e/a/tj;->h:Ljava/lang/Object;

    monitor-enter p1
    :try_end_8
    .catch Lorg/json/JSONException; {:try_start_8 .. :try_end_8} :catch_0

    :try_start_9
    iget-object v4, v0, Lc/d/b/a/e/a/tj;->b:Ljava/util/LinkedHashMap;

    invoke-virtual {v4}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_e

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lc/d/b/a/e/a/x82;

    iget-object v6, v0, Lc/d/b/a/e/a/tj;->a:Lc/d/b/a/e/a/c82;

    invoke-virtual {v5}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object v5

    check-cast v5, Lc/d/b/a/e/a/y82;

    .line 6
    iget-boolean v7, v6, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v7, :cond_d

    invoke-virtual {v6}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v1, v6, Lc/d/b/a/e/a/u42;->d:Z

    :cond_d
    iget-object v6, v6, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v6, Lc/d/b/a/e/a/c92;

    invoke-static {v6, v5}, Lc/d/b/a/e/a/c92;->F(Lc/d/b/a/e/a/c92;Lc/d/b/a/e/a/y82;)V

    goto :goto_7

    .line 7
    :cond_e
    iget-object v4, v0, Lc/d/b/a/e/a/tj;->a:Lc/d/b/a/e/a/c82;

    iget-object v5, v0, Lc/d/b/a/e/a/tj;->c:Ljava/util/List;

    .line 8
    iget-boolean v6, v4, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v6, :cond_f

    invoke-virtual {v4}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v1, v4, Lc/d/b/a/e/a/u42;->d:Z

    :cond_f
    iget-object v4, v4, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v4, Lc/d/b/a/e/a/c92;

    invoke-static {v4, v5}, Lc/d/b/a/e/a/c92;->K(Lc/d/b/a/e/a/c92;Ljava/lang/Iterable;)V

    .line 9
    iget-object v4, v0, Lc/d/b/a/e/a/tj;->a:Lc/d/b/a/e/a/c82;

    iget-object v5, v0, Lc/d/b/a/e/a/tj;->d:Ljava/util/List;

    .line 10
    iget-boolean v6, v4, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v6, :cond_10

    invoke-virtual {v4}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v1, v4, Lc/d/b/a/e/a/u42;->d:Z

    :cond_10
    iget-object v1, v4, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/c92;

    invoke-static {v1, v5}, Lc/d/b/a/e/a/c92;->L(Lc/d/b/a/e/a/c92;Ljava/lang/Iterable;)V

    .line 11
    sget-object v1, Lc/d/b/a/e/a/m4;->a:Lc/d/b/a/e/a/v3;

    invoke-virtual {v1}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_12

    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    iget-object v4, v0, Lc/d/b/a/e/a/tj;->a:Lc/d/b/a/e/a/c82;

    .line 13
    iget-object v4, v4, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v4, Lc/d/b/a/e/a/c92;

    invoke-virtual {v4}, Lc/d/b/a/e/a/c92;->v()Ljava/lang/String;

    move-result-object v4

    .line 14
    iget-object v5, v0, Lc/d/b/a/e/a/tj;->a:Lc/d/b/a/e/a/c82;

    .line 15
    iget-object v5, v5, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v5, Lc/d/b/a/e/a/c92;

    invoke-virtual {v5}, Lc/d/b/a/e/a/c92;->x()Ljava/lang/String;

    move-result-object v5

    .line 16
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    add-int/lit8 v6, v6, 0x35

    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    add-int/2addr v6, v7

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v6}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v6, "Sending SB report\n  url: "

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "\n  clickUrl: "

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "\n  resources: \n"

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v4, v0, Lc/d/b/a/e/a/tj;->a:Lc/d/b/a/e/a/c82;

    .line 17
    iget-object v4, v4, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v4, Lc/d/b/a/e/a/c92;

    invoke-virtual {v4}, Lc/d/b/a/e/a/c92;->w()Ljava/util/List;

    move-result-object v4

    invoke-static {v4}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v4

    .line 18
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_8
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_11

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lc/d/b/a/e/a/y82;

    const-string v6, "    ["

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Lc/d/b/a/e/a/y82;->w()I

    move-result v6

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v6, "] "

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Lc/d/b/a/e/a/y82;->v()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_8

    :cond_11
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lb/v/c;->C0(Ljava/lang/String;)V

    :cond_12
    iget-object v1, v0, Lc/d/b/a/e/a/tj;->a:Lc/d/b/a/e/a/c82;

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/c92;

    invoke-virtual {v1}, Lc/d/b/a/e/a/h32;->E()[B

    move-result-object v1

    iget-object v4, v0, Lc/d/b/a/e/a/tj;->g:Lc/d/b/a/e/a/wj;

    iget-object v4, v4, Lc/d/b/a/e/a/wj;->c:Ljava/lang/String;

    new-instance v5, Lc/d/b/a/a/v/b/d0;

    iget-object v0, v0, Lc/d/b/a/e/a/tj;->e:Landroid/content/Context;

    invoke-direct {v5, v0}, Lc/d/b/a/a/v/b/d0;-><init>(Landroid/content/Context;)V

    invoke-virtual {v5, v2, v4, v3, v1}, Lc/d/b/a/a/v/b/d0;->a(ILjava/lang/String;Ljava/util/Map;[B)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    .line 19
    sget-object v1, Lc/d/b/a/e/a/m4;->a:Lc/d/b/a/e/a/v3;

    invoke-virtual {v1}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_13

    .line 20
    sget-object v1, Lc/d/b/a/e/a/qj;->b:Ljava/lang/Runnable;

    sget-object v2, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    move-object v3, v0

    check-cast v3, Lc/d/b/a/e/a/dn;

    .line 21
    iget-object v3, v3, Lc/d/b/a/e/a/dn;->b:Lc/d/b/a/e/a/jt1;

    invoke-virtual {v3, v1, v2}, Lc/d/b/a/e/a/ur1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 22
    :cond_13
    sget-object v1, Lc/d/b/a/e/a/rj;->a:Lc/d/b/a/e/a/tp1;

    sget-object v2, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    invoke-static {v0, v1, v2}, Lc/d/b/a/e/a/hu0;->t(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    monitor-exit p1

    goto :goto_9

    :catchall_3
    move-exception v0

    monitor-exit p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    :try_start_a
    throw v0

    :cond_14
    invoke-static {v3}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v0
    :try_end_a
    .catch Lorg/json/JSONException; {:try_start_a .. :try_end_a} :catch_0

    goto :goto_9

    :catch_0
    move-exception p1

    sget-object v0, Lc/d/b/a/e/a/m4;->a:Lc/d/b/a/e/a/v3;

    invoke-virtual {v0}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_15

    const-string v0, "Failed to get SafeBrowsing metadata"

    invoke-static {v0, p1}, Lb/v/c;->k1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_15
    new-instance p1, Ljava/lang/Exception;

    const-string v0, "Safebrowsing report transmission failed."

    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 23
    new-instance v0, Lc/d/b/a/e/a/xs1;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/xs1;-><init>(Ljava/lang/Throwable;)V

    :goto_9
    return-object v0
.end method
