.class public final Lcom/google/android/gms/measurement/AppMeasurementService;
.super Landroid/app/Service;
.source ""

# interfaces
.implements Lc/d/b/a/f/b/v8;


# instance fields
.field public b:Lc/d/b/a/f/b/r8;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/f/b/r8<",
            "Lcom/google/android/gms/measurement/AppMeasurementService;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Intent;)V
    .locals 4

    .line 1
    sget-object v0, Lb/o/a/a;->a:Landroid/util/SparseArray;

    const-string v0, "androidx.contentpager.content.wakelockid"

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result p1

    if-nez p1, :cond_0

    goto :goto_1

    :cond_0
    sget-object v0, Lb/o/a/a;->a:Landroid/util/SparseArray;

    monitor-enter v0

    :try_start_0
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/os/PowerManager$WakeLock;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Landroid/os/PowerManager$WakeLock;->release()V

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->remove(I)V

    :goto_0
    monitor-exit v0

    goto :goto_1

    :cond_1
    const-string v1, "WakefulBroadcastReceiv."

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "No active wake lock id #"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :goto_1
    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final b(I)Z
    .locals 0

    invoke-virtual {p0, p1}, Landroid/app/Service;->stopSelfResult(I)Z

    move-result p1

    return p1
.end method

.method public final c(Landroid/app/job/JobParameters;Z)V
    .locals 0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final d()Lc/d/b/a/f/b/r8;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/f/b/r8<",
            "Lcom/google/android/gms/measurement/AppMeasurementService;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/google/android/gms/measurement/AppMeasurementService;->b:Lc/d/b/a/f/b/r8;

    if-nez v0, :cond_0

    new-instance v0, Lc/d/b/a/f/b/r8;

    invoke-direct {v0, p0}, Lc/d/b/a/f/b/r8;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/google/android/gms/measurement/AppMeasurementService;->b:Lc/d/b/a/f/b/r8;

    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/measurement/AppMeasurementService;->b:Lc/d/b/a/f/b/r8;

    return-object v0
.end method

