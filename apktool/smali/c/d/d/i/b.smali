.class public Lc/d/d/i/b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/d/i/c;


# instance fields
.field public a:Lc/d/d/i/d;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    const-class v0, Lc/d/d/i/d;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lc/d/d/i/d;->b:Lc/d/d/i/d;

    if-nez v1, :cond_0

    new-instance v1, Lc/d/d/i/d;

    invoke-direct {v1, p1}, Lc/d/d/i/d;-><init>(Landroid/content/Context;)V

    sput-object v1, Lc/d/d/i/d;->b:Lc/d/d/i/d;

    :cond_0
    sget-object p1, Lc/d/d/i/d;->b:Lc/d/d/i/d;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    .line 2
    iput-object p1, p0, Lc/d/d/i/b;->a:Lc/d/d/i/d;

    return-void

    :catchall_0
    move-exception p1

    .line 3
    monitor-exit v0

    throw p1
.end method


# virtual methods
.method public a(Ljava/lang/String;)Lc/d/d/i/c$a;
    .locals 4

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-object v2, p0, Lc/d/d/i/b;->a:Lc/d/d/i/d;

    invoke-virtual {v2, p1, v0, v1}, Lc/d/d/i/d;->a(Ljava/lang/String;J)Z

    move-result p1

    iget-object v2, p0, Lc/d/d/i/b;->a:Lc/d/d/i/d;

    .line 1
    monitor-enter v2

    :try_start_0
    const-string v3, "fire-global"

    invoke-virtual {v2, v3, v0, v1}, Lc/d/d/i/d;->a(Ljava/lang/String;J)Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    if-eqz p1, :cond_0

    if-eqz v0, :cond_0

    .line 2
    sget-object p1, Lc/d/d/i/c$a;->f:Lc/d/d/i/c$a;

    return-object p1

    :cond_0
    if-eqz v0, :cond_1

    sget-object p1, Lc/d/d/i/c$a;->e:Lc/d/d/i/c$a;

    return-object p1

    :cond_1
    if-eqz p1, :cond_2

    sget-object p1, Lc/d/d/i/c$a;->d:Lc/d/d/i/c$a;

    return-object p1

    :cond_2
    sget-object p1, Lc/d/d/i/c$a;->c:Lc/d/d/i/c$a;

    return-object p1

    :catchall_0
    move-exception p1

    .line 3
    monitor-exit v2

    throw p1
.end method
