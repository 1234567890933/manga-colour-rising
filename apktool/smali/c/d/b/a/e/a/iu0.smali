.class public final synthetic Lc/d/b/a/e/a/iu0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/gj1;


# instance fields
.field public final a:Lc/d/b/a/e/a/mu0;

.field public final b:Z


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/mu0;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/iu0;->a:Lc/d/b/a/e/a/mu0;

    iput-boolean p2, p0, Lc/d/b/a/e/a/iu0;->b:Z

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v0, p0

    iget-object v1, v0, Lc/d/b/a/e/a/iu0;->a:Lc/d/b/a/e/a/mu0;

    iget-boolean v2, v0, Lc/d/b/a/e/a/iu0;->b:Z

    move-object/from16 v3, p1

    check-cast v3, Landroid/database/sqlite/SQLiteDatabase;

    .line 1
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz v2, :cond_0

    iget-object v1, v1, Lc/d/b/a/e/a/mu0;->b:Landroid/content/Context;

    const-string v2, "OfflineUpload.db"

    invoke-virtual {v1, v2}, Landroid/content/Context;->deleteDatabase(Ljava/lang/String;)Z

    goto/16 :goto_8

    :cond_0
    sget-object v2, Lc/d/b/a/e/a/w2;->Z4:Lc/d/b/a/e/a/o2;

    .line 2
    sget-object v5, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v5, v5, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 3
    invoke-virtual {v5, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-eqz v2, :cond_5

    const-string v2, "oa_upload"

    invoke-static {v2}, Lc/d/b/a/e/a/lk1;->a(Ljava/lang/String;)Lc/d/b/a/e/a/lk1;

    move-result-object v2

    invoke-static {v3, v5}, Lc/d/b/a/e/a/hu0;->f(Landroid/database/sqlite/SQLiteDatabase;I)I

    move-result v7

    invoke-static {v7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v7

    .line 4
    iget-object v8, v2, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v9, "oa_failed_reqs"

    invoke-virtual {v8, v9, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    invoke-static {v3, v6}, Lc/d/b/a/e/a/hu0;->f(Landroid/database/sqlite/SQLiteDatabase;I)I

    move-result v6

    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v6

    .line 6
    iget-object v7, v2, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v8, "oa_total_reqs"

    invoke-virtual {v7, v8, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    sget-object v6, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v6, v6, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 8
    invoke-interface {v6}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v6

    .line 9
    iget-object v7, v2, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v8, "oa_upload_time"

    invoke-virtual {v7, v8, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    invoke-static {v3}, Lc/d/b/a/e/a/hu0;->j(Landroid/database/sqlite/SQLiteDatabase;)J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v6

    .line 11
    iget-object v7, v2, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v8, "oa_last_successful_time"

    invoke-virtual {v7, v8, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    iget-object v6, v1, Lc/d/b/a/e/a/mu0;->g:Lc/d/b/a/a/v/b/v0;

    invoke-interface {v6}, Lc/d/b/a/a/v/b/v0;->C()Z

    move-result v6

    const-string v7, ""

    if-eqz v6, :cond_1

    move-object v6, v7

    goto :goto_0

    :cond_1
    iget-object v6, v1, Lc/d/b/a/e/a/mu0;->e:Ljava/lang/String;

    .line 13
    :goto_0
    iget-object v8, v2, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v9, "oa_session_id"

    invoke-virtual {v8, v9, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    iget-object v6, v1, Lc/d/b/a/e/a/mu0;->f:Lc/d/b/a/e/a/mk1;

    invoke-interface {v6, v2}, Lc/d/b/a/e/a/mk1;->b(Lc/d/b/a/e/a/lk1;)V

    invoke-static {v3}, Lc/d/b/a/e/a/hu0;->b(Landroid/database/sqlite/SQLiteDatabase;)Ljava/util/ArrayList;

    move-result-object v2

    invoke-static {v3, v2}, Lc/d/b/a/e/a/mu0;->a(Landroid/database/sqlite/SQLiteDatabase;Ljava/util/ArrayList;)V

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v6

    move v8, v5

    :goto_1
    if-ge v8, v6, :cond_11

    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lc/d/b/a/e/a/eq2;

    const-string v11, "oa_signals"

    invoke-static {v11}, Lc/d/b/a/e/a/lk1;->a(Ljava/lang/String;)Lc/d/b/a/e/a/lk1;

    move-result-object v11

    iget-object v12, v1, Lc/d/b/a/e/a/mu0;->g:Lc/d/b/a/a/v/b/v0;

    invoke-interface {v12}, Lc/d/b/a/a/v/b/v0;->C()Z

    move-result v12

    if-eqz v12, :cond_2

    move-object v12, v7

    goto :goto_2

    :cond_2
    iget-object v12, v1, Lc/d/b/a/e/a/mu0;->e:Ljava/lang/String;

    .line 15
    :goto_2
    iget-object v13, v11, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    invoke-virtual {v13, v9, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    invoke-virtual {v10}, Lc/d/b/a/e/a/eq2;->C()Lc/d/b/a/e/a/zp2;

    move-result-object v12

    invoke-virtual {v12}, Lc/d/b/a/e/a/zp2;->v()Z

    move-result v13

    if-eqz v13, :cond_3

    invoke-virtual {v12}, Lc/d/b/a/e/a/zp2;->w()Lc/d/b/a/e/a/yp2;

    move-result-object v13

    .line 17
    iget v13, v13, Lc/d/b/a/e/a/yp2;->b:I

    .line 18
    invoke-static {v13}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v13

    goto :goto_3

    :cond_3
    const-string v13, "-1"

    :goto_3
    invoke-virtual {v10}, Lc/d/b/a/e/a/eq2;->B()Ljava/util/List;

    move-result-object v14

    sget-object v15, Lc/d/b/a/e/a/lu0;->a:Lc/d/b/a/e/a/tp1;

    .line 19
    new-instance v4, Lc/d/b/a/e/a/rq1;

    invoke-direct {v4, v14, v15}, Lc/d/b/a/e/a/rq1;-><init>(Ljava/util/List;Lc/d/b/a/e/a/tp1;)V

    .line 20
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v10}, Lc/d/b/a/e/a/eq2;->x()J

    move-result-wide v14

    invoke-static {v14, v15}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v14

    .line 21
    iget-object v15, v11, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v5, "oa_sig_ts"

    invoke-virtual {v15, v5, v14}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    invoke-virtual {v10}, Lc/d/b/a/e/a/eq2;->y()Lc/d/b/a/e/a/kp2;

    move-result-object v5

    .line 23
    iget v5, v5, Lc/d/b/a/e/a/kp2;->b:I

    .line 24
    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v5

    .line 25
    iget-object v14, v11, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v15, "oa_sig_status"

    invoke-virtual {v14, v15, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    invoke-virtual {v10}, Lc/d/b/a/e/a/eq2;->z()J

    move-result-wide v14

    invoke-static {v14, v15}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v5

    .line 27
    iget-object v14, v11, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v15, "oa_sig_resp_lat"

    invoke-virtual {v14, v15, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    invoke-virtual {v10}, Lc/d/b/a/e/a/eq2;->A()J

    move-result-wide v14

    invoke-static {v14, v15}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v5

    .line 29
    iget-object v14, v11, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v15, "oa_sig_render_lat"

    invoke-virtual {v14, v15, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, v11, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v14, "oa_sig_formats"

    invoke-virtual {v5, v14, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v4, v11, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v5, "oa_sig_nw_type"

    invoke-virtual {v4, v5, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    invoke-virtual {v10}, Lc/d/b/a/e/a/eq2;->D()Lc/d/b/a/e/a/kp2;

    move-result-object v4

    .line 31
    iget v4, v4, Lc/d/b/a/e/a/kp2;->b:I

    .line 32
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    .line 33
    iget-object v5, v11, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v13, "oa_sig_wifi"

    invoke-virtual {v5, v13, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    invoke-virtual {v10}, Lc/d/b/a/e/a/eq2;->F()Lc/d/b/a/e/a/kp2;

    move-result-object v4

    .line 35
    iget v4, v4, Lc/d/b/a/e/a/kp2;->b:I

    .line 36
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    .line 37
    iget-object v5, v11, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v13, "oa_sig_airplane"

    invoke-virtual {v5, v13, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    invoke-virtual {v10}, Lc/d/b/a/e/a/eq2;->G()Lc/d/b/a/e/a/kp2;

    move-result-object v4

    .line 39
    iget v4, v4, Lc/d/b/a/e/a/kp2;->b:I

    .line 40
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    .line 41
    iget-object v5, v11, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v13, "oa_sig_data"

    invoke-virtual {v5, v13, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    invoke-virtual {v10}, Lc/d/b/a/e/a/eq2;->H()I

    move-result v4

    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    .line 43
    iget-object v5, v11, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v13, "oa_sig_nw_resp"

    invoke-virtual {v5, v13, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    invoke-virtual {v10}, Lc/d/b/a/e/a/eq2;->I()Lc/d/b/a/e/a/kp2;

    move-result-object v4

    .line 45
    iget v4, v4, Lc/d/b/a/e/a/kp2;->b:I

    .line 46
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    .line 47
    iget-object v5, v11, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v13, "oa_sig_offline"

    invoke-virtual {v5, v13, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    invoke-virtual {v10}, Lc/d/b/a/e/a/eq2;->J()Lc/d/b/a/e/a/hq2;

    move-result-object v4

    .line 49
    iget v4, v4, Lc/d/b/a/e/a/hq2;->b:I

    .line 50
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    .line 51
    iget-object v5, v11, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v10, "oa_sig_nw_state"

    invoke-virtual {v5, v10, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    invoke-virtual {v12}, Lc/d/b/a/e/a/zp2;->x()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-virtual {v12}, Lc/d/b/a/e/a/zp2;->v()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-virtual {v12}, Lc/d/b/a/e/a/zp2;->w()Lc/d/b/a/e/a/yp2;

    move-result-object v4

    sget-object v5, Lc/d/b/a/e/a/yp2;->d:Lc/d/b/a/e/a/yp2;

    invoke-virtual {v4, v5}, Ljava/lang/Enum;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-virtual {v12}, Lc/d/b/a/e/a/zp2;->y()Lc/d/b/a/e/a/wp2;

    move-result-object v4

    .line 53
    iget v4, v4, Lc/d/b/a/e/a/wp2;->b:I

    .line 54
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    .line 55
    iget-object v5, v11, Lc/d/b/a/e/a/lk1;->a:Ljava/util/HashMap;

    const-string v10, "oa_sig_cell_type"

    invoke-virtual {v5, v10, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    :cond_4
    iget-object v4, v1, Lc/d/b/a/e/a/mu0;->f:Lc/d/b/a/e/a/mk1;

    invoke-interface {v4, v11}, Lc/d/b/a/e/a/mk1;->b(Lc/d/b/a/e/a/lk1;)V

    add-int/lit8 v8, v8, 0x1

    const/4 v5, 0x0

    goto/16 :goto_1

    :cond_5
    invoke-static {v3}, Lc/d/b/a/e/a/hu0;->b(Landroid/database/sqlite/SQLiteDatabase;)Ljava/util/ArrayList;

    move-result-object v2

    invoke-static {}, Lc/d/b/a/e/a/iq2;->v()Lc/d/b/a/e/a/fq2;

    move-result-object v4

    iget-object v5, v1, Lc/d/b/a/e/a/mu0;->b:Landroid/content/Context;

    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v5

    .line 57
    iget-boolean v7, v4, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v7, :cond_6

    invoke-virtual {v4}, Lc/d/b/a/e/a/u42;->g()V

    const/4 v7, 0x0

    iput-boolean v7, v4, Lc/d/b/a/e/a/u42;->d:Z

    goto :goto_4

    :cond_6
    const/4 v7, 0x0

    :goto_4
    iget-object v8, v4, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v8, Lc/d/b/a/e/a/iq2;

    invoke-static {v8, v5}, Lc/d/b/a/e/a/iq2;->B(Lc/d/b/a/e/a/iq2;Ljava/lang/String;)V

    .line 58
    sget-object v5, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 59
    iget-boolean v8, v4, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v8, :cond_7

    invoke-virtual {v4}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v7, v4, Lc/d/b/a/e/a/u42;->d:Z

    :cond_7
    iget-object v8, v4, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v8, Lc/d/b/a/e/a/iq2;

    invoke-static {v8, v5}, Lc/d/b/a/e/a/iq2;->C(Lc/d/b/a/e/a/iq2;Ljava/lang/String;)V

    .line 60
    invoke-static {v3, v7}, Lc/d/b/a/e/a/hu0;->f(Landroid/database/sqlite/SQLiteDatabase;I)I

    move-result v5

    .line 61
    iget-boolean v8, v4, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v8, :cond_8

    invoke-virtual {v4}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v7, v4, Lc/d/b/a/e/a/u42;->d:Z

    :cond_8
    iget-object v8, v4, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v8, Lc/d/b/a/e/a/iq2;

    invoke-static {v8, v5}, Lc/d/b/a/e/a/iq2;->y(Lc/d/b/a/e/a/iq2;I)V

    .line 62
    iget-boolean v5, v4, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v5, :cond_9

    invoke-virtual {v4}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v7, v4, Lc/d/b/a/e/a/u42;->d:Z

    :cond_9
    iget-object v5, v4, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v5, Lc/d/b/a/e/a/iq2;

    invoke-static {v5, v2}, Lc/d/b/a/e/a/iq2;->x(Lc/d/b/a/e/a/iq2;Ljava/lang/Iterable;)V

    .line 63
    invoke-static {v3, v6}, Lc/d/b/a/e/a/hu0;->f(Landroid/database/sqlite/SQLiteDatabase;I)I

    move-result v5

    .line 64
    iget-boolean v8, v4, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v8, :cond_a

    invoke-virtual {v4}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v7, v4, Lc/d/b/a/e/a/u42;->d:Z

    :cond_a
    iget-object v7, v4, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v7, Lc/d/b/a/e/a/iq2;

    invoke-static {v7, v5}, Lc/d/b/a/e/a/iq2;->z(Lc/d/b/a/e/a/iq2;I)V

    .line 65
    sget-object v5, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v5, v5, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 66
    invoke-interface {v5}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v7

    .line 67
    iget-boolean v5, v4, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v5, :cond_b

    invoke-virtual {v4}, Lc/d/b/a/e/a/u42;->g()V

    const/4 v5, 0x0

    iput-boolean v5, v4, Lc/d/b/a/e/a/u42;->d:Z

    goto :goto_5

    :cond_b
    const/4 v5, 0x0

    :goto_5
    iget-object v9, v4, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v9, Lc/d/b/a/e/a/iq2;

    invoke-static {v9, v7, v8}, Lc/d/b/a/e/a/iq2;->A(Lc/d/b/a/e/a/iq2;J)V

    .line 68
    invoke-static {v3}, Lc/d/b/a/e/a/hu0;->j(Landroid/database/sqlite/SQLiteDatabase;)J

    move-result-wide v7

    .line 69
    iget-boolean v9, v4, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v9, :cond_c

    invoke-virtual {v4}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v4, Lc/d/b/a/e/a/u42;->d:Z

    :cond_c
    iget-object v5, v4, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v5, Lc/d/b/a/e/a/iq2;

    invoke-static {v5, v7, v8}, Lc/d/b/a/e/a/iq2;->D(Lc/d/b/a/e/a/iq2;J)V

    .line 70
    invoke-virtual {v4}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object v4

    check-cast v4, Lc/d/b/a/e/a/iq2;

    invoke-static {v3, v2}, Lc/d/b/a/e/a/mu0;->a(Landroid/database/sqlite/SQLiteDatabase;Ljava/util/ArrayList;)V

    iget-object v2, v1, Lc/d/b/a/e/a/mu0;->a:Lc/d/b/a/e/a/yn2;

    new-instance v5, Lc/d/b/a/e/a/ju0;

    invoke-direct {v5, v4}, Lc/d/b/a/e/a/ju0;-><init>(Lc/d/b/a/e/a/iq2;)V

    invoke-virtual {v2, v5}, Lc/d/b/a/e/a/yn2;->b(Lc/d/b/a/e/a/xn2;)V

    invoke-static {}, Lc/d/b/a/e/a/vq2;->v()Lc/d/b/a/e/a/uq2;

    move-result-object v2

    iget-object v4, v1, Lc/d/b/a/e/a/mu0;->d:Lc/d/b/a/e/a/tm;

    iget v4, v4, Lc/d/b/a/e/a/tm;->c:I

    .line 71
    iget-boolean v5, v2, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v5, :cond_d

    invoke-virtual {v2}, Lc/d/b/a/e/a/u42;->g()V

    const/4 v5, 0x0

    iput-boolean v5, v2, Lc/d/b/a/e/a/u42;->d:Z

    goto :goto_6

    :cond_d
    const/4 v5, 0x0

    :goto_6
    iget-object v7, v2, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v7, Lc/d/b/a/e/a/vq2;

    invoke-static {v7, v4}, Lc/d/b/a/e/a/vq2;->x(Lc/d/b/a/e/a/vq2;I)V

    .line 72
    iget-object v4, v1, Lc/d/b/a/e/a/mu0;->d:Lc/d/b/a/e/a/tm;

    iget v4, v4, Lc/d/b/a/e/a/tm;->d:I

    .line 73
    iget-boolean v7, v2, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v7, :cond_e

    invoke-virtual {v2}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v5, v2, Lc/d/b/a/e/a/u42;->d:Z

    :cond_e
    iget-object v5, v2, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v5, Lc/d/b/a/e/a/vq2;

    invoke-static {v5, v4}, Lc/d/b/a/e/a/vq2;->y(Lc/d/b/a/e/a/vq2;I)V

    .line 74
    iget-object v4, v1, Lc/d/b/a/e/a/mu0;->d:Lc/d/b/a/e/a/tm;

    iget-boolean v4, v4, Lc/d/b/a/e/a/tm;->e:Z

    if-eq v6, v4, :cond_f

    const/4 v4, 0x2

    move v7, v4

    goto :goto_7

    :cond_f
    const/4 v7, 0x0

    .line 75
    :goto_7
    iget-boolean v4, v2, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v4, :cond_10

    invoke-virtual {v2}, Lc/d/b/a/e/a/u42;->g()V

    const/4 v4, 0x0

    iput-boolean v4, v2, Lc/d/b/a/e/a/u42;->d:Z

    :cond_10
    iget-object v4, v2, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v4, Lc/d/b/a/e/a/vq2;

    invoke-static {v4, v7}, Lc/d/b/a/e/a/vq2;->z(Lc/d/b/a/e/a/vq2;I)V

    .line 76
    invoke-virtual {v2}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object v2

    check-cast v2, Lc/d/b/a/e/a/vq2;

    iget-object v4, v1, Lc/d/b/a/e/a/mu0;->a:Lc/d/b/a/e/a/yn2;

    new-instance v5, Lc/d/b/a/e/a/ku0;

    invoke-direct {v5, v2}, Lc/d/b/a/e/a/ku0;-><init>(Lc/d/b/a/e/a/vq2;)V

    invoke-virtual {v4, v5}, Lc/d/b/a/e/a/yn2;->b(Lc/d/b/a/e/a/xn2;)V

    iget-object v1, v1, Lc/d/b/a/e/a/mu0;->a:Lc/d/b/a/e/a/yn2;

    sget-object v2, Lc/d/b/a/e/a/zn2;->W:Lc/d/b/a/e/a/zn2;

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/yn2;->a(Lc/d/b/a/e/a/zn2;)V

    :cond_11
    const-string v1, "offline_signal_contents"

    const/4 v2, 0x0

    invoke-virtual {v3, v1, v2, v2}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    new-instance v1, Landroid/content/ContentValues;

    invoke-direct {v1}, Landroid/content/ContentValues;-><init>()V

    const/4 v2, 0x0

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const-string v4, "value"

    invoke-virtual {v1, v4, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    const-string v5, "failed_requests"

    filled-new-array {v5}, [Ljava/lang/String;

    move-result-object v5

    const-string v6, "offline_signal_statistics"

    const-string v7, "statistic_name = ?"

    invoke-virtual {v3, v6, v1, v7, v5}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    new-instance v1, Landroid/content/ContentValues;

    invoke-direct {v1}, Landroid/content/ContentValues;-><init>()V

    invoke-virtual {v1, v4, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    const-string v2, "total_requests"

    filled-new-array {v2}, [Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v6, v1, v7, v2}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    :goto_8
    const/4 v1, 0x0

    return-object v1
.end method
