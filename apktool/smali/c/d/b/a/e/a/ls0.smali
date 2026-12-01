.class public final synthetic Lc/d/b/a/e/a/ls0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/eu;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/eu;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ls0;->a:Lc/d/b/a/e/a/eu;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 18

    move-object/from16 v0, p0

    iget-object v1, v0, Lc/d/b/a/e/a/ls0;->a:Lc/d/b/a/e/a/eu;

    move-object/from16 v2, p1

    check-cast v2, Landroid/os/Bundle;

    .line 1
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v9, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    const-string v10, "Cannot return null from a non-@Nullable @Provides method"

    .line 2
    invoke-static {v9, v10}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    new-instance v3, Lc/d/b/a/e/a/da1;

    new-instance v4, Lc/d/b/a/e/a/rl;

    invoke-direct {v4}, Lc/d/b/a/e/a/rl;-><init>()V

    iget-object v5, v1, Lc/d/b/a/e/a/eu;->a:Lc/d/b/a/e/a/na1;

    .line 4
    iget-object v5, v5, Lc/d/b/a/e/a/na1;->a:Lc/d/b/a/e/a/xh;

    iget-object v5, v5, Lc/d/b/a/e/a/xh;->e:Ljava/lang/String;

    .line 5
    invoke-static {v5, v10}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-direct {v3, v4, v9, v5}, Lc/d/b/a/e/a/da1;-><init>(Lc/d/b/a/e/a/rl;Lc/d/b/a/e/a/dt1;Ljava/lang/String;)V

    iget-object v4, v1, Lc/d/b/a/e/a/eu;->u:Lc/d/b/a/e/a/hv;

    .line 7
    iget-object v4, v4, Lc/d/b/a/e/a/hv;->m:Lc/d/b/a/e/a/w92;

    .line 8
    invoke-interface {v4}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/concurrent/ScheduledExecutorService;

    new-instance v11, Lc/d/b/a/e/a/g71;

    const-wide/16 v12, 0x0

    invoke-direct {v11, v3, v12, v13, v4}, Lc/d/b/a/e/a/g71;-><init>(Lc/d/b/a/e/a/o81;JLjava/util/concurrent/ScheduledExecutorService;)V

    new-instance v3, Lc/d/b/a/e/a/ka1;

    new-instance v4, Lc/d/b/a/e/a/qg;

    invoke-direct {v4}, Lc/d/b/a/e/a/qg;-><init>()V

    iget-object v5, v1, Lc/d/b/a/e/a/eu;->u:Lc/d/b/a/e/a/hv;

    .line 9
    iget-object v5, v5, Lc/d/b/a/e/a/hv;->m:Lc/d/b/a/e/a/w92;

    .line 10
    invoke-interface {v5}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/concurrent/ScheduledExecutorService;

    iget-object v6, v1, Lc/d/b/a/e/a/eu;->u:Lc/d/b/a/e/a/hv;

    .line 11
    iget-object v6, v6, Lc/d/b/a/e/a/hv;->b:Lc/d/b/a/e/a/et;

    .line 12
    iget-object v6, v6, Lc/d/b/a/e/a/et;->b:Landroid/content/Context;

    .line 13
    invoke-static {v6, v10}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    invoke-direct {v3, v4, v5, v6}, Lc/d/b/a/e/a/ka1;-><init>(Lc/d/b/a/e/a/qg;Ljava/util/concurrent/ScheduledExecutorService;Landroid/content/Context;)V

    iget-object v4, v1, Lc/d/b/a/e/a/eu;->u:Lc/d/b/a/e/a/hv;

    .line 15
    iget-object v4, v4, Lc/d/b/a/e/a/hv;->m:Lc/d/b/a/e/a/w92;

    .line 16
    invoke-interface {v4}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/concurrent/ScheduledExecutorService;

    new-instance v14, Lc/d/b/a/e/a/g71;

    sget-object v5, Lc/d/b/a/e/a/w2;->Z1:Lc/d/b/a/e/a/o2;

    .line 17
    sget-object v6, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v6, v6, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 18
    invoke-virtual {v6, v5}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Long;

    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    invoke-direct {v14, v3, v5, v6, v4}, Lc/d/b/a/e/a/g71;-><init>(Lc/d/b/a/e/a/o81;JLjava/util/concurrent/ScheduledExecutorService;)V

    new-instance v15, Lc/d/b/a/e/a/d91;

    new-instance v4, Lc/d/b/a/e/a/tl;

    invoke-direct {v4}, Lc/d/b/a/e/a/tl;-><init>()V

    iget-object v3, v1, Lc/d/b/a/e/a/eu;->u:Lc/d/b/a/e/a/hv;

    .line 19
    iget-object v3, v3, Lc/d/b/a/e/a/hv;->b:Lc/d/b/a/e/a/et;

    .line 20
    iget-object v5, v3, Lc/d/b/a/e/a/et;->b:Landroid/content/Context;

    .line 21
    invoke-static {v5, v10}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    iget-object v3, v1, Lc/d/b/a/e/a/eu;->u:Lc/d/b/a/e/a/hv;

    .line 23
    iget-object v3, v3, Lc/d/b/a/e/a/hv;->m:Lc/d/b/a/e/a/w92;

    .line 24
    invoke-interface {v3}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v3

    move-object v6, v3

    check-cast v6, Ljava/util/concurrent/ScheduledExecutorService;

    iget-object v3, v1, Lc/d/b/a/e/a/eu;->a:Lc/d/b/a/e/a/na1;

    .line 25
    iget v8, v3, Lc/d/b/a/e/a/na1;->b:I

    move-object v3, v15

    move-object v7, v9

    .line 26
    invoke-direct/range {v3 .. v8}, Lc/d/b/a/e/a/d91;-><init>(Lc/d/b/a/e/a/tl;Landroid/content/Context;Ljava/util/concurrent/ScheduledExecutorService;Ljava/util/concurrent/Executor;I)V

    iget-object v3, v1, Lc/d/b/a/e/a/eu;->u:Lc/d/b/a/e/a/hv;

    .line 27
    iget-object v3, v3, Lc/d/b/a/e/a/hv;->m:Lc/d/b/a/e/a/w92;

    .line 28
    invoke-interface {v3}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/concurrent/ScheduledExecutorService;

    new-instance v8, Lc/d/b/a/e/a/g71;

    invoke-direct {v8, v15, v12, v13, v3}, Lc/d/b/a/e/a/g71;-><init>(Lc/d/b/a/e/a/o81;JLjava/util/concurrent/ScheduledExecutorService;)V

    new-instance v3, Lc/d/b/a/e/a/ua1;

    invoke-direct {v3, v9}, Lc/d/b/a/e/a/ua1;-><init>(Lc/d/b/a/e/a/dt1;)V

    iget-object v4, v1, Lc/d/b/a/e/a/eu;->u:Lc/d/b/a/e/a/hv;

    .line 29
    iget-object v4, v4, Lc/d/b/a/e/a/hv;->m:Lc/d/b/a/e/a/w92;

    .line 30
    invoke-interface {v4}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/concurrent/ScheduledExecutorService;

    new-instance v15, Lc/d/b/a/e/a/g71;

    invoke-direct {v15, v3, v12, v13, v4}, Lc/d/b/a/e/a/g71;-><init>(Lc/d/b/a/e/a/o81;JLjava/util/concurrent/ScheduledExecutorService;)V

    sget-object v16, Lc/d/b/a/e/a/ra1;->a:Lc/d/b/a/e/a/o81;

    new-instance v13, Lc/d/b/a/e/a/l91;

    iget-object v3, v1, Lc/d/b/a/e/a/eu;->u:Lc/d/b/a/e/a/hv;

    .line 31
    iget-object v3, v3, Lc/d/b/a/e/a/hv;->b:Lc/d/b/a/e/a/et;

    .line 32
    iget-object v3, v3, Lc/d/b/a/e/a/et;->b:Landroid/content/Context;

    .line 33
    invoke-static {v3, v10}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    iget-object v4, v1, Lc/d/b/a/e/a/eu;->a:Lc/d/b/a/e/a/na1;

    .line 35
    iget-object v4, v4, Lc/d/b/a/e/a/na1;->a:Lc/d/b/a/e/a/xh;

    iget-object v4, v4, Lc/d/b/a/e/a/xh;->e:Ljava/lang/String;

    .line 36
    invoke-static {v4, v10}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 37
    invoke-direct {v13, v3, v4, v9}, Lc/d/b/a/e/a/l91;-><init>(Landroid/content/Context;Ljava/lang/String;Lc/d/b/a/e/a/dt1;)V

    const/4 v3, 0x5

    new-array v12, v3, [Lc/d/b/a/e/a/o81;

    new-instance v3, Lc/d/b/a/e/a/v91;

    new-instance v4, Lc/d/b/a/e/a/mn2;

    invoke-direct {v4}, Lc/d/b/a/e/a/mn2;-><init>()V

    iget-object v5, v1, Lc/d/b/a/e/a/eu;->u:Lc/d/b/a/e/a/hv;

    .line 38
    iget-object v5, v5, Lc/d/b/a/e/a/hv;->b:Lc/d/b/a/e/a/et;

    .line 39
    iget-object v5, v5, Lc/d/b/a/e/a/et;->b:Landroid/content/Context;

    .line 40
    invoke-static {v5, v10}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 41
    invoke-direct {v3, v4, v9, v5}, Lc/d/b/a/e/a/v91;-><init>(Lc/d/b/a/e/a/mn2;Lc/d/b/a/e/a/dt1;Landroid/content/Context;)V

    const/4 v4, 0x0

    aput-object v3, v12, v4

    const/4 v3, 0x1

    invoke-virtual {v1}, Lc/d/b/a/e/a/eu;->b()Lc/d/b/a/e/a/ha1;

    move-result-object v4

    aput-object v4, v12, v3

    const/4 v3, 0x2

    invoke-virtual {v1}, Lc/d/b/a/e/a/eu;->c()Lc/d/b/a/e/a/i91;

    move-result-object v4

    aput-object v4, v12, v3

    new-instance v17, Lc/d/b/a/e/a/r91;

    new-instance v4, Lc/d/b/a/e/a/tl;

    invoke-direct {v4}, Lc/d/b/a/e/a/tl;-><init>()V

    iget-object v3, v1, Lc/d/b/a/e/a/eu;->a:Lc/d/b/a/e/a/na1;

    .line 42
    iget v3, v3, Lc/d/b/a/e/a/na1;->b:I

    .line 43
    iget-object v3, v1, Lc/d/b/a/e/a/eu;->u:Lc/d/b/a/e/a/hv;

    .line 44
    iget-object v3, v3, Lc/d/b/a/e/a/hv;->b:Lc/d/b/a/e/a/et;

    .line 45
    iget-object v5, v3, Lc/d/b/a/e/a/et;->b:Landroid/content/Context;

    .line 46
    invoke-static {v5, v10}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 47
    iget-object v3, v1, Lc/d/b/a/e/a/eu;->u:Lc/d/b/a/e/a/hv;

    .line 48
    iget-object v3, v3, Lc/d/b/a/e/a/hv;->X:Lc/d/b/a/e/a/w92;

    .line 49
    invoke-interface {v3}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v3

    move-object v6, v3

    check-cast v6, Lc/d/b/a/e/a/am;

    iget-object v3, v1, Lc/d/b/a/e/a/eu;->u:Lc/d/b/a/e/a/hv;

    .line 50
    iget-object v3, v3, Lc/d/b/a/e/a/hv;->m:Lc/d/b/a/e/a/w92;

    .line 51
    invoke-interface {v3}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v3

    move-object v7, v3

    check-cast v7, Ljava/util/concurrent/ScheduledExecutorService;

    move-object/from16 v3, v17

    move-object v10, v8

    move-object v8, v9

    invoke-direct/range {v3 .. v8}, Lc/d/b/a/e/a/r91;-><init>(Lc/d/b/a/e/a/tl;Landroid/content/Context;Lc/d/b/a/e/a/am;Ljava/util/concurrent/ScheduledExecutorService;Ljava/util/concurrent/Executor;)V

    const/4 v3, 0x3

    aput-object v17, v12, v3

    const/4 v3, 0x4

    iget-object v1, v1, Lc/d/b/a/e/a/eu;->u:Lc/d/b/a/e/a/hv;

    .line 52
    iget-object v1, v1, Lc/d/b/a/e/a/hv;->v0:Lc/d/b/a/e/a/w92;

    .line 53
    invoke-interface {v1}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/o81;

    aput-object v1, v12, v3

    move-object v1, v12

    move-object v12, v14

    move-object v3, v13

    move-object v13, v10

    move-object v14, v15

    move-object/from16 v15, v16

    move-object/from16 v16, v3

    move-object/from16 v17, v1

    invoke-static/range {v11 .. v17}, Lc/d/b/a/e/a/oq1;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;)Lc/d/b/a/e/a/oq1;

    move-result-object v1

    .line 54
    sget-object v3, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v3, v3, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 55
    invoke-virtual {v3, v2}, Lc/d/b/a/a/v/b/g1;->D(Landroid/os/Bundle;)Lorg/json/JSONObject;

    move-result-object v2

    .line 56
    new-instance v3, Ljava/util/ArrayList;

    invoke-interface {v1}, Ljava/util/Set;->size()I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lc/d/b/a/e/a/o81;

    invoke-interface {v4}, Lc/d/b/a/e/a/o81;->zza()Lc/d/b/a/e/a/ct1;

    move-result-object v5

    sget-object v6, Lc/d/b/a/e/a/i4;->a:Lc/d/b/a/e/a/v3;

    invoke-virtual {v6}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-eqz v6, :cond_0

    .line 57
    sget-object v6, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v6, v6, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 58
    invoke-interface {v6}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v6

    new-instance v8, Lc/d/b/a/e/a/p81;

    invoke-direct {v8, v4, v6, v7}, Lc/d/b/a/e/a/p81;-><init>(Lc/d/b/a/e/a/o81;J)V

    sget-object v4, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    invoke-interface {v5, v8, v4}, Lc/d/b/a/e/a/ct1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    :cond_0
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-static {v3}, Lc/d/b/a/e/a/hu0;->v(Ljava/lang/Iterable;)Lc/d/b/a/e/a/ws1;

    move-result-object v1

    new-instance v4, Lc/d/b/a/e/a/q81;

    invoke-direct {v4, v3, v2}, Lc/d/b/a/e/a/q81;-><init>(Ljava/util/List;Ljava/lang/Object;)V

    invoke-virtual {v1, v4, v9}, Lc/d/b/a/e/a/ws1;->a(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    return-object v1
.end method
