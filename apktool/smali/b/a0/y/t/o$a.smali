.class public Lb/a0/y/t/o$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb/a0/y/t/o;->a(Landroid/content/Context;Ljava/util/UUID;Lb/a0/h;)Lc/d/c/a/a/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lb/a0/y/t/s/c;

.field public final synthetic c:Ljava/util/UUID;

.field public final synthetic d:Lb/a0/h;

.field public final synthetic e:Landroid/content/Context;

.field public final synthetic f:Lb/a0/y/t/o;


# direct methods
.method public constructor <init>(Lb/a0/y/t/o;Lb/a0/y/t/s/c;Ljava/util/UUID;Lb/a0/h;Landroid/content/Context;)V
    .locals 0

    iput-object p1, p0, Lb/a0/y/t/o$a;->f:Lb/a0/y/t/o;

    iput-object p2, p0, Lb/a0/y/t/o$a;->b:Lb/a0/y/t/s/c;

    iput-object p3, p0, Lb/a0/y/t/o$a;->c:Ljava/util/UUID;

    iput-object p4, p0, Lb/a0/y/t/o$a;->d:Lb/a0/h;

    iput-object p5, p0, Lb/a0/y/t/o$a;->e:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    :try_start_0
    iget-object v0, p0, Lb/a0/y/t/o$a;->b:Lb/a0/y/t/s/c;

    .line 1
    iget-object v0, v0, Lb/a0/y/t/s/a;->b:Ljava/lang/Object;

    instance-of v0, v0, Lb/a0/y/t/s/a$c;

    if-nez v0, :cond_1

    .line 2
    iget-object v0, p0, Lb/a0/y/t/o$a;->c:Ljava/util/UUID;

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lb/a0/y/t/o$a;->f:Lb/a0/y/t/o;

    iget-object v1, v1, Lb/a0/y/t/o;->c:Lb/a0/y/s/q;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    check-cast v1, Lb/a0/y/s/r;

    :try_start_1
    invoke-virtual {v1, v0}, Lb/a0/y/s/r;->f(Ljava/lang/String;)Lb/a0/t;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lb/a0/t;->d()Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, p0, Lb/a0/y/t/o$a;->f:Lb/a0/y/t/o;

    iget-object v1, v1, Lb/a0/y/t/o;->b:Lb/a0/y/r/a;

    iget-object v2, p0, Lb/a0/y/t/o$a;->d:Lb/a0/h;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    check-cast v1, Lb/a0/y/d;

    :try_start_2
    invoke-virtual {v1, v0, v2}, Lb/a0/y/d;->f(Ljava/lang/String;Lb/a0/h;)V

    iget-object v1, p0, Lb/a0/y/t/o$a;->e:Landroid/content/Context;

    iget-object v2, p0, Lb/a0/y/t/o$a;->d:Lb/a0/h;

    invoke-static {v1, v0, v2}, Lb/a0/y/r/c;->b(Landroid/content/Context;Ljava/lang/String;Lb/a0/h;)Landroid/content/Intent;

    move-result-object v0

    iget-object v1, p0, Lb/a0/y/t/o$a;->e:Landroid/content/Context;

    invoke-virtual {v1, v0}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    goto :goto_0

    :cond_0
    const-string v0, "Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result."

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    :goto_0
    iget-object v0, p0, Lb/a0/y/t/o$a;->b:Lb/a0/y/t/s/c;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lb/a0/y/t/s/c;->k(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    iget-object v1, p0, Lb/a0/y/t/o$a;->b:Lb/a0/y/t/s/c;

    invoke-virtual {v1, v0}, Lb/a0/y/t/s/c;->l(Ljava/lang/Throwable;)Z

    :goto_1
    return-void
.end method
