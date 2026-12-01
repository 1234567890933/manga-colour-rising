.class public final Lc/d/b/a/e/a/m00;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/e60;
.implements Lc/d/b/a/e/a/k50;


# instance fields
.field public final b:Landroid/content/Context;

.field public final c:Lc/d/b/a/e/a/ir;

.field public final d:Lc/d/b/a/e/a/wf1;

.field public final e:Lc/d/b/a/e/a/tm;

.field public f:Lc/d/b/a/c/a;
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field

.field public g:Z
    .annotation build Ljavax/annotation/concurrent/GuardedBy;
        value = "this"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/wf1;Lc/d/b/a/e/a/tm;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/m00;->b:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/m00;->c:Lc/d/b/a/e/a/ir;

    iput-object p3, p0, Lc/d/b/a/e/a/m00;->d:Lc/d/b/a/e/a/wf1;

    iput-object p4, p0, Lc/d/b/a/e/a/m00;->e:Lc/d/b/a/e/a/tm;

    return-void
.end method


# virtual methods
.method public final declared-synchronized a()V
    .locals 13

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/m00;->d:Lc/d/b/a/e/a/wf1;

    iget-boolean v0, v0, Lc/d/b/a/e/a/wf1;->N:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    iget-object v0, p0, Lc/d/b/a/e/a/m00;->c:Lc/d/b/a/e/a/ir;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez v0, :cond_1

    monitor-exit p0

    return-void

    .line 1
    :cond_1
    :try_start_2
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v0, Lc/d/b/a/a/v/u;->v:Lc/d/b/a/e/a/ig;

    .line 2
    iget-object v2, p0, Lc/d/b/a/e/a/m00;->b:Landroid/content/Context;

    invoke-interface {v1, v2}, Lc/d/b/a/e/a/ig;->h0(Landroid/content/Context;)Z

    move-result v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-nez v1, :cond_2

    monitor-exit p0

    return-void

    :cond_2
    :try_start_3
    iget-object v1, p0, Lc/d/b/a/e/a/m00;->e:Lc/d/b/a/e/a/tm;

    iget v2, v1, Lc/d/b/a/e/a/tm;->c:I

    iget v1, v1, Lc/d/b/a/e/a/tm;->d:I

    new-instance v3, Ljava/lang/StringBuilder;

    const/16 v4, 0x17

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "."

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    iget-object v1, p0, Lc/d/b/a/e/a/m00;->d:Lc/d/b/a/e/a/wf1;

    iget-object v1, v1, Lc/d/b/a/e/a/wf1;->P:Lc/d/b/a/e/a/pg1;

    .line 3
    invoke-virtual {v1}, Lc/d/b/a/e/a/pg1;->a()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    const/4 v2, 0x1

    if-eq v1, v2, :cond_3

    const-string v1, "javascript"

    goto :goto_0

    :cond_3
    const/4 v1, 0x0

    :goto_0
    move-object v9, v1

    .line 4
    sget-object v1, Lc/d/b/a/e/a/w2;->R2:Lc/d/b/a/e/a/o2;

    .line 5
    sget-object v3, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v4, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {v4, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_6

    iget-object v1, p0, Lc/d/b/a/e/a/m00;->d:Lc/d/b/a/e/a/wf1;

    iget-object v1, v1, Lc/d/b/a/e/a/wf1;->P:Lc/d/b/a/e/a/pg1;

    invoke-virtual {v1}, Lc/d/b/a/e/a/pg1;->a()I

    move-result v1

    if-ne v1, v2, :cond_4

    sget-object v1, Lc/d/b/a/e/a/jg;->e:Lc/d/b/a/e/a/jg;

    sget-object v4, Lc/d/b/a/e/a/kg;->d:Lc/d/b/a/e/a/kg;

    :goto_1
    move-object v11, v1

    move-object v10, v4

    goto :goto_2

    :cond_4
    sget-object v1, Lc/d/b/a/e/a/jg;->c:Lc/d/b/a/e/a/jg;

    iget-object v4, p0, Lc/d/b/a/e/a/m00;->d:Lc/d/b/a/e/a/wf1;

    iget v4, v4, Lc/d/b/a/e/a/wf1;->e:I

    if-ne v4, v2, :cond_5

    sget-object v4, Lc/d/b/a/e/a/kg;->e:Lc/d/b/a/e/a/kg;

    goto :goto_1

    :cond_5
    sget-object v4, Lc/d/b/a/e/a/kg;->c:Lc/d/b/a/e/a/kg;

    goto :goto_1

    .line 7
    :goto_2
    iget-object v4, v0, Lc/d/b/a/a/v/u;->v:Lc/d/b/a/e/a/ig;

    .line 8
    iget-object v1, p0, Lc/d/b/a/e/a/m00;->c:Lc/d/b/a/e/a/ir;

    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->c0()Landroid/webkit/WebView;

    move-result-object v6

    const-string v7, ""

    const-string v8, "javascript"

    iget-object v1, p0, Lc/d/b/a/e/a/m00;->d:Lc/d/b/a/e/a/wf1;

    iget-object v12, v1, Lc/d/b/a/e/a/wf1;->g0:Ljava/lang/String;

    invoke-interface/range {v4 .. v12}, Lc/d/b/a/e/a/ig;->a0(Ljava/lang/String;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/kg;Lc/d/b/a/e/a/jg;Ljava/lang/String;)Lc/d/b/a/c/a;

    move-result-object v1

    goto :goto_3

    .line 9
    :cond_6
    iget-object v4, v0, Lc/d/b/a/a/v/u;->v:Lc/d/b/a/e/a/ig;

    .line 10
    iget-object v1, p0, Lc/d/b/a/e/a/m00;->c:Lc/d/b/a/e/a/ir;

    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->c0()Landroid/webkit/WebView;

    move-result-object v6

    const-string v7, ""

    const-string v8, "javascript"

    invoke-interface/range {v4 .. v9}, Lc/d/b/a/e/a/ig;->c0(Ljava/lang/String;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lc/d/b/a/c/a;

    move-result-object v1

    :goto_3
    iput-object v1, p0, Lc/d/b/a/e/a/m00;->f:Lc/d/b/a/c/a;

    iget-object v1, p0, Lc/d/b/a/e/a/m00;->c:Lc/d/b/a/e/a/ir;

    invoke-interface {v1}, Lc/d/b/a/e/a/ir;->J()Landroid/view/View;

    move-result-object v1

    iget-object v4, p0, Lc/d/b/a/e/a/m00;->f:Lc/d/b/a/c/a;

    if-eqz v4, :cond_7

    .line 11
    iget-object v5, v0, Lc/d/b/a/a/v/u;->v:Lc/d/b/a/e/a/ig;

    .line 12
    invoke-interface {v5, v4, v1}, Lc/d/b/a/e/a/ig;->g0(Lc/d/b/a/c/a;Landroid/view/View;)V

    iget-object v1, p0, Lc/d/b/a/e/a/m00;->c:Lc/d/b/a/e/a/ir;

    iget-object v4, p0, Lc/d/b/a/e/a/m00;->f:Lc/d/b/a/c/a;

    invoke-interface {v1, v4}, Lc/d/b/a/e/a/ir;->H(Lc/d/b/a/c/a;)V

    .line 13
    iget-object v0, v0, Lc/d/b/a/a/v/u;->v:Lc/d/b/a/e/a/ig;

    .line 14
    iget-object v1, p0, Lc/d/b/a/e/a/m00;->f:Lc/d/b/a/c/a;

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/ig;->Z(Lc/d/b/a/c/a;)V

    iput-boolean v2, p0, Lc/d/b/a/e/a/m00;->g:Z

    sget-object v0, Lc/d/b/a/e/a/w2;->U2:Lc/d/b/a/e/a/o2;

    .line 15
    iget-object v1, v3, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 16
    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_7

    iget-object v0, p0, Lc/d/b/a/e/a/m00;->c:Lc/d/b/a/e/a/ir;

    new-instance v1, Lb/f/a;

    invoke-direct {v1}, Lb/f/a;-><init>()V

    const-string v2, "onSdkLoaded"

    invoke-interface {v0, v2, v1}, Lc/d/b/a/e/a/fa;->c(Ljava/lang/String;Ljava/util/Map;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    monitor-exit p0

    return-void

    :cond_7
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized i()V
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/m00;->g:Z

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lc/d/b/a/e/a/m00;->a()V

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/a/m00;->d:Lc/d/b/a/e/a/wf1;

    iget-boolean v0, v0, Lc/d/b/a/e/a/wf1;->N:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/e/a/m00;->f:Lc/d/b/a/c/a;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/e/a/m00;->c:Lc/d/b/a/e/a/ir;

    if-eqz v0, :cond_1

    new-instance v1, Lb/f/a;

    invoke-direct {v1}, Lb/f/a;-><init>()V

    const-string v2, "onSdkImpression"

    invoke-interface {v0, v2, v1}, Lc/d/b/a/e/a/fa;->c(Ljava/lang/String;Ljava/util/Map;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_1
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized m()V
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lc/d/b/a/e/a/m00;->g:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    invoke-virtual {p0}, Lc/d/b/a/e/a/m00;->a()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method
