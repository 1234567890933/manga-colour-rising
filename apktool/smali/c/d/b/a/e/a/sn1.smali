.class public final Lc/d/b/a/e/a/sn1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/b/i/b$a;
.implements Lc/d/b/a/b/i/b$b;


# instance fields
.field public final a:Lc/d/b/a/e/a/ro1;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:Ljava/util/concurrent/LinkedBlockingQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/LinkedBlockingQueue<",
            "Lc/d/b/a/e/a/w01;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Landroid/os/HandlerThread;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 6

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/b/a/e/a/sn1;->b:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/e/a/sn1;->c:Ljava/lang/String;

    new-instance p2, Landroid/os/HandlerThread;

    const-string p3, "GassClient"

    invoke-direct {p2, p3}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, Lc/d/b/a/e/a/sn1;->e:Landroid/os/HandlerThread;

    invoke-virtual {p2}, Landroid/os/HandlerThread;->start()V

    new-instance p3, Lc/d/b/a/e/a/ro1;

    invoke-virtual {p2}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v2

    const v5, 0x8c6180

    move-object v0, p3

    move-object v1, p1

    move-object v3, p0

    move-object v4, p0

    invoke-direct/range {v0 .. v5}, Lc/d/b/a/e/a/ro1;-><init>(Landroid/content/Context;Landroid/os/Looper;Lc/d/b/a/b/i/b$a;Lc/d/b/a/b/i/b$b;I)V

    iput-object p3, p0, Lc/d/b/a/e/a/sn1;->a:Lc/d/b/a/e/a/ro1;

    new-instance p1, Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-direct {p1}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/sn1;->d:Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-virtual {p3}, Lc/d/b/a/b/i/b;->a()V

    return-void
.end method

.method public static e()Lc/d/b/a/e/a/w01;
    .locals 3

    invoke-static {}, Lc/d/b/a/e/a/w01;->r0()Lc/d/b/a/e/a/xl0;

    move-result-object v0

    const-wide/32 v1, 0x8000

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/xl0;->o(J)Lc/d/b/a/e/a/xl0;

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/w01;

    return-object v0
.end method


# virtual methods
.method public final a(I)V
    .locals 1

    :try_start_0
    iget-object p1, p0, Lc/d/b/a/e/a/sn1;->d:Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-static {}, Lc/d/b/a/e/a/sn1;->e()Lc/d/b/a/e/a/w01;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/util/concurrent/LinkedBlockingQueue;->put(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method public final b(Lc/d/b/a/b/b;)V
    .locals 1

    :try_start_0
    iget-object p1, p0, Lc/d/b/a/e/a/sn1;->d:Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-static {}, Lc/d/b/a/e/a/sn1;->e()Lc/d/b/a/e/a/w01;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/util/concurrent/LinkedBlockingQueue;->put(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method public final c(Landroid/os/Bundle;)V
    .locals 4

    const/4 p1, 0x0

    .line 1
    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/sn1;->a:Lc/d/b/a/e/a/ro1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ro1;->p()Lc/d/b/a/e/a/wo1;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-object v0, p1

    :goto_0
    if-eqz v0, :cond_1

    .line 2
    :try_start_1
    new-instance v1, Lc/d/b/a/e/a/so1;

    iget-object v2, p0, Lc/d/b/a/e/a/sn1;->b:Ljava/lang/String;

    iget-object v3, p0, Lc/d/b/a/e/a/sn1;->c:Ljava/lang/String;

    invoke-direct {v1, v2, v3}, Lc/d/b/a/e/a/so1;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-virtual {v0}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v2

    invoke-static {v2, v1}, Lc/d/b/a/e/a/vc2;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v0

    sget-object v1, Lc/d/b/a/e/a/uo1;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/uo1;

    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    .line 4
    iget-object v0, v1, Lc/d/b/a/e/a/uo1;->c:Lc/d/b/a/e/a/w01;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez v0, :cond_0

    :try_start_2
    iget-object v0, v1, Lc/d/b/a/e/a/uo1;->d:[B

    invoke-static {}, Lc/d/b/a/e/a/k42;->a()Lc/d/b/a/e/a/k42;

    move-result-object v2

    invoke-static {v0, v2}, Lc/d/b/a/e/a/w01;->q0([BLc/d/b/a/e/a/k42;)Lc/d/b/a/e/a/w01;

    move-result-object v0

    iput-object v0, v1, Lc/d/b/a/e/a/uo1;->c:Lc/d/b/a/e/a/w01;

    iput-object p1, v1, Lc/d/b/a/e/a/uo1;->d:[B
    :try_end_2
    .catch Lc/d/b/a/e/a/j52; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/NullPointerException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_2

    :catch_1
    move-exception p1

    goto :goto_1

    :catch_2
    move-exception p1

    :goto_1
    :try_start_3
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :cond_0
    :goto_2
    invoke-virtual {v1}, Lc/d/b/a/e/a/uo1;->a()V

    iget-object p1, v1, Lc/d/b/a/e/a/uo1;->c:Lc/d/b/a/e/a/w01;

    .line 5
    iget-object v0, p0, Lc/d/b/a/e/a/sn1;->d:Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/LinkedBlockingQueue;->put(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :catch_3
    :goto_3
    invoke-virtual {p0}, Lc/d/b/a/e/a/sn1;->d()V

    iget-object p1, p0, Lc/d/b/a/e/a/sn1;->e:Landroid/os/HandlerThread;

    invoke-virtual {p1}, Landroid/os/HandlerThread;->quit()Z

    return-void

    :catchall_0
    :try_start_4
    iget-object p1, p0, Lc/d/b/a/e/a/sn1;->d:Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-static {}, Lc/d/b/a/e/a/sn1;->e()Lc/d/b/a/e/a/w01;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/util/concurrent/LinkedBlockingQueue;->put(Ljava/lang/Object;)V
    :try_end_4
    .catch Ljava/lang/InterruptedException; {:try_start_4 .. :try_end_4} :catch_3
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception p1

    invoke-virtual {p0}, Lc/d/b/a/e/a/sn1;->d()V

    iget-object v0, p0, Lc/d/b/a/e/a/sn1;->e:Landroid/os/HandlerThread;

    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    throw p1

    :cond_1
    return-void
.end method

.method public final d()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/sn1;->a:Lc/d/b/a/e/a/ro1;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lc/d/b/a/b/i/b;->i()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/sn1;->a:Lc/d/b/a/e/a/ro1;

    invoke-virtual {v0}, Lc/d/b/a/b/i/b;->j()Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/sn1;->a:Lc/d/b/a/e/a/ro1;

    invoke-virtual {v0}, Lc/d/b/a/b/i/b;->c()V

    :cond_1
    return-void
.end method
