.class public Lb/a0/y/t/n;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field public static final h:Ljava/lang/String;


# instance fields
.field public final b:Lb/a0/y/t/s/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/a0/y/t/s/c<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Landroid/content/Context;

.field public final d:Lb/a0/y/s/p;

.field public final e:Landroidx/work/ListenableWorker;

.field public final f:Lb/a0/i;

.field public final g:Lb/a0/y/t/t/a;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "WorkForegroundRunnable"

    invoke-static {v0}, Lb/a0/m;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lb/a0/y/t/n;->h:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lb/a0/y/s/p;Landroidx/work/ListenableWorker;Lb/a0/i;Lb/a0/y/t/t/a;)V
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "LambdaLast"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    new-instance v0, Lb/a0/y/t/s/c;

    invoke-direct {v0}, Lb/a0/y/t/s/c;-><init>()V

    .line 2
    iput-object v0, p0, Lb/a0/y/t/n;->b:Lb/a0/y/t/s/c;

    iput-object p1, p0, Lb/a0/y/t/n;->c:Landroid/content/Context;

    iput-object p2, p0, Lb/a0/y/t/n;->d:Lb/a0/y/s/p;

    iput-object p3, p0, Lb/a0/y/t/n;->e:Landroidx/work/ListenableWorker;

    iput-object p4, p0, Lb/a0/y/t/n;->f:Lb/a0/i;

    iput-object p5, p0, Lb/a0/y/t/n;->g:Lb/a0/y/t/t/a;

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnsafeExperimentalUsageError"
        }
    .end annotation

    iget-object v0, p0, Lb/a0/y/t/n;->d:Lb/a0/y/s/p;

    iget-boolean v0, v0, Lb/a0/y/s/p;->q:Z

    if-eqz v0, :cond_1

    invoke-static {}, Lb/i/b/e;->A()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 1
    :cond_0
    new-instance v0, Lb/a0/y/t/s/c;

    invoke-direct {v0}, Lb/a0/y/t/s/c;-><init>()V

    .line 2
    iget-object v1, p0, Lb/a0/y/t/n;->g:Lb/a0/y/t/t/a;

    check-cast v1, Lb/a0/y/t/t/b;

    .line 3
    iget-object v1, v1, Lb/a0/y/t/t/b;->c:Ljava/util/concurrent/Executor;

    .line 4
    new-instance v2, Lb/a0/y/t/n$a;

    invoke-direct {v2, p0, v0}, Lb/a0/y/t/n$a;-><init>(Lb/a0/y/t/n;Lb/a0/y/t/s/c;)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    new-instance v1, Lb/a0/y/t/n$b;

    invoke-direct {v1, p0, v0}, Lb/a0/y/t/n$b;-><init>(Lb/a0/y/t/n;Lb/a0/y/t/s/c;)V

    iget-object v2, p0, Lb/a0/y/t/n;->g:Lb/a0/y/t/t/a;

    check-cast v2, Lb/a0/y/t/t/b;

    .line 5
    iget-object v2, v2, Lb/a0/y/t/t/b;->c:Ljava/util/concurrent/Executor;

    .line 6
    invoke-virtual {v0, v1, v2}, Lb/a0/y/t/s/a;->b(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-void

    :cond_1
    :goto_0
    iget-object v0, p0, Lb/a0/y/t/n;->b:Lb/a0/y/t/s/c;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lb/a0/y/t/s/c;->k(Ljava/lang/Object;)Z

    return-void
.end method
