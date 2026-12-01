.class public final Lc/d/b/a/e/a/gq;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/iq;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/iq;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/gq;->b:Lc/d/b/a/e/a/iq;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->z:Lc/d/b/a/e/a/jq;

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/a/gq;->b:Lc/d/b/a/e/a/iq;

    .line 3
    iget-object v0, v0, Lc/d/b/a/e/a/jq;->b:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    return-void
.end method
