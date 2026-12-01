.class public final Landroidx/work/OverwritingInputMerger;
.super Lb/a0/j;
.source ""


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lb/a0/j;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/util/List;)Lb/a0/f;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lb/a0/f;",
            ">;)",
            "Lb/a0/f;"
        }
    .end annotation

    new-instance v0, Lb/a0/f$a;

    invoke-direct {v0}, Lb/a0/f$a;-><init>()V

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lb/a0/f;

    .line 1
    iget-object v2, v2, Lb/a0/f;->a:Ljava/util/Map;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v2

    .line 2
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v1}, Lb/a0/f$a;->b(Ljava/util/Map;)Lb/a0/f$a;

    invoke-virtual {v0}, Lb/a0/f$a;->a()Lb/a0/f;

    move-result-object p1

    return-object p1
.end method
