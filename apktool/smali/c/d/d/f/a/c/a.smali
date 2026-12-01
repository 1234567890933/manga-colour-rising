.class public final synthetic Lc/d/d/f/a/c/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/d/g/f;


# static fields
.field public static final a:Lc/d/d/g/f;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/d/f/a/c/a;

    invoke-direct {v0}, Lc/d/d/f/a/c/a;-><init>()V

    sput-object v0, Lc/d/d/f/a/c/a;->a:Lc/d/d/g/f;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lc/d/d/g/e;)Ljava/lang/Object;
    .locals 7

    const-class v0, Lc/d/d/c;

    check-cast p1, Lc/d/d/g/v;

    invoke-virtual {p1, v0}, Lc/d/d/g/v;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/d/c;

    const-class v1, Landroid/content/Context;

    invoke-virtual {p1, v1}, Lc/d/d/g/v;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    const-class v2, Lc/d/d/h/d;

    invoke-virtual {p1, v2}, Lc/d/d/g/v;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/d/h/d;

    const-string v2, "null reference"

    .line 1
    invoke-static {v0, v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const-string v2, "null reference"

    invoke-static {v1, v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const-string v2, "null reference"

    invoke-static {p1, v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    const-string v3, "null reference"

    .line 3
    invoke-static {v2, v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    sget-object v2, Lc/d/d/f/a/b;->b:Lc/d/d/f/a/a;

    if-nez v2, :cond_2

    const-class v2, Lc/d/d/f/a/b;

    monitor-enter v2

    :try_start_0
    sget-object v3, Lc/d/d/f/a/b;->b:Lc/d/d/f/a/a;

    if-nez v3, :cond_1

    new-instance v3, Landroid/os/Bundle;

    const/4 v4, 0x1

    invoke-direct {v3, v4}, Landroid/os/Bundle;-><init>(I)V

    invoke-virtual {v0}, Lc/d/d/c;->f()Z

    move-result v4

    if-eqz v4, :cond_0

    const-class v4, Lc/d/d/a;

    sget-object v5, Lc/d/d/f/a/e;->b:Ljava/util/concurrent/Executor;

    sget-object v6, Lc/d/d/f/a/d;->a:Lc/d/d/h/b;

    invoke-interface {p1, v4, v5, v6}, Lc/d/d/h/d;->a(Ljava/lang/Class;Ljava/util/concurrent/Executor;Lc/d/d/h/b;)V

    const-string p1, "dataCollectionDefaultEnabled"

    .line 5
    invoke-virtual {v0}, Lc/d/d/c;->a()V

    iget-object v0, v0, Lc/d/d/c;->g:Lc/d/d/g/t;

    invoke-virtual {v0}, Lc/d/d/g/t;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/d/l/a;

    .line 6
    iget-object v0, v0, Lc/d/d/l/a;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    .line 7
    invoke-virtual {v3, p1, v0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    :cond_0
    new-instance p1, Lc/d/d/f/a/b;

    const/4 v0, 0x0

    invoke-static {v1, v0, v0, v0, v3}, Lc/d/b/a/e/d/g;->b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Lc/d/b/a/e/d/g;

    move-result-object v0

    .line 8
    iget-object v0, v0, Lc/d/b/a/e/d/g;->d:Lc/d/b/a/f/a/a;

    .line 9
    invoke-direct {p1, v0}, Lc/d/d/f/a/b;-><init>(Lc/d/b/a/f/a/a;)V

    sput-object p1, Lc/d/d/f/a/b;->b:Lc/d/d/f/a/a;

    :cond_1
    monitor-exit v2

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_2
    :goto_0
    sget-object p1, Lc/d/d/f/a/b;->b:Lc/d/d/f/a/a;

    return-object p1
.end method
