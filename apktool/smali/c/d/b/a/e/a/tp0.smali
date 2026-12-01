.class public final Lc/d/b/a/e/a/tp0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/u40;
.implements Lc/d/b/a/e/a/e60;
.implements Lc/d/b/a/a/v/a/r;
.implements Lc/d/b/a/e/a/ss;


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Lc/d/b/a/e/a/tm;

.field public d:Lc/d/b/a/e/a/kp0;

.field public e:Lc/d/b/a/e/a/ir;

.field public f:Z

.field public g:Z

.field public h:J

.field public i:Lc/d/b/a/e/a/p0;

.field public j:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/tm;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/tp0;->b:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/tp0;->c:Lc/d/b/a/e/a/tm;

    return-void
.end method


# virtual methods
.method public final Q(Lc/d/b/a/e/a/xr2;)V
    .locals 0

    invoke-virtual {p0}, Lc/d/b/a/e/a/tp0;->d()V

    return-void
.end method

.method public final R2()V
    .locals 0

    return-void
.end method

.method public final declared-synchronized a(Z)V
    .locals 3

    monitor-enter p0

    const/4 v0, 0x1

    if-eqz p1, :cond_0

    :try_start_0
    const-string p1, "Ad inspector loaded."

    invoke-static {p1}, Lb/v/c;->w0(Ljava/lang/String;)V

    iput-boolean v0, p0, Lc/d/b/a/e/a/tp0;->f:Z

    invoke-virtual {p0}, Lc/d/b/a/e/a/tp0;->d()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    const-string p1, "Ad inspector failed to load."

    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    iget-object p1, p0, Lc/d/b/a/e/a/tp0;->i:Lc/d/b/a/e/a/p0;

    if-eqz p1, :cond_1

    const/16 v1, 0x10

    const/4 v2, 0x0

    invoke-static {v1, v2, v2}, Lb/v/c;->d1(ILjava/lang/String;Lc/d/b/a/e/a/xr2;)Lc/d/b/a/e/a/xr2;

    move-result-object v1

    invoke-interface {p1, v1}, Lc/d/b/a/e/a/p0;->W(Lc/d/b/a/e/a/xr2;)V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :catch_0
    :cond_1
    :try_start_3
    iput-boolean v0, p0, Lc/d/b/a/e/a/tp0;->j:Z

    iget-object p1, p0, Lc/d/b/a/e/a/tp0;->e:Lc/d/b/a/e/a/ir;

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->destroy()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized b(Lc/d/b/a/e/a/p0;Lc/d/b/a/e/a/g8;)V
    .locals 22

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    monitor-enter p0

    :try_start_0
    invoke-virtual/range {p0 .. p1}, Lc/d/b/a/e/a/tp0;->c(Lc/d/b/a/e/a/p0;)Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_1

    const/4 v3, 0x0

    const/16 v4, 0x10

    .line 1
    :try_start_1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v5, v0, Lc/d/b/a/a/v/u;->d:Lc/d/b/a/e/a/ur;

    .line 2
    iget-object v6, v1, Lc/d/b/a/e/a/tp0;->b:Landroid/content/Context;

    iget-object v13, v1, Lc/d/b/a/e/a/tp0;->c:Lc/d/b/a/e/a/tm;

    invoke-static {}, Lc/d/b/a/e/a/ws;->b()Lc/d/b/a/e/a/ws;

    move-result-object v7

    const-string v8, ""

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    .line 3
    new-instance v17, Lc/d/b/a/e/a/yn2;

    invoke-direct/range {v17 .. v17}, Lc/d/b/a/e/a/yn2;-><init>()V

    const/16 v18, 0x0

    const/16 v19, 0x0

    .line 4
    invoke-static/range {v6 .. v19}, Lc/d/b/a/e/a/ur;->a(Landroid/content/Context;Lc/d/b/a/e/a/ws;Ljava/lang/String;ZZLc/d/b/a/e/a/ga2;Lc/d/b/a/e/a/r3;Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/j3;Lc/d/b/a/a/v/n;Lc/d/b/a/a/v/c;Lc/d/b/a/e/a/yn2;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/zf1;)Lc/d/b/a/e/a/ir;

    move-result-object v5

    iput-object v5, v1, Lc/d/b/a/e/a/tp0;->e:Lc/d/b/a/e/a/ir;
    :try_end_1
    .catch Lc/d/b/a/e/a/tr; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-interface {v5}, Lc/d/b/a/e/a/ir;->L0()Lc/d/b/a/e/a/us;

    move-result-object v5

    if-nez v5, :cond_0

    const-string v0, "Failed to obtain a web view for the ad inspector"

    invoke-static {v0}, Lb/v/c;->t1(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    const-string v0, "Failed to obtain a web view for the ad inspector"

    invoke-static {v4, v0, v3}, Lb/v/c;->d1(ILjava/lang/String;Lc/d/b/a/e/a/xr2;)Lc/d/b/a/e/a/xr2;

    move-result-object v0

    invoke-interface {v2, v0}, Lc/d/b/a/e/a/p0;->W(Lc/d/b/a/e/a/xr2;)V
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    monitor-exit p0

    return-void

    :catch_0
    monitor-exit p0

    return-void

    :cond_0
    :try_start_4
    iput-object v2, v1, Lc/d/b/a/e/a/tp0;->i:Lc/d/b/a/e/a/p0;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    move-object v6, v5

    check-cast v6, Lc/d/b/a/e/a/pr;

    move-object/from16 v21, p2

    :try_start_5
    invoke-virtual/range {v6 .. v21}, Lc/d/b/a/e/a/pr;->b(Lc/d/b/a/e/a/tr2;Lc/d/b/a/e/a/j7;Lc/d/b/a/a/v/a/r;Lc/d/b/a/e/a/l7;Lc/d/b/a/a/v/a/y;ZLc/d/b/a/e/a/i8;Lc/d/b/a/a/v/d;Lc/d/b/a/e/a/fk0;Lc/d/b/a/e/a/yj;Lc/d/b/a/e/a/uu0;Lc/d/b/a/e/a/el1;Lc/d/b/a/e/a/xm0;Lc/d/b/a/e/a/mk1;Lc/d/b/a/e/a/g8;)V

    check-cast v5, Lc/d/b/a/e/a/pr;

    .line 5
    iput-object v1, v5, Lc/d/b/a/e/a/pr;->h:Lc/d/b/a/e/a/ss;

    .line 6
    iget-object v2, v1, Lc/d/b/a/e/a/tp0;->e:Lc/d/b/a/e/a/ir;

    sget-object v3, Lc/d/b/a/e/a/w2;->h5:Lc/d/b/a/e/a/o2;

    .line 7
    sget-object v4, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v4, v4, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 8
    invoke-virtual {v4, v3}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2, v3}, Lc/d/b/a/e/a/ir;->loadUrl(Ljava/lang/String;)V

    iget-object v2, v1, Lc/d/b/a/e/a/tp0;->b:Landroid/content/Context;

    new-instance v3, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;

    iget-object v4, v1, Lc/d/b/a/e/a/tp0;->e:Lc/d/b/a/e/a/ir;

    iget-object v5, v1, Lc/d/b/a/e/a/tp0;->c:Lc/d/b/a/e/a/tm;

    invoke-direct {v3, v1, v4, v5}, Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;-><init>(Lc/d/b/a/a/v/a/r;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/tm;)V

    const/4 v4, 0x1

    invoke-static {v2, v3, v4}, Lc/d/b/a/a/v/a/p;->a(Landroid/content/Context;Lcom/google/android/gms/ads/internal/overlay/AdOverlayInfoParcel;Z)V

    .line 9
    iget-object v0, v0, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 10
    invoke-interface {v0}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v2

    iput-wide v2, v1, Lc/d/b/a/e/a/tp0;->h:J
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    monitor-exit p0

    return-void

    :catch_1
    move-exception v0

    :try_start_6
    const-string v5, "Failed to obtain a web view for the ad inspector"

    invoke-static {v5, v0}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :try_start_7
    const-string v0, "Failed to obtain a web view for the ad inspector"

    invoke-static {v4, v0, v3}, Lb/v/c;->d1(ILjava/lang/String;Lc/d/b/a/e/a/xr2;)Lc/d/b/a/e/a/xr2;

    move-result-object v0

    invoke-interface {v2, v0}, Lc/d/b/a/e/a/p0;->W(Lc/d/b/a/e/a/xr2;)V
    :try_end_7
    .catch Landroid/os/RemoteException; {:try_start_7 .. :try_end_7} :catch_2
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    monitor-exit p0

    return-void

    :catch_2
    monitor-exit p0

    return-void

    :cond_1
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized c(Lc/d/b/a/e/a/p0;)Z
    .locals 9

    monitor-enter p0

    :try_start_0
    sget-object v0, Lc/d/b/a/e/a/w2;->g5:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/16 v2, 0xf

    const/4 v3, 0x0

    const/4 v4, 0x0

    if-nez v0, :cond_0

    const-string v0, "Ad inspector had an internal error."

    invoke-static {v0}, Lb/v/c;->t1(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-static {v2, v4, v4}, Lb/v/c;->d1(ILjava/lang/String;Lc/d/b/a/e/a/xr2;)Lc/d/b/a/e/a/xr2;

    move-result-object v0

    invoke-interface {p1, v0}, Lc/d/b/a/e/a/p0;->W(Lc/d/b/a/e/a/xr2;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catch_0
    monitor-exit p0

    return v3

    :cond_0
    :try_start_2
    iget-object v0, p0, Lc/d/b/a/e/a/tp0;->d:Lc/d/b/a/e/a/kp0;

    if-nez v0, :cond_1

    const-string v0, "Ad inspector had an internal error."

    invoke-static {v0}, Lb/v/c;->t1(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-static {v2, v4, v4}, Lb/v/c;->d1(ILjava/lang/String;Lc/d/b/a/e/a/xr2;)Lc/d/b/a/e/a/xr2;

    move-result-object v0

    invoke-interface {p1, v0}, Lc/d/b/a/e/a/p0;->W(Lc/d/b/a/e/a/xr2;)V
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :catch_1
    monitor-exit p0

    return v3

    :cond_1
    :try_start_4
    iget-boolean v0, p0, Lc/d/b/a/e/a/tp0;->f:Z

    if-nez v0, :cond_3

    iget-boolean v0, p0, Lc/d/b/a/e/a/tp0;->g:Z

    if-nez v0, :cond_3

    .line 3
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 4
    invoke-interface {v0}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v5

    iget-wide v7, p0, Lc/d/b/a/e/a/tp0;->h:J

    sget-object v0, Lc/d/b/a/e/a/w2;->j5:Lc/d/b/a/e/a/o2;

    .line 5
    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    int-to-long v0, v0

    add-long/2addr v7, v0

    cmp-long v0, v5, v7

    if-gez v0, :cond_2

    goto :goto_0

    :cond_2
    const/4 p1, 0x1

    monitor-exit p0

    return p1

    :cond_3
    :goto_0
    :try_start_5
    const-string v0, "Ad inspector cannot be opened because it is already open."

    invoke-static {v0}, Lb/v/c;->t1(Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    const/16 v0, 0x12

    :try_start_6
    invoke-static {v0, v4, v4}, Lb/v/c;->d1(ILjava/lang/String;Lc/d/b/a/e/a/xr2;)Lc/d/b/a/e/a/xr2;

    move-result-object v0

    invoke-interface {p1, v0}, Lc/d/b/a/e/a/p0;->W(Lc/d/b/a/e/a/xr2;)V
    :try_end_6
    .catch Landroid/os/RemoteException; {:try_start_6 .. :try_end_6} :catch_2
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :catch_2
    monitor-exit p0

    return v3

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized d()V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/tp0;->f:Z

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lc/d/b/a/e/a/tp0;->g:Z

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object v0, Lc/d/b/a/e/a/zm;->e:Lc/d/b/a/e/a/dt1;

    new-instance v1, Lc/d/b/a/e/a/sp0;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/sp0;-><init>(Lc/d/b/a/e/a/tp0;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_1
    :goto_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized f3(I)V
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-object p1, p0, Lc/d/b/a/e/a/tp0;->e:Lc/d/b/a/e/a/ir;

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->destroy()V

    iget-boolean p1, p0, Lc/d/b/a/e/a/tp0;->j:Z

    const/4 v0, 0x0

    if-nez p1, :cond_0

    const-string p1, "Inspector closed."

    invoke-static {p1}, Lb/v/c;->w0(Ljava/lang/String;)V

    iget-object p1, p0, Lc/d/b/a/e/a/tp0;->i:Lc/d/b/a/e/a/p0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p1, :cond_0

    :try_start_1
    invoke-interface {p1, v0}, Lc/d/b/a/e/a/p0;->W(Lc/d/b/a/e/a/xr2;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catch_0
    :cond_0
    const/4 p1, 0x0

    :try_start_2
    iput-boolean p1, p0, Lc/d/b/a/e/a/tp0;->g:Z

    iput-boolean p1, p0, Lc/d/b/a/e/a/tp0;->f:Z

    const-wide/16 v1, 0x0

    iput-wide v1, p0, Lc/d/b/a/e/a/tp0;->h:J

    iput-boolean p1, p0, Lc/d/b/a/e/a/tp0;->j:Z

    iput-object v0, p0, Lc/d/b/a/e/a/tp0;->i:Lc/d/b/a/e/a/p0;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized h0()V
    .locals 1

    monitor-enter p0

    const/4 v0, 0x1

    :try_start_0
    iput-boolean v0, p0, Lc/d/b/a/e/a/tp0;->g:Z

    invoke-virtual {p0}, Lc/d/b/a/e/a/tp0;->d()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final m()V
    .locals 0

    invoke-virtual {p0}, Lc/d/b/a/e/a/tp0;->d()V

    return-void
.end method

.method public final n3()V
    .locals 0

    return-void
.end method

.method public final p2()V
    .locals 0

    return-void
.end method
