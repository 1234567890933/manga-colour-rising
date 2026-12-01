.class public final Lc/d/b/a/e/a/tn1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/b/i/b$a;
.implements Lc/d/b/a/b/i/b$b;


# instance fields
.field public final a:Lc/d/b/a/e/a/ro1;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:Lc/d/b/a/e/a/nc2;

.field public final e:Ljava/util/concurrent/LinkedBlockingQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/LinkedBlockingQueue<",
            "Lc/d/b/a/e/a/ep1;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Landroid/os/HandlerThread;

.field public final g:Lc/d/b/a/e/a/pn1;

.field public final h:J


# direct methods
.method public constructor <init>(Landroid/content/Context;ILc/d/b/a/e/a/nc2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/pn1;)V
    .locals 6

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p4, p0, Lc/d/b/a/e/a/tn1;->b:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/e/a/tn1;->d:Lc/d/b/a/e/a/nc2;

    iput-object p5, p0, Lc/d/b/a/e/a/tn1;->c:Ljava/lang/String;

    iput-object p6, p0, Lc/d/b/a/e/a/tn1;->g:Lc/d/b/a/e/a/pn1;

    new-instance p2, Landroid/os/HandlerThread;

    const-string p3, "GassDGClient"

    invoke-direct {p2, p3}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, Lc/d/b/a/e/a/tn1;->f:Landroid/os/HandlerThread;

    invoke-virtual {p2}, Landroid/os/HandlerThread;->start()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p3

    iput-wide p3, p0, Lc/d/b/a/e/a/tn1;->h:J

    new-instance p3, Lc/d/b/a/e/a/ro1;

    invoke-virtual {p2}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v2

    const v5, 0x12b6488

    move-object v0, p3

    move-object v1, p1

    move-object v3, p0

    move-object v4, p0

    invoke-direct/range {v0 .. v5}, Lc/d/b/a/e/a/ro1;-><init>(Landroid/content/Context;Landroid/os/Looper;Lc/d/b/a/b/i/b$a;Lc/d/b/a/b/i/b$b;I)V

    iput-object p3, p0, Lc/d/b/a/e/a/tn1;->a:Lc/d/b/a/e/a/ro1;

    new-instance p1, Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-direct {p1}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/tn1;->e:Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-virtual {p3}, Lc/d/b/a/b/i/b;->a()V

    return-void
.end method

.method public static e()Lc/d/b/a/e/a/ep1;
    .locals 3

    new-instance v0, Lc/d/b/a/e/a/ep1;

    const/4 v1, 0x1

    const/4 v2, 0x0

    .line 1
    invoke-direct {v0, v1, v2, v1}, Lc/d/b/a/e/a/ep1;-><init>(I[BI)V

    return-object v0
.end method


# virtual methods
.method public final a(I)V
    .locals 3

    :try_start_0
    iget-wide v0, p0, Lc/d/b/a/e/a/tn1;->h:J

    const/16 p1, 0xfab

    const/4 v2, 0x0

    invoke-virtual {p0, p1, v0, v1, v2}, Lc/d/b/a/e/a/tn1;->f(IJLjava/lang/Exception;)V

    iget-object p1, p0, Lc/d/b/a/e/a/tn1;->e:Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-static {}, Lc/d/b/a/e/a/tn1;->e()Lc/d/b/a/e/a/ep1;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/util/concurrent/LinkedBlockingQueue;->put(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method public final b(Lc/d/b/a/b/b;)V
    .locals 3

    :try_start_0
    iget-wide v0, p0, Lc/d/b/a/e/a/tn1;->h:J

    const/16 p1, 0xfac

    const/4 v2, 0x0

    invoke-virtual {p0, p1, v0, v1, v2}, Lc/d/b/a/e/a/tn1;->f(IJLjava/lang/Exception;)V

    iget-object p1, p0, Lc/d/b/a/e/a/tn1;->e:Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-static {}, Lc/d/b/a/e/a/tn1;->e()Lc/d/b/a/e/a/ep1;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/util/concurrent/LinkedBlockingQueue;->put(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method public final c(Landroid/os/Bundle;)V
    .locals 5

    const/4 p1, 0x0

    .line 1
    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/tn1;->a:Lc/d/b/a/e/a/ro1;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ro1;->p()Lc/d/b/a/e/a/wo1;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/os/DeadObjectException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-object v0, p1

    :goto_0
    if-eqz v0, :cond_0

    .line 2
    :try_start_1
    new-instance v1, Lc/d/b/a/e/a/cp1;

    iget-object v2, p0, Lc/d/b/a/e/a/tn1;->d:Lc/d/b/a/e/a/nc2;

    iget-object v3, p0, Lc/d/b/a/e/a/tn1;->b:Ljava/lang/String;

    iget-object v4, p0, Lc/d/b/a/e/a/tn1;->c:Ljava/lang/String;

    invoke-direct {v1, v2, v3, v4}, Lc/d/b/a/e/a/cp1;-><init>(Lc/d/b/a/e/a/nc2;Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-virtual {v0}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v2

    invoke-static {v2, v1}, Lc/d/b/a/e/a/vc2;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    const/4 v1, 0x3

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/tc2;->h0(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v0

    sget-object v1, Lc/d/b/a/e/a/ep1;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/vc2;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/ep1;

    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    .line 4
    iget-wide v2, p0, Lc/d/b/a/e/a/tn1;->h:J

    const/16 v0, 0x1393

    invoke-virtual {p0, v0, v2, v3, p1}, Lc/d/b/a/e/a/tn1;->f(IJLjava/lang/Exception;)V

    iget-object p1, p0, Lc/d/b/a/e/a/tn1;->e:Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-virtual {p1, v1}, Ljava/util/concurrent/LinkedBlockingQueue;->put(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_1
    invoke-virtual {p0}, Lc/d/b/a/e/a/tn1;->d()V

    iget-object p1, p0, Lc/d/b/a/e/a/tn1;->f:Landroid/os/HandlerThread;

    invoke-virtual {p1}, Landroid/os/HandlerThread;->quit()Z

    return-void

    :catchall_0
    move-exception p1

    :try_start_2
    new-instance v0, Ljava/lang/Exception;

    invoke-direct {v0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    const/16 p1, 0x7da

    iget-wide v1, p0, Lc/d/b/a/e/a/tn1;->h:J

    invoke-virtual {p0, p1, v1, v2, v0}, Lc/d/b/a/e/a/tn1;->f(IJLjava/lang/Exception;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception p1

    invoke-virtual {p0}, Lc/d/b/a/e/a/tn1;->d()V

    iget-object v0, p0, Lc/d/b/a/e/a/tn1;->f:Landroid/os/HandlerThread;

    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    throw p1

    :cond_0
    return-void
.end method

.method public final d()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/tn1;->a:Lc/d/b/a/e/a/ro1;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lc/d/b/a/b/i/b;->i()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/tn1;->a:Lc/d/b/a/e/a/ro1;

    invoke-virtual {v0}, Lc/d/b/a/b/i/b;->j()Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/tn1;->a:Lc/d/b/a/e/a/ro1;

    invoke-virtual {v0}, Lc/d/b/a/b/i/b;->c()V

    :cond_1
    return-void
.end method

.method public final f(IJLjava/lang/Exception;)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/tn1;->g:Lc/d/b/a/e/a/pn1;

    if-eqz v0, :cond_0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    sub-long/2addr v1, p2

    invoke-virtual {v0, p1, v1, v2, p4}, Lc/d/b/a/e/a/pn1;->c(IJLjava/lang/Exception;)Lc/d/b/a/g/f;

    :cond_0
    return-void
.end method
