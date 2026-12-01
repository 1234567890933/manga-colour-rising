.class public final synthetic Lc/d/b/a/e/a/p61;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final a:Lc/d/b/a/e/a/q61;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/q61;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/p61;->a:Lc/d/b/a/e/a/q61;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/p61;->a:Lc/d/b/a/e/a/q61;

    .line 1
    new-instance v1, Lc/d/b/a/e/a/r61;

    iget-object v0, v0, Lc/d/b/a/e/a/q61;->b:Lc/d/b/a/e/a/vf1;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/r61;-><init>(Lc/d/b/a/e/a/vf1;)V

    return-object v1
.end method
