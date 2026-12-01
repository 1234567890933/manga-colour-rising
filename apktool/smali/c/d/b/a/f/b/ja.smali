.class public final Lc/d/b/a/f/b/ja;
.super Lc/d/b/a/f/b/ia;
.source ""


# instance fields
.field public g:Lc/d/b/a/e/d/l0;

.field public final synthetic h:Lc/d/b/a/f/b/fa;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/fa;Ljava/lang/String;ILc/d/b/a/e/d/l0;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-direct {p0, p2, p3}, Lc/d/b/a/f/b/ia;-><init>(Ljava/lang/String;I)V

    iput-object p4, p0, Lc/d/b/a/f/b/ja;->g:Lc/d/b/a/e/d/l0;

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    iget-object v0, p0, Lc/d/b/a/f/b/ja;->g:Lc/d/b/a/e/d/l0;

    invoke-virtual {v0}, Lc/d/b/a/e/d/l0;->v()I

    move-result v0

    return v0
.end method

.method public final g()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final h()Z
    .locals 1

    iget-object v0, p0, Lc/d/b/a/f/b/ja;->g:Lc/d/b/a/e/d/l0;

    invoke-virtual {v0}, Lc/d/b/a/e/d/l0;->z()Z

    move-result v0

    return v0
.end method

