.class public Lb/a0/y/t/e;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field public static final d:Ljava/lang/String;


# instance fields
.field public final b:Lb/a0/y/g;

.field public final c:Lb/a0/y/c;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "EnqueueRunnable"

    invoke-static {v0}, Lb/a0/m;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lb/a0/y/t/e;->d:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lb/a0/y/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/a0/y/t/e;->b:Lb/a0/y/g;

    new-instance p1, Lb/a0/y/c;

    invoke-direct {p1}, Lb/a0/y/c;-><init>()V

    iput-object p1, p0, Lb/a0/y/t/e;->c:Lb/a0/y/c;

    return-void
.end method

.method public static a(Lb/a0/y/g;)Z
    .locals 25

    move-object/from16 v0, p0

    .line 1
    iget-object v1, v0, Lb/a0/y/g;->g:Ljava/util/List;

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    .line 2
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move v4, v2

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lb/a0/y/g;

    .line 3
    iget-boolean v6, v5, Lb/a0/y/g;->h:Z

    if-nez v6, :cond_0

    .line 4
    invoke-static {v5}, Lb/a0/y/t/e;->a(Lb/a0/y/g;)Z

    move-result v5

    or-int/2addr v4, v5

    goto :goto_0

    :cond_0
    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v6

    sget-object v7, Lb/a0/y/t/e;->d:Ljava/lang/String;

    new-array v8, v3, [Ljava/lang/Object;

    .line 5
    iget-object v5, v5, Lb/a0/y/g;->e:Ljava/util/List;

    const-string v9, ", "

    .line 6
    invoke-static {v9, v5}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    move-result-object v5

    aput-object v5, v8, v2

    const-string v5, "Already enqueued work ids (%s)."

    invoke-static {v5, v8}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    new-array v8, v2, [Ljava/lang/Throwable;

    invoke-virtual {v6, v7, v5, v8}, Lb/a0/m;->f(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_1
    move v4, v2

    .line 7
    :cond_2
    invoke-static/range {p0 .. p0}, Lb/a0/y/g;->b(Lb/a0/y/g;)Ljava/util/Set;

    move-result-object v1

    .line 8
    iget-object v5, v0, Lb/a0/y/g;->a:Lb/a0/y/l;

    .line 9
    iget-object v6, v0, Lb/a0/y/g;->d:Ljava/util/List;

    new-array v7, v2, [Ljava/lang/String;

    .line 10
    invoke-interface {v1, v7}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    .line 11
    iget-object v7, v0, Lb/a0/y/g;->b:Ljava/lang/String;

    .line 12
    iget-object v8, v0, Lb/a0/y/g;->c:Lb/a0/g;

    .line 13
    sget-object v9, Lb/a0/t;->b:Lb/a0/t;

    sget-object v10, Lb/a0/g;->e:Lb/a0/g;

    sget-object v11, Lb/a0/t;->d:Lb/a0/t;

    sget-object v12, Lb/a0/t;->g:Lb/a0/t;

    sget-object v13, Lb/a0/t;->e:Lb/a0/t;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v14

    .line 14
    iget-object v2, v5, Lb/a0/y/l;->c:Landroidx/work/impl/WorkDatabase;

    if-eqz v1, :cond_3

    .line 15
    array-length v3, v1

    if-lez v3, :cond_3

    const/4 v3, 0x1

    goto :goto_1

    :cond_3
    const/4 v3, 0x0

    :goto_1
    move/from16 v16, v4

    if-eqz v3, :cond_9

    array-length v4, v1

    const/4 v0, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x1

    :goto_2
    if-ge v0, v4, :cond_8

    move/from16 v20, v4

    aget-object v4, v1, v0

    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->q()Lb/a0/y/s/q;

    move-result-object v21

    move-wide/from16 v22, v14

    move-object/from16 v14, v21

    check-cast v14, Lb/a0/y/s/r;

    invoke-virtual {v14, v4}, Lb/a0/y/s/r;->i(Ljava/lang/String;)Lb/a0/y/s/p;

    move-result-object v14

    if-nez v14, :cond_4

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v0

    sget-object v1, Lb/a0/y/t/e;->d:Ljava/lang/String;

    const/4 v2, 0x1

    new-array v3, v2, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object v4, v3, v2

    const-string v4, "Prerequisite %s doesn\'t exist; not enqueuing"

    invoke-static {v4, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    new-array v4, v2, [Ljava/lang/Throwable;

    invoke-virtual {v0, v1, v3, v4}, Lb/a0/m;->b(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    goto/16 :goto_7

    :cond_4
    iget-object v4, v14, Lb/a0/y/s/p;->b:Lb/a0/t;

    if-ne v4, v11, :cond_5

    const/4 v14, 0x1

    goto :goto_3

    :cond_5
    const/4 v14, 0x0

    :goto_3
    and-int v19, v19, v14

    if-ne v4, v13, :cond_6

    const/16 v18, 0x1

    goto :goto_4

    :cond_6
    if-ne v4, v12, :cond_7

    const/16 v17, 0x1

    :cond_7
    :goto_4
    add-int/lit8 v0, v0, 0x1

    move/from16 v4, v20

    move-wide/from16 v14, v22

    goto :goto_2

    :cond_8
    move-wide/from16 v22, v14

    goto :goto_5

    :cond_9
    move-wide/from16 v22, v14

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x1

    :goto_5
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const/4 v4, 0x1

    xor-int/2addr v0, v4

    if-eqz v0, :cond_a

    if-nez v3, :cond_a

    const/4 v4, 0x1

    goto :goto_6

    :cond_a
    const/4 v4, 0x0

    :goto_6
    if-eqz v4, :cond_1c

    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->q()Lb/a0/y/s/q;

    move-result-object v4

    check-cast v4, Lb/a0/y/s/r;

    invoke-virtual {v4, v7}, Lb/a0/y/s/r;->j(Ljava/lang/String;)Ljava/util/List;

    move-result-object v4

    check-cast v4, Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v14

    if-nez v14, :cond_1c

    sget-object v14, Lb/a0/g;->d:Lb/a0/g;

    if-eq v8, v14, :cond_10

    if-ne v8, v10, :cond_b

    goto :goto_a

    :cond_b
    sget-object v10, Lb/a0/g;->c:Lb/a0/g;

    if-ne v8, v10, :cond_e

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_c
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_e

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lb/a0/y/s/p$a;

    iget-object v10, v10, Lb/a0/y/s/p$a;->b:Lb/a0/t;

    if-eq v10, v9, :cond_d

    sget-object v11, Lb/a0/t;->c:Lb/a0/t;

    if-ne v10, v11, :cond_c

    :cond_d
    :goto_7
    const/4 v1, 0x1

    const/4 v2, 0x0

    :goto_8
    move-object/from16 v0, p0

    goto/16 :goto_18

    .line 16
    :cond_e
    new-instance v8, Lb/a0/y/t/c;

    const/4 v10, 0x0

    invoke-direct {v8, v5, v7, v10}, Lb/a0/y/t/c;-><init>(Lb/a0/y/l;Ljava/lang/String;Z)V

    .line 17
    invoke-virtual {v8}, Lb/a0/y/t/d;->run()V

    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->q()Lb/a0/y/s/q;

    move-result-object v5

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_9
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_f

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lb/a0/y/s/p$a;

    iget-object v8, v8, Lb/a0/y/s/p$a;->a:Ljava/lang/String;

    move-object v10, v5

    check-cast v10, Lb/a0/y/s/r;

    invoke-virtual {v10, v8}, Lb/a0/y/s/r;->a(Ljava/lang/String;)V

    goto :goto_9

    :cond_f
    move/from16 v24, v0

    const/4 v0, 0x1

    const/4 v15, 0x0

    goto/16 :goto_12

    :cond_10
    :goto_a
    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->l()Lb/a0/y/s/b;

    move-result-object v3

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_b
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_17

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lb/a0/y/s/p$a;

    iget-object v15, v14, Lb/a0/y/s/p$a;->a:Ljava/lang/String;

    move-object/from16 v20, v4

    move-object v4, v3

    check-cast v4, Lb/a0/y/s/c;

    .line 18
    invoke-static {v4}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v21, v3

    const-string v3, "SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?"

    move/from16 v24, v0

    const/4 v0, 0x1

    invoke-static {v3, v0}, Lb/s/h;->d(Ljava/lang/String;I)Lb/s/h;

    move-result-object v3

    if-nez v15, :cond_11

    invoke-virtual {v3, v0}, Lb/s/h;->g(I)V

    goto :goto_c

    :cond_11
    invoke-virtual {v3, v0, v15}, Lb/s/h;->h(ILjava/lang/String;)V

    :goto_c
    iget-object v0, v4, Lb/a0/y/s/c;->a:Lb/s/f;

    invoke-virtual {v0}, Lb/s/f;->b()V

    iget-object v0, v4, Lb/a0/y/s/c;->a:Lb/s/f;

    const/4 v4, 0x0

    const/4 v15, 0x0

    invoke-static {v0, v3, v15, v4}, Lb/s/l/b;->a(Lb/s/f;Lb/u/a/e;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    move-result-object v4

    :try_start_0
    invoke-interface {v4}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v0

    if-eqz v0, :cond_12

    invoke-interface {v4, v15}, Landroid/database/Cursor;->getInt(I)I

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_12

    const/4 v0, 0x1

    goto :goto_d

    :cond_12
    move v0, v15

    :goto_d
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    invoke-virtual {v3}, Lb/s/h;->i()V

    if-nez v0, :cond_16

    .line 19
    iget-object v0, v14, Lb/a0/y/s/p$a;->b:Lb/a0/t;

    if-ne v0, v11, :cond_13

    const/4 v3, 0x1

    goto :goto_e

    :cond_13
    move v3, v15

    :goto_e
    and-int v3, v19, v3

    if-ne v0, v13, :cond_14

    const/16 v18, 0x1

    goto :goto_f

    :cond_14
    if-ne v0, v12, :cond_15

    const/16 v17, 0x1

    :cond_15
    :goto_f
    iget-object v0, v14, Lb/a0/y/s/p$a;->a:Ljava/lang/String;

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move/from16 v19, v3

    :cond_16
    move-object/from16 v4, v20

    move-object/from16 v3, v21

    move/from16 v0, v24

    goto :goto_b

    :catchall_0
    move-exception v0

    .line 20
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    invoke-virtual {v3}, Lb/s/h;->i()V

    throw v0

    :cond_17
    move/from16 v24, v0

    const/4 v15, 0x0

    if-ne v8, v10, :cond_1a

    if-nez v17, :cond_18

    if-eqz v18, :cond_1a

    .line 21
    :cond_18
    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->q()Lb/a0/y/s/q;

    move-result-object v0

    check-cast v0, Lb/a0/y/s/r;

    invoke-virtual {v0, v7}, Lb/a0/y/s/r;->j(Ljava/lang/String;)Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_10
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_19

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb/a0/y/s/p$a;

    iget-object v4, v4, Lb/a0/y/s/p$a;->a:Ljava/lang/String;

    invoke-virtual {v0, v4}, Lb/a0/y/s/r;->a(Ljava/lang/String;)V

    goto :goto_10

    :cond_19
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v5

    move/from16 v17, v15

    move/from16 v18, v17

    :cond_1a
    invoke-interface {v5, v1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, [Ljava/lang/String;

    array-length v0, v1

    if-lez v0, :cond_1b

    const/4 v3, 0x1

    goto :goto_11

    :cond_1b
    move v3, v15

    goto :goto_11

    :cond_1c
    move/from16 v24, v0

    const/4 v15, 0x0

    :goto_11
    move v0, v15

    :goto_12
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_1d
    :goto_13
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_26

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lb/a0/v;

    .line 22
    iget-object v6, v5, Lb/a0/v;->b:Lb/a0/y/s/p;

    if-eqz v3, :cond_20

    if-nez v19, :cond_20

    if-eqz v18, :cond_1e

    .line 23
    iput-object v13, v6, Lb/a0/y/s/p;->b:Lb/a0/t;

    goto :goto_15

    :cond_1e
    if-eqz v17, :cond_1f

    iput-object v12, v6, Lb/a0/y/s/p;->b:Lb/a0/t;

    goto :goto_15

    :cond_1f
    sget-object v8, Lb/a0/t;->f:Lb/a0/t;

    iput-object v8, v6, Lb/a0/y/s/p;->b:Lb/a0/t;

    goto :goto_15

    :cond_20
    invoke-virtual {v6}, Lb/a0/y/s/p;->c()Z

    move-result v8

    if-nez v8, :cond_21

    move-wide/from16 v10, v22

    goto :goto_14

    :cond_21
    const-wide/16 v10, 0x0

    :goto_14
    iput-wide v10, v6, Lb/a0/y/s/p;->n:J

    :goto_15
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v10, 0x19

    if-gt v8, v10, :cond_22

    invoke-static {v6}, Lb/a0/y/t/e;->b(Lb/a0/y/s/p;)V

    :cond_22
    iget-object v8, v6, Lb/a0/y/s/p;->b:Lb/a0/t;

    if-ne v8, v9, :cond_23

    const/4 v0, 0x1

    :cond_23
    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->q()Lb/a0/y/s/q;

    move-result-object v8

    check-cast v8, Lb/a0/y/s/r;

    .line 24
    iget-object v10, v8, Lb/a0/y/s/r;->a:Lb/s/f;

    invoke-virtual {v10}, Lb/s/f;->b()V

    iget-object v10, v8, Lb/a0/y/s/r;->a:Lb/s/f;

    invoke-virtual {v10}, Lb/s/f;->c()V

    :try_start_1
    iget-object v10, v8, Lb/a0/y/s/r;->b:Lb/s/b;

    invoke-virtual {v10, v6}, Lb/s/b;->e(Ljava/lang/Object;)V

    iget-object v6, v8, Lb/a0/y/s/r;->a:Lb/s/f;

    invoke-virtual {v6}, Lb/s/f;->k()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    iget-object v6, v8, Lb/a0/y/s/r;->a:Lb/s/f;

    invoke-virtual {v6}, Lb/s/f;->g()V

    if-eqz v3, :cond_24

    .line 25
    array-length v6, v1

    move v8, v15

    :goto_16
    if-ge v8, v6, :cond_24

    aget-object v10, v1, v8

    new-instance v11, Lb/a0/y/s/a;

    invoke-virtual {v5}, Lb/a0/v;->a()Ljava/lang/String;

    move-result-object v14

    invoke-direct {v11, v14, v10}, Lb/a0/y/s/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->l()Lb/a0/y/s/b;

    move-result-object v10

    check-cast v10, Lb/a0/y/s/c;

    .line 26
    iget-object v14, v10, Lb/a0/y/s/c;->a:Lb/s/f;

    invoke-virtual {v14}, Lb/s/f;->b()V

    iget-object v14, v10, Lb/a0/y/s/c;->a:Lb/s/f;

    invoke-virtual {v14}, Lb/s/f;->c()V

    :try_start_2
    iget-object v14, v10, Lb/a0/y/s/c;->b:Lb/s/b;

    invoke-virtual {v14, v11}, Lb/s/b;->e(Ljava/lang/Object;)V

    iget-object v11, v10, Lb/a0/y/s/c;->a:Lb/s/f;

    invoke-virtual {v11}, Lb/s/f;->k()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    iget-object v10, v10, Lb/a0/y/s/c;->a:Lb/s/f;

    invoke-virtual {v10}, Lb/s/f;->g()V

    add-int/lit8 v8, v8, 0x1

    goto :goto_16

    :catchall_1
    move-exception v0

    iget-object v1, v10, Lb/a0/y/s/c;->a:Lb/s/f;

    invoke-virtual {v1}, Lb/s/f;->g()V

    throw v0

    .line 27
    :cond_24
    iget-object v6, v5, Lb/a0/v;->c:Ljava/util/Set;

    .line 28
    invoke-interface {v6}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_17
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_25

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->r()Lb/a0/y/s/t;

    move-result-object v10

    new-instance v11, Lb/a0/y/s/s;

    invoke-virtual {v5}, Lb/a0/v;->a()Ljava/lang/String;

    move-result-object v14

    invoke-direct {v11, v8, v14}, Lb/a0/y/s/s;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    check-cast v10, Lb/a0/y/s/u;

    .line 29
    iget-object v8, v10, Lb/a0/y/s/u;->a:Lb/s/f;

    invoke-virtual {v8}, Lb/s/f;->b()V

    iget-object v8, v10, Lb/a0/y/s/u;->a:Lb/s/f;

    invoke-virtual {v8}, Lb/s/f;->c()V

    :try_start_3
    iget-object v8, v10, Lb/a0/y/s/u;->b:Lb/s/b;

    invoke-virtual {v8, v11}, Lb/s/b;->e(Ljava/lang/Object;)V

    iget-object v8, v10, Lb/a0/y/s/u;->a:Lb/s/f;

    invoke-virtual {v8}, Lb/s/f;->k()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    iget-object v8, v10, Lb/a0/y/s/u;->a:Lb/s/f;

    invoke-virtual {v8}, Lb/s/f;->g()V

    goto :goto_17

    :catchall_2
    move-exception v0

    iget-object v1, v10, Lb/a0/y/s/u;->a:Lb/s/f;

    invoke-virtual {v1}, Lb/s/f;->g()V

    throw v0

    :cond_25
    if-eqz v24, :cond_1d

    .line 30
    invoke-virtual {v2}, Landroidx/work/impl/WorkDatabase;->o()Lb/a0/y/s/k;

    move-result-object v6

    new-instance v8, Lb/a0/y/s/j;

    invoke-virtual {v5}, Lb/a0/v;->a()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v8, v7, v5}, Lb/a0/y/s/j;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    check-cast v6, Lb/a0/y/s/l;

    .line 31
    iget-object v5, v6, Lb/a0/y/s/l;->a:Lb/s/f;

    invoke-virtual {v5}, Lb/s/f;->b()V

    iget-object v5, v6, Lb/a0/y/s/l;->a:Lb/s/f;

    invoke-virtual {v5}, Lb/s/f;->c()V

    :try_start_4
    iget-object v5, v6, Lb/a0/y/s/l;->b:Lb/s/b;

    invoke-virtual {v5, v8}, Lb/s/b;->e(Ljava/lang/Object;)V

    iget-object v5, v6, Lb/a0/y/s/l;->a:Lb/s/f;

    invoke-virtual {v5}, Lb/s/f;->k()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    iget-object v5, v6, Lb/a0/y/s/l;->a:Lb/s/f;

    invoke-virtual {v5}, Lb/s/f;->g()V

    goto/16 :goto_13

    :catchall_3
    move-exception v0

    iget-object v1, v6, Lb/a0/y/s/l;->a:Lb/s/f;

    invoke-virtual {v1}, Lb/s/f;->g()V

    throw v0

    :catchall_4
    move-exception v0

    .line 32
    iget-object v1, v8, Lb/a0/y/s/r;->a:Lb/s/f;

    invoke-virtual {v1}, Lb/s/f;->g()V

    throw v0

    :cond_26
    const/4 v1, 0x1

    move v2, v0

    goto/16 :goto_8

    .line 33
    :goto_18
    iput-boolean v1, v0, Lb/a0/y/g;->h:Z

    or-int v0, v16, v2

    return v0
.end method

.method public static b(Lb/a0/y/s/p;)V
    .locals 5

    const-class v0, Landroidx/work/impl/workers/ConstraintTrackingWorker;

    iget-object v1, p0, Lb/a0/y/s/p;->j:Lb/a0/d;

    iget-object v2, p0, Lb/a0/y/s/p;->c:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    .line 1
    iget-boolean v3, v1, Lb/a0/d;->d:Z

    if-nez v3, :cond_0

    .line 2
    iget-boolean v1, v1, Lb/a0/d;->e:Z

    if-eqz v1, :cond_1

    .line 3
    :cond_0
    new-instance v1, Lb/a0/f$a;

    invoke-direct {v1}, Lb/a0/f$a;-><init>()V

    iget-object v3, p0, Lb/a0/y/s/p;->e:Lb/a0/f;

    .line 4
    iget-object v3, v3, Lb/a0/f;->a:Ljava/util/Map;

    invoke-virtual {v1, v3}, Lb/a0/f$a;->b(Ljava/util/Map;)Lb/a0/f$a;

    .line 5
    iget-object v3, v1, Lb/a0/f$a;->a:Ljava/util/Map;

    const-string v4, "androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME"

    invoke-interface {v3, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lb/a0/y/s/p;->c:Ljava/lang/String;

    invoke-virtual {v1}, Lb/a0/f$a;->a()Lb/a0/f;

    move-result-object v0

    iput-object v0, p0, Lb/a0/y/s/p;->e:Lb/a0/f;

    :cond_1
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    :try_start_0
    iget-object v0, p0, Lb/a0/y/t/e;->b:Lb/a0/y/g;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    invoke-static {v0, v1}, Lb/a0/y/g;->a(Lb/a0/y/g;Ljava/util/Set;)Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_1

    .line 2
    iget-object v0, p0, Lb/a0/y/t/e;->b:Lb/a0/y/g;

    .line 3
    iget-object v0, v0, Lb/a0/y/g;->a:Lb/a0/y/l;

    .line 4
    iget-object v0, v0, Lb/a0/y/l;->c:Landroidx/work/impl/WorkDatabase;

    .line 5
    invoke-virtual {v0}, Lb/s/f;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v2, p0, Lb/a0/y/t/e;->b:Lb/a0/y/g;

    invoke-static {v2}, Lb/a0/y/t/e;->a(Lb/a0/y/g;)Z

    move-result v2

    invoke-virtual {v0}, Lb/s/f;->k()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-virtual {v0}, Lb/s/f;->g()V

    if-eqz v2, :cond_0

    .line 6
    iget-object v0, p0, Lb/a0/y/t/e;->b:Lb/a0/y/g;

    .line 7
    iget-object v0, v0, Lb/a0/y/g;->a:Lb/a0/y/l;

    .line 8
    iget-object v0, v0, Lb/a0/y/l;->a:Landroid/content/Context;

    .line 9
    const-class v2, Landroidx/work/impl/background/systemalarm/RescheduleReceiver;

    invoke-static {v0, v2, v1}, Lb/a0/y/t/g;->a(Landroid/content/Context;Ljava/lang/Class;Z)V

    .line 10
    iget-object v0, p0, Lb/a0/y/t/e;->b:Lb/a0/y/g;

    .line 11
    iget-object v0, v0, Lb/a0/y/g;->a:Lb/a0/y/l;

    .line 12
    iget-object v1, v0, Lb/a0/y/l;->b:Lb/a0/c;

    .line 13
    iget-object v2, v0, Lb/a0/y/l;->c:Landroidx/work/impl/WorkDatabase;

    .line 14
    iget-object v0, v0, Lb/a0/y/l;->e:Ljava/util/List;

    .line 15
    invoke-static {v1, v2, v0}, Lb/a0/y/f;->a(Lb/a0/c;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    .line 16
    :cond_0
    iget-object v0, p0, Lb/a0/y/t/e;->c:Lb/a0/y/c;

    sget-object v1, Lb/a0/p;->a:Lb/a0/p$b$c;

    invoke-virtual {v0, v1}, Lb/a0/y/c;->a(Lb/a0/p$b;)V

    goto :goto_0

    :catchall_0
    move-exception v1

    .line 17
    invoke-virtual {v0}, Lb/s/f;->g()V

    throw v1

    .line 18
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "WorkContinuation has cycles (%s)"

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v3, 0x0

    iget-object v4, p0, Lb/a0/y/t/e;->b:Lb/a0/y/g;

    aput-object v4, v1, v3

    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :catchall_1
    move-exception v0

    iget-object v1, p0, Lb/a0/y/t/e;->c:Lb/a0/y/c;

    new-instance v2, Lb/a0/p$b$a;

    invoke-direct {v2, v0}, Lb/a0/p$b$a;-><init>(Ljava/lang/Throwable;)V

    invoke-virtual {v1, v2}, Lb/a0/y/c;->a(Lb/a0/p$b;)V

    :goto_0
    return-void
.end method
