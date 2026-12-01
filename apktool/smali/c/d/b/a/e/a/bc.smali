.class public final Lc/d/b/a/e/a/bc;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/hn;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/hn<",
        "Lc/d/b/a/e/a/ob;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/hb;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lc/d/b/a/e/a/dn;

.field public final synthetic d:Lc/d/b/a/e/a/ec;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ec;Lc/d/b/a/e/a/hb;Ljava/lang/Object;Lc/d/b/a/e/a/dn;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/bc;->d:Lc/d/b/a/e/a/ec;

    iput-object p2, p0, Lc/d/b/a/e/a/bc;->a:Lc/d/b/a/e/a/hb;

    iput-object p3, p0, Lc/d/b/a/e/a/bc;->b:Ljava/lang/Object;

    iput-object p4, p0, Lc/d/b/a/e/a/bc;->c:Lc/d/b/a/e/a/dn;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 7

    check-cast p1, Lc/d/b/a/e/a/ob;

    iget-object v0, p0, Lc/d/b/a/e/a/bc;->d:Lc/d/b/a/e/a/ec;

    iget-object v1, p0, Lc/d/b/a/e/a/bc;->a:Lc/d/b/a/e/a/hb;

    iget-object v2, p0, Lc/d/b/a/e/a/bc;->b:Ljava/lang/Object;

    iget-object v3, p0, Lc/d/b/a/e/a/bc;->c:Lc/d/b/a/e/a/dn;

    .line 1
    :try_start_0
    sget-object v4, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v4, v4, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 2
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v4

    invoke-virtual {v4}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v4

    sget-object v5, Lc/d/b/a/e/a/e8;->p:Lc/d/b/a/e/a/s8;

    new-instance v6, Lc/d/b/a/e/a/dc;

    invoke-direct {v6, v0, v1, v3}, Lc/d/b/a/e/a/dc;-><init>(Lc/d/b/a/e/a/ec;Lc/d/b/a/e/a/hb;Lc/d/b/a/e/a/dn;)V

    invoke-virtual {v5, v4, v6}, Lc/d/b/a/e/a/s8;->b(Ljava/lang/String;Lc/d/b/a/e/a/r8;)V

    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    const-string v6, "id"

    invoke-virtual {v5, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v4, "args"

    iget-object v6, v0, Lc/d/b/a/e/a/ec;->b:Lc/d/b/a/e/a/tb;

    invoke-interface {v6, v2}, Lc/d/b/a/e/a/tb;->b(Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v2

    invoke-virtual {v5, v4, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    iget-object v0, v0, Lc/d/b/a/e/a/ec;->d:Ljava/lang/String;

    invoke-interface {p1, v0, v5}, Lc/d/b/a/e/a/qa;->t(Ljava/lang/String;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    :try_start_1
    invoke-virtual {v3, p1}, Lc/d/b/a/e/a/dn;->b(Ljava/lang/Throwable;)Z

    const-string v0, "Unable to invokeJavascript"

    invoke-static {v0, p1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v1}, Lc/d/b/a/e/a/hb;->d()V

    :goto_0
    return-void

    :catchall_0
    move-exception p1

    invoke-virtual {v1}, Lc/d/b/a/e/a/hb;->d()V

    throw p1
.end method
