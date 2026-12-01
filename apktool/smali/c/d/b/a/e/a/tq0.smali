.class public final synthetic Lc/d/b/a/e/a/tq0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/vq0;

.field public final b:Lc/d/b/a/e/a/xh;

.field public final c:I


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/vq0;Lc/d/b/a/e/a/xh;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/tq0;->a:Lc/d/b/a/e/a/vq0;

    iput-object p2, p0, Lc/d/b/a/e/a/tq0;->b:Lc/d/b/a/e/a/xh;

    iput p3, p0, Lc/d/b/a/e/a/tq0;->c:I

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/tq0;->a:Lc/d/b/a/e/a/vq0;

    iget-object v1, p0, Lc/d/b/a/e/a/tq0;->b:Lc/d/b/a/e/a/xh;

    iget v2, p0, Lc/d/b/a/e/a/tq0;->c:I

    check-cast p1, Ljava/lang/Throwable;

    .line 1
    iget-object p1, v0, Lc/d/b/a/e/a/vq0;->d:Lc/d/b/a/e/a/m92;

    invoke-interface {p1}, Lc/d/b/a/e/a/m92;->a()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/xs0;

    invoke-virtual {p1, v1, v2}, Lc/d/b/a/e/a/xs0;->G3(Lc/d/b/a/e/a/xh;I)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
