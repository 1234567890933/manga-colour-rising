.class public Lcom/google/firebase/analytics/connector/internal/AnalyticsConnectorRegistrar;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/d/g/g;


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public getComponents()Ljava/util/List;
    .locals 7
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MissingPermission"
        }
    .end annotation

    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lc/d/d/g/d<",
            "*>;>;"
        }
    .end annotation

    const/4 v0, 0x2

    new-array v1, v0, [Lc/d/d/g/d;

    const-class v2, Lc/d/d/f/a/a;

    invoke-static {v2}, Lc/d/d/g/d;->a(Ljava/lang/Class;)Lc/d/d/g/d$b;

    move-result-object v2

    const-class v3, Lc/d/d/c;

    .line 1
    new-instance v4, Lc/d/d/g/o;

    const/4 v5, 0x1

    const/4 v6, 0x0

    invoke-direct {v4, v3, v5, v6}, Lc/d/d/g/o;-><init>(Ljava/lang/Class;II)V

    .line 2
    invoke-virtual {v2, v4}, Lc/d/d/g/d$b;->a(Lc/d/d/g/o;)Lc/d/d/g/d$b;

    const-class v3, Landroid/content/Context;

    .line 3
    new-instance v4, Lc/d/d/g/o;

    invoke-direct {v4, v3, v5, v6}, Lc/d/d/g/o;-><init>(Ljava/lang/Class;II)V

    .line 4
    invoke-virtual {v2, v4}, Lc/d/d/g/d$b;->a(Lc/d/d/g/o;)Lc/d/d/g/d$b;

    const-class v3, Lc/d/d/h/d;

    .line 5
    new-instance v4, Lc/d/d/g/o;

    invoke-direct {v4, v3, v5, v6}, Lc/d/d/g/o;-><init>(Ljava/lang/Class;II)V

    .line 6
    invoke-virtual {v2, v4}, Lc/d/d/g/d$b;->a(Lc/d/d/g/o;)Lc/d/d/g/d$b;

    sget-object v3, Lc/d/d/f/a/c/a;->a:Lc/d/d/g/f;

    invoke-virtual {v2, v3}, Lc/d/d/g/d$b;->c(Lc/d/d/g/f;)Lc/d/d/g/d$b;

    .line 7
    iget v3, v2, Lc/d/d/g/d$b;->c:I

    if-nez v3, :cond_0

    move v3, v5

    goto :goto_0

    :cond_0
    move v3, v6

    :goto_0
    if-eqz v3, :cond_1

    iput v0, v2, Lc/d/d/g/d$b;->c:I

    .line 8
    invoke-virtual {v2}, Lc/d/d/g/d$b;->b()Lc/d/d/g/d;

    move-result-object v0

    aput-object v0, v1, v6

    const-string v0, "fire-analytics"

    const-string v2, "18.0.0"

    invoke-static {v0, v2}, Lc/d/b/b/a;->d(Ljava/lang/String;Ljava/lang/String;)Lc/d/d/g/d;

    move-result-object v0

    aput-object v0, v1, v5

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0

    .line 9
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Instantiation type has already been set."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
