.class public final synthetic Lc/d/b/a/e/a/m01;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/hj1;


# instance fields
.field public final a:Lc/d/b/a/e/a/p01;

.field public final b:Lc/d/b/a/e/a/k3;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/p01;Lc/d/b/a/e/a/k3;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/m01;->a:Lc/d/b/a/e/a/p01;

    iput-object p2, p0, Lc/d/b/a/e/a/m01;->b:Lc/d/b/a/e/a/k3;

    return-void
.end method


# virtual methods
.method public final zza()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/m01;->a:Lc/d/b/a/e/a/p01;

    iget-object v1, p0, Lc/d/b/a/e/a/m01;->b:Lc/d/b/a/e/a/k3;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/p01;->c:Lc/d/b/a/e/a/o3;

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/o3;->W1(Lc/d/b/a/e/a/m3;)V

    return-void
.end method
