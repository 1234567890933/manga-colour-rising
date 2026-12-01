.class public final Lc/d/b/a/e/d/l4;
.super Lc/d/b/a/e/d/j4;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/d/j4<",
        "Lc/d/b/a/e/d/u4$c;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/e/d/j4;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/Map$Entry;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map$Entry<",
            "**>;)I"
        }
    .end annotation

    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/d/u4$c;

    new-instance p1, Ljava/lang/NoSuchMethodError;

    invoke-direct {p1}, Ljava/lang/NoSuchMethodError;-><init>()V

    throw p1
.end method

.method public final b(Ljava/lang/Object;)Lc/d/b/a/e/d/n4;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lc/d/b/a/e/d/n4<",
            "Lc/d/b/a/e/d/u4$c;",
            ">;"
        }
    .end annotation

    check-cast p1, Lc/d/b/a/e/d/u4$d;

    iget-object p1, p1, Lc/d/b/a/e/d/u4$d;->zzc:Lc/d/b/a/e/d/n4;

    return-object p1
.end method

.method public final c(Lc/d/b/a/e/d/h4;Lc/d/b/a/e/d/e6;I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/d/h4;->a:Ljava/util/Map;

    new-instance v0, Lc/d/b/a/e/d/h4$a;

    invoke-direct {v0, p2, p3}, Lc/d/b/a/e/d/h4$a;-><init>(Ljava/lang/Object;I)V

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/d/u4$f;

    return-object p1
.end method

.method public final d(Lc/d/b/a/e/d/x7;Ljava/util/Map$Entry;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/d/x7;",
            "Ljava/util/Map$Entry<",
            "**>;)V"
        }
    .end annotation

    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/d/u4$c;

    new-instance p1, Ljava/lang/NoSuchMethodError;

    invoke-direct {p1}, Ljava/lang/NoSuchMethodError;-><init>()V

    throw p1
.end method

.method public final e(Lc/d/b/a/e/d/e6;)Z
    .locals 0

    instance-of p1, p1, Lc/d/b/a/e/d/u4$d;

    return p1
.end method

.method public final f(Ljava/lang/Object;)Lc/d/b/a/e/d/n4;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lc/d/b/a/e/d/n4<",
            "Lc/d/b/a/e/d/u4$c;",
            ">;"
        }
    .end annotation

    check-cast p1, Lc/d/b/a/e/d/u4$d;

    invoke-virtual {p1}, Lc/d/b/a/e/d/u4$d;->r()Lc/d/b/a/e/d/n4;

    move-result-object p1

    return-object p1
.end method

.method public final g(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc/d/b/a/e/d/u4$d;

    iget-object p1, p1, Lc/d/b/a/e/d/u4$d;->zzc:Lc/d/b/a/e/d/n4;

    .line 2
    invoke-virtual {p1}, Lc/d/b/a/e/d/n4;->h()V

    return-void
.end method
