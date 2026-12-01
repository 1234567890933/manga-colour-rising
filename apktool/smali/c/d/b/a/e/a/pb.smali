.class public final Lc/d/b/a/e/a/pb;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ga;
.implements Lc/d/b/a/e/a/ob;


# instance fields
.field public final b:Lc/d/b/a/e/a/ob;

.field public final c:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Ljava/util/AbstractMap$SimpleEntry<",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/f8<",
            "-",
            "Lc/d/b/a/e/a/ob;",
            ">;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ob;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/pb;->b:Lc/d/b/a/e/a/ob;

    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/pb;->c:Ljava/util/HashSet;

    return-void
.end method


# virtual methods
.method public final K(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lb/v/c;->M0(Lc/d/b/a/e/a/ga;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final M0(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/f8<",
            "-",
            "Lc/d/b/a/e/a/ob;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/pb;->b:Lc/d/b/a/e/a/ob;

    invoke-interface {v0, p1, p2}, Lc/d/b/a/e/a/ob;->M0(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    iget-object v0, p0, Lc/d/b/a/e/a/pb;->c:Ljava/util/HashSet;

    new-instance v1, Ljava/util/AbstractMap$SimpleEntry;

    invoke-direct {v1, p1, p2}, Ljava/util/AbstractMap$SimpleEntry;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final c(Ljava/lang/String;Ljava/util/Map;)V
    .locals 1

    .line 1
    :try_start_0
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 2
    invoke-virtual {v0, p2}, Lc/d/b/a/a/v/b/g1;->C(Ljava/util/Map;)Lorg/json/JSONObject;

    move-result-object p2
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 3
    invoke-static {p0, p1, p2}, Lb/v/c;->Y0(Lc/d/b/a/e/a/ga;Ljava/lang/String;Lorg/json/JSONObject;)V

    goto :goto_0

    :catch_0
    const-string p1, "Could not convert parameters to JSON."

    .line 4
    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public final g(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/pb;->b:Lc/d/b/a/e/a/ob;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/qa;->g(Ljava/lang/String;)V

    return-void
.end method

.method public final h0(Ljava/lang/String;Lorg/json/JSONObject;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lb/v/c;->Y0(Lc/d/b/a/e/a/ga;Ljava/lang/String;Lorg/json/JSONObject;)V

    return-void
.end method

.method public final t(Ljava/lang/String;Lorg/json/JSONObject;)V
    .locals 0

    .line 1
    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p2

    .line 2
    invoke-static {p0, p1, p2}, Lb/v/c;->M0(Lc/d/b/a/e/a/ga;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final x0(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/f8<",
            "-",
            "Lc/d/b/a/e/a/ob;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/pb;->b:Lc/d/b/a/e/a/ob;

    invoke-interface {v0, p1, p2}, Lc/d/b/a/e/a/ob;->x0(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    iget-object v0, p0, Lc/d/b/a/e/a/pb;->c:Ljava/util/HashSet;

    new-instance v1, Ljava/util/AbstractMap$SimpleEntry;

    invoke-direct {v1, p1, p2}, Ljava/util/AbstractMap$SimpleEntry;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    return-void
.end method