.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 3

    invoke-virtual {p0}, Lcom/google/android/gms/measurement/AppMeasurementService;->d()Lc/d/b/a/f/b/r8;

    move-result-object v0

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v1, 0x0

    if-nez p1, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/f/b/r8;->b()Lc/d/b/a/f/b/s3;

    move-result-object p1

    .line 2
    iget-object p1, p1, Lc/d/b/a/f/b/s3;->f:Lc/d/b/a/f/b/u3;

    const-string v0, "onBind called with null intent"

    .line 3
    invoke-virtual {p1, v0}, Lc/d/b/a/f/b/u3;->a(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object p1

    const-string v2, "com.google.android.gms.measurement.START"

    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    new-instance v1, Lc/d/b/a/f/b/b5;

    iget-object p1, v0, Lc/d/b/a/f/b/r8;->a:Landroid/content/Context;

    invoke-static {p1}, Lc/d/b/a/f/b/m9;->b(Landroid/content/Context;)Lc/d/b/a/f/b/m9;

    move-result-object p1

    invoke-direct {v1, p1}, Lc/d/b/a/f/b/b5;-><init>(Lc/d/b/a/f/b/m9;)V

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Lc/d/b/a/f/b/r8;->b()Lc/d/b/a/f/b/s3;

    move-result-object v0

    .line 4
    iget-object v0, v0, Lc/d/b/a/f/b/s3;->i:Lc/d/b/a/f/b/u3;

    const-string v2, "onBind received unknown action"

    .line 5
    invoke-virtual {v0, v2, p1}, Lc/d/b/a/f/b/u3;->b(Ljava/lang/String;Ljava/lang/Object;)V

    :goto_0
    return-object v1
.end method

.method public final onCreate()V
    .locals 2

    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    invoke-virtual {p0}, Lcom/google/android/gms/measurement/AppMeasurementService;->d()Lc/d/b/a/f/b/r8;

    move-result-object v0

    .line 1
    iget-object v0, v0, Lc/d/b/a/f/b/r8;->a:Landroid/content/Context;

    const/4 v1, 0x0

    invoke-static {v0, v1, v1}, Lc/d/b/a/f/b/w4;->b(Landroid/content/Context;Lc/d/b/a/e/d/e;Ljava/lang/Long;)Lc/d/b/a/f/b/w4;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/f/b/w4;->l()Lc/d/b/a/f/b/s3;

    move-result-object v0

    .line 2
    iget-object v0, v0, Lc/d/b/a/f/b/s3;->n:Lc/d/b/a/f/b/u3;

    const-string v1, "Local AppMeasurementService is starting up"

    .line 3
    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/u3;->a(Ljava/lang/String;)V

    return-void
.end method

.method public final onDestroy()V
    .locals 2

    invoke-virtual {p0}, Lcom/google/android/gms/measurement/AppMeasurementService;->d()Lc/d/b/a/f/b/r8;

    move-result-object v0

    .line 1
    iget-object v0, v0, Lc/d/b/a/f/b/r8;->a:Landroid/content/Context;

    const/4 v1, 0x0

    invoke-static {v0, v1, v1}, Lc/d/b/a/f/b/w4;->b(Landroid/content/Context;Lc/d/b/a/e/d/e;Ljava/lang/Long;)Lc/d/b/a/f/b/w4;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/f/b/w4;->l()Lc/d/b/a/f/b/s3;

    move-result-object v0

    .line 2
    iget-object v0, v0, Lc/d/b/a/f/b/s3;->n:Lc/d/b/a/f/b/u3;

    const-string v1, "Local AppMeasurementService is shutting down"

    .line 3
    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/u3;->a(Ljava/lang/String;)V

    .line 4
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    return-void
.end method

.method public final onRebind(Landroid/content/Intent;)V
    .locals 1

    invoke-virtual {p0}, Lcom/google/android/gms/measurement/AppMeasurementService;->d()Lc/d/b/a/f/b/r8;

    move-result-object v0

    invoke-virtual {v0, p1}, Lc/d/b/a/f/b/r8;->c(Landroid/content/Intent;)V

    return-void
.end method

.method public final onStartCommand(Landroid/content/Intent;II)I
    .locals 5

    invoke-virtual {p0}, Lcom/google/android/gms/measurement/AppMeasurementService;->d()Lc/d/b/a/f/b/r8;

    move-result-object p2

    .line 1
    iget-object v0, p2, Lc/d/b/a/f/b/r8;->a:Landroid/content/Context;

    const/4 v1, 0x0

    invoke-static {v0, v1, v1}, Lc/d/b/a/f/b/w4;->b(Landroid/content/Context;Lc/d/b/a/e/d/e;Ljava/lang/Long;)Lc/d/b/a/f/b/w4;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/f/b/w4;->l()Lc/d/b/a/f/b/s3;

    move-result-object v0

    if-nez p1, :cond_0

    .line 2
    iget-object p1, v0, Lc/d/b/a/f/b/s3;->i:Lc/d/b/a/f/b/u3;

    const-string p2, "AppMeasurementService started with null intent"

    .line 3
    invoke-virtual {p1, p2}, Lc/d/b/a/f/b/u3;->a(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v1

    .line 4
    iget-object v2, v0, Lc/d/b/a/f/b/s3;->n:Lc/d/b/a/f/b/u3;

    .line 5
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const-string v4, "Local AppMeasurementService called. startId, action"

    invoke-virtual {v2, v4, v3, v1}, Lc/d/b/a/f/b/u3;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v2, "com.google.android.gms.measurement.UPLOAD"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    new-instance v1, Lc/d/b/a/f/b/u8;

    invoke-direct {v1, p2, p3, v0, p1}, Lc/d/b/a/f/b/u8;-><init>(Lc/d/b/a/f/b/r8;ILc/d/b/a/f/b/s3;Landroid/content/Intent;)V

    .line 6
    iget-object p1, p2, Lc/d/b/a/f/b/r8;->a:Landroid/content/Context;

    invoke-static {p1}, Lc/d/b/a/f/b/m9;->b(Landroid/content/Context;)Lc/d/b/a/f/b/m9;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/f/b/m9;->n()Lc/d/b/a/f/b/t4;

    move-result-object p2

    new-instance p3, Lc/d/b/a/f/b/w8;

    invoke-direct {p3, p1, v1}, Lc/d/b/a/f/b/w8;-><init>(Lc/d/b/a/f/b/m9;Ljava/lang/Runnable;)V

    invoke-virtual {p2, p3}, Lc/d/b/a/f/b/t4;->v(Ljava/lang/Runnable;)V

    :cond_1
    :goto_0
    const/4 p1, 0x2

    return p1
.end method

.method public final onUnbind(Landroid/content/Intent;)Z
    .locals 1

    invoke-virtual {p0}, Lcom/google/android/gms/measurement/AppMeasurementService;->d()Lc/d/b/a/f/b/r8;

    move-result-object v0

    invoke-virtual {v0, p1}, Lc/d/b/a/f/b/r8;->a(Landroid/content/Intent;)Z

    const/4 p1, 0x1

    return p1
.end method
