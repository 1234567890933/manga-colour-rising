.class public final Lc/d/b/a/e/a/jq;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Iterable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Iterable<",
        "Lc/d/b/a/e/a/iq;",
        ">;"
    }
.end annotation


# instance fields
.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc/d/b/a/e/a/iq;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/jq;->b:Ljava/util/List;

    return-void
.end method

.method public static final d(Lc/d/b/a/e/a/so;)Lc/d/b/a/e/a/iq;
    .locals 3

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->z:Lc/d/b/a/e/a/jq;

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/e/a/jq;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/d/b/a/e/a/iq;

    iget-object v2, v1, Lc/d/b/a/e/a/iq;->b:Lc/d/b/a/e/a/so;

    if-ne v2, p0, :cond_0

    return-object v1

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final g(Lc/d/b/a/e/a/so;)Z
    .locals 0

    invoke-static {p0}, Lc/d/b/a/e/a/jq;->d(Lc/d/b/a/e/a/so;)Lc/d/b/a/e/a/iq;

    move-result-object p0

    if-eqz p0, :cond_0

    iget-object p0, p0, Lc/d/b/a/e/a/iq;->c:Lc/d/b/a/e/a/qq;

    invoke-virtual {p0}, Lc/d/b/a/e/a/qq;->o()V

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lc/d/b/a/e/a/iq;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/jq;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    return-object v0
.end method
