.class public final Lc/d/b/a/e/a/am;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation runtime Ljavax/annotation/ParametersAreNonnullByDefault;
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Lc/d/b/a/a/v/b/y0;

.field public final c:Lc/d/b/a/e/a/em;

.field public d:Z

.field public e:Landroid/content/Context;

.field public f:Lc/d/b/a/e/a/tm;

.field public g:Lc/d/b/a/e/a/z2;

.field public h:Ljava/lang/Boolean;

.field public final i:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final j:Lc/d/b/a/e/a/zl;

.field public final k:Ljava/lang/Object;

.field public l:Lc/d/b/a/e/a/ct1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/ct1<",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/am;->a:Ljava/lang/Object;

    new-instance v0, Lc/d/b/a/a/v/b/y0;

    invoke-direct {v0}, Lc/d/b/a/a/v/b/y0;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/am;->b:Lc/d/b/a/a/v/b/y0;

    new-instance v1, Lc/d/b/a/e/a/em;

    .line 1
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->c:Ljava/lang/String;

    .line 2
    invoke-direct {v1, v2, v0}, Lc/d/b/a/e/a/em;-><init>(Ljava/lang/String;Lc/d/b/a/a/v/b/v0;)V

    iput-object v1, p0, Lc/d/b/a/e/a/am;->c:Lc/d/b/a/e/a/em;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/am;->d:Z

    const/4 v1, 0x0

    iput-object v1, p0, Lc/d/b/a/e/a/am;->g:Lc/d/b/a/e/a/z2;

    iput-object v1, p0, Lc/d/b/a/e/a/am;->h:Ljava/lang/Boolean;

    new-instance v2, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v2, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    iput-object v2, p0, Lc/d/b/a/e/a/am;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    new-instance v0, Lc/d/b/a/e/a/zl;

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/zl;-><init>(Lc/d/b/a/e/a/yl;)V

    iput-object v0, p0, Lc/d/b/a/e/a/am;->j:Lc/d/b/a/e/a/zl;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/am;->k:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a()Lc/d/b/a/e/a/z2;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/am;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/am;->g:Lc/d/b/a/e/a/z2;

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final b(Landroid/content/Context;Lc/d/b/a/e/a/tm;)V
    .locals 3
    .annotation build Landroid/annotation/TargetApi;
        value = 0x17
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/am;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, p0, Lc/d/b/a/e/a/am;->d:Z

    if-nez v1, :cond_2

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    iput-object v1, p0, Lc/d/b/a/e/a/am;->e:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/am;->f:Lc/d/b/a/e/a/tm;

    .line 1
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->f:Lc/d/b/a/e/a/bm2;

    .line 2
    iget-object v2, p0, Lc/d/b/a/e/a/am;->c:Lc/d/b/a/e/a/em;

    invoke-virtual {v1, v2}, Lc/d/b/a/e/a/bm2;->b(Lc/d/b/a/e/a/am2;)V

    iget-object v1, p0, Lc/d/b/a/e/a/am;->b:Lc/d/b/a/a/v/b/y0;

    iget-object v2, p0, Lc/d/b/a/e/a/am;->e:Landroid/content/Context;

    invoke-virtual {v1, v2}, Lc/d/b/a/a/v/b/y0;->c(Landroid/content/Context;)V

    iget-object v1, p0, Lc/d/b/a/e/a/am;->e:Landroid/content/Context;

    iget-object v2, p0, Lc/d/b/a/e/a/am;->f:Lc/d/b/a/e/a/tm;

    invoke-static {v1, v2}, Lc/d/b/a/e/a/ih;->c(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/kh;

    sget-object v1, Lc/d/b/a/e/a/b4;->c:Lc/d/b/a/e/a/v3;

    invoke-virtual {v1}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_0

    const-string v1, "CsiReporterFactory: CSI is not enabled. No CSI reporter created."

    invoke-static {v1}, Lb/v/c;->w0(Ljava/lang/String;)V

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    new-instance v1, Lc/d/b/a/e/a/z2;

    invoke-direct {v1}, Lc/d/b/a/e/a/z2;-><init>()V

    :goto_0
    iput-object v1, p0, Lc/d/b/a/e/a/am;->g:Lc/d/b/a/e/a/z2;

    if-eqz v1, :cond_1

    new-instance v1, Lc/d/b/a/e/a/yl;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/yl;-><init>(Lc/d/b/a/e/a/am;)V

    invoke-virtual {v1}, Lc/d/b/a/a/v/b/z;->b()Lc/d/b/a/e/a/ct1;

    move-result-object v1

    const-string v2, "AppState.registerCsiReporter"

    invoke-static {v1, v2}, Lb/v/c;->v0(Lc/d/b/a/e/a/ct1;Ljava/lang/String;)V

    :cond_1
    const/4 v1, 0x1

    iput-boolean v1, p0, Lc/d/b/a/e/a/am;->d:Z

    invoke-virtual {p0}, Lc/d/b/a/e/a/am;->f()Lc/d/b/a/e/a/ct1;

    :cond_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 4
    iget-object p2, p2, Lc/d/b/a/e/a/tm;->b:Ljava/lang/String;

    invoke-virtual {v0, p1, p2}, Lc/d/b/a/a/v/b/g1;->B(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final c()Landroid/content/res/Resources;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/am;->f:Lc/d/b/a/e/a/tm;

    iget-boolean v0, v0, Lc/d/b/a/e/a/tm;->e:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/am;->e:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/am;->e:Landroid/content/Context;
    :try_end_0
    .catch Lc/d/b/a/e/a/rm; {:try_start_0 .. :try_end_0} :catch_1

    .line 1
    :try_start_1
    sget-object v2, Lcom/google/android/gms/dynamite/DynamiteModule;->b:Lcom/google/android/gms/dynamite/DynamiteModule$b;

    const-string v3, "com.google.android.gms.ads.dynamite"

    invoke-static {v1, v2, v3}, Lcom/google/android/gms/dynamite/DynamiteModule;->d(Landroid/content/Context;Lcom/google/android/gms/dynamite/DynamiteModule$b;Ljava/lang/String;)Lcom/google/android/gms/dynamite/DynamiteModule;

    move-result-object v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 2
    :try_start_2
    iget-object v1, v1, Lcom/google/android/gms/dynamite/DynamiteModule;->a:Landroid/content/Context;

    .line 3
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    return-object v0

    :catch_0
    move-exception v1

    .line 4
    new-instance v2, Lc/d/b/a/e/a/rm;

    invoke-direct {v2, v1}, Lc/d/b/a/e/a/rm;-><init>(Ljava/lang/Throwable;)V

    throw v2
    :try_end_2
    .catch Lc/d/b/a/e/a/rm; {:try_start_2 .. :try_end_2} :catch_1

    :catch_1
    move-exception v1

    const-string v2, "Cannot load resource from dynamite apk or local jar"

    .line 5
    invoke-static {v2, v1}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v0
.end method

.method public final d(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/am;->e:Landroid/content/Context;

    iget-object v1, p0, Lc/d/b/a/e/a/am;->f:Lc/d/b/a/e/a/tm;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/ih;->c(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/kh;

    move-result-object v0

    sget-object v1, Lc/d/b/a/e/a/n4;->g:Lc/d/b/a/e/a/v3;

    invoke-virtual {v1}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Double;

    invoke-virtual {v1}, Ljava/lang/Double;->floatValue()F

    move-result v1

    invoke-interface {v0, p1, p2, v1}, Lc/d/b/a/e/a/kh;->b(Ljava/lang/Throwable;Ljava/lang/String;F)V

    return-void
.end method

.method public final e()Lc/d/b/a/a/v/b/v0;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/am;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/am;->b:Lc/d/b/a/a/v/b/y0;

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public final f()Lc/d/b/a/e/a/ct1;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ct1<",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/am;->e:Landroid/content/Context;

    if-eqz v0, :cond_2

    sget-object v0, Lc/d/b/a/e/a/w2;->u1:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/am;->k:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/d/b/a/e/a/am;->l:Lc/d/b/a/e/a/ct1;

    if-eqz v1, :cond_1

    monitor-exit v0

    return-object v1

    :cond_1
    sget-object v1, Lc/d/b/a/e/a/zm;->a:Lc/d/b/a/e/a/dt1;

    new-instance v2, Lc/d/b/a/e/a/xl;

    invoke-direct {v2, p0}, Lc/d/b/a/e/a/xl;-><init>(Lc/d/b/a/e/a/am;)V

    invoke-interface {v1, v2}, Lc/d/b/a/e/a/dt1;->d(Ljava/util/concurrent/Callable;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    iput-object v1, p0, Lc/d/b/a/e/a/am;->l:Lc/d/b/a/e/a/ct1;

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    :cond_2
    :goto_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-static {v0}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0
.end method
