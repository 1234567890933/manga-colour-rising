.class public Lb/a0/y/m;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/c/a/a/a;

.field public final synthetic c:Lb/a0/y/t/s/c;

.field public final synthetic d:Lb/a0/y/o;


# direct methods
.method public constructor <init>(Lb/a0/y/o;Lc/d/c/a/a/a;Lb/a0/y/t/s/c;)V
    .locals 0

    iput-object p1, p0, Lb/a0/y/m;->d:Lb/a0/y/o;

    iput-object p2, p0, Lb/a0/y/m;->b:Lc/d/c/a/a/a;

    iput-object p3, p0, Lb/a0/y/m;->c:Lb/a0/y/t/s/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    :try_start_0
    iget-object v0, p0, Lb/a0/y/m;->b:Lc/d/c/a/a/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    check-cast v0, Lb/a0/y/t/s/a;

    :try_start_1
    invoke-virtual {v0}, Lb/a0/y/t/s/a;->get()Ljava/lang/Object;

    invoke-static {}, Lb/a0/m;->c()Lb/a0/m;

    move-result-object v0

    sget-object v1, Lb/a0/y/o;->u:Ljava/lang/String;

    const-string v2, "Starting work for %s"

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Object;

    iget-object v4, p0, Lb/a0/y/m;->d:Lb/a0/y/o;

    iget-object v4, v4, Lb/a0/y/o;->f:Lb/a0/y/s/p;

    iget-object v4, v4, Lb/a0/y/s/p;->c:Ljava/lang/String;

    const/4 v5, 0x0

    aput-object v4, v3, v5

    invoke-static {v2, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    new-array v3, v5, [Ljava/lang/Throwable;

    invoke-virtual {v0, v1, v2, v3}, Lb/a0/m;->a(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Throwable;)V

    iget-object v0, p0, Lb/a0/y/m;->d:Lb/a0/y/o;

    iget-object v1, v0, Lb/a0/y/o;->g:Landroidx/work/ListenableWorker;

    invoke-virtual {v1}, Landroidx/work/ListenableWorker;->startWork()Lc/d/c/a/a/a;

    move-result-object v1

    iput-object v1, v0, Lb/a0/y/o;->s:Lc/d/c/a/a/a;

    iget-object v0, p0, Lb/a0/y/m;->c:Lb/a0/y/t/s/c;

    iget-object v1, p0, Lb/a0/y/m;->d:Lb/a0/y/o;

    iget-object v1, v1, Lb/a0/y/o;->s:Lc/d/c/a/a/a;

    invoke-virtual {v0, v1}, Lb/a0/y/t/s/c;->m(Lc/d/c/a/a/a;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    iget-object v1, p0, Lb/a0/y/m;->c:Lb/a0/y/t/s/c;

    invoke-virtual {v1, v0}, Lb/a0/y/t/s/c;->l(Ljava/lang/Throwable;)Z

    :goto_0
    return-void
.end method
