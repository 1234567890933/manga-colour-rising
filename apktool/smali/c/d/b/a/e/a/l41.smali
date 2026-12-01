.class public final synthetic Lc/d/b/a/e/a/l41;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final a:Lc/d/b/a/e/a/m41;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/m41;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/l41;->a:Lc/d/b/a/e/a/m41;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/l41;->a:Lc/d/b/a/e/a/m41;

    .line 1
    new-instance v1, Lc/d/b/a/e/a/n41;

    iget-object v2, v0, Lc/d/b/a/e/a/m41;->b:Lc/d/b/a/e/a/mg1;

    iget-object v2, v2, Lc/d/b/a/e/a/mg1;->j:Lc/d/b/a/e/a/os2;

    iget-object v0, v0, Lc/d/b/a/e/a/m41;->c:Lc/d/b/a/e/a/tm;

    invoke-direct {v1, v2, v0}, Lc/d/b/a/e/a/n41;-><init>(Lc/d/b/a/e/a/os2;Lc/d/b/a/e/a/tm;)V

    return-object v1
.end method
