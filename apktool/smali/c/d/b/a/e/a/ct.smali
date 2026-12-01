.class public abstract Lc/d/b/a/e/a/ct;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/hw;


# static fields
.field public static a:Lc/d/b/a/e/a/ct;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "AppComponent.class"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static c(Landroid/content/Context;Lc/d/b/a/e/a/xc;I)Lc/d/b/a/e/a/ct;
    .locals 1

    invoke-static {p0, p2}, Lc/d/b/a/e/a/ct;->d(Landroid/content/Context;I)Lc/d/b/a/e/a/ct;

    move-result-object p0

    invoke-virtual {p0}, Lc/d/b/a/e/a/ct;->j()Lc/d/b/a/e/a/uk0;

    move-result-object p2

    .line 1
    iget-object p2, p2, Lc/d/b/a/e/a/uk0;->b:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v0, 0x0

    invoke-virtual {p2, v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    return-object p0
.end method

.method public static d(Landroid/content/Context;I)Lc/d/b/a/e/a/ct;
    .locals 14
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    const-class v0, Lc/d/b/a/e/a/ct;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lc/d/b/a/e/a/ct;->a:Lc/d/b/a/e/a/ct;

    if-eqz v1, :cond_0

    monitor-exit v0

    return-object v1

    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    new-instance v7, Lc/d/b/a/e/a/tm;

    const v2, 0xc8a7ad0

    const/4 v4, 0x1

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v1, v7

    move v3, p1

    .line 1
    invoke-direct/range {v1 .. v6}, Lc/d/b/a/e/a/tm;-><init>(IIZZZ)V

    .line 2
    new-instance p1, Lc/d/b/a/e/a/yt;

    invoke-direct {p1}, Lc/d/b/a/e/a/yt;-><init>()V

    .line 3
    monitor-enter v0

    :try_start_1
    sget-object v1, Lc/d/b/a/e/a/ct;->a:Lc/d/b/a/e/a/ct;

    if-nez v1, :cond_9

    new-instance v1, Lc/d/b/a/e/a/dt;

    invoke-direct {v1}, Lc/d/b/a/e/a/dt;-><init>()V

    .line 4
    iput-object v7, v1, Lc/d/b/a/e/a/dt;->a:Lc/d/b/a/e/a/tm;

    .line 5
    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v2, v1, Lc/d/b/a/e/a/dt;->c:Ljava/lang/ref/WeakReference;

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    goto :goto_0

    :cond_1
    move-object v2, p0

    :goto_0
    iput-object v2, v1, Lc/d/b/a/e/a/dt;->b:Landroid/content/Context;

    .line 6
    new-instance v9, Lc/d/b/a/e/a/et;

    invoke-direct {v9, v1}, Lc/d/b/a/e/a/et;-><init>(Lc/d/b/a/e/a/dt;)V

    new-instance v10, Lc/d/b/a/e/a/iv;

    invoke-direct {v10, p1}, Lc/d/b/a/e/a/iv;-><init>(Lc/d/b/a/e/a/yt;)V

    .line 7
    const-class p1, Lc/d/b/a/e/a/et;

    invoke-static {v9, p1}, Lc/d/b/a/e/a/wh1;->T0(Ljava/lang/Object;Ljava/lang/Class;)V

    const-class p1, Lc/d/b/a/e/a/iv;

    invoke-static {v10, p1}, Lc/d/b/a/e/a/wh1;->T0(Ljava/lang/Object;Ljava/lang/Class;)V

    new-instance v11, Lc/d/b/a/e/a/fk1;

    invoke-direct {v11}, Lc/d/b/a/e/a/fk1;-><init>()V

    new-instance v12, Lc/d/b/a/e/a/rv;

    invoke-direct {v12}, Lc/d/b/a/e/a/rv;-><init>()V

    new-instance v13, Lc/d/b/a/e/a/ch1;

    invoke-direct {v13}, Lc/d/b/a/e/a/ch1;-><init>()V

    new-instance p1, Lc/d/b/a/e/a/hv;

    move-object v8, p1

    invoke-direct/range {v8 .. v13}, Lc/d/b/a/e/a/hv;-><init>(Lc/d/b/a/e/a/et;Lc/d/b/a/e/a/iv;Lc/d/b/a/e/a/fk1;Lc/d/b/a/e/a/rv;Lc/d/b/a/e/a/ch1;)V

    .line 8
    sput-object p1, Lc/d/b/a/e/a/ct;->a:Lc/d/b/a/e/a/ct;

    invoke-static {p0}, Lc/d/b/a/e/a/w2;->a(Landroid/content/Context;)V

    .line 9
    sget-object p1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, p1, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 10
    invoke-virtual {v1, p0, v7}, Lc/d/b/a/e/a/am;->b(Landroid/content/Context;Lc/d/b/a/e/a/tm;)V

    .line 11
    iget-object v1, p1, Lc/d/b/a/a/v/u;->i:Lc/d/b/a/e/a/fn2;

    .line 12
    invoke-virtual {v1, p0}, Lc/d/b/a/e/a/fn2;->a(Landroid/content/Context;)V

    .line 13
    iget-object v1, p1, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 14
    iget-boolean v2, v1, Lc/d/b/a/a/v/b/g1;->f:Z

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    goto :goto_1

    :cond_2
    new-instance v2, Landroid/content/IntentFilter;

    invoke-direct {v2}, Landroid/content/IntentFilter;-><init>()V

    const-string v4, "android.intent.action.USER_PRESENT"

    invoke-virtual {v2, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    const-string v4, "android.intent.action.SCREEN_OFF"

    invoke-virtual {v2, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v4

    new-instance v5, Lc/d/b/a/a/v/b/f1;

    invoke-direct {v5, v1}, Lc/d/b/a/a/v/b/f1;-><init>(Lc/d/b/a/a/v/b/g1;)V

    invoke-virtual {v4, v5, v2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    iput-boolean v3, v1, Lc/d/b/a/a/v/b/g1;->f:Z

    .line 15
    :goto_1
    iget-object v1, p1, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 16
    iget-boolean v2, v1, Lc/d/b/a/a/v/b/g1;->g:Z

    if-eqz v2, :cond_3

    goto :goto_2

    :cond_3
    new-instance v2, Landroid/content/IntentFilter;

    invoke-direct {v2}, Landroid/content/IntentFilter;-><init>()V

    const-string v4, "com.google.android.ads.intent.DEBUG_LOGGING_ENABLEMENT_CHANGED"

    invoke-virtual {v2, v4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v4

    new-instance v5, Lc/d/b/a/a/v/b/e1;

    invoke-direct {v5}, Lc/d/b/a/a/v/b/e1;-><init>()V

    invoke-virtual {v4, v5, v2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    iput-boolean v3, v1, Lc/d/b/a/a/v/b/g1;->g:Z

    .line 17
    :goto_2
    iget-object v1, p1, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 18
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Lb/v/c;->F()Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_3

    :cond_4
    sget-object v1, Lc/d/b/a/e/a/w2;->S4:Lc/d/b/a/e/a/o2;

    .line 19
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 20
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_5

    goto :goto_3

    :cond_5
    const-string v1, "connectivity"

    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/net/ConnectivityManager;

    new-instance v2, Lc/d/b/a/a/v/b/d1;

    invoke-direct {v2}, Lc/d/b/a/a/v/b/d1;-><init>()V

    invoke-virtual {v1, v2}, Landroid/net/ConnectivityManager;->registerDefaultNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V

    .line 21
    :goto_3
    invoke-static {p0}, Lb/v/c;->t0(Landroid/content/Context;)V

    .line 22
    iget-object v1, p1, Lc/d/b/a/a/v/u;->f:Lc/d/b/a/e/a/bm2;

    .line 23
    invoke-virtual {v1, p0}, Lc/d/b/a/e/a/bm2;->a(Landroid/content/Context;)V

    invoke-static {}, Lb/v/c;->F()Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual {p0}, Landroid/content/Context;->databaseList()[Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    const-string v2, "AdMobOfflineBufferedPings.db"

    invoke-interface {v1, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    const-string v1, "notification"

    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/NotificationManager;

    const-string v2, "offline_notification_channel"

    invoke-virtual {v1, v2}, Landroid/app/NotificationManager;->deleteNotificationChannel(Ljava/lang/String;)V

    .line 24
    :cond_7
    :goto_4
    iget-object v1, p1, Lc/d/b/a/a/v/u;->y:Lc/d/b/a/a/v/b/q0;

    .line 25
    invoke-virtual {v1, p0}, Lc/d/b/a/a/v/b/q0;->a(Landroid/content/Context;)V

    invoke-static {p0}, Lc/d/b/a/e/a/fk;->b(Landroid/content/Context;)Lc/d/b/a/e/a/fk;

    sget-object v1, Lc/d/b/a/e/a/w2;->I3:Lc/d/b/a/e/a/o2;

    .line 26
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 27
    invoke-virtual {v3, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_9

    sget-object v1, Lc/d/b/a/e/a/w2;->l0:Lc/d/b/a/e/a/o2;

    .line 28
    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 29
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_9

    new-instance v8, Lc/d/b/a/e/a/mu0;

    new-instance v4, Lc/d/b/a/e/a/yn2;

    new-instance v1, Lc/d/b/a/e/a/co2;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/co2;-><init>(Landroid/content/Context;)V

    invoke-direct {v4, v1}, Lc/d/b/a/e/a/yn2;-><init>(Lc/d/b/a/e/a/co2;)V

    new-instance v5, Lc/d/b/a/e/a/ut0;

    new-instance v1, Lc/d/b/a/e/a/qt0;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/qt0;-><init>(Landroid/content/Context;)V

    sget-object v2, Lc/d/b/a/e/a/ct;->a:Lc/d/b/a/e/a/ct;

    invoke-virtual {v2}, Lc/d/b/a/e/a/ct;->h()Lc/d/b/a/e/a/dt1;

    move-result-object v2

    invoke-direct {v5, v1, v2}, Lc/d/b/a/e/a/ut0;-><init>(Lc/d/b/a/e/a/qt0;Lc/d/b/a/e/a/dt1;)V

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v6

    sget-object v1, Lc/d/b/a/e/a/ct;->a:Lc/d/b/a/e/a/ct;

    invoke-virtual {v1}, Lc/d/b/a/e/a/ct;->e()Lc/d/b/a/e/a/mk1;

    move-result-object v9

    move-object v1, v8

    move-object v2, p0

    move-object v3, v7

    move-object v7, v9

    invoke-direct/range {v1 .. v7}, Lc/d/b/a/e/a/mu0;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/tm;Lc/d/b/a/e/a/yn2;Lc/d/b/a/e/a/ut0;Ljava/lang/String;Lc/d/b/a/e/a/mk1;)V

    .line 30
    iget-object p0, p1, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 31
    invoke-virtual {p0}, Lc/d/b/a/e/a/am;->e()Lc/d/b/a/a/v/b/v0;

    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    check-cast p0, Lc/d/b/a/a/v/b/y0;

    :try_start_2
    invoke-virtual {p0}, Lc/d/b/a/a/v/b/y0;->C()Z

    move-result p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 32
    :try_start_3
    iget-object p1, v8, Lc/d/b/a/e/a/mu0;->c:Lc/d/b/a/e/a/ut0;

    new-instance v1, Lc/d/b/a/e/a/iu0;

    invoke-direct {v1, v8, p0}, Lc/d/b/a/e/a/iu0;-><init>(Lc/d/b/a/e/a/mu0;Z)V

    invoke-virtual {p1, v1}, Lc/d/b/a/e/a/ut0;->a(Lc/d/b/a/e/a/gj1;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_6

    :catch_0
    move-exception p0

    :try_start_4
    invoke-virtual {p0}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    const-string p1, "Error in offline signals database startup: "

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    if-eqz v1, :cond_8

    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    goto :goto_5

    :cond_8
    new-instance p0, Ljava/lang/String;

    invoke-direct {p0, p1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_5
    invoke-static {p0}, Lb/v/c;->n1(Ljava/lang/String;)V

    .line 33
    :cond_9
    :goto_6
    sget-object p0, Lc/d/b/a/e/a/ct;->a:Lc/d/b/a/e/a/ct;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    monitor-exit v0

    return-object p0

    :catchall_0
    move-exception p0

    monitor-exit v0

    throw p0

    :catchall_1
    move-exception p0

    .line 34
    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    throw p0
.end method


# virtual methods
.method public abstract a(Lc/d/b/a/e/a/na1;)Lc/d/b/a/e/a/eu;
.end method

.method public abstract b()Lc/d/b/a/e/a/ru;
.end method

.method public abstract e()Lc/d/b/a/e/a/mk1;
.end method

.method public abstract f()Ljava/util/concurrent/Executor;
.end method

.method public abstract g()Ljava/util/concurrent/ScheduledExecutorService;
.end method

.method public abstract h()Lc/d/b/a/e/a/dt1;
.end method

.method public abstract i()Lc/d/b/a/e/a/e70;
.end method

.method public abstract j()Lc/d/b/a/e/a/uk0;
.end method

.method public abstract k()Lc/d/b/a/e/a/pv;
.end method

.method public abstract l()Lc/d/b/a/e/a/mu;
.end method

.method public abstract m()Lc/d/b/a/e/a/qu;
.end method

.method public abstract n()Lc/d/b/a/e/a/iu;
.end method

.method public abstract o()Lc/d/b/a/e/a/fu;
.end method

.method public abstract p()Lc/d/b/a/e/a/lu;
.end method

.method public abstract q()Lc/d/b/a/e/a/vu;
.end method

.method public abstract r()Lc/d/b/a/e/a/yu;
.end method

.method public abstract s()Lc/d/b/a/e/a/zt;
.end method

.method public abstract t()Lc/d/b/a/e/a/dv;
.end method

.method public abstract u()Lc/d/b/a/e/a/bv;
.end method

.method public abstract v()Lc/d/b/a/e/a/gv;
.end method

.method public abstract w()Lc/d/b/a/a/z/a/r;
.end method

.method public abstract x()Lc/d/b/a/e/a/dv0;
.end method

.method public abstract y()Lc/d/b/a/e/a/ah1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ah1<",
            "Lc/d/b/a/e/a/ej0;",
            ">;"
        }
    .end annotation
.end method

.method public abstract z()Lc/d/b/a/e/a/kp0;
.end method