.method public final i(Ljava/lang/Long;Ljava/lang/Long;Lc/d/b/a/e/d/a1;JLc/d/b/a/f/b/l;Z)Z
    .locals 17

    move-object/from16 v0, p0

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {}, Lc/d/b/a/e/d/h9;->a()Z

    move-result v3

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v3, :cond_0

    iget-object v3, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    .line 1
    iget-object v3, v3, Lc/d/b/a/f/b/u5;->a:Lc/d/b/a/f/b/w4;

    .line 2
    iget-object v3, v3, Lc/d/b/a/f/b/w4;->g:Lc/d/b/a/f/b/c;

    .line 3
    iget-object v6, v0, Lc/d/b/a/f/b/ia;->a:Ljava/lang/String;

    sget-object v7, Lc/d/b/a/f/b/r;->c0:Lc/d/b/a/f/b/l3;

    invoke-virtual {v3, v6, v7}, Lc/d/b/a/f/b/c;->t(Ljava/lang/String;Lc/d/b/a/f/b/l3;)Z

    move-result v3

    if-eqz v3, :cond_0

    move v3, v5

    goto :goto_0

    :cond_0
    move v3, v4

    :goto_0
    iget-object v6, v0, Lc/d/b/a/f/b/ja;->g:Lc/d/b/a/e/d/l0;

    invoke-virtual {v6}, Lc/d/b/a/e/d/l0;->E()Z

    move-result v6

    if-eqz v6, :cond_1

    move-object/from16 v6, p6

    iget-wide v6, v6, Lc/d/b/a/f/b/l;->e:J

    goto :goto_1

    :cond_1
    move-wide/from16 v6, p4

    :goto_1
    iget-object v8, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v8}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v8

    const/4 v9, 0x2

    invoke-virtual {v8, v9}, Lc/d/b/a/f/b/s3;->x(I)Z

    move-result v8

    const-string v9, "null"

    if-eqz v8, :cond_8

    iget-object v8, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v8}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v8

    .line 4
    iget-object v8, v8, Lc/d/b/a/f/b/s3;->n:Lc/d/b/a/f/b/u3;

    .line 5
    iget v10, v0, Lc/d/b/a/f/b/ia;->b:I

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    iget-object v11, v0, Lc/d/b/a/f/b/ja;->g:Lc/d/b/a/e/d/l0;

    invoke-virtual {v11}, Lc/d/b/a/e/d/l0;->u()Z

    move-result v11

    if-eqz v11, :cond_2

    iget-object v11, v0, Lc/d/b/a/f/b/ja;->g:Lc/d/b/a/e/d/l0;

    invoke-virtual {v11}, Lc/d/b/a/e/d/l0;->v()I

    move-result v11

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    goto :goto_2

    :cond_2
    const/4 v11, 0x0

    :goto_2
    iget-object v12, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v12}, Lc/d/b/a/f/b/u5;->e()Lc/d/b/a/f/b/q3;

    move-result-object v12

    iget-object v13, v0, Lc/d/b/a/f/b/ja;->g:Lc/d/b/a/e/d/l0;

    invoke-virtual {v13}, Lc/d/b/a/e/d/l0;->w()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v12, v13}, Lc/d/b/a/f/b/q3;->u(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    const-string v13, "Evaluating filter. audience, filter, event"

    invoke-virtual {v8, v13, v10, v11, v12}, Lc/d/b/a/f/b/u3;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object v8, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v8}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v8

    .line 6
    iget-object v8, v8, Lc/d/b/a/f/b/s3;->n:Lc/d/b/a/f/b/u3;

    .line 7
    iget-object v10, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v10}, Lc/d/b/a/f/b/k9;->h()Lc/d/b/a/f/b/s9;

    move-result-object v10

    iget-object v11, v0, Lc/d/b/a/f/b/ja;->g:Lc/d/b/a/e/d/l0;

    .line 8
    invoke-static {v10}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-nez v11, :cond_3

    move-object v10, v9

    goto/16 :goto_4

    :cond_3
    const-string v12, "\nevent_filter {\n"

    invoke-static {v12}, Lc/a/a/a/a;->j(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v12

    invoke-virtual {v11}, Lc/d/b/a/e/d/l0;->u()Z

    move-result v13

    if-eqz v13, :cond_4

    invoke-virtual {v11}, Lc/d/b/a/e/d/l0;->v()I

    move-result v13

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    const-string v14, "filter_id"

    invoke-static {v12, v4, v14, v13}, Lc/d/b/a/f/b/s9;->L(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    :cond_4
    invoke-virtual {v10}, Lc/d/b/a/f/b/u5;->e()Lc/d/b/a/f/b/q3;

    move-result-object v13

    invoke-virtual {v11}, Lc/d/b/a/e/d/l0;->w()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v13, v14}, Lc/d/b/a/f/b/q3;->u(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    const-string v14, "event_name"

    invoke-static {v12, v4, v14, v13}, Lc/d/b/a/f/b/s9;->L(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v11}, Lc/d/b/a/e/d/l0;->B()Z

    move-result v13

    invoke-virtual {v11}, Lc/d/b/a/e/d/l0;->C()Z

    move-result v14

    invoke-virtual {v11}, Lc/d/b/a/e/d/l0;->E()Z

    move-result v15

    invoke-static {v13, v14, v15}, Lc/d/b/a/f/b/s9;->A(ZZZ)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/String;->isEmpty()Z

    move-result v14

    if-nez v14, :cond_5

    const-string v14, "filter_type"

    invoke-static {v12, v4, v14, v13}, Lc/d/b/a/f/b/s9;->L(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/Object;)V

    :cond_5
    invoke-virtual {v11}, Lc/d/b/a/e/d/l0;->z()Z

    move-result v13

    if-eqz v13, :cond_6

    invoke-virtual {v11}, Lc/d/b/a/e/d/l0;->A()Lc/d/b/a/e/d/n0;

    move-result-object v13

    const-string v14, "event_count_filter"

    invoke-static {v12, v5, v14, v13}, Lc/d/b/a/f/b/s9;->J(Ljava/lang/StringBuilder;ILjava/lang/String;Lc/d/b/a/e/d/n0;)V

    :cond_6
    invoke-virtual {v11}, Lc/d/b/a/e/d/l0;->y()I

    move-result v13

    if-lez v13, :cond_7

    const-string v13, "  filters {\n"

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Lc/d/b/a/e/d/l0;->x()Ljava/util/List;

    move-result-object v11

    invoke-interface {v11}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :goto_3
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_7

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lc/d/b/a/e/d/m0;

    const/4 v14, 0x2

    invoke-virtual {v10, v12, v14, v13}, Lc/d/b/a/f/b/s9;->I(Ljava/lang/StringBuilder;ILc/d/b/a/e/d/m0;)V

    goto :goto_3

    :cond_7
    invoke-static {v12, v5}, Lc/d/b/a/f/b/s9;->H(Ljava/lang/StringBuilder;I)V

    const-string v10, "}\n}\n"

    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    :goto_4
    const-string v11, "Filter definition"

    .line 9
    invoke-virtual {v8, v11, v10}, Lc/d/b/a/f/b/u3;->b(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_8
    iget-object v8, v0, Lc/d/b/a/f/b/ja;->g:Lc/d/b/a/e/d/l0;

    invoke-virtual {v8}, Lc/d/b/a/e/d/l0;->u()Z

    move-result v8

    if-eqz v8, :cond_2f

    iget-object v8, v0, Lc/d/b/a/f/b/ja;->g:Lc/d/b/a/e/d/l0;

    invoke-virtual {v8}, Lc/d/b/a/e/d/l0;->v()I

    move-result v8

    const/16 v10, 0x100

    if-le v8, v10, :cond_9

    goto/16 :goto_14

    :cond_9
    iget-object v8, v0, Lc/d/b/a/f/b/ja;->g:Lc/d/b/a/e/d/l0;

    invoke-virtual {v8}, Lc/d/b/a/e/d/l0;->B()Z

    move-result v8

    iget-object v10, v0, Lc/d/b/a/f/b/ja;->g:Lc/d/b/a/e/d/l0;

    invoke-virtual {v10}, Lc/d/b/a/e/d/l0;->C()Z

    move-result v10

    iget-object v11, v0, Lc/d/b/a/f/b/ja;->g:Lc/d/b/a/e/d/l0;

    invoke-virtual {v11}, Lc/d/b/a/e/d/l0;->E()Z

    move-result v11

    if-nez v8, :cond_b

    if-nez v10, :cond_b

    if-eqz v11, :cond_a

    goto :goto_5

    :cond_a
    move v8, v4

    goto :goto_6

    :cond_b
    :goto_5
    move v8, v5

    :goto_6
    if-eqz p7, :cond_d

    if-nez v8, :cond_d

    iget-object v1, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v1}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v1

    .line 10
    iget-object v1, v1, Lc/d/b/a/f/b/s3;->n:Lc/d/b/a/f/b/u3;

    .line 11
    iget v2, v0, Lc/d/b/a/f/b/ia;->b:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget-object v3, v0, Lc/d/b/a/f/b/ja;->g:Lc/d/b/a/e/d/l0;

    invoke-virtual {v3}, Lc/d/b/a/e/d/l0;->u()Z

    move-result v3

    if-eqz v3, :cond_c

    iget-object v3, v0, Lc/d/b/a/f/b/ja;->g:Lc/d/b/a/e/d/l0;

    invoke-virtual {v3}, Lc/d/b/a/e/d/l0;->v()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    goto :goto_7

    :cond_c
    const/4 v3, 0x0

    :goto_7
    const-string v4, "Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID"

    invoke-virtual {v1, v4, v2, v3}, Lc/d/b/a/f/b/u3;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    return v5

    :cond_d
    iget-object v10, v0, Lc/d/b/a/f/b/ja;->g:Lc/d/b/a/e/d/l0;

    invoke-virtual/range {p3 .. p3}, Lc/d/b/a/e/d/a1;->C()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v10}, Lc/d/b/a/e/d/l0;->z()Z

    move-result v12

    if-eqz v12, :cond_f

    invoke-virtual {v10}, Lc/d/b/a/e/d/l0;->A()Lc/d/b/a/e/d/n0;

    move-result-object v12

    invoke-static {v6, v7, v12}, Lc/d/b/a/f/b/ia;->b(JLc/d/b/a/e/d/n0;)Ljava/lang/Boolean;

    move-result-object v6

    if-nez v6, :cond_e

    goto/16 :goto_10

    :cond_e
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-nez v6, :cond_f

    goto/16 :goto_11

    :cond_f
    new-instance v6, Ljava/util/HashSet;

    invoke-direct {v6}, Ljava/util/HashSet;-><init>()V

    invoke-virtual {v10}, Lc/d/b/a/e/d/l0;->x()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_8
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_11

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lc/d/b/a/e/d/m0;

    invoke-virtual {v12}, Lc/d/b/a/e/d/m0;->z()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/String;->isEmpty()Z

    move-result v13

    if-eqz v13, :cond_10

    iget-object v2, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v2}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v2

    .line 12
    iget-object v2, v2, Lc/d/b/a/f/b/s3;->i:Lc/d/b/a/f/b/u3;

    .line 13
    iget-object v6, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v6}, Lc/d/b/a/f/b/u5;->e()Lc/d/b/a/f/b/q3;

    move-result-object v6

    invoke-virtual {v6, v11}, Lc/d/b/a/f/b/q3;->u(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "null or empty param name in filter. event"

    goto/16 :goto_c

    :cond_10
    invoke-virtual {v12}, Lc/d/b/a/e/d/m0;->z()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v6, v12}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_8

    :cond_11
    new-instance v7, Lb/f/a;

    invoke-direct {v7}, Lb/f/a;-><init>()V

    invoke-virtual/range {p3 .. p3}, Lc/d/b/a/e/d/a1;->s()Ljava/util/List;

    move-result-object v12

    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :cond_12
    :goto_9
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_17

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lc/d/b/a/e/d/c1;

    invoke-virtual {v13}, Lc/d/b/a/e/d/c1;->y()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v6, v14}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_12

    invoke-virtual {v13}, Lc/d/b/a/e/d/c1;->F()Z

    move-result v14

    if-eqz v14, :cond_13

    invoke-virtual {v13}, Lc/d/b/a/e/d/c1;->y()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v13}, Lc/d/b/a/e/d/c1;->F()Z

    move-result v15

    if-eqz v15, :cond_14

    invoke-virtual {v13}, Lc/d/b/a/e/d/c1;->G()J

    move-result-wide v15

    invoke-static/range {v15 .. v16}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v13

    goto :goto_a

    :cond_13
    invoke-virtual {v13}, Lc/d/b/a/e/d/c1;->J()Z

    move-result v14

    if-eqz v14, :cond_15

    invoke-virtual {v13}, Lc/d/b/a/e/d/c1;->y()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v13}, Lc/d/b/a/e/d/c1;->J()Z

    move-result v15

    if-eqz v15, :cond_14

    invoke-virtual {v13}, Lc/d/b/a/e/d/c1;->K()D

    move-result-wide v15

    invoke-static/range {v15 .. v16}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v13

    goto :goto_a

    :cond_14
    const/4 v13, 0x0

    goto :goto_a

    :cond_15
    invoke-virtual {v13}, Lc/d/b/a/e/d/c1;->C()Z

    move-result v14

    if-eqz v14, :cond_16

    invoke-virtual {v13}, Lc/d/b/a/e/d/c1;->y()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v13}, Lc/d/b/a/e/d/c1;->D()Ljava/lang/String;

    move-result-object v13

    :goto_a
    invoke-virtual {v7, v14, v13}, Lb/f/h;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_9

    :cond_16
    iget-object v2, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v2}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v2

    .line 14
    iget-object v2, v2, Lc/d/b/a/f/b/s3;->i:Lc/d/b/a/f/b/u3;

    .line 15
    iget-object v6, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v6}, Lc/d/b/a/f/b/u5;->e()Lc/d/b/a/f/b/q3;

    move-result-object v6

    invoke-virtual {v6, v11}, Lc/d/b/a/f/b/q3;->u(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    iget-object v7, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v7}, Lc/d/b/a/f/b/u5;->e()Lc/d/b/a/f/b/q3;

    move-result-object v7

    invoke-virtual {v13}, Lc/d/b/a/e/d/c1;->y()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v7, v10}, Lc/d/b/a/f/b/q3;->x(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v10, "Unknown value for param. event, param"

    goto/16 :goto_f

    :cond_17
    invoke-virtual {v10}, Lc/d/b/a/e/d/l0;->x()Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_18
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_27

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lc/d/b/a/e/d/m0;

    invoke-virtual {v10}, Lc/d/b/a/e/d/m0;->w()Z

    move-result v12

    if-eqz v12, :cond_19

    invoke-virtual {v10}, Lc/d/b/a/e/d/m0;->x()Z

    move-result v12

    if-eqz v12, :cond_19

    move v12, v5

    goto :goto_b

    :cond_19
    move v12, v4

    :goto_b
    invoke-virtual {v10}, Lc/d/b/a/e/d/m0;->z()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/String;->isEmpty()Z

    move-result v14

    if-eqz v14, :cond_1a

    iget-object v2, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v2}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v2

    .line 16
    iget-object v2, v2, Lc/d/b/a/f/b/s3;->i:Lc/d/b/a/f/b/u3;

    .line 17
    iget-object v6, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v6}, Lc/d/b/a/f/b/u5;->e()Lc/d/b/a/f/b/q3;

    move-result-object v6

    invoke-virtual {v6, v11}, Lc/d/b/a/f/b/q3;->u(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "Event has empty param name. event"

    :goto_c
    invoke-virtual {v2, v7, v6}, Lc/d/b/a/f/b/u3;->b(Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_10

    :cond_1a
    const/4 v14, 0x0

    .line 18
    invoke-virtual {v7, v13, v14}, Lb/f/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    .line 19
    instance-of v15, v14, Ljava/lang/Long;

    if-eqz v15, :cond_1d

    invoke-virtual {v10}, Lc/d/b/a/e/d/m0;->u()Z

    move-result v15

    if-nez v15, :cond_1b

    iget-object v2, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v2}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v2

    .line 20
    iget-object v2, v2, Lc/d/b/a/f/b/s3;->i:Lc/d/b/a/f/b/u3;

    .line 21
    iget-object v6, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v6}, Lc/d/b/a/f/b/u5;->e()Lc/d/b/a/f/b/q3;

    move-result-object v6

    invoke-virtual {v6, v11}, Lc/d/b/a/f/b/q3;->u(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    iget-object v7, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v7}, Lc/d/b/a/f/b/u5;->e()Lc/d/b/a/f/b/q3;

    move-result-object v7

    invoke-virtual {v7, v13}, Lc/d/b/a/f/b/q3;->x(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v10, "No number filter for long param. event, param"

    goto/16 :goto_f

    :cond_1b
    check-cast v14, Ljava/lang/Long;

    invoke-virtual {v14}, Ljava/lang/Long;->longValue()J

    move-result-wide v13

    invoke-virtual {v10}, Lc/d/b/a/e/d/m0;->v()Lc/d/b/a/e/d/n0;

    move-result-object v10

    invoke-static {v13, v14, v10}, Lc/d/b/a/f/b/ia;->b(JLc/d/b/a/e/d/n0;)Ljava/lang/Boolean;

    move-result-object v10

    if-nez v10, :cond_1c

    goto/16 :goto_10

    :cond_1c
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    if-ne v10, v12, :cond_18

    goto/16 :goto_11

    :cond_1d
    instance-of v15, v14, Ljava/lang/Double;

    if-eqz v15, :cond_20

    invoke-virtual {v10}, Lc/d/b/a/e/d/m0;->u()Z

    move-result v15

    if-nez v15, :cond_1e

    iget-object v2, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v2}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v2

    .line 22
    iget-object v2, v2, Lc/d/b/a/f/b/s3;->i:Lc/d/b/a/f/b/u3;

    .line 23
    iget-object v6, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v6}, Lc/d/b/a/f/b/u5;->e()Lc/d/b/a/f/b/q3;

    move-result-object v6

    invoke-virtual {v6, v11}, Lc/d/b/a/f/b/q3;->u(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    iget-object v7, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v7}, Lc/d/b/a/f/b/u5;->e()Lc/d/b/a/f/b/q3;

    move-result-object v7

    invoke-virtual {v7, v13}, Lc/d/b/a/f/b/q3;->x(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v10, "No number filter for double param. event, param"

    goto/16 :goto_f

    :cond_1e
    check-cast v14, Ljava/lang/Double;

    invoke-virtual {v14}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v13

    invoke-virtual {v10}, Lc/d/b/a/e/d/m0;->v()Lc/d/b/a/e/d/n0;

    move-result-object v10

    .line 24
    :try_start_0
    new-instance v15, Ljava/math/BigDecimal;

    invoke-direct {v15, v13, v14}, Ljava/math/BigDecimal;-><init>(D)V

    invoke-static {v13, v14}, Ljava/lang/Math;->ulp(D)D

    move-result-wide v13

    invoke-static {v15, v10, v13, v14}, Lc/d/b/a/f/b/ia;->f(Ljava/math/BigDecimal;Lc/d/b/a/e/d/n0;D)Ljava/lang/Boolean;

    move-result-object v10
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_d

    :catch_0
    const/4 v10, 0x0

    :goto_d
    if-nez v10, :cond_1f

    goto/16 :goto_10

    .line 25
    :cond_1f
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    if-ne v10, v12, :cond_18

    goto/16 :goto_11

    :cond_20
    instance-of v15, v14, Ljava/lang/String;

    if-eqz v15, :cond_25

    invoke-virtual {v10}, Lc/d/b/a/e/d/m0;->s()Z

    move-result v15

    if-eqz v15, :cond_21

    check-cast v14, Ljava/lang/String;

    invoke-virtual {v10}, Lc/d/b/a/e/d/m0;->t()Lc/d/b/a/e/d/p0;

    move-result-object v10

    iget-object v13, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v13}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v13

    invoke-static {v14, v10, v13}, Lc/d/b/a/f/b/ia;->e(Ljava/lang/String;Lc/d/b/a/e/d/p0;Lc/d/b/a/f/b/s3;)Ljava/lang/Boolean;

    move-result-object v10

    goto :goto_e

    :cond_21
    invoke-virtual {v10}, Lc/d/b/a/e/d/m0;->u()Z

    move-result v15

    if-eqz v15, :cond_24

    check-cast v14, Ljava/lang/String;

    invoke-static {v14}, Lc/d/b/a/f/b/s9;->P(Ljava/lang/String;)Z

    move-result v15

    if-eqz v15, :cond_23

    invoke-virtual {v10}, Lc/d/b/a/e/d/m0;->v()Lc/d/b/a/e/d/n0;

    move-result-object v10

    invoke-static {v14, v10}, Lc/d/b/a/f/b/ia;->d(Ljava/lang/String;Lc/d/b/a/e/d/n0;)Ljava/lang/Boolean;

    move-result-object v10

    :goto_e
    if-nez v10, :cond_22

    goto/16 :goto_10

    :cond_22
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    if-ne v10, v12, :cond_18

    goto/16 :goto_11

    :cond_23
    iget-object v2, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v2}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v2

    .line 26
    iget-object v2, v2, Lc/d/b/a/f/b/s3;->i:Lc/d/b/a/f/b/u3;

    .line 27
    iget-object v6, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v6}, Lc/d/b/a/f/b/u5;->e()Lc/d/b/a/f/b/q3;

    move-result-object v6

    invoke-virtual {v6, v11}, Lc/d/b/a/f/b/q3;->u(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    iget-object v7, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v7}, Lc/d/b/a/f/b/u5;->e()Lc/d/b/a/f/b/q3;

    move-result-object v7

    invoke-virtual {v7, v13}, Lc/d/b/a/f/b/q3;->x(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v10, "Invalid param value for number filter. event, param"

    goto :goto_f

    :cond_24
    iget-object v2, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v2}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v2

    .line 28
    iget-object v2, v2, Lc/d/b/a/f/b/s3;->i:Lc/d/b/a/f/b/u3;

    .line 29
    iget-object v6, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v6}, Lc/d/b/a/f/b/u5;->e()Lc/d/b/a/f/b/q3;

    move-result-object v6

    invoke-virtual {v6, v11}, Lc/d/b/a/f/b/q3;->u(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    iget-object v7, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v7}, Lc/d/b/a/f/b/u5;->e()Lc/d/b/a/f/b/q3;

    move-result-object v7

    invoke-virtual {v7, v13}, Lc/d/b/a/f/b/q3;->x(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v10, "No filter for String param. event, param"

    goto :goto_f

    :cond_25
    if-nez v14, :cond_26

    iget-object v6, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v6}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v6

    .line 30
    iget-object v6, v6, Lc/d/b/a/f/b/s3;->n:Lc/d/b/a/f/b/u3;

    .line 31
    iget-object v7, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v7}, Lc/d/b/a/f/b/u5;->e()Lc/d/b/a/f/b/q3;

    move-result-object v7

    invoke-virtual {v7, v11}, Lc/d/b/a/f/b/q3;->u(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    iget-object v10, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v10}, Lc/d/b/a/f/b/u5;->e()Lc/d/b/a/f/b/q3;

    move-result-object v10

    invoke-virtual {v10, v13}, Lc/d/b/a/f/b/q3;->x(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const-string v11, "Missing param for filter. event, param"

    invoke-virtual {v6, v11, v7, v10}, Lc/d/b/a/f/b/u3;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_11

    :cond_26
    iget-object v2, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v2}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v2

    .line 32
    iget-object v2, v2, Lc/d/b/a/f/b/s3;->i:Lc/d/b/a/f/b/u3;

    .line 33
    iget-object v6, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v6}, Lc/d/b/a/f/b/u5;->e()Lc/d/b/a/f/b/q3;

    move-result-object v6

    invoke-virtual {v6, v11}, Lc/d/b/a/f/b/q3;->u(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    iget-object v7, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v7}, Lc/d/b/a/f/b/u5;->e()Lc/d/b/a/f/b/q3;

    move-result-object v7

    invoke-virtual {v7, v13}, Lc/d/b/a/f/b/q3;->x(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v10, "Unknown param type. event, param"

    :goto_f
    invoke-virtual {v2, v10, v6, v7}, Lc/d/b/a/f/b/u3;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_10
    const/4 v2, 0x0

    goto :goto_11

    :cond_27
    move-object v2, v1

    :goto_11
    iget-object v6, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v6}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v6

    .line 34
    iget-object v6, v6, Lc/d/b/a/f/b/s3;->n:Lc/d/b/a/f/b/u3;

    if-nez v2, :cond_28

    goto :goto_12

    :cond_28
    move-object v9, v2

    :goto_12
    const-string v7, "Event filter result"

    .line 35
    invoke-virtual {v6, v7, v9}, Lc/d/b/a/f/b/u3;->b(Ljava/lang/String;Ljava/lang/Object;)V

    if-nez v2, :cond_29

    return v4

    :cond_29
    iput-object v1, v0, Lc/d/b/a/f/b/ia;->c:Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_2a

    return v5

    :cond_2a
    iput-object v1, v0, Lc/d/b/a/f/b/ia;->d:Ljava/lang/Boolean;

    if-eqz v8, :cond_2e

    invoke-virtual/range {p3 .. p3}, Lc/d/b/a/e/d/a1;->D()Z

    move-result v1

    if-eqz v1, :cond_2e

    invoke-virtual/range {p3 .. p3}, Lc/d/b/a/e/d/a1;->E()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    iget-object v2, v0, Lc/d/b/a/f/b/ja;->g:Lc/d/b/a/e/d/l0;

    invoke-virtual {v2}, Lc/d/b/a/e/d/l0;->C()Z

    move-result v2

    if-eqz v2, :cond_2c

    if-eqz v3, :cond_2b

    iget-object v2, v0, Lc/d/b/a/f/b/ja;->g:Lc/d/b/a/e/d/l0;

    invoke-virtual {v2}, Lc/d/b/a/e/d/l0;->z()Z

    move-result v2

    if-eqz v2, :cond_2b

    move-object/from16 v1, p1

    :cond_2b
    iput-object v1, v0, Lc/d/b/a/f/b/ia;->f:Ljava/lang/Long;

    goto :goto_13

    :cond_2c
    if-eqz v3, :cond_2d

    iget-object v2, v0, Lc/d/b/a/f/b/ja;->g:Lc/d/b/a/e/d/l0;

    invoke-virtual {v2}, Lc/d/b/a/e/d/l0;->z()Z

    move-result v2

    if-eqz v2, :cond_2d

    move-object/from16 v1, p2

    :cond_2d
    iput-object v1, v0, Lc/d/b/a/f/b/ia;->e:Ljava/lang/Long;

    :cond_2e
    :goto_13
    return v5

    :cond_2f
    :goto_14
    iget-object v1, v0, Lc/d/b/a/f/b/ja;->h:Lc/d/b/a/f/b/fa;

    invoke-virtual {v1}, Lc/d/b/a/f/b/u5;->l()Lc/d/b/a/f/b/s3;

    move-result-object v1

    .line 36
    iget-object v1, v1, Lc/d/b/a/f/b/s3;->i:Lc/d/b/a/f/b/u3;

    .line 37
    iget-object v2, v0, Lc/d/b/a/f/b/ia;->a:Ljava/lang/String;

    invoke-static {v2}, Lc/d/b/a/f/b/s3;->s(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    iget-object v3, v0, Lc/d/b/a/f/b/ja;->g:Lc/d/b/a/e/d/l0;

    invoke-virtual {v3}, Lc/d/b/a/e/d/l0;->u()Z

    move-result v3

    if-eqz v3, :cond_30

    iget-object v3, v0, Lc/d/b/a/f/b/ja;->g:Lc/d/b/a/e/d/l0;

    invoke-virtual {v3}, Lc/d/b/a/e/d/l0;->v()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    goto :goto_15

    :cond_30
    const/4 v3, 0x0

    :goto_15
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    const-string v5, "Invalid event filter ID. appId, id"

    invoke-virtual {v1, v5, v2, v3}, Lc/d/b/a/f/b/u3;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    return v4
.end method
