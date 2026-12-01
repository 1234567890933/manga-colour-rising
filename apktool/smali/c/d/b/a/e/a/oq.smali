.class public final Lc/d/b/a/e/a/oq;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:J

.field public final synthetic e:Lc/d/b/a/e/a/qq;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/qq;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/oq;->e:Lc/d/b/a/e/a/qq;

    iput-object p2, p0, Lc/d/b/a/e/a/oq;->b:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/e/a/oq;->c:Ljava/lang/String;

    iput-wide p4, p0, Lc/d/b/a/e/a/oq;->d:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    const-string v1, "event"

    const-string v2, "precacheComplete"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lc/d/b/a/e/a/oq;->b:Ljava/lang/String;

    const-string v2, "src"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lc/d/b/a/e/a/oq;->c:Ljava/lang/String;

    const-string v2, "cachedSrc"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-wide v1, p0, Lc/d/b/a/e/a/oq;->d:J

    invoke-static {v1, v2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object v1

    const-string v2, "totalDuration"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lc/d/b/a/e/a/oq;->e:Lc/d/b/a/e/a/qq;

    invoke-static {v1, v0}, Lc/d/b/a/e/a/qq;->q(Lc/d/b/a/e/a/qq;Ljava/util/Map;)V

    return-void
.end method
