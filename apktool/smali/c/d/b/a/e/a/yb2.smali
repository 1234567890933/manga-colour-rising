.class public final Lc/d/b/a/e/a/yb2;
.super Lc/d/b/a/e/a/lc2;
.source ""


# static fields
.field public static volatile h:Ljava/lang/String;

.field public static final i:Ljava/lang/Object;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/yb2;->i:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V
    .locals 7

    const-string v2, "8+rg+aLqDBUXsEel20b1uGHd+3Hh6tGYqqSFB4VvkBhzY7p60G8A1xW9wm+KzchY"

    const-string v3, "BADZ50doZotXAaJSFpMNGG6fbPEzn518zx6cD7Ag4pw="

    const/4 v6, 0x1

    move-object v0, p0

    move-object v1, p1

    move-object v4, p2

    move v5, p3

    invoke-direct/range {v0 .. v6}, Lc/d/b/a/e/a/lc2;-><init>(Lc/d/b/a/e/a/eb2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/xl0;II)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    const-string v1, "E"

    .line 1
    iget-boolean v2, v0, Lc/d/b/a/e/a/u42;->d:Z

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v0, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v0, Lc/d/b/a/e/a/w01;

    invoke-static {v0, v1}, Lc/d/b/a/e/a/w01;->u0(Lc/d/b/a/e/a/w01;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lc/d/b/a/e/a/yb2;->h:Ljava/lang/String;

    if-nez v0, :cond_2

    sget-object v0, Lc/d/b/a/e/a/yb2;->i:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lc/d/b/a/e/a/yb2;->h:Ljava/lang/String;

    if-nez v1, :cond_1

    iget-object v1, p0, Lc/d/b/a/e/a/lc2;->e:Ljava/lang/reflect/Method;

    const/4 v2, 0x0

    new-array v4, v3, [Ljava/lang/Object;

    invoke-virtual {v1, v2, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    sput-object v1, Lc/d/b/a/e/a/yb2;->h:Ljava/lang/String;

    :cond_1
    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    :cond_2
    :goto_0
    iget-object v0, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    monitor-enter v0

    :try_start_1
    iget-object v1, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    sget-object v2, Lc/d/b/a/e/a/yb2;->h:Ljava/lang/String;

    .line 3
    iget-boolean v4, v1, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v4, :cond_3

    invoke-virtual {v1}, Lc/d/b/a/e/a/u42;->g()V

    iput-boolean v3, v1, Lc/d/b/a/e/a/u42;->d:Z

    :cond_3
    iget-object v1, v1, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/w01;

    invoke-static {v1, v2}, Lc/d/b/a/e/a/w01;->u0(Lc/d/b/a/e/a/w01;Ljava/lang/String;)V

    .line 4
    monitor-exit v0

    return-void

    :catchall_1
    move-exception v1

    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    throw v1
.end method
