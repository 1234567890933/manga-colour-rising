.class public final Lc/d/b/a/e/a/wt0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/e60;
.implements Lc/d/b/a/e/a/u40;


# static fields
.field public static final d:Ljava/lang/Object;

.field public static e:I


# instance fields
.field public final b:Lc/d/b/a/a/v/b/v0;

.field public final c:Lc/d/b/a/e/a/fu0;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/wt0;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/e/a/fu0;Lc/d/b/a/a/v/b/v0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/wt0;->c:Lc/d/b/a/e/a/fu0;

    iput-object p2, p0, Lc/d/b/a/e/a/wt0;->b:Lc/d/b/a/a/v/b/v0;

    return-void
.end method


# virtual methods
.method public final Q(Lc/d/b/a/e/a/xr2;)V
    .locals 0

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/wt0;->a(Z)V

    return-void
.end method

.method public final a(Z)V
    .locals 4

    sget-object v0, Lc/d/b/a/e/a/w2;->I3:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/wt0;->b:Lc/d/b/a/a/v/b/v0;

    invoke-interface {v0}, Lc/d/b/a/a/v/b/v0;->C()Z

    move-result v0

    if-nez v0, :cond_2

    sget-object v0, Lc/d/b/a/e/a/wt0;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget v2, Lc/d/b/a/e/a/wt0;->e:I

    sget-object v3, Lc/d/b/a/e/a/w2;->J3:Lc/d/b/a/e/a/o2;

    .line 3
    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v1, v3}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-lt v2, v1, :cond_1

    return-void

    :cond_1
    iget-object v1, p0, Lc/d/b/a/e/a/wt0;->c:Lc/d/b/a/e/a/fu0;

    .line 5
    iget-object v2, v1, Lc/d/b/a/e/a/fu0;->b:Lc/d/b/a/e/a/y30;

    invoke-virtual {v2}, Lc/d/b/a/e/a/y30;->a()Lc/d/b/a/e/a/ct1;

    move-result-object v2

    new-instance v3, Lc/d/b/a/e/a/eu0;

    invoke-direct {v3, v1, p1}, Lc/d/b/a/e/a/eu0;-><init>(Lc/d/b/a/e/a/fu0;Z)V

    sget-object p1, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    .line 6
    new-instance v1, Lc/d/b/a/e/a/vs1;

    invoke-direct {v1, v2, v3}, Lc/d/b/a/e/a/vs1;-><init>(Ljava/util/concurrent/Future;Lc/d/b/a/e/a/us1;)V

    check-cast v2, Lc/d/b/a/e/a/ij1;

    invoke-virtual {v2, v1, p1}, Lc/d/b/a/e/a/ij1;->d(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 7
    monitor-enter v0

    :try_start_1
    sget p1, Lc/d/b/a/e/a/wt0;->e:I

    add-int/lit8 p1, p1, 0x1

    sput p1, Lc/d/b/a/e/a/wt0;->e:I

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    :catchall_1
    move-exception p1

    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw p1

    :cond_2
    return-void
.end method

.method public final m()V
    .locals 1

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lc/d/b/a/e/a/wt0;->a(Z)V

    return-void
.end method
