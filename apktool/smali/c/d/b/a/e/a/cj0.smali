.class public final Lc/d/b/a/e/a/cj0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lc/d/b/a/e/a/ej0;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/a/v/c;

.field public final b:Lc/d/b/a/e/a/ur;

.field public final c:Landroid/content/Context;

.field public final d:Lc/d/b/a/e/a/xm0;

.field public final e:Lc/d/b/a/e/a/mk1;

.field public final f:Lc/d/b/a/e/a/uu0;

.field public final g:Ljava/util/concurrent/Executor;

.field public final h:Lc/d/b/a/e/a/ga2;

.field public final i:Lc/d/b/a/e/a/tm;

.field public final j:Lc/d/b/a/e/a/el1;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/concurrent/Executor;Lc/d/b/a/e/a/ga2;Lc/d/b/a/e/a/tm;Lc/d/b/a/a/v/c;Lc/d/b/a/e/a/ur;Lc/d/b/a/e/a/uu0;Lc/d/b/a/e/a/el1;Lc/d/b/a/e/a/xm0;Lc/d/b/a/e/a/mk1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/cj0;->c:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/cj0;->g:Ljava/util/concurrent/Executor;

    iput-object p3, p0, Lc/d/b/a/e/a/cj0;->h:Lc/d/b/a/e/a/ga2;

    iput-object p4, p0, Lc/d/b/a/e/a/cj0;->i:Lc/d/b/a/e/a/tm;

    iput-object p5, p0, Lc/d/b/a/e/a/cj0;->a:Lc/d/b/a/a/v/c;

    iput-object p6, p0, Lc/d/b/a/e/a/cj0;->b:Lc/d/b/a/e/a/ur;

    iput-object p7, p0, Lc/d/b/a/e/a/cj0;->f:Lc/d/b/a/e/a/uu0;

    iput-object p8, p0, Lc/d/b/a/e/a/cj0;->j:Lc/d/b/a/e/a/el1;

    iput-object p9, p0, Lc/d/b/a/e/a/cj0;->d:Lc/d/b/a/e/a/xm0;

    iput-object p10, p0, Lc/d/b/a/e/a/cj0;->e:Lc/d/b/a/e/a/mk1;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 9

    new-instance v0, Lc/d/b/a/e/a/ej0;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/ej0;-><init>(Lc/d/b/a/e/a/cj0;)V

    .line 1
    monitor-enter v0

    :try_start_0
    iget-object v2, v0, Lc/d/b/a/e/a/ej0;->c:Landroid/content/Context;

    iget-object v4, v0, Lc/d/b/a/e/a/ej0;->h:Lc/d/b/a/e/a/tm;

    sget-object v1, Lc/d/b/a/e/a/w2;->J1:Lc/d/b/a/e/a/o2;

    .line 2
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v3, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 3
    invoke-virtual {v3, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    move-object v6, v1

    check-cast v6, Ljava/lang/String;

    iget-object v3, v0, Lc/d/b/a/e/a/ej0;->g:Lc/d/b/a/e/a/ga2;

    iget-object v5, v0, Lc/d/b/a/e/a/ej0;->b:Lc/d/b/a/a/v/c;

    const/4 v1, 0x0

    .line 4
    invoke-static {v1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v7

    new-instance v8, Lc/d/b/a/e/a/qr;

    move-object v1, v8

    invoke-direct/range {v1 .. v6}, Lc/d/b/a/e/a/qr;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/ga2;Lc/d/b/a/e/a/tm;Lc/d/b/a/a/v/c;Ljava/lang/String;)V

    sget-object v1, Lc/d/b/a/e/a/zm;->e:Lc/d/b/a/e/a/dt1;

    invoke-static {v7, v8, v1}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    .line 5
    new-instance v2, Lc/d/b/a/e/a/ri0;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/ri0;-><init>(Lc/d/b/a/e/a/ej0;)V

    iget-object v3, v0, Lc/d/b/a/e/a/ej0;->f:Ljava/util/concurrent/Executor;

    invoke-static {v1, v2, v3}, Lc/d/b/a/e/a/hu0;->t(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/tp1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    iput-object v1, v0, Lc/d/b/a/e/a/ej0;->l:Lc/d/b/a/e/a/ct1;

    const-string v2, "NativeJavascriptExecutor.initializeEngine"

    invoke-static {v1, v2}, Lb/v/c;->v0(Lc/d/b/a/e/a/ct1;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object v0

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method
