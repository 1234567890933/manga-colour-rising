.class public final Lc/d/b/a/e/a/it;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/q92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/q92<",
        "Lc/d/b/a/e/a/ga2;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/et;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/et;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/it;->a:Lc/d/b/a/e/a/et;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/it;->a:Lc/d/b/a/e/a/et;

    .line 1
    new-instance v1, Lc/d/b/a/e/a/ga2;

    new-instance v2, Lc/d/b/a/a/v/k;

    iget-object v3, v0, Lc/d/b/a/e/a/et;->b:Landroid/content/Context;

    iget-object v0, v0, Lc/d/b/a/e/a/et;->a:Lc/d/b/a/e/a/tm;

    invoke-direct {v2, v3, v0}, Lc/d/b/a/a/v/k;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/tm;)V

    invoke-direct {v1, v2}, Lc/d/b/a/e/a/ga2;-><init>(Lc/d/b/a/e/a/b82;)V

    return-object v1
.end method
