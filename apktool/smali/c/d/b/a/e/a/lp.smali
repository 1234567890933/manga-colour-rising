.class public final synthetic Lc/d/b/a/e/a/lp;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final a:Lc/d/b/a/e/a/mp;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/mp;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/lp;->a:Lc/d/b/a/e/a/mp;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 8

    iget-object v0, p0, Lc/d/b/a/e/a/lp;->a:Lc/d/b/a/e/a/mp;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->i:Lc/d/b/a/e/a/fn2;

    .line 3
    iget-object v0, v0, Lc/d/b/a/e/a/mp;->k:Lc/d/b/a/e/a/jn2;

    .line 4
    iget-object v2, v1, Lc/d/b/a/e/a/fn2;->b:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iget-object v3, v1, Lc/d/b/a/e/a/fn2;->e:Lc/d/b/a/e/a/ln2;

    const-wide/16 v4, -0x2

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    iget-object v3, v1, Lc/d/b/a/e/a/fn2;->c:Lc/d/b/a/e/a/in2;

    invoke-virtual {v3}, Lc/d/b/a/e/a/in2;->p()Z

    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v3, :cond_1

    :try_start_1
    iget-object v1, v1, Lc/d/b/a/e/a/fn2;->e:Lc/d/b/a/e/a/ln2;

    .line 5
    invoke-virtual {v1}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v3

    invoke-static {v3, v0}, Lc/d/b/a/e/a/vc2;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    const/4 v0, 0x3

    invoke-virtual {v1, v0, v3}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Parcel;->readLong()J

    move-result-wide v6

    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 6
    :try_start_2
    monitor-exit v2

    move-wide v4, v6

    goto :goto_1

    :catch_0
    move-exception v0

    const-string v1, "Unable to call into cache service."

    invoke-static {v1, v0}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_1
    :goto_0
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 7
    :goto_1
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    return-object v0

    :catchall_0
    move-exception v0

    .line 8
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw v0
.end method
