.class public final synthetic Lc/d/b/a/e/a/ie1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ed1;


# instance fields
.field public final a:Lc/d/b/a/e/a/mi;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/mi;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ie1;->a:Lc/d/b/a/e/a/mi;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/ie1;->a:Lc/d/b/a/e/a/mi;

    check-cast p1, Lc/d/b/a/e/a/ej;

    new-instance v1, Lc/d/b/a/e/a/mj;

    move-object v2, v0

    check-cast v2, Lc/d/b/a/e/a/ki;

    .line 1
    iget-object v2, v2, Lc/d/b/a/e/a/ki;->b:Ljava/lang/String;

    .line 2
    check-cast v0, Lc/d/b/a/e/a/ki;

    .line 3
    iget v0, v0, Lc/d/b/a/e/a/ki;->c:I

    .line 4
    invoke-direct {v1, v2, v0}, Lc/d/b/a/e/a/mj;-><init>(Ljava/lang/String;I)V

    invoke-interface {p1, v1}, Lc/d/b/a/e/a/ej;->G2(Lc/d/b/a/e/a/aj;)V

    return-void
.end method
