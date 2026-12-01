.class public final synthetic Lc/d/b/a/e/a/du0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/gj1;


# instance fields
.field public final a:Lc/d/b/a/e/a/eu0;

.field public final b:Z

.field public final c:Ljava/util/ArrayList;

.field public final d:Lc/d/b/a/e/a/zp2;

.field public final e:Lc/d/b/a/e/a/hq2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/eu0;ZLjava/util/ArrayList;Lc/d/b/a/e/a/zp2;Lc/d/b/a/e/a/hq2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/du0;->a:Lc/d/b/a/e/a/eu0;

    iput-boolean p2, p0, Lc/d/b/a/e/a/du0;->b:Z

    iput-object p3, p0, Lc/d/b/a/e/a/du0;->c:Ljava/util/ArrayList;

    iput-object p4, p0, Lc/d/b/a/e/a/du0;->d:Lc/d/b/a/e/a/zp2;

    iput-object p5, p0, Lc/d/b/a/e/a/du0;->e:Lc/d/b/a/e/a/hq2;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    iget-object v0, p0, Lc/d/b/a/e/a/du0;->a:Lc/d/b/a/e/a/eu0;

    iget-boolean v1, p0, Lc/d/b/a/e/a/du0;->b:Z

    iget-object v2, p0, Lc/d/b/a/e/a/du0;->c:Ljava/util/ArrayList;

    iget-object v3, p0, Lc/d/b/a/e/a/du0;->d:Lc/d/b/a/e/a/zp2;

    iget-object v4, p0, Lc/d/b/a/e/a/du0;->e:Lc/d/b/a/e/a/hq2;

    check-cast p1, Landroid/database/sqlite/SQLiteDatabase;

    iget-object v5, v0, Lc/d/b/a/e/a/eu0;->b:Lc/d/b/a/e/a/fu0;

    .line 1
    iget-object v5, v5, Lc/d/b/a/e/a/fu0;->f:Lc/d/b/a/a/v/b/v0;

    .line 2
    invoke-interface {v5}, Lc/d/b/a/a/v/b/v0;->C()Z

    move-result v5

    const/4 v6, 0x0

    if-eqz v5, :cond_0

    goto/16 :goto_2

    :cond_0
    iget-object v0, v0, Lc/d/b/a/e/a/eu0;->b:Lc/d/b/a/e/a/fu0;

    .line 3
    invoke-static {}, Lc/d/b/a/e/a/eq2;->L()Lc/d/b/a/e/a/dq2;

    move-result-object v5

    .line 4
    iget-boolean v7, v5, Lc/d/b/a/e/a/u42;->d:Z

    const/4 v8, 0x0

    if-eqz v7, :cond_1

    invoke-virtual {v5}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v8, v5, Lc/d/b/a/e/a/u42;->d:Z

    :cond_1
    iget-object v7, v5, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v7, Lc/d/b/a/e/a/eq2;

    invoke-static {v7, v2}, Lc/d/b/a/e/a/eq2;->R(Lc/d/b/a/e/a/eq2;Ljava/lang/Iterable;)V

    .line 5
    iget-object v2, v0, Lc/d/b/a/e/a/fu0;->a:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v2

    .line 6
    sget-object v7, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v9, v7, Lc/d/b/a/a/v/u;->e:Lc/d/b/a/a/v/b/d;

    .line 7
    invoke-virtual {v9, v2}, Lc/d/b/a/a/v/b/d;->f(Landroid/content/ContentResolver;)I

    move-result v2

    const/4 v9, 0x1

    if-eqz v2, :cond_2

    move v2, v9

    goto :goto_0

    :cond_2
    move v2, v8

    :goto_0
    invoke-static {v2}, Lc/d/b/a/e/a/fu0;->a(Z)Lc/d/b/a/e/a/kp2;

    move-result-object v2

    .line 8
    iget-boolean v10, v5, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v10, :cond_3

    invoke-virtual {v5}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v8, v5, Lc/d/b/a/e/a/u42;->d:Z

    :cond_3
    iget-object v10, v5, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v10, Lc/d/b/a/e/a/eq2;

    invoke-static {v10, v2}, Lc/d/b/a/e/a/eq2;->U(Lc/d/b/a/e/a/eq2;Lc/d/b/a/e/a/kp2;)V

    .line 9
    iget-object v2, v7, Lc/d/b/a/a/v/u;->e:Lc/d/b/a/a/v/b/d;

    .line 10
    iget-object v10, v0, Lc/d/b/a/e/a/fu0;->a:Landroid/content/Context;

    iget-object v11, v0, Lc/d/b/a/e/a/fu0;->c:Landroid/telephony/TelephonyManager;

    invoke-virtual {v2, v10, v11}, Lc/d/b/a/a/v/b/d;->p(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Lc/d/b/a/e/a/kp2;

    move-result-object v2

    .line 11
    iget-boolean v10, v5, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v10, :cond_4

    invoke-virtual {v5}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v8, v5, Lc/d/b/a/e/a/u42;->d:Z

    :cond_4
    iget-object v10, v5, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v10, Lc/d/b/a/e/a/eq2;

    invoke-static {v10, v2}, Lc/d/b/a/e/a/eq2;->V(Lc/d/b/a/e/a/eq2;Lc/d/b/a/e/a/kp2;)V

    .line 12
    iget-object v2, v0, Lc/d/b/a/e/a/fu0;->d:Lc/d/b/a/e/a/yt0;

    .line 13
    iget-object v10, v2, Lc/d/b/a/e/a/yt0;->f:Ljava/lang/Object;

    monitor-enter v10

    :try_start_0
    iget-wide v11, v2, Lc/d/b/a/e/a/yt0;->b:J

    monitor-exit v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 14
    iget-boolean v2, v5, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_5

    invoke-virtual {v5}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v8, v5, Lc/d/b/a/e/a/u42;->d:Z

    :cond_5
    iget-object v2, v5, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/eq2;

    invoke-static {v2, v11, v12}, Lc/d/b/a/e/a/eq2;->P(Lc/d/b/a/e/a/eq2;J)V

    .line 15
    iget-object v2, v0, Lc/d/b/a/e/a/fu0;->d:Lc/d/b/a/e/a/yt0;

    .line 16
    monitor-enter v2

    :try_start_1
    iget-object v10, v2, Lc/d/b/a/e/a/yt0;->h:Ljava/lang/Object;

    monitor-enter v10
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    :try_start_2
    iget-wide v11, v2, Lc/d/b/a/e/a/yt0;->d:J

    monitor-exit v10
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    monitor-exit v2

    .line 17
    iget-boolean v2, v5, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_6

    invoke-virtual {v5}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v8, v5, Lc/d/b/a/e/a/u42;->d:Z

    :cond_6
    iget-object v2, v5, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/eq2;

    invoke-static {v2, v11, v12}, Lc/d/b/a/e/a/eq2;->Q(Lc/d/b/a/e/a/eq2;J)V

    .line 18
    iget-object v2, v0, Lc/d/b/a/e/a/fu0;->d:Lc/d/b/a/e/a/yt0;

    .line 19
    iget-object v11, v2, Lc/d/b/a/e/a/yt0;->e:Ljava/lang/Object;

    monitor-enter v11

    :try_start_3
    iget v2, v2, Lc/d/b/a/e/a/yt0;->a:I

    monitor-exit v11
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 20
    iget-boolean v10, v5, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v10, :cond_7

    invoke-virtual {v5}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v8, v5, Lc/d/b/a/e/a/u42;->d:Z

    :cond_7
    iget-object v10, v5, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v10, Lc/d/b/a/e/a/eq2;

    invoke-static {v10, v2}, Lc/d/b/a/e/a/eq2;->W(Lc/d/b/a/e/a/eq2;I)V

    .line 21
    iget-boolean v2, v5, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_8

    invoke-virtual {v5}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v8, v5, Lc/d/b/a/e/a/u42;->d:Z

    :cond_8
    iget-object v2, v5, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/eq2;

    invoke-static {v2, v4}, Lc/d/b/a/e/a/eq2;->w(Lc/d/b/a/e/a/eq2;Lc/d/b/a/e/a/hq2;)V

    .line 22
    iget-boolean v2, v5, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_9

    invoke-virtual {v5}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v8, v5, Lc/d/b/a/e/a/u42;->d:Z

    :cond_9
    iget-object v2, v5, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/eq2;

    invoke-static {v2, v3}, Lc/d/b/a/e/a/eq2;->S(Lc/d/b/a/e/a/eq2;Lc/d/b/a/e/a/zp2;)V

    .line 23
    iget-object v2, v0, Lc/d/b/a/e/a/fu0;->g:Lc/d/b/a/e/a/kp2;

    .line 24
    iget-boolean v3, v5, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v3, :cond_a

    invoke-virtual {v5}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v8, v5, Lc/d/b/a/e/a/u42;->d:Z

    :cond_a
    iget-object v3, v5, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v3, Lc/d/b/a/e/a/eq2;

    invoke-static {v3, v2}, Lc/d/b/a/e/a/eq2;->v(Lc/d/b/a/e/a/eq2;Lc/d/b/a/e/a/kp2;)V

    .line 25
    invoke-static {v1}, Lc/d/b/a/e/a/fu0;->a(Z)Lc/d/b/a/e/a/kp2;

    move-result-object v2

    .line 26
    iget-boolean v3, v5, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v3, :cond_b

    invoke-virtual {v5}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v8, v5, Lc/d/b/a/e/a/u42;->d:Z

    :cond_b
    iget-object v3, v5, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v3, Lc/d/b/a/e/a/eq2;

    invoke-static {v3, v2}, Lc/d/b/a/e/a/eq2;->O(Lc/d/b/a/e/a/eq2;Lc/d/b/a/e/a/kp2;)V

    .line 27
    iget-object v2, v7, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 28
    invoke-interface {v2}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v2

    .line 29
    iget-boolean v4, v5, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v4, :cond_c

    invoke-virtual {v5}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v8, v5, Lc/d/b/a/e/a/u42;->d:Z

    :cond_c
    iget-object v4, v5, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v4, Lc/d/b/a/e/a/eq2;

    invoke-static {v4, v2, v3}, Lc/d/b/a/e/a/eq2;->N(Lc/d/b/a/e/a/eq2;J)V

    .line 30
    iget-object v0, v0, Lc/d/b/a/e/a/fu0;->a:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    .line 31
    iget-object v2, v7, Lc/d/b/a/a/v/u;->e:Lc/d/b/a/a/v/b/d;

    .line 32
    invoke-virtual {v2, v0}, Lc/d/b/a/a/v/b/d;->e(Landroid/content/ContentResolver;)I

    move-result v0

    if-eqz v0, :cond_d

    move v0, v9

    goto :goto_1

    :cond_d
    move v0, v8

    :goto_1
    invoke-static {v0}, Lc/d/b/a/e/a/fu0;->a(Z)Lc/d/b/a/e/a/kp2;

    move-result-object v0

    .line 33
    iget-boolean v2, v5, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v2, :cond_e

    invoke-virtual {v5}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v8, v5, Lc/d/b/a/e/a/u42;->d:Z

    :cond_e
    iget-object v2, v5, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v2, Lc/d/b/a/e/a/eq2;

    invoke-static {v2, v0}, Lc/d/b/a/e/a/eq2;->T(Lc/d/b/a/e/a/eq2;Lc/d/b/a/e/a/kp2;)V

    .line 34
    invoke-virtual {v5}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/eq2;

    invoke-virtual {v0}, Lc/d/b/a/e/a/h32;->E()[B

    move-result-object v0

    .line 35
    new-instance v2, Landroid/content/ContentValues;

    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    const-string v3, "timestamp"

    .line 36
    iget-object v4, v7, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 37
    invoke-interface {v4}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    const-string v3, "serialized_proto_data"

    invoke-virtual {v2, v3, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    const-string v0, "offline_signal_contents"

    invoke-virtual {p1, v0, v6, v2}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    new-array v0, v9, [Ljava/lang/Object;

    const-string v2, "total_requests"

    aput-object v2, v0, v8

    const-string v2, "UPDATE offline_signal_statistics SET value = value+1 WHERE statistic_name = \'%s\'"

    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    if-nez v1, :cond_f

    new-array v0, v9, [Ljava/lang/Object;

    const-string v1, "failed_requests"

    aput-object v1, v0, v8

    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    :cond_f
    :goto_2
    return-object v6

    :catchall_0
    move-exception p1

    .line 38
    :try_start_4
    monitor-exit v11
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    throw p1

    :catchall_1
    move-exception p1

    .line 39
    :try_start_5
    monitor-exit v10
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :try_start_6
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    :catchall_2
    move-exception p1

    monitor-exit v2

    throw p1

    :catchall_3
    move-exception p1

    .line 40
    :try_start_7
    monitor-exit v10
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    throw p1
.end method
