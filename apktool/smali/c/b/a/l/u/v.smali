.class public final Lc/b/a/l/u/v;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/l/u/w;
.implements Lc/b/a/r/k/a$d;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Z:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/b/a/l/u/w<",
        "TZ;>;",
        "Lc/b/a/r/k/a$d;"
    }
.end annotation


# static fields
.field public static final f:Lb/i/i/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/i/i/c<",
            "Lc/b/a/l/u/v<",
            "*>;>;"
        }
    .end annotation
.end field


# instance fields
.field public final b:Lc/b/a/r/k/d;

.field public c:Lc/b/a/l/u/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/l/u/w<",
            "TZ;>;"
        }
    .end annotation
.end field

.field public d:Z

.field public e:Z


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/b/a/l/u/v$a;

    invoke-direct {v0}, Lc/b/a/l/u/v$a;-><init>()V

    const/16 v1, 0x14

    invoke-static {v1, v0}, Lc/b/a/r/k/a;->a(ILc/b/a/r/k/a$b;)Lb/i/i/c;

    move-result-object v0

    sput-object v0, Lc/b/a/l/u/v;->f:Lb/i/i/c;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    new-instance v0, Lc/b/a/r/k/d$b;

    invoke-direct {v0}, Lc/b/a/r/k/d$b;-><init>()V

    .line 2
    iput-object v0, p0, Lc/b/a/l/u/v;->b:Lc/b/a/r/k/d;

    return-void
.end method

.method public static a(Lc/b/a/l/u/w;)Lc/b/a/l/u/v;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Z:",
            "Ljava/lang/Object;",
            ">(",
            "Lc/b/a/l/u/w<",
            "TZ;>;)",
            "Lc/b/a/l/u/v<",
            "TZ;>;"
        }
    .end annotation

    sget-object v0, Lc/b/a/l/u/v;->f:Lb/i/i/c;

    invoke-interface {v0}, Lb/i/i/c;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/b/a/l/u/v;

    const-string v1, "Argument must not be null"

    .line 1
    invoke-static {v0, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v1, 0x0

    .line 2
    iput-boolean v1, v0, Lc/b/a/l/u/v;->e:Z

    const/4 v1, 0x1

    iput-boolean v1, v0, Lc/b/a/l/u/v;->d:Z

    iput-object p0, v0, Lc/b/a/l/u/v;->c:Lc/b/a/l/u/w;

    return-object v0
.end method


# virtual methods
.method public b()I
    .locals 1

    iget-object v0, p0, Lc/b/a/l/u/v;->c:Lc/b/a/l/u/w;

    invoke-interface {v0}, Lc/b/a/l/u/w;->b()I

    move-result v0

    return v0
.end method

.method public c()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "TZ;>;"
        }
    .end annotation

    iget-object v0, p0, Lc/b/a/l/u/v;->c:Lc/b/a/l/u/w;

    invoke-interface {v0}, Lc/b/a/l/u/w;->c()Ljava/lang/Class;

    move-result-object v0

    return-object v0
.end method

.method public declared-synchronized d()V
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/b/a/l/u/v;->b:Lc/b/a/r/k/d;

    invoke-virtual {v0}, Lc/b/a/r/k/d;->a()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/b/a/l/u/v;->e:Z

    iget-boolean v0, p0, Lc/b/a/l/u/v;->d:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lc/b/a/l/u/v;->c:Lc/b/a/l/u/w;

    invoke-interface {v0}, Lc/b/a/l/u/w;->d()V

    const/4 v0, 0x0

    .line 1
    iput-object v0, p0, Lc/b/a/l/u/v;->c:Lc/b/a/l/u/w;

    sget-object v0, Lc/b/a/l/u/v;->f:Lb/i/i/c;

    invoke-interface {v0, p0}, Lb/i/i/c;->a(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public declared-synchronized e()V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/b/a/l/u/v;->b:Lc/b/a/r/k/d;

    invoke-virtual {v0}, Lc/b/a/r/k/d;->a()V

    iget-boolean v0, p0, Lc/b/a/l/u/v;->d:Z

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/b/a/l/u/v;->d:Z

    iget-boolean v0, p0, Lc/b/a/l/u/v;->e:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lc/b/a/l/u/v;->d()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    monitor-exit p0

    return-void

    :cond_1
    :try_start_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Already unlocked"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public get()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TZ;"
        }
    .end annotation

    iget-object v0, p0, Lc/b/a/l/u/v;->c:Lc/b/a/l/u/w;

    invoke-interface {v0}, Lc/b/a/l/u/w;->get()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public j()Lc/b/a/r/k/d;
    .locals 1

    iget-object v0, p0, Lc/b/a/l/u/v;->b:Lc/b/a/r/k/d;

    return-object v0
.end method
