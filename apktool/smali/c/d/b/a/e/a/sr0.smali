.class public final synthetic Lc/d/b/a/e/a/sr0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/w92;

.field public final b:Lc/d/b/a/e/a/xh;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/w92;Lc/d/b/a/e/a/xh;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/sr0;->a:Lc/d/b/a/e/a/w92;

    iput-object p2, p0, Lc/d/b/a/e/a/sr0;->b:Lc/d/b/a/e/a/xh;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/sr0;->a:Lc/d/b/a/e/a/w92;

    iget-object v1, p0, Lc/d/b/a/e/a/sr0;->b:Lc/d/b/a/e/a/xh;

    check-cast p1, Lc/d/b/a/e/a/wp0;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/wr0;

    invoke-interface {p1, v1}, Lc/d/b/a/e/a/wr0;->a(Lc/d/b/a/e/a/xh;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
