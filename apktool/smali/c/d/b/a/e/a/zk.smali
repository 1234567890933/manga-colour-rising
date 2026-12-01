.class public final synthetic Lc/d/b/a/e/a/zk;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/bl;


# instance fields
.field public final a:Lc/d/b/a/e/a/cl;

.field public final b:Ljava/util/Map;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/cl;Ljava/util/Map;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/zk;->a:Lc/d/b/a/e/a/cl;

    iput-object p2, p0, Lc/d/b/a/e/a/zk;->b:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    iget-object p1, p0, Lc/d/b/a/e/a/zk;->a:Lc/d/b/a/e/a/cl;

    iget-object v0, p0, Lc/d/b/a/e/a/zk;->b:Ljava/util/Map;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v0, p2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/Set;

    invoke-interface {p2, p3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1

    goto :goto_0

    :cond_1
    iget-object p1, p1, Lc/d/b/a/e/a/cl;->d:Lc/d/b/a/e/a/dk;

    .line 2
    iget-object p2, p1, Lc/d/b/a/e/a/dk;->b:Lc/d/b/a/e/a/bk;

    iget-object p1, p1, Lc/d/b/a/e/a/dk;->a:Lc/d/b/a/b/k/b;

    invoke-interface {p1}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v0

    const/4 p1, -0x1

    invoke-virtual {p2, p1, v0, v1}, Lc/d/b/a/e/a/bk;->a(IJ)V

    :goto_0
    return-void
.end method
