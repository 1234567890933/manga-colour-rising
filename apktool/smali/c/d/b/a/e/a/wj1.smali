.class public final synthetic Lc/d/b/a/e/a/wj1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/p80;


# instance fields
.field public final a:Lc/d/b/a/e/a/ij1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ij1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/wj1;->a:Lc/d/b/a/e/a/ij1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/wj1;->a:Lc/d/b/a/e/a/ij1;

    check-cast p1, Lc/d/b/a/e/a/ck1;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/ij1;->b:Ljava/lang/Object;

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/ij1;->c:Ljava/lang/String;

    .line 3
    check-cast v1, Lc/d/b/a/e/a/vj1;

    invoke-interface {p1, v1, v0}, Lc/d/b/a/e/a/ck1;->p(Lc/d/b/a/e/a/vj1;Ljava/lang/String;)V

    return-void
.end method
