.class public final synthetic Lc/d/b/a/e/a/k51;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final a:Lc/d/b/a/e/a/l51;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/l51;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/k51;->a:Lc/d/b/a/e/a/l51;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 8

    iget-object v0, p0, Lc/d/b/a/e/a/k51;->a:Lc/d/b/a/e/a/l51;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/l51;->b:Lc/d/b/a/e/a/al0;

    iget-object v2, v0, Lc/d/b/a/e/a/l51;->d:Lc/d/b/a/e/a/mg1;

    iget-object v2, v2, Lc/d/b/a/e/a/mg1;->f:Ljava/lang/String;

    iget-object v3, v0, Lc/d/b/a/e/a/l51;->c:Ljava/lang/String;

    .line 2
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v4, Lc/d/b/a/e/a/w2;->V1:Lc/d/b/a/e/a/o2;

    .line 3
    sget-object v5, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v6, v5, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 4
    invoke-virtual {v6, v4}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    const/4 v6, 0x0

    if-nez v4, :cond_0

    goto :goto_0

    :cond_0
    if-eqz v2, :cond_6

    if-nez v3, :cond_1

    goto :goto_0

    :cond_1
    iget-boolean v4, v1, Lc/d/b/a/e/a/al0;->d:Z

    if-nez v4, :cond_2

    invoke-virtual {v1}, Lc/d/b/a/e/a/al0;->a()V

    :cond_2
    iget-object v4, v1, Lc/d/b/a/e/a/al0;->a:Ljava/util/Map;

    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map;

    if-nez v4, :cond_3

    goto :goto_0

    :cond_3
    invoke-interface {v4, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lorg/json/JSONObject;

    if-eqz v7, :cond_4

    goto :goto_1

    :cond_4
    iget-object v1, v1, Lc/d/b/a/e/a/al0;->e:Lorg/json/JSONObject;

    invoke-static {v1, v2, v3}, Lb/v/c;->r0(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_5

    goto :goto_0

    :cond_5
    invoke-interface {v4, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v7, v1

    check-cast v7, Lorg/json/JSONObject;

    goto :goto_1

    :cond_6
    :goto_0
    move-object v7, v6

    .line 5
    :goto_1
    iget-object v0, v0, Lc/d/b/a/e/a/l51;->b:Lc/d/b/a/e/a/al0;

    .line 6
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lc/d/b/a/e/a/w2;->W1:Lc/d/b/a/e/a/o2;

    .line 7
    iget-object v2, v5, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 8
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_7

    goto :goto_2

    :cond_7
    iget-object v6, v0, Lc/d/b/a/e/a/al0;->b:Lorg/json/JSONObject;

    .line 9
    :goto_2
    new-instance v0, Lc/d/b/a/e/a/m51;

    invoke-direct {v0, v7, v6}, Lc/d/b/a/e/a/m51;-><init>(Lorg/json/JSONObject;Lorg/json/JSONObject;)V

    return-object v0
.end method
