.class public final Lc/d/b/a/e/a/hc2;
.super Lc/d/b/a/e/a/lc2;
.source ""


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/eb2;Lc/d/b/a/e/a/xl0;I)V
    .locals 7

    const-string v2, "RzBw9vRSipbuNeBXQk6zOcUPzKaUAlHYEe6HKwHxvOmqaq+lnMrAsjt5uZMfu/9V"

    const-string v3, "Zp1hLvZBTzC0Kby/AmmZAiomzdB0RWOtOcAG/vZDLOo="

    const/16 v6, 0x30

    move-object v0, p0

    move-object v1, p1

    move-object v4, p2

    move v5, p3

    invoke-direct/range {v0 .. v6}, Lc/d/b/a/e/a/lc2;-><init>(Lc/d/b/a/e/a/eb2;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/xl0;II)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    sget-object v1, Lc/d/b/a/e/a/za1;->e:Lc/d/b/a/e/a/za1;

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/xl0;->l(Lc/d/b/a/e/a/za1;)Lc/d/b/a/e/a/xl0;

    iget-object v0, p0, Lc/d/b/a/e/a/lc2;->e:Ljava/lang/reflect/Method;

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/Object;

    iget-object v2, p0, Lc/d/b/a/e/a/lc2;->a:Lc/d/b/a/e/a/eb2;

    .line 1
    iget-object v2, v2, Lc/d/b/a/e/a/eb2;->a:Landroid/content/Context;

    const/4 v3, 0x0

    aput-object v2, v1, v3

    const/4 v2, 0x0

    .line 2
    invoke-virtual {v0, v2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iget-object v1, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    monitor-enter v1

    if-eqz v0, :cond_0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    sget-object v2, Lc/d/b/a/e/a/za1;->d:Lc/d/b/a/e/a/za1;

    :goto_0
    invoke-virtual {v0, v2}, Lc/d/b/a/e/a/xl0;->l(Lc/d/b/a/e/a/za1;)Lc/d/b/a/e/a/xl0;

    goto :goto_1

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/lc2;->d:Lc/d/b/a/e/a/xl0;

    sget-object v2, Lc/d/b/a/e/a/za1;->c:Lc/d/b/a/e/a/za1;

    goto :goto_0

    :goto_1
    monitor-exit v1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method
