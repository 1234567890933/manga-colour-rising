.class public final synthetic Lc/d/b/a/e/a/zr0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/hs0;

.field public final b:Lc/d/b/a/e/a/gs0;

.field public final c:Lc/d/b/a/e/a/xh;

.field public final d:Lc/d/b/a/e/a/is1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/hs0;Lc/d/b/a/e/a/gs0;Lc/d/b/a/e/a/xh;Lc/d/b/a/e/a/is1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/zr0;->a:Lc/d/b/a/e/a/hs0;

    iput-object p2, p0, Lc/d/b/a/e/a/zr0;->b:Lc/d/b/a/e/a/gs0;

    iput-object p3, p0, Lc/d/b/a/e/a/zr0;->c:Lc/d/b/a/e/a/xh;

    iput-object p4, p0, Lc/d/b/a/e/a/zr0;->d:Lc/d/b/a/e/a/is1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/zr0;->a:Lc/d/b/a/e/a/hs0;

    iget-object v1, p0, Lc/d/b/a/e/a/zr0;->b:Lc/d/b/a/e/a/gs0;

    iget-object v2, p0, Lc/d/b/a/e/a/zr0;->c:Lc/d/b/a/e/a/xh;

    iget-object v3, p0, Lc/d/b/a/e/a/zr0;->d:Lc/d/b/a/e/a/is1;

    check-cast p1, Lc/d/b/a/e/a/xr0;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v1, v2}, Lc/d/b/a/e/a/gs0;->a(Lc/d/b/a/e/a/xh;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    iget-object v0, v0, Lc/d/b/a/e/a/hs0;->a:Lc/d/b/a/e/a/dt1;

    invoke-static {p1, v3, v0}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
