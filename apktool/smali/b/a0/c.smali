.class public final Lb/a0/c;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/a0/c$b;,
        Lb/a0/c$a;
    }
.end annotation


# instance fields
.field public final a:Ljava/util/concurrent/Executor;

.field public final b:Ljava/util/concurrent/Executor;

.field public final c:Lb/a0/x;

.field public final d:Lb/a0/l;

.field public final e:Lb/a0/y/a;

.field public final f:I

.field public final g:I

.field public final h:I


# direct methods
.method public constructor <init>(Lb/a0/c$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Lb/a0/c;->a(Z)Ljava/util/concurrent/Executor;

    move-result-object p1

    iput-object p1, p0, Lb/a0/c;->a:Ljava/util/concurrent/Executor;

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Lb/a0/c;->a(Z)Ljava/util/concurrent/Executor;

    move-result-object p1

    iput-object p1, p0, Lb/a0/c;->b:Ljava/util/concurrent/Executor;

    .line 1
    sget-object p1, Lb/a0/x;->a:Ljava/lang/String;

    new-instance p1, Lb/a0/w;

    invoke-direct {p1}, Lb/a0/w;-><init>()V

    .line 2
    iput-object p1, p0, Lb/a0/c;->c:Lb/a0/x;

    .line 3
    new-instance p1, Lb/a0/k;

    invoke-direct {p1}, Lb/a0/k;-><init>()V

    .line 4
    iput-object p1, p0, Lb/a0/c;->d:Lb/a0/l;

    new-instance p1, Lb/a0/y/a;

    invoke-direct {p1}, Lb/a0/y/a;-><init>()V

    iput-object p1, p0, Lb/a0/c;->e:Lb/a0/y/a;

    const/4 p1, 0x4

    iput p1, p0, Lb/a0/c;->f:I

    const p1, 0x7fffffff

    iput p1, p0, Lb/a0/c;->g:I

    const/16 p1, 0x14

    iput p1, p0, Lb/a0/c;->h:I

    return-void
.end method


# virtual methods
.method public final a(Z)Ljava/util/concurrent/Executor;
    .locals 2

    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Runtime;->availableProcessors()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    const/4 v1, 0x4

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    const/4 v1, 0x2

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    .line 1
    new-instance v1, Lb/a0/b;

    invoke-direct {v1, p0, p1}, Lb/a0/b;-><init>(Lb/a0/c;Z)V

    .line 2
    invoke-static {v0, v1}, Ljava/util/concurrent/Executors;->newFixedThreadPool(ILjava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    return-object p1
.end method
